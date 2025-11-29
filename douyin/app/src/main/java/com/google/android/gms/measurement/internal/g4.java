package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.a0;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
@WorkerThread
/* loaded from: classes.dex */
final class g4 implements Runnable {
    private final c4 o0;
    private final int p0;
    private final Throwable q0;
    private final byte[] r0;
    private final String s0;
    private final Map<String, List<String>> t0;

    private g4(String str, c4 c4Var, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        a0.a(c4Var);
        this.o0 = c4Var;
        this.p0 = i;
        this.q0 = th;
        this.r0 = bArr;
        this.s0 = str;
        this.t0 = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.o0.a(this.s0, this.p0, this.q0, this.r0, this.t0);
    }
}
