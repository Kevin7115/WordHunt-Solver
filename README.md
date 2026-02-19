# Word Hunt Solver

This code runs a web app where you can input a 4x4 board of letters and recieve all the possible words you can find. This is
based on the game Word Hunt from [GamePigeon].

This was developed using [React] for the Frontend and [Spring Boot] for the Backend

## Running the project

In order to run the web server locally, you need to run the following commands from the root directory:

```sh
cd wordHuntClient
npm run dev
```

This will provide you with the link to visit on your browser (localhost)

```sh
cd word-hunt
./mvnw spring-boot:run
```

This will start the backend server to recieve the board and solve for all the possible words. 

## Notes

The server solves for words of all possible size, but this is filtered in the frontend to only include words of size 3+. To change this modify the following line in the [WordDisplay.tsx] file:

```typescript
const minWordSize: number = 3;
```

I used a dictionary of words found online. However the dictionary used in GamePigeon is more restrictive, which may lead to words showing up in the solve that aren't accepted in GamePigeon ([words_dictionary.json])

Future Additions
- Improved UI
- Flexible Board Sizes (5x5, 10x10, etc)
- Path Traces for Words


<!-- Reference Links -->
[GamePigeon]: <https://apps.apple.com/us/app/gamepigeon/id1124197642>
[React]: <https://react.dev/>
[Spring Boot]: <https://spring.io/projects/spring-boot>
[words_dictionary.json]: <https://github.com/Kevin7115/WordHunt-Solver/blob/main/word-hunt/src/main/resources/data/words_dictionary.json>
[WordDisplay.tsx]: <https://github.com/Kevin7115/WordHunt-Solver/blob/main/wordHuntClient/src/WordDisplay.tsx#L10>