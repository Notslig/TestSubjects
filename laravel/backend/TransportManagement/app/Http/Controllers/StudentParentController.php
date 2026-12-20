<?php

// app/Http/Controllers/Auth/StudentLoginController.php
namespace App\Http\Controllers\Auth;

use App\Http\Controllers\Controller;
use App\Models\UserInfo;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Auth;
use Illuminate\Support\Facades\Hash;
use Illuminate\Validation\ValidationException;

class StudentLoginController extends Controller
{
    public function login(Request $request)
    {
        // 1. Validate form input
        $credentials = $request->validate([
            'regno' => ['required', 'string', 'max:50'],
            'password' => ['required', 'string'],
        ]);

        // 2. Find student by regno and load the linked User row
        $student = UserInfo::with('user')
            ->where('regno', trim($credentials['regno']))
            ->first();

        $user = $student?->user;

        // 3. Verify user exists, has a password set, and password matches
        if (! $user || ! $user->password || ! Hash::check($credentials['password'], $user->password)) {
            throw ValidationException::withMessages([
                'regno' => 'The provided registration number or password is incorrect.',
            ]);
        }

        // 4. Verify account status (both User and Student)
        if ($user->status !== 'active' || $student->status !== 'active') {
            throw ValidationException::withMessages([
                'regno' => 'Your account is currently inactive or suspended.',
            ]);
        }

        // 5. Log in the User and update last_login_at
        Auth::login($user, $request->boolean('remember'));
        $request->session()->regenerate();

        $user->forceFill(['last_login_at' => now()])->save();

        // 6. Redirect to password change if forced, otherwise dashboard
        if ($user->must_change_password) {
            return redirect()->route('password.force-change');
        }

        return redirect()->intended('/student/dashboard');
    }

    public function logout(Request $request)
    {
        Auth::logout();
        $request->session()->invalidate();
        $request->session()->regenerateToken();

        return redirect('/login');
    }
}
