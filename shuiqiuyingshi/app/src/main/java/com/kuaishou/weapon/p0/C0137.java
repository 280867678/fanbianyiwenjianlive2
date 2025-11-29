package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;
import java.util.List;
import java.util.Random;

/* renamed from: com.kuaishou.weapon.p0.ʽˋ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0137 {

    /* renamed from: ʼ  reason: contains not printable characters */
    public static volatile C0137 f202;

    /* renamed from: ʻ  reason: contains not printable characters */
    public Context f203;

    /* renamed from: com.kuaishou.weapon.p0.ʽˋ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public class RunnableC0138 implements Runnable {

        /* renamed from: ʻ  reason: contains not printable characters */
        public final /* synthetic */ int f204;

        /* renamed from: ʼ  reason: contains not printable characters */
        public final /* synthetic */ int f205;

        public RunnableC0138(int i, int i2) {
            this.f204 = i;
            this.f205 = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            try {
                C0145 m1703 = C0145.m1703(C0137.this.f203);
                if (m1703.m1706(C0145.f319, 1) != 1) {
                    return;
                }
                long m1732 = m1703.m1732(C0145.f269);
                long currentTimeMillis = System.currentTimeMillis();
                long m1706 = m1703.m1706(C0145.f317, 1) * C0215.f623;
                long m17062 = m1703.m1706(C0145.f321, 5) * 60000;
                int m17063 = m1703.m1706(C0145.f323, 0);
                if (m1732 > 0 && currentTimeMillis - m1732 < WeaponHI.ii * C0215.f623 && WeaponHI.isList != null) {
                    int hours = new Date(currentTimeMillis).getHours();
                    List<Integer> list = WeaponHI.isList;
                    StringBuilder sb = new StringBuilder();
                    sb.append(hours);
                    if (list.contains(sb.toString())) {
                        C0215.m2269(C0137.this.f203, C0074.f35, Integer.valueOf(C0102.f75).intValue(), ((new Random().nextInt(60) + 1) * 60000) + C0215.f623, "env://");
                        return;
                    }
                }
                long j = currentTimeMillis - m1732;
                if (j < m1706 && (((i = this.f204) != 100 || m17063 != 1) && i != 106 && (i == 100 || i <= 0 || j < m17062))) {
                    C0215.m2269(C0137.this.f203, C0074.f35, Integer.valueOf(C0102.f75).intValue(), m1706 - j, "env://");
                    return;
                }
                C0107.m1597(C0137.this.f203, new C0103(C0137.this.f203, this.f204, this.f205).m1561(C0102.f75), C0102.f75, true, true);
                m1703.m1726(C0145.f269, currentTimeMillis);
                C0215.m2269(C0137.this.f203, C0074.f35, Integer.valueOf(C0102.f75).intValue(), m1706, "env://");
            } catch (Throwable unused) {
            }
        }
    }

    public C0137(Context context) {
        this.f203 = context;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static C0137 m1692(Context context) {
        if (f202 == null) {
            synchronized (C0137.class) {
                if (f202 == null) {
                    f202 = new C0137(context);
                }
            }
        }
        return f202;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1693(int i, int i2) {
        C0129.m1680().m1681(new RunnableC0138(i, i2));
    }
}
