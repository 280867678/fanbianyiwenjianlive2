package com.efs.sdk.net.a.a;

/* loaded from: classes7.dex */
public final class d {
    public static <T extends Throwable> void a(Throwable th, Class<T> cls) {
        if (!cls.isInstance(th)) {
            return;
        }
        throw th;
    }
}
