package com.example.tp1_at.data;
import com.example.tp1_at.model.Word;

import java.util.LinkedList;
public class DataSource {
    public DataSource(){}

    public LinkedList<Word> loadWords(){
        // Mettre les données initiales dans la liste de mots.
        LinkedList<Word> wordList = new LinkedList<>();
        for (int i = 0; i < 20; i++) {
            wordList.addLast(new Word("Word " + i));
        }
        return wordList;
    }
}
