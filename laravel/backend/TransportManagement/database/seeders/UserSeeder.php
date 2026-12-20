<?php

namespace Database\Seeders;

use Illuminate\Database\Console\Seeds\WithoutModelEvents;
use Illuminate\Database\Seeder;

class UserSeeder extends Seeder
{
    protected $fillable = [
    'name',
    'email',
    'google_id',
    'password',
    'phone',
    'status',
    'must_change_password',
];

protected $hidden = ['password', 'remember_token'];

protected function casts(): array
{
    return [
        'password' => 'hashed', // Laravel hashes it automatically on save
        'must_change_password' => 'boolean',
        'email_verified_at' => 'datetime',
        'last_login_at' => 'datetime',
    ];
}
}
