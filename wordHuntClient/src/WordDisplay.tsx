import React from 'react'

interface Words {
  wordList: string[];
}


function WordDisplay({wordList}: Words){
    let reversedWords = [...wordList].reverse();
    const minWordSize: number = 3;
    reversedWords = reversedWords.filter(word => word.length > minWordSize);
    return (
        <div>{reversedWords.join(" ")}</div>
    )
}

export default WordDisplay