package org.slf4j.impl;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.slf4j.AbstractC21523a;
import org.slf4j.AbstractC21529c;

/* renamed from: org.slf4j.impl.a */
/* loaded from: classes.dex */
class C21551a implements AbstractC21523a {

    /* renamed from: a */
    static final String f66748a = "null";

    /* renamed from: b */
    static final int f66749b = 23;

    /* renamed from: c */
    private final ConcurrentMap<String, AbstractC21529c> f66750c = new ConcurrentHashMap();

    @Override // org.slf4j.AbstractC21523a
    /* renamed from: a */
    public AbstractC21529c mo1013a(String str) {
        String b = m1012b(str);
        AbstractC21529c cVar = this.f66750c.get(b);
        if (cVar != null) {
            return cVar;
        }
        AndroidLoggerAdapter androidLoggerAdapter = new AndroidLoggerAdapter(b);
        AbstractC21529c putIfAbsent = this.f66750c.putIfAbsent(b, androidLoggerAdapter);
        return putIfAbsent == null ? androidLoggerAdapter : putIfAbsent;
    }

    /* renamed from: b */
    static String m1012b(String str) {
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
                    return m1011c(str);
                }
                sb.append((CharSequence) str, i, length);
                return sb.toString();
            }
        } while (i2 <= 23);
        return m1011c(str);
    }

    /* renamed from: c */
    private static String m1011c(String str) {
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
}
