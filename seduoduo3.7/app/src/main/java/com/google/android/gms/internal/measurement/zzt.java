package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzt extends zzz {

    /* renamed from: a */
    public final AtomicReference<Bundle> f21042a = new AtomicReference<>();

    /* renamed from: b */
    public boolean f21043b;

    @Override // com.google.android.gms.internal.measurement.zzw
    /* renamed from: a */
    public final void mo22864a(Bundle bundle) {
        synchronized (this.f21042a) {
            this.f21042a.set(bundle);
            this.f21043b = true;
            this.f21042a.notify();
        }
    }

    /* renamed from: b */
    public final Bundle m22865b(long j) {
        Bundle bundle;
        synchronized (this.f21042a) {
            if (!this.f21043b) {
                try {
                    this.f21042a.wait(j);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = this.f21042a.get();
        }
        return bundle;
    }

    /* renamed from: a */
    public final String m22867a(long j) {
        return (String) m22866a(m22865b(j), String.class);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0003, code lost:
        r4 = r4.get("r");
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T> T m22866a(android.os.Bundle r4, java.lang.Class<T> r5) {
        /*
            r0 = 0
            if (r4 == 0) goto L38
            java.lang.String r1 = "r"
            java.lang.Object r4 = r4.get(r1)
            if (r4 == 0) goto L38
            java.lang.Object r4 = r5.cast(r4)     // Catch: java.lang.ClassCastException -> L10
            return r4
        L10:
            r0 = move-exception
            java.lang.String r5 = r5.getCanonicalName()
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.String r1 = "Unexpected object type. Expected, Received"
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
        L38:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzt.m22866a(android.os.Bundle, java.lang.Class):java.lang.Object");
    }
}
