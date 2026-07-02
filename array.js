let fruits=["apple","banana","cherry"];
console.log(fruits[1]);
fruits.push("orange");
fruits.pop();
//to remove from front
fruits.shift();
fruits.unshift("kiwi");
console.log(fruits);
console.log(fruits.length);

//foreach--exectutes for each element in array
fruits.forEach(function(fruit){
    console.log(fruit);
});


let cars=["toyota","honda","ford"];
cars.push("bmw");
cars.shift();
console.log(cars);

///object--container used for storing multiple values key-pair values
let person = {
name: "Alice",
        age: 30,
        email: "alice@example.com"
        };
console.log(person["email"]);

//modifying the value of existing property
person.age=32;
console.log(person.age);

//3 crucial onject methods
let user = { id: 101, status: "Active" };

// 1. Get all keys as an array
Object.keys(user);   
 // ["id", "status"]

// 2. Get all values as an array
Object.values(user); 
 // [101, "Active"]

// 3. Get both as an array of nested pairs
Object.entries(user); 
// [ ["id", 101], ["status", "Active"] ]

let property="role";
console.log(candidate[property]);

//to remove property from an object
delete person.email;
console.log(person);


let book = {
title: "JavaScript Basics",
        author: "John Doe",
        year: 2021
        };
    book.publisher="tech books";
    book.year=2026;
    delete book.author;
    console.log(book);


    //array of student objects
    let students=[
        {name:"charlie",grades:[10,12,13]},
        { name:"bob",grades:[1,67,89]},
        {name:"alice",grades:[89,78,67]}        
    ];

    function calculateAverage(grades){
        return total/grades.length;
    }
    students.forEach(function(student){
        console.log(student);
    });