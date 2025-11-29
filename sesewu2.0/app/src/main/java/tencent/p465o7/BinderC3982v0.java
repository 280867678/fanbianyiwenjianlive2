package tencent.p465o7;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.v0 */
/* loaded from: classes.dex */
public final class BinderC3982v0 extends AbstractBinderC3683b1 {

    /* renamed from: a */
    public final AtomicReference f16102a = new AtomicReference();

    /* renamed from: b */
    public boolean f16103b;

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0002, code lost:
        r3 = r3.get("r");
     */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m5654D(android.os.Bundle r3, java.lang.Class r4) {
        /*
            if (r3 == 0) goto L31
            java.lang.String r0 = "r"
            java.lang.Object r3 = r3.get(r0)
            if (r3 == 0) goto L31
            java.lang.Object r3 = r4.cast(r3)     // Catch: java.lang.ClassCastException -> Lf
            goto L32
        Lf:
            r0 = move-exception
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getCanonicalName()
            r1 = 2
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            r1[r2] = r4
            r4 = 1
            r1[r4] = r3
            java.lang.String r3 = "Unexpected object type. Expected, Received: %s, %s"
            java.lang.String r3 = java.lang.String.format(r3, r1)
            java.lang.String r4 = "AM"
            android.util.Log.w(r4, r3, r0)
            throw r0
        L31:
            r3 = 0
        L32:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p465o7.BinderC3982v0.m5654D(android.os.Bundle, java.lang.Class):java.lang.Object");
    }

    /* renamed from: B */
    public final Bundle m5656B(long j) {
        Bundle bundle;
        synchronized (this.f16102a) {
            if (!this.f16103b) {
                try {
                    this.f16102a.wait(j);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = (Bundle) this.f16102a.get();
        }
        return bundle;
    }

    /* renamed from: C */
    public final String m5655C(long j) {
        return (String) m5654D(m5656B(j), String.class);
    }

    @Override // tencent.p465o7.AbstractC3698c1
    /* renamed from: a */
    public final void mo5653a(Bundle bundle) {
        synchronized (this.f16102a) {
            this.f16102a.set(bundle);
            this.f16103b = true;
            this.f16102a.notify();
        }
    }
}
