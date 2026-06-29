 import React from 'react'
import Amit from './Amit'
import {Route, Routes} from 'react-router-dom'
import Register from './page/Register'
import Login from './page/Login'
import Home from './page/Home'
import CreateEvent from './page/CreateEvent'
import Navbar from './page/Navbar'
import AdminDashboard from './page/AdminDashboard'
 
 const App = () => {
   return (
     <div>

        <Routes>
         <Route path='/' element={<Register/>} />
         <Route path='/login' element={<Login />} />
         <Route path="/home" element={<Home/>} />
         <Route path="/create-event" element={<CreateEvent />} />
         <Route path="/logout" element={<Navbar/>} />
          <Route path="/admin" element={<AdminDashboard/>} />
      </Routes>
       
     </div>
   )
 }
 
 export default App
 