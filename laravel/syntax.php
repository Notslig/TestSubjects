<?php

//ROUTES
Route:: get('/url', function(){
    // This route is for testing purposes and can be removed in production in route/web.php
});
// get, put, patch,delete, options, head, any, match


Route::prefix("grouped")->group(function(){
    Route:: get('grouped-url', function(){
});

    Route:: get('grouped-url2', function(){
});

});
//FOr route that uses the same address


Route:: get('/url/{id}', function($id){
    // Route:: get('/url/{id}/{}/{}', function($id.$name.$age){....... for multiple parameters
    // url/{name?}, function($name = null) for optional parameters
    return "welcome" .$id;
    // USing parameters in route
});

Route::fallback(function(){
    return "This route does not exist";
    // This route will be used when the route does not exist or wrong url is used
});




//VIEW (resources/views) filename.blade.php (php artisan make:view filename)

Route::get('/view', function(){
    return view('filename.filename');
    // This route will return the view file in resources/views/filename.blade.php
});
Route::view('/view', 'filename.filename');

//pass info from route to view
Route::get('/view', function(){
    $name = "John Doe";
    $id = 1;
    return view('filename.filename')->with('name', $name)->with('id', $id);
    //in the view file, you can access the variables using {{ $name }} and {{ $id }}
});
Route::get('/view', function(){
    $name = "John Doe";
    $id = 1;
    return view('filename.filename', compact('name', 'id'));
    //in the view file, you can access the variables using {{ $name }} and {{ $id }}
});
Route::get('/view', function(){
    $name = "John Doe";
    $id = 1;
    return view('filename.filename', ['name' => $name, 'id' => $id]);
    //in the view file, you can access the variables using {{ $name }} and {{ $id }}
});



// For loop in html file
@for ($i = 0; $i < 10; $i++)
    <p>{{ $i }}</p>
@endfor

// use @php and @endphp to write php code in html file
// use @if, @elseif, @else, @endif for conditional statements in html file

//To share view data across all views, you can use the view()->share() method in a service provider's boot method. For example, in AppServiceProvider.php:
public function boot()
{
    View::share('key', 'value');
    // This will make the variable $key available in all views with the value 'value'.
}
public function boot()
{
    View::composer('*', function ($view) {
        $view->with('key', 'value');
    });
    // This will make the variable $key available in all views with the value 'value'.
    // use * for all views
}



//input in html file
<form action="/submit" method="POST">
    <input type="text" name="{{$name}}" placeholder="Enter your name">
    <input type="submit" value="Submit">
</form>
//then use @csrf in the form to generate a CSRF token
/*using @include(path.to.view,[
    'key' => 'value'
    ]) to include a view file in another view file
*/


//in layoutfile.blade.php
@extends('layoutfile') //this will extend the layoutfile.blade.php file
@section('content') //this will define the content section in the layoutfile.blade.php file along with @yield('content') in the layoutfile.blade.php file
    <p>This is the content section</p>
@include(layout.file) //this will include the layoutfile.blade.php file replace in the html file



//Controller (php artisan make:controller ControllerName) in app/Http/Controllers/ControllerName.php
//in the controller file
public function index(){
    return view('filename.filename');
}
//in the route file
Route::get('/controller', [ControllerName::class, 'index']);

//else
Route::controller(ControllerName::class)->group(function(){
    Route::get('/controller', 'index');
    Route::get('/controller2', 'index2');
});


//invocable controller (php artisan make:controller ControllerName --invokable) in app/Http/Controllers/ControllerName.php
//in the controller file
public function __invoke(){
    return view('filename.filename');
}
//in the route file
Route::get('/controller', ControllerName::class);



//resource controller (php artisan make:controller ControllerName --resource) in app/Http/Controllers/ControllerName.php
//in the controller file which is used  to make CRUD operations
public function index(){
    return view('filename.filename');
}
public function create(){
    return view('filename.create');
}
public function store(Request $request){
    //store data in database
}
public function show($id){
    return view('filename.show');
}
public function edit($id){
    return view('filename.edit');
}
public function update(Request $request, $id){
    //update data in database
}
public function destroy($id){
    //delete data in database
}
//in the route file
Route::resource('controller', ControllerName::class);




//migration (php artisan make:migration create_table_name_table) in database/migrations/xxxx_xx_xx_xxxxxx_create_table_name_table.php
//in the migration file
public function up()
{
    Schema::create('table_name', function (Blueprint $table) {
        $table->id();
        $table->string('name');
        $table->timestamps();
    });
}
public function down()
{
    Schema::dropIfExists('table_name');
}
?>