import React from 'react'
import { useRef, } from 'react'
import './Board.css'

interface BoardProps {
  textBoxes: string[];
  setTextBoxes: React.Dispatch<React.SetStateAction<string[]>>;
}

function Board({textBoxes, setTextBoxes}: BoardProps) {
  const refArray: React.RefObject<(HTMLTextAreaElement | null)[]> = useRef([]);
  const maxLen = 1;

  const handleCommentChange = (event: React.ChangeEvent<HTMLTextAreaElement>, id: number) => {
    const value = event.target.value;
    if(!(/[A-Za-z]/.test(value))){
        return;
    }
    const newTextBoxes = [...textBoxes];
    newTextBoxes[id] = value;
    setTextBoxes(newTextBoxes);
    if(value.length >= maxLen || value.length == 0){
        const newID = (value.length == 0) ? (id-1) : (id+1);
        if (refArray.current[newID]) {
            refArray.current[newID]?.focus();
        }
    } 
  };

  const handleBackspace = (event: React.KeyboardEvent<HTMLTextAreaElement>, id: number) => {
    const newID = id-1;
    if(event.key == 'Backspace' && event.currentTarget.value.length == 0 && newID >= 0){
        const newTextBoxes = [...textBoxes];
        newTextBoxes[newID] = "";
        setTextBoxes(newTextBoxes);
        refArray.current[id-1]?.focus();
    } else if(event.key == 'Backspace'){
        const newTextBoxes = [...textBoxes];
        newTextBoxes[id] = "";
        setTextBoxes(newTextBoxes);
    }
  }

  return (
    <>
        <div className='board'>
            {textBoxes.map((val, i) => (
                <label className='cell'>
                    <textarea
                        key={i}
                        ref={(el) => {refArray.current[i] = el}}
                        maxLength={maxLen}
                        value={val.toUpperCase()}
                        onChange={(e) => handleCommentChange(e, i)}
                        onKeyDown={(e) => handleBackspace(e, i)}
                    />
                </label>
            ))}
        </div>
    </>
  )
}

export default Board
