package org.aspectj.p539a.p540a.p542b;

import com.xiaomi.mipush.sdk.C16737c;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.StringTokenizer;
import org.aspectj.lang.reflect.C20335d;

/* renamed from: org.aspectj.a.a.b.q */
/* loaded from: classes.dex */
public class C20262q {
    /* renamed from: a */
    public static Type[] m7251a(String str, Class cls) throws ClassNotFoundException {
        StringTokenizer stringTokenizer = new StringTokenizer(str, C16737c.f52602r);
        Type[] typeArr = new Type[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            i++;
            typeArr[i] = m7250b(stringTokenizer.nextToken().trim(), cls);
        }
        return typeArr;
    }

    /* renamed from: b */
    public static Type m7250b(String str, Class cls) throws ClassNotFoundException {
        try {
            if (str.indexOf("<") == -1) {
                return C20335d.m6950a(Class.forName(str, false, cls.getClassLoader()));
            }
            return m7249c(str, cls);
        } catch (ClassNotFoundException unused) {
            TypeVariable[] typeParameters = cls.getTypeParameters();
            for (int i = 0; i < typeParameters.length; i++) {
                if (typeParameters[i].getName().equals(str)) {
                    return typeParameters[i];
                }
            }
            throw new ClassNotFoundException(str);
        }
    }

    /* renamed from: c */
    private static Type m7249c(String str, Class cls) throws ClassNotFoundException {
        int indexOf = str.indexOf(60);
        final Class<?> cls2 = Class.forName(str.substring(0, indexOf), false, cls.getClassLoader());
        final Type[] a = m7251a(str.substring(indexOf + 1, str.lastIndexOf(62)), cls);
        return new ParameterizedType() { // from class: org.aspectj.a.a.b.q.1
            @Override // java.lang.reflect.ParameterizedType
            public Type[] getActualTypeArguments() {
                return a;
            }

            @Override // java.lang.reflect.ParameterizedType
            public Type getRawType() {
                return cls2;
            }

            @Override // java.lang.reflect.ParameterizedType
            public Type getOwnerType() {
                return cls2.getEnclosingClass();
            }
        };
    }
}
