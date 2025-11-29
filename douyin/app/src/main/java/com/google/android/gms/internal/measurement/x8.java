package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class x8 extends cc {

    /* renamed from: d  reason: collision with root package name */
    private final AtomicReference<Bundle> f6372d = new AtomicReference<>();
    private boolean e;

    public final String a(long j) {
        return (String) a(b(j), String.class);
    }

    @Override // com.google.android.gms.internal.measurement.zb
    public final void b(Bundle bundle) {
        synchronized (this.f6372d) {
            this.f6372d.set(bundle);
            this.e = true;
            this.f6372d.notify();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0003, code lost:
        r4 = r4.get("r");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T> T a(android.os.Bundle r4, java.lang.Class<T> r5) {
        /*
            r0 = 0
            if (r4 == 0) goto L_0x0038
            java.lang.String r1 = "r"
            java.lang.Object r4 = r4.get(r1)
            if (r4 == 0) goto L_0x0038
            java.lang.Object r4 = r5.cast(r4)     // Catch: ClassCastException -> 0x0010
            return r4
        L_0x0010:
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
        L_0x0038:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.x8.a(android.os.Bundle, java.lang.Class):java.lang.Object");
    }

    public final Bundle b(long j) {
        Bundle bundle;
        synchronized (this.f6372d) {
            if (!this.e) {
                try {
                    this.f6372d.wait(j);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = this.f6372d.get();
        }
        return bundle;
    }
}
