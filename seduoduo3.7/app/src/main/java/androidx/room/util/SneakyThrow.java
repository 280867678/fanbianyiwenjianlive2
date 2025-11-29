package androidx.room.util;

import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class SneakyThrow {
    /* renamed from: a */
    public static void m36817a(@NonNull Exception exc) {
        m36816a((Throwable) exc);
        throw null;
    }

    /* renamed from: a */
    public static <E extends Throwable> void m36816a(@NonNull Throwable th) throws Throwable {
        throw th;
    }
}
