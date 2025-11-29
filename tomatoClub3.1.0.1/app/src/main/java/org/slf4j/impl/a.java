package org.slf4j.impl;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.slf4j.b;

/* compiled from: AndroidLoggerFactory.java */
/* loaded from: classes2.dex */
class a implements org.slf4j.a {
    private final ConcurrentMap<String, b> a = new ConcurrentHashMap();

    private static String b(String str) {
        int length = str.length();
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf != -1) {
            int i = lastIndexOf + 1;
            if (length - i <= 23) {
                return str.substring(i);
            }
        }
        return '*' + str.substring((length - 23) + 1);
    }

    static String c(String str) {
        if (str == null) {
            return "null";
        }
        int length = str.length();
        if (length <= 23) {
            return str;
        }
        StringBuilder sb = new StringBuilder(26);
        int i = 0;
        int i2 = 0;
        do {
            int indexOf = str.indexOf(46, i);
            if (indexOf != -1) {
                sb.append(str.charAt(i));
                if (indexOf - i > 1) {
                    sb.append('*');
                }
                sb.append('.');
                i = indexOf + 1;
                i2 = sb.length();
            } else {
                int i3 = length - i;
                if (i2 == 0 || i2 + i3 > 23) {
                    return b(str);
                }
                sb.append((CharSequence) str, i, length);
                return sb.toString();
            }
        } while (i2 <= 23);
        return b(str);
    }

    @Override // org.slf4j.a
    public b a(String str) {
        String c = c(str);
        b bVar = this.a.get(c);
        if (bVar != null) {
            return bVar;
        }
        AndroidLoggerAdapter androidLoggerAdapter = new AndroidLoggerAdapter(c);
        b putIfAbsent = this.a.putIfAbsent(c, androidLoggerAdapter);
        return putIfAbsent == null ? androidLoggerAdapter : putIfAbsent;
    }
}
