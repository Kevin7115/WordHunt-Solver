import Board from './Board.tsx'
import WordDisplay from './WordDisplay.tsx';
import { useState } from 'react'
import axios from 'axios';
import './App.css'

function App() {
  const boardSize = 4;
  const [textBoxes, setTextBoxes] = useState(Array(boardSize*boardSize).fill("")) 
  const [solvedWords, setSolvedWords] = useState([])

  const sendBoard = async () => {
    const board = textBoxes.join("");
    if(board.length != boardSize*boardSize){
      alert("Not enough letters");
      return;
    }
    const response = await axios.get(`http://localhost:8080/solve?board=${board}`);
    setSolvedWords(response.data);
    console.log(response.data);
  }

  return (
    <>
      <h1>WordHunt Solver</h1>
      <Board textBoxes={textBoxes} setTextBoxes={setTextBoxes}/>
      <button className={'button'} onClick={sendBoard}>Solve</button>
      <WordDisplay wordList={solvedWords}/>
    </>
  )
}

export default App
