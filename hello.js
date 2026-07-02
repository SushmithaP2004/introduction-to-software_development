function greetUser(){
    alert("hello welcome to our website");
}
function addNumbers(a,b){
    return a+b;
}
let sum=addNumbers(9,8);
console.log(sum);
//vanilla js
document.getElementById("hidbtn").addEventListener("click",function(){
    document.getElementById("para").style.display="none";

});
//jquery
$("#hidebtn").click(function(){
    $("#para").hide()
});

//form validation

$("#signup-form").submit(function(event){
    let name=$("#name").val();
    let email=$("#email").val();
    if(!name||!email){
        alert("please fill out all fields");
        event.preventDefault();
    }

});


//error handling

function fetchuserData(){
    let success=Math.random() >0.5;

    setTimeout(()=>{
        try{
            if(!success){
                throw new console.error("network error");
                
            }
            else{
                console.log("user data fetched successfully");
            }}
            catch(error){
                console.log("error");

            }
            finally{
                console.log("fetch user data operation complete");
            }
        });
    }
const btn=document.getElementById("mybtn");
btn.addEventListener("click",()=>{
    alert("button was clicked");
})