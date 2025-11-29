package com.alibaba.android.arouter.utils;

import android.net.Uri;
import com.seven.movie.common.utils.IOUtils;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class TextUtils {
    public static boolean isEmpty(CharSequence charSequence) {
        if (charSequence != null) {
            if (charSequence.length() != null) {
                return null;
            }
        }
        return true;
    }

    public static String formatStackTrace(StackTraceElement[] stackTraceElementArr) {
        StringBuilder stringBuilder = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            stringBuilder.append("    at ");
            stringBuilder.append(stackTraceElement.toString());
            stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        return stringBuilder.toString();
    }

    public static Map<String, String> splitQueryParameters(Uri uri) {
        uri = uri.getEncodedQuery();
        if (uri == null) {
            return Collections.emptyMap();
        }
        Map linkedHashMap = new LinkedHashMap();
        int i = 0;
        do {
            int indexOf = uri.indexOf(38, i);
            if (indexOf == -1) {
                indexOf = uri.length();
            }
            int indexOf2 = uri.indexOf(61, i);
            if (indexOf2 > indexOf || indexOf2 == -1) {
                indexOf2 = indexOf;
            }
            Object substring = uri.substring(i, indexOf2);
            if (!android.text.TextUtils.isEmpty(substring)) {
                String str;
                if (indexOf2 == indexOf) {
                    str = "";
                } else {
                    str = uri.substring(indexOf2 + 1, indexOf);
                }
                linkedHashMap.put(Uri.decode(substring), Uri.decode(str));
            }
            i = indexOf + 1;
        } while (i < uri.length());
        return Collections.unmodifiableMap(linkedHashMap);
    }

    public static String getLeft(String str) {
        String str2 = "|";
        return (!str.contains(str2) || str.endsWith(str2)) ? str : str.substring(0, str.indexOf(str2));
    }

    public static String getRight(String str) {
        String str2 = "|";
        return (!str.contains(str2) || str.startsWith(str2)) ? str : str.substring(str.indexOf(str2) + 1);
    }
}
