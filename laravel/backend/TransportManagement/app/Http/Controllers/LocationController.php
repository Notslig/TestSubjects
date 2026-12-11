<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use Illuminate\Support\Facades\Cache;

class LocationController extends Controller
{
    // Flutter sends coordinates here
    public function store(Request $request)
    {
        $data = $request->validate([
            'vehicle_id' => 'required|integer',
            'latitude'   => 'required|numeric',
            'longitude'  => 'required|numeric',
        ]);

        // Keep only the latest location (no database)
        Cache::store('file')->put("vehicle_location_{$data['vehicle_id']}", [
            'vehicle_id' => $data['vehicle_id'],
            'latitude'   => $data['latitude'],
            'longitude'  => $data['longitude'],
            'time'       => now()->toDateTimeString(),
        ]);

        return response()->json(['status' => 'received']);
    }

    // App and website get the latest location from here
    public function latest($vehicleId)
    {
        $location = Cache::store('file')->get("vehicle_location_{$vehicleId}");

        if (!$location) {
            return response()->json(['message' => 'No location yet'], 404);
        }

        return response()->json($location);
    }
}