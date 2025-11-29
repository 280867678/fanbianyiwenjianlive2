package tencent.p805z6;

import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.z6.n */
/* loaded from: classes.dex */
public final class DolbyVisionConfig {

    /* renamed from: a */
    public final String f27282a;

    public DolbyVisionConfig(int i, int i2, String str) {
        this.f27282a = str;
    }

    /* renamed from: a */
    public static DolbyVisionConfig m187a(ParsableByteArray b0Var) {
        String str;
        b0Var.m731F(2);
        int t = b0Var.m711t();
        int i = t >> 1;
        int t2 = ((b0Var.m711t() >> 3) & 31) | ((t & 1) << 5);
        if (i == 4 || i == 5 || i == 7) {
            str = "dvhe";
        } else if (i == 8) {
            str = "hev1";
        } else if (i != 9) {
            return null;
        } else {
            str = "avc3";
        }
        String str2 = t2 < 10 ? ".0" : ".";
        StringBuilder sb = new StringBuilder(str2.length() + str.length() + 24);
        sb.append(str);
        sb.append(".0");
        sb.append(i);
        sb.append(str2);
        sb.append(t2);
        return new DolbyVisionConfig(i, t2, sb.toString());
    }
}
