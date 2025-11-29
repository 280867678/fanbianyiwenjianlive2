package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;
import java.util.List;

/* renamed from: com.kuaishou.weapon.p0.ʽˊ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0135 {

    /* renamed from: ʼ  reason: contains not printable characters */
    public static volatile C0135 f199;

    /* renamed from: ʻ  reason: contains not printable characters */
    public Context f200;

    /* renamed from: com.kuaishou.weapon.p0.ʽˊ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public class RunnableC0136 implements Runnable {
        public RunnableC0136() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long j;
            try {
                C0145 m1703 = C0145.m1703(C0135.this.f200);
                if (m1703.m1706(C0145.f309, 1) != 1) {
                    return;
                }
                long m1732 = m1703.m1732(C0145.f273);
                long currentTimeMillis = System.currentTimeMillis();
                long m1706 = m1703.m1706(C0145.f295, 12) * C0215.f623;
                if (m1732 > 0) {
                    j = m1732;
                    if (currentTimeMillis - m1732 < WeaponHI.ii * C0215.f623 && WeaponHI.isList != null) {
                        int hours = new Date(currentTimeMillis).getHours();
                        List<Integer> list = WeaponHI.isList;
                        StringBuilder sb = new StringBuilder();
                        sb.append(hours);
                        if (list.contains(sb.toString())) {
                            return;
                        }
                    }
                } else {
                    j = m1732;
                }
                if (currentTimeMillis - j < m1706) {
                    return;
                }
                C0107.m1597(C0135.this.f200, new C0101(C0135.this.f200).m1559(C0102.f79), C0102.f79, true, true);
                m1703.m1726(C0145.f273, currentTimeMillis);
            } catch (Throwable unused) {
            }
        }
    }

    public C0135(Context context) {
        this.f200 = context;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static C0135 m1689(Context context) {
        if (f199 == null) {
            synchronized (C0135.class) {
                if (f199 == null) {
                    f199 = new C0135(context);
                }
            }
        }
        return f199;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1690() {
        C0129.m1680().m1681(new RunnableC0136());
    }
}
