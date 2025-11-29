package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.a0;
import java.net.URL;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
@WorkerThread
/* loaded from: classes.dex */
public final class f4 implements Runnable {
    private final URL o0;
    private final byte[] p0;
    private final c4 q0;
    private final String r0;
    private final Map<String, String> s0;
    private final /* synthetic */ a4 t0;

    public f4(a4 a4Var, String str, URL url, byte[] bArr, Map<String, String> map, c4 c4Var) {
        this.t0 = a4Var;
        a0.b(str);
        a0.a(url);
        a0.a(c4Var);
        this.o0 = url;
        this.p0 = bArr;
        this.q0 = c4Var;
        this.r0 = str;
        this.s0 = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.f4.run():void");
    }
}
