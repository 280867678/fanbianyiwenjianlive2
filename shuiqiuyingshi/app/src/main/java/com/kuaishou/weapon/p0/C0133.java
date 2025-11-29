package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;
import java.util.List;

/* renamed from: com.kuaishou.weapon.p0.ʽˉ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0133 {

    /* renamed from: ʼ  reason: contains not printable characters */
    public static volatile C0133 f193;

    /* renamed from: ʻ  reason: contains not printable characters */
    public Context f194;

    /* renamed from: com.kuaishou.weapon.p0.ʽˉ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public class RunnableC0134 implements Runnable {

        /* renamed from: ʻ  reason: contains not printable characters */
        public final /* synthetic */ boolean f195;

        /* renamed from: ʼ  reason: contains not printable characters */
        public final /* synthetic */ boolean f196;

        /* renamed from: ʽ  reason: contains not printable characters */
        public final /* synthetic */ int f197;

        public RunnableC0134(boolean z, boolean z2, int i) {
            this.f195 = z;
            this.f196 = z2;
            this.f197 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            C0145 c0145;
            int i;
            try {
                C0145 m1703 = C0145.m1703(C0133.this.f194);
                if (m1703.m1706(C0145.f310, 1) != 1) {
                    return;
                }
                if (!this.f195 && !this.f196) {
                    return;
                }
                long m1732 = m1703.m1732(C0145.f268);
                long currentTimeMillis = System.currentTimeMillis();
                long m1706 = m1703.m1706(C0145.f312, 8) * C0215.f623;
                int m17062 = m1703.m1706(C0145.f314, 0);
                long m17063 = m1703.m1706(C0145.f318, 20) * 60000;
                if (m1732 > 0) {
                    int i2 = WeaponHI.ii;
                    str = C0145.f268;
                    c0145 = m1703;
                    if (currentTimeMillis - m1732 < i2 * C0215.f623 && WeaponHI.isList != null) {
                        int hours = new Date(currentTimeMillis).getHours();
                        List<Integer> list = WeaponHI.isList;
                        StringBuilder sb = new StringBuilder();
                        sb.append(hours);
                        if (list.contains(sb.toString())) {
                            return;
                        }
                    }
                } else {
                    str = C0145.f268;
                    c0145 = m1703;
                }
                long j = currentTimeMillis - m1732;
                if (j < m1706 && (((i = this.f197) != 100 || m17062 != 1) && ((i != 101 && i != 102) || j < m17063))) {
                    return;
                }
                C0107.m1597(C0133.this.f194, new C0100(C0133.this.f194, this.f197).m1557(C0102.f76), C0102.f76, true, true);
                c0145.m1726(str, currentTimeMillis);
            } catch (Throwable unused) {
            }
        }
    }

    public C0133(Context context) {
        this.f194 = context;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static C0133 m1686(Context context) {
        if (f193 == null) {
            synchronized (C0133.class) {
                if (f193 == null) {
                    f193 = new C0133(context);
                }
            }
        }
        return f193;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1687(int i) {
        try {
            C0145 m1703 = C0145.m1703(this.f194);
            boolean m1722 = m1703.m1722("a1_p_s_p_s");
            boolean m17222 = m1703.m1722("a1_p_s_p_s_c_b");
            if (!m1722 && !m17222) {
                return;
            }
            C0129.m1680().m1681(new RunnableC0134(m1722, m17222, i));
        } catch (Throwable unused) {
        }
    }
}
