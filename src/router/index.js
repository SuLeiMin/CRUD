import {createRouter,createWebHistory} from 'vue-router'
import ViewPatients from '../views/ViewPatients.vue'
import { create } from 'lodash'

const router = createRouter({
    history : createWebHistory(import.meta.BASE_URL),
    routes :[
        {
            path : '/',
            name : 'home',
            components : ViewPatients
        },
        {
            path : '/add',
            name : 'about',
            components : () => import('../views/AddPatient.vue')
        }
    ]
})
export default router

