package org.aspectj.internal.lang.reflect;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.StringTokenizer;

public class StringToType {
    public static Type[] commaSeparatedListToTypeArray(String str, Class cls) throws ClassNotFoundException {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        str = new Type[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            int i2 = i + 1;
            str[i] = stringToType(stringTokenizer.nextToken().trim(), cls);
            i = i2;
        }
        return str;
    }

    public static java.lang.reflect.Type stringToType(java.lang.String r3, java.lang.Class r4) throws java.lang.ClassNotFoundException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = "<";	 Catch:{ ClassNotFoundException -> 0x001c }
        r1 = r3.indexOf(r1);	 Catch:{ ClassNotFoundException -> 0x001c }
        r2 = -1;	 Catch:{ ClassNotFoundException -> 0x001c }
        if (r1 != r2) goto L_0x0017;	 Catch:{ ClassNotFoundException -> 0x001c }
    L_0x000a:
        r1 = r4.getClassLoader();	 Catch:{ ClassNotFoundException -> 0x001c }
        r1 = java.lang.Class.forName(r3, r0, r1);	 Catch:{ ClassNotFoundException -> 0x001c }
        r3 = org.aspectj.lang.reflect.AjTypeSystem.getAjType(r1);	 Catch:{ ClassNotFoundException -> 0x001c }
        return r3;	 Catch:{ ClassNotFoundException -> 0x001c }
    L_0x0017:
        r3 = makeParameterizedType(r3, r4);	 Catch:{ ClassNotFoundException -> 0x001c }
        return r3;
    L_0x001c:
        r4 = r4.getTypeParameters();
    L_0x0020:
        r1 = r4.length;
        if (r0 >= r1) goto L_0x0035;
    L_0x0023:
        r1 = r4[r0];
        r1 = r1.getName();
        r1 = r1.equals(r3);
        if (r1 == 0) goto L_0x0032;
    L_0x002f:
        r3 = r4[r0];
        return r3;
    L_0x0032:
        r0 = r0 + 1;
        goto L_0x0020;
    L_0x0035:
        r4 = new java.lang.ClassNotFoundException;
        r4.<init>(r3);
        goto L_0x003c;
    L_0x003b:
        throw r4;
    L_0x003c:
        goto L_0x003b;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.internal.lang.reflect.StringToType.stringToType(java.lang.String, java.lang.Class):java.lang.reflect.Type");
    }

    private static Type makeParameterizedType(String str, Class cls) throws ClassNotFoundException {
        int indexOf = str.indexOf(60);
        final Class cls2 = Class.forName(str.substring(0, indexOf), false, cls.getClassLoader());
        str = commaSeparatedListToTypeArray(str.substring(indexOf + 1, str.lastIndexOf(62)), cls);
        return new ParameterizedType() {
            public Type[] getActualTypeArguments() {
                return str;
            }

            public Type getRawType() {
                return cls2;
            }

            public Type getOwnerType() {
                return cls2.getEnclosingClass();
            }
        };
    }
}
