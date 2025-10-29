package edu.io;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextSource implements Iterable<String> {
    private final String txt;

    public TextSource(String txt){
        this.txt = txt;
    }

    @Override
    public Iterator<String> iterator() {
        return new RegexIterator(".", txt);
    }

    public Iterator<String> wordIterator() {
        return new RegexIterator("[^\s]+", txt);
    }

    public Iterator<String> sentenceIterator() {
        return new RegexIterator("[a-zA-Z][^.!?]+[.!?]?", txt);
    }

    public Iterator<String> numberIterator() {
        return new RegexIterator("[0-9]+?[.]?([0-9]+)?", txt);
    }

    public Iterator<String> regexIterator(){
        return iterator();
    }

    public Iterator<String> regexIterator(String regex) {
        return new RegexIterator(regex, txt);
    }

    private static class RegexIterator implements Iterator<String>{

        private final String text;
        private final Matcher matcher;
        private int nextIndex = 0;
        private int matchesCount = 0;

        public RegexIterator(String regex, String text){
            this.text = text;
            Pattern pattern = Pattern.compile(regex);
            matcher = pattern.matcher(text);
            while(matcher.find())
                matchesCount++;
            matcher.reset();
        }

        @Override
        public boolean hasNext() { return nextIndex < matchesCount; }

        @Override
        public String next() throws NoSuchElementException {
            nextIndex++;
            if(matcher.find())
                return text.substring(matcher.start(), matcher.end());
            throw new NoSuchElementException();
        }
    }
}
