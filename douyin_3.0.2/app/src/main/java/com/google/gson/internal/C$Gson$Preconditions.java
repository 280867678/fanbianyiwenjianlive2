package com.google.gson.internal;

/* renamed from: com.google.gson.internal.a  reason: invalid class name */
/* loaded from: classes.dex */
public final class C$Gson$Preconditions {
    private C$Gson$Preconditions() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public static <T> T m13730a(T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }

    /* renamed from: a */
    public static void m13729a(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }
}
