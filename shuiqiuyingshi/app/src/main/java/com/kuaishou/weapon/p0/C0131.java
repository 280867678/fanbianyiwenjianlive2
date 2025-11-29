package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;
import java.util.List;

/* renamed from: com.kuaishou.weapon.p0.ʽˈ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0131 {

    /* renamed from: ʼ  reason: contains not printable characters */
    public static volatile C0131 f189;

    /* renamed from: ʻ  reason: contains not printable characters */
    public Context f190;

    /* renamed from: com.kuaishou.weapon.p0.ʽˈ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public class RunnableC0132 implements Runnable {

        /* renamed from: ʻ  reason: contains not printable characters */
        public final /* synthetic */ int f191;

        public RunnableC0132(int i) {
            this.f191 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            long j;
            int i;
            try {
                C0145 m1703 = C0145.m1703(C0131.this.f190);
                if (m1703.m1706(C0145.f329, 0) != 1) {
                    return;
                }
                long m1732 = m1703.m1732(C0145.f267);
                long currentTimeMillis = System.currentTimeMillis();
                long m1706 = m1703.m1706(C0145.f313, 8) * C0215.f623;
                int m17062 = m1703.m1706(C0145.f314, 0);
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
                if (currentTimeMillis - j < m1706 && (i = this.f191) != 106 && (i != 100 || m17062 != 1)) {
                    return;
                }
                C0107.m1597(C0131.this.f190, new C0099(C0131.this.f190, this.f191).m1555(C0102.f81), C0102.f81, false, true);
                m1703.m1726(C0145.f267, currentTimeMillis);
            } catch (Throwable unused) {
            }
        }
    }

    public C0131(Context context) {
        this.f190 = context;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static C0131 m1683(Context context) {
        if (f189 == null) {
            synchronized (C0131.class) {
                if (f189 == null) {
                    f189 = new C0131(context);
                }
            }
        }
        return f189;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1684(int i) {
        C0129.m1680().m1681(new RunnableC0132(i));
    }
}
