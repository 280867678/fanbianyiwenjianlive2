package com.kuaishou.weapon.p0;

import android.content.Context;

/* renamed from: com.kuaishou.weapon.p0.ʽˎ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0139 {

    /* renamed from: ʼ  reason: contains not printable characters */
    public static volatile C0139 f207;

    /* renamed from: ʻ  reason: contains not printable characters */
    public Context f208;

    /* renamed from: com.kuaishou.weapon.p0.ʽˎ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public class RunnableC0140 implements Runnable {

        /* renamed from: ʻ  reason: contains not printable characters */
        public final /* synthetic */ int f209;

        public RunnableC0140(int i) {
            this.f209 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C0145 m1703 = C0145.m1703(C0139.this.f208);
                m1703.m1719("p1_f_r_b_t", System.currentTimeMillis());
                if (m1703.m1706(C0145.f231, 1) != 1) {
                    return;
                }
                long m1732 = m1703.m1732(C0145.f272);
                long currentTimeMillis = System.currentTimeMillis();
                int m1706 = m1703.m1706(C0145.f234, 0);
                long j = currentTimeMillis - m1732;
                if (j < m1703.m1706(C0145.f233, 6) * C0215.f623 && (this.f209 != 100 || m1706 != 1 || j < 14400000)) {
                    return;
                }
                C0097.m1552(C0139.this.f208, new C0084(C0139.this.f208, this.f209, false).m1527(C0102.f77), C0102.f77, true);
                m1703.m1726(C0145.f272, currentTimeMillis);
            } catch (Throwable unused) {
            }
        }
    }

    public C0139(Context context) {
        this.f208 = context;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static C0139 m1695(Context context) {
        if (f207 == null) {
            synchronized (C0139.class) {
                if (f207 == null) {
                    f207 = new C0139(context);
                }
            }
        }
        return f207;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1696(int i) {
        C0129.m1680().m1681(new RunnableC0140(i));
    }
}
