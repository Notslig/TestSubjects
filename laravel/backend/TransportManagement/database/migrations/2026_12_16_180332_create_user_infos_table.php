<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

return new class extends Migration
{
    /**
     * Run the migrations.
     */
    public function up(): void
    {
        Schema::create('users', function (Blueprint $table) {
    $table->id();
    $table->string('name', 120);
    $table->string('email', 190)->nullable()->unique();
    $table->string('google_id', 100)->nullable()->unique();
    $table->string('password')->nullable();
    $table->string('phone', 20)->nullable()->unique();
    $table->enum('status', ['active', 'invited', 'suspended'])->default('active');
    $table->boolean('must_change_password')->default(false);
    $table->timestamp('email_verified_at')->nullable();
    $table->timestamp('last_login_at')->nullable();
    $table->rememberToken();
    $table->timestamps();
    $table->softDeletes();
});
    }

    /**
     * Reverse the migrations.
     */
    public function down(): void
    {
        Schema::dropIfExists('user_infos');
    }
};
