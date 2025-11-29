package com.google.gson.internal;

/* compiled from: $Gson$Preconditions.java */
/* loaded from: classes.dex */
public final class a {
    private a() {
        throw new UnsupportedOperationException();
    }

    public static <T> T a(T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }

    public static void a(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }
}
