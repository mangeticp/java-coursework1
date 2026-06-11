# Final Reflection

## 1. Which AI tools or models did you use?
I used Codex (GPT-5) as my primary AI tool throughout this project. The same model was assigned different agent roles (Architect, Implementation, Testing/Reviewer, Documentation).

## 2. Which prompt was the most useful? Why?
The most useful prompt was the Architect Agent prompt asking for class structure design. It provided a solid starting point with clear OOP relationships and interface suggestions. Having the AI lay out the class hierarchy first made the rest of the implementation much smoother because I knew exactly what classes needed to exist and how they connected.

## 3. Which AI-generated suggestion was wrong, incomplete, or misleading?
The AI initially suggested naming the match class "Match", which is too generic and could clash with existing Java libraries. I changed it to "MatchRecord" for clarity. The AI also suggested using JSON for file persistence, which would require an external library - I chose simple CSV-like text files instead to keep the project dependency-free.

## 4. How did you check whether AI-generated code was correct?
I compiled the code after every major addition and ran it at each stage. I also manually traced through the logic of critical methods like player lookups and the ranking service comparators. For data initialization, I verified that the correct number of entities were created (15 players, 20 heroes, 25 equipment, 3 teams, 12 matches).

## 5. What bugs did you fix yourself instead of asking AI to fix?
I fixed several compilation bugs:
- Constructor parameter ordering in MatchRecord when loading from file storage
- Type casting issues with double/int mismatches in DataInitializer
- Hero ID assignment in player-to-hero linking during data initialization

These were small but important fixes that required understanding the local code structure rather than asking the AI to regenerate large blocks.

## 6. What Java concept did you understand better after using AI?
I understood the practical use of interfaces better after seeing how Searchable, Persistable, and Reportable work together in a real project. The AI's suggestion to separate the ranking formula into a dedicated service class also helped me appreciate the Single Responsibility Principle in practice.

## 7. What Java concept are you still unsure about?
I am still uncertain about the best way to handle file I/O exceptions in a console application - whether to propagate them up to Main or handle them locally in the service layer. I chose to handle them in GameDataManager with try-catch blocks, but I'm not 100% sure this is the cleanest approach.

## 8. Did AI make the project easier, harder, or both? Explain.
Both. It made the initial design and boilerplate code much faster. Writing the class structure, getters/setters, and basic methods went quickly because the AI generated them. However, debugging AI-generated code took time because I had to understand what the AI intended before I could fix it. The parameter ordering bug in MatchRecord was a good example - it took longer to trace than if I had written the constructor call myself.

## 9. Which parts of the final project were mainly written by you?
I wrote:
- DataInitializer - the full dataset with carefully chosen hero names, equipment items, and match records
- The Player recordMatch() method - I decided the win rate calculation logic myself
- All manual bug fixes and corrections
- Most of the documentation (reflection.md, agent-log.md, plan.md sections)
- The .gitignore and project setup

## 10. Which parts were mainly generated or heavily assisted by AI?
AI heavily assisted with:
- Model class structures (getters/setters, interfaces, constructors)
- RankingService comparators and formula implementation
- Main.java menu system structure (though I modified it extensively)
- FileStorageService boilerplate
- Initial plan.md template
- Test cases structure

I reviewed and modified every AI-generated block before committing.
