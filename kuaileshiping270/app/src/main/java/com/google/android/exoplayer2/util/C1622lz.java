package com.google.android.exoplayer2.util;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: com.google.android.exoplayer2.util.lz */
/* loaded from: classes5.dex */
public class C1622lz {
    public static final AtomicIntegerFieldUpdater OooO0O0 = AtomicIntegerFieldUpdater.newUpdater(C1622lz.class, "_handled");
    public final Throwable OooO00o;
    public volatile int _handled;

    public C1622lz(Throwable th, boolean z) {
        this.OooO00o = th;
        this._handled = z ? 1 : 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean OooO00o() {
        return this._handled;
    }

    public final boolean OooO0O0() {
        return OooO0O0.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return d00.OooO00o(this) + '[' + this.OooO00o + ']';
    }

    public /* synthetic */ C1622lz(Throwable th, boolean z, int i, C1728ow owVar) {
        this(th, (i & 2) != 0 ? false : z);
    }
}
