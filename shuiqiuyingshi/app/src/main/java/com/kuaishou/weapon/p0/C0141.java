package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;
import java.util.List;

/* renamed from: com.kuaishou.weapon.p0.ʽˏ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0141 {

    /* renamed from: ʼ  reason: contains not printable characters */
    public static volatile C0141 f211;

    /* renamed from: ʻ  reason: contains not printable characters */
    public Context f212;

    /* renamed from: com.kuaishou.weapon.p0.ʽˏ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public class RunnableC0142 implements Runnable {

        /* renamed from: ʻ  reason: contains not printable characters */
        public final /* synthetic */ int f213;

        public RunnableC0142(int i) {
            this.f213 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C0145 m1703 = C0145.m1703(C0141.this.f212);
                m1703.m1719("p1_f_p_b_t", System.currentTimeMillis());
                if (m1703.m1706(C0145.f245, 1) != 1) {
                    return;
                }
                long m1729 = m1703.m1729();
                long currentTimeMillis = System.currentTimeMillis();
                long m1706 = m1703.m1706(C0145.f247, 8) * C0215.f623;
                if (m1729 > 0 && currentTimeMillis - m1729 < WeaponHI.ii * C0215.f623 && WeaponHI.isList != null) {
                    int hours = new Date(currentTimeMillis).getHours();
                    List<Integer> list = WeaponHI.isList;
                    StringBuilder sb = new StringBuilder();
                    sb.append(hours);
                    if (list.contains(sb.toString())) {
                        return;
                    }
                }
                if (currentTimeMillis - m1729 < m1706) {
                    return;
                }
                C0107.m1597(C0141.this.f212, new C0105(C0141.this.f212, this.f213).m1591(C0102.f74), C0102.f74, true, true);
                m1703.m1718(currentTimeMillis);
            } catch (Throwable unused) {
            }
        }
    }

    public C0141(Context context) {
        this.f212 = context;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static C0141 m1698(Context context) {
        if (f211 == null) {
            synchronized (C0141.class) {
                if (f211 == null) {
                    f211 = new C0141(context);
                }
            }
        }
        return f211;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1699(int i) {
        C0129.m1680().m1681(new RunnableC0142(i));
    }
}
