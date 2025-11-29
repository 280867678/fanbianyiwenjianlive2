package com.seven.movie.commonres.utils.data;

import java.util.LinkedList;
import java.util.regex.Pattern;

public class TextUrlPattern {
    public static final String URL_PATTERN = "(https?|ftp|file)://[-A-Za-z0-9+&@#/%?=~_|!:,.;]+[-A-Za-z0-9+&@#/%=~_|]";

    private LinkedList<String> filterSpecialStr(String str, CharSequence charSequence) {
        str = Pattern.compile(str).matcher(charSequence);
        charSequence = new LinkedList();
        while (str.find()) {
            charSequence.add(str.group());
        }
        return charSequence;
    }

    public LinkedList<String> getLinks(CharSequence charSequence) {
        return filterSpecialStr(URL_PATTERN, charSequence);
    }
}
