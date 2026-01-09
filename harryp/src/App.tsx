import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import counter from './cuntf'


function App() {
  const [count, setCount] = useState("")

  return (
    <>
      
      
      <h1>Buttons</h1>
      <div className='buttons'>
       <button id= 'parts'className='part1' type="button">button</button>
      <button id= 'parts' className = 'part2' type="button">button</button>
       <button id= 'parts' className = 'part3' type="button">button</button>
       <button id= 'parts'className = 'part4'type="button">button</button>
       <button id= 'parts' className = 'part5' type="button">button</button>
       <button id= 'parts' className = 'part6'type="button">button</button>
       <button id= 'parts' className = 'part7' type="button">button</button>
       <button id= 'parts' className = 'part8'type="button">button</button>
      <button id= 'parts' className = 'part9' type="button">button</button>

      </div>

    </>
  )
}

export default App
