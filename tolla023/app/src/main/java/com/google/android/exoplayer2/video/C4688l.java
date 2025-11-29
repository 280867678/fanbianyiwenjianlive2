package com.google.android.exoplayer2.video;

import p063c.p120j.p121a.p122a.p167p2.C2461b0;

/* renamed from: com.google.android.exoplayer2.video.l */
/* loaded from: classes.dex */
public final class C4688l {

    /* renamed from: a */
    public final int f17876a;

    /* renamed from: b */
    public final int f17877b;

    /* renamed from: c */
    public final String f17878c;

    private C4688l(int i, int i2, String str) {
        this.f17876a = i;
        this.f17877b = i2;
        this.f17878c = str;
    }

    /* renamed from: a */
    public static C4688l m11825a(C2461b0 c2461b0) {
        String str;
        c2461b0.m18615Q(2);
        int m18628D = c2461b0.m18628D();
        int i = m18628D >> 1;
        int m18628D2 = ((c2461b0.m18628D() >> 3) & 31) | ((m18628D & 1) << 5);
        if (i == 4 || i == 5 || i == 7) {
            str = "dvhe";
        } else if (i == 8) {
            str = "hev1";
        } else if (i != 9) {
            return null;
        } else {
            str = "avc3";
        }
        String str2 = m18628D2 < 10 ? ".0" : ".";
        StringBuilder sb = new StringBuilder(str.length() + 24 + str2.length());
        sb.append(str);
        sb.append(".0");
        sb.append(i);
        sb.append(str2);
        sb.append(m18628D2);
        return new C4688l(i, m18628D2, sb.toString());
    }
}
