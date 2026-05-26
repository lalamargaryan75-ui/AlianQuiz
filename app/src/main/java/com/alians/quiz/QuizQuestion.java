package com.alians.quiz;

public class QuizQuestion {
    private final String question;
    private final String[] options;
    private final int correctIndex; // 0-3
    private final String explanation; // educational explanation shown after answering
    private final String funFact;     // optional chess fact / educational tip

    public QuizQuestion(String question, String[] options, int correctIndex) {
        this(question, options, correctIndex, null, null);
    }

    public QuizQuestion(String question, String[] options, int correctIndex,
                        String explanation, String funFact) {
        this.question = question;
        this.options = options;
        this.correctIndex = correctIndex;
        this.explanation = explanation;
        this.funFact = funFact;
    }

    public String getQuestion()       { return question; }
    public String[] getOptions()      { return options; }
    public int getCorrectIndex()      { return correctIndex; }
    public String getCorrectAnswer()  { return options[correctIndex]; }
    public String getExplanation()    { return explanation; }
    public String getFunFact()        { return funFact; }
    public boolean hasExplanation()   { return explanation != null && !explanation.isEmpty(); }
    public boolean hasFunFact()       { return funFact != null && !funFact.isEmpty(); }

    public boolean isCorrect(int selectedIndex) {
        return selectedIndex == correctIndex;
    }
}
