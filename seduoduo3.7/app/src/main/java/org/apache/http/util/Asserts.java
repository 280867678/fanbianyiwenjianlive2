package org.apache.http.util;

/* loaded from: classes3.dex */
public class Asserts {
    /* renamed from: a */
    public static void m467a(boolean z, String str) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    /* renamed from: a */
    public static void m466a(boolean z, String str, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.format(str, obj));
        }
    }

    /* renamed from: a */
    public static void m468a(Object obj, String str) {
        if (obj == null) {
            throw new IllegalStateException(str + " is null");
        }
    }
}
