package com.google.android.exoplayer2.video;

import p063c.p118i.p119a.p120a.p165p2.C2419b0;

/* renamed from: com.google.android.exoplayer2.video.l */
/* loaded from: classes.dex */
public final class C4593l {

    /* renamed from: a */
    public final int f17690a;

    /* renamed from: b */
    public final int f17691b;

    /* renamed from: c */
    public final String f17692c;

    private C4593l(int i, int i2, String str) {
        this.f17690a = i;
        this.f17691b = i2;
        this.f17692c = str;
    }

    /* renamed from: a */
    public static C4593l m19867a(C2419b0 c2419b0) {
        String str;
        c2419b0.mo8866Q(2);
        int mo8853D = c2419b0.mo8853D();
        int i = mo8853D >> 1;
        int mo8853D2 = ((c2419b0.mo8853D() >> 3) & 31) | ((mo8853D & 1) << 5);
        if (i == 4 || i == 5 || i == 7) {
            str = "dvhe";
        } else if (i == 8) {
            str = "hev1";
        } else if (i != 9) {
            return null;
        } else {
            str = "avc3";
        }
        String str2 = mo8853D2 < 10 ? ".0" : ".";
        StringBuilder sb = new StringBuilder(str.length() + 24 + str2.length());
        sb.append(str);
        sb.append(".0");
        sb.append(i);
        sb.append(str2);
        sb.append(mo8853D2);
        return new C4593l(i, mo8853D2, sb.toString());
    }
}
