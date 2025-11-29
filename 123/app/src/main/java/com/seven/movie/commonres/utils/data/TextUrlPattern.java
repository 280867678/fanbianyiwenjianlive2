package com.seven.movie.commonres.utils.data;

import java.util.LinkedList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class TextUrlPattern {
    public static final String URL_PATTERN = "(https?|ftp|file)://[-A-Za-z0-9+&@#/%?=~_|!:,.;]+[-A-Za-z0-9+&@#/%=~_|]";

    private LinkedList<String> filterSpecialStr(String str, CharSequence charSequence) {
        Matcher matcher = Pattern.compile(str).matcher(charSequence);
        LinkedList<String> linkedList = new LinkedList<>();
        while (matcher.find()) {
            linkedList.add(matcher.group());
        }
        return linkedList;
    }

    public LinkedList<String> getLinks(CharSequence charSequence) {
        return filterSpecialStr(URL_PATTERN, charSequence);
    }
}
