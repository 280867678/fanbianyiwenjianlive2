package org.jetbrains.anko;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.h;

/* compiled from: Async.kt */
/* loaded from: classes2.dex */
final class d {
    private static final Handler a = null;
    private static final Thread b = null;
    public static final d c = null;

    static {
        new d();
    }

    private d() {
        c = this;
        a = new Handler(Looper.getMainLooper());
        Thread thread = Looper.getMainLooper().getThread();
        h.a((Object) thread, "Looper.getMainLooper().thread");
        b = thread;
    }

    public final Handler a() {
        return a;
    }

    public final Thread b() {
        return b;
    }
}
