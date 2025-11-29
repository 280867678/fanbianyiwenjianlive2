package com.google.android.exoplayer2.video;

import p063c.p118i.p119a.p120a.p165p2.C2437b0;

/* renamed from: com.google.android.exoplayer2.video.l */
/* loaded from: classes.dex */
public final class C4615l {

    /* renamed from: a */
    public final int f17703a;

    /* renamed from: b */
    public final int f17704b;

    /* renamed from: c */
    public final String f17705c;

    private C4615l(int i, int i2, String str) {
        this.f17703a = i;
        this.f17704b = i2;
        this.f17705c = str;
    }

    /* renamed from: a */
    public static C4615l m10915a(C2437b0 c2437b0) {
        String str;
        c2437b0.m17608Q(2);
        int m17621D = c2437b0.m17621D();
        int i = m17621D >> 1;
        int m17621D2 = ((c2437b0.m17621D() >> 3) & 31) | ((m17621D & 1) << 5);
        if (i == 4 || i == 5 || i == 7) {
            str = "dvhe";
        } else if (i == 8) {
            str = "hev1";
        } else if (i != 9) {
            return null;
        } else {
            str = "avc3";
        }
        String str2 = m17621D2 < 10 ? ".0" : ".";
        StringBuilder sb = new StringBuilder(str.length() + 24 + str2.length());
        sb.append(str);
        sb.append(".0");
        sb.append(i);
        sb.append(str2);
        sb.append(m17621D2);
        return new C4615l(i, m17621D2, sb.toString());
    }
}
