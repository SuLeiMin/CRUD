<template>
    <main>
        <NavBar/>
        <div class="my-5">
            <div class="mx-auto w-25" style="max-width:100">
                <h2 class="text-center mb-3">
                    Update Patient
                </h2>
                <form @submit.prevent="updatePatient">
                   <div class="row">
                            <div class="col-mb-12 form-group mb-3">
                                <label for="name" class="form-label">Name</label>
                                <input type="text" name="name" id="name" class="form-control" placeholder="Name" required v-model="patients.name">
                            </div>
                        </div>

                        <!--email-->
                        <div class="row">
                            <div class="col-mb-12 form-group mb-3">
                                <label for="email" class="form-label">Email</label>
                                <input type="text" name="email" id="email" class="form-control" placeholder="email" required v-model="patients.email">
                            </div>
                        </div>
                            <!--phone number-->
                        <div class="row">
                            <div class="col-mb-12 form-group mb-3">
                                <label for="pNo" class="form-label">Ph Number</label>
                                <input type="text" name="pNo" id="pNo" class="form-control" placeholder="Phone Number" required v-model="patients.pNo">
                            </div>
                        </div>
                </form>

            </div>
        </div>
       
    </main>
</template>

<script>
import NavBar  from '@/components/NavBar.vue';


export default{
    name : 'UpdatePatients',
    components : {
        NavBar
    },
    data(){
        return{
            patients : {
                id : '',
                name : '',
                email :'',
                pNo : '',
                gender : ''

            } 
        }
    },
    methods:{
        getPatient(){
            fetch(`http://localhost:8080/patient/${this.$route.params.id}`)
            .then(res => res.json)
            .then(data =>{
                this.patients = data
                console.log(data)
            }
            )
        },
        updatePatient(){
            fetch('http://localhost:8080/patients',{
                method : 'PUT',
                headers : {
                    'Content-Type' : 'application/json'
                },
                body : JSON.stringify(this.patients)
            })
            .then(data => {
                console.log(data)
                this.$route.push("/")
            })
        }
    }

</script>