package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ix */
/* loaded from: classes.dex */
public final class BinderC3688ix extends AbstractBinderC3775mc {

    /* renamed from: a */
    private final AtomicReference<Bundle> f22372a = new AtomicReference<>();

    /* renamed from: b */
    private boolean f22373b;

    @Override // com.google.android.gms.internal.measurement.AbstractC3771lz
    /* renamed from: a */
    public final void mo19894a(Bundle bundle) {
        synchronized (this.f22372a) {
            this.f22372a.set(bundle);
            this.f22373b = true;
            this.f22372a.notify();
        }
    }

    /* renamed from: a */
    public final String m20014a(long j) {
        return (String) m20013a(m20012b(j), String.class);
    }

    /* renamed from: b */
    public final Bundle m20012b(long j) {
        Bundle bundle;
        synchronized (this.f22372a) {
            if (!this.f22373b) {
                try {
                    this.f22372a.wait(j);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = this.f22372a.get();
        }
        return bundle;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0003, code lost:
        r4 = r4.get("r");
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T> T m20013a(android.os.Bundle r4, java.lang.Class<T> r5) {
        /*
            r0 = 0
            if (r4 == 0) goto L_0x003d
            java.lang.String r1 = "r"
            java.lang.Object r4 = r4.get(r1)
            if (r4 == 0) goto L_0x003c
            java.lang.Object r4 = r5.cast(r4)     // Catch: ClassCastException -> 0x0010
            return r4
        L_0x0010:
            r0 = move-exception
            java.lang.String r5 = r5.getCanonicalName()
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.String r1 = "Unexpected object type. Expected, Received"
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = ": %s, %s"
            java.lang.String r1 = r1.concat(r2)
            r2 = 2
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r5
            r5 = 1
            r2[r5] = r4
            java.lang.String r4 = java.lang.String.format(r1, r2)
            java.lang.String r5 = "AM"
            android.util.Log.w(r5, r4, r0)
            throw r0
        L_0x003c:
            return r0
        L_0x003d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.BinderC3688ix.m20013a(android.os.Bundle, java.lang.Class):java.lang.Object");
    }
}
