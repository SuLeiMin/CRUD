<template>
    <main>
        <NavBar/>
        <div class="my-5">
            <div class="mx-auto w-25" style="max-width:100%">
                <h2 class="text-center mb-3">
                    Add Patient
                </h2>
                    <form  @submit.prevent="addPatient">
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
                            <!--Gender-->
                           
                                <label for="gender" class="form-label">Gender</label>
                                <div class="form-check">
                                    <input type="radio" name="gender" id="male" value="male" v-model="patients.gender">
                                    <label for="male" class="form-check-label">Male</label>
                                </div>
                                <div class="form-check">
                                    <input type="radio" name="gender" id="female" value="female" v-model="patients.gender">
                                    <label for="female" class="form-check-label">Female</label>
                                </div>
                                <div class="form-check">
                                    <input type="radio" name="gender" id="others" value="others" v-model="patients.gender">
                                    <label for="others" class="form-check-label">Others</label>
                                </div>
                        </div>
                        <div class="row">
                            <div class="col-md-12 form-group">
                                <input type="submit" value="Submit" class="btn btn-primary w-100">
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
    name : 'ViewPatients',
    components : {
        NavBar
    },
    data(){
        return{
            patients : {
                name : '',
                email : '',
                gender : '',
                pNo :''
            }
        }
    },
    methods : {
        addPatient(){
            fetch('http://localhost:8080/add',{
                method : 'POST',
                headers : {
                    'Content-Type' : 'application/json'
                },
                body : JSON.stringify(this.patients)
            })
            .then(data => {
                console.log(data)
                this.$router.push("/")
            })
        }
    }
}
</script>