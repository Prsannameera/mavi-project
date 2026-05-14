function login(){

    let email =
        document.getElementById("email").value;

    let password =
        document.getElementById("password").value;


    fetch("/login",{

        method:"POST",

        headers:{
            "Content-Type":"application/json"
        },

        body:JSON.stringify({

            email:email,

            password:password

        })

    })

    .then(response=>response.text())

    .then(data=>{

        location="dashboard.html";

    });

}





function saveEmployee(){

    let name =
        document.getElementById("name").value;


    let role =
        document.getElementById("role").value;



    fetch("/employee",{

        method:"POST",

        headers:{
            "Content-Type":"application/json"
        },

        body:JSON.stringify({

            name:name,

            role:role

        })

    })

    .then(response=>response.text())

    .then(data=>{

        loadEmployees();

    });

}





function loadEmployees(){

    fetch("/employee")

    .then(response=>response.json())

    .then(data=>{

        let output="";


        data.forEach(function(emp){


            output += `

                <div class="card">

                    <h3>${emp.name}</h3>

                    <p>${emp.role}</p>


                    <button
                        onclick="deleteEmployee(${emp.id})"
                    >
                        Delete
                    </button>

                </div>

            `;

        });


        document.getElementById(
            "data"
        ).innerHTML = output;

    });

}





function deleteEmployee(id){

    fetch("/employee/"+id,{

        method:"DELETE"

    })

    .then(response=>response.text())

    .then(data=>{

        loadEmployees();

    });

}



if(document.getElementById("data")){

    loadEmployees();

}