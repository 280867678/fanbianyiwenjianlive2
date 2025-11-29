package com.google.common.escape;

/* loaded from: classes2.dex */
public final class Platform {

    /* renamed from: a */
    public static final ThreadLocal<char[]> f25700a = new ThreadLocal<char[]>() { // from class: com.google.common.escape.Platform.1
        @Override // java.lang.ThreadLocal
        public char[] initialValue() {
            return new char[1024];
        }
    };

    /* renamed from: a */
    public static char[] m17503a() {
        return f25700a.get();
    }
}
