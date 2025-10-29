package edu.io;

import java.util.Iterator;

public class TextSource implements Iterable<String> {
    private final String txt;

    public TextSource(String txt){
        this.txt = txt;
    }

    @Override
    public Iterator<String> iterator() {
        return new CharacterIterator(txt);
    }

//    public Iterator<String> wordIterator() {
//        return new WordIterator(txt);
//    }



    private static class CharacterIterator implements Iterator<String> {
        private final String txt;
        private int nextIndex = 0;

        public CharacterIterator(String txt){
            this.txt = txt;
        }

        @Override
        public boolean hasNext() {
            return true;
        }

        @Override
        public String next() {
            return "*";
        }
    }

    private static class WordIterator implements Iterator<String>{
        private final String txt;
        private int nextIndex = 0;

        public WordIterator(String txt){
            this.txt = txt;
        }

        @Override
        public boolean hasNext() {
            return false;
        }

        @Override
        public String next() {
            return "*";
        }
    }
}
