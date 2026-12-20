<?php
use App\Http\Controllers\LocationController;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;

Route::get('/user', function (Request $request) {
    return $request->user();
})->middleware('auth:sanctum');


Route::prefix('applications')->group(function () {
    Route::post('/location', [LocationController::class, 'store']);
    Route::get('/location/latest/{vehicleId}', [LocationController::class, 'latest']);
    Route::get('/location/history/{vehicleId}', [LocationController::class, 'history']);
});

Route::get('/login', [ParentChildController::class, 'login']);
Route::get('/Applications/driver',[DriverController::class,'Applications']);
Route::get('/Applications/parent&child',[ParentChildController::class,'Applications']);