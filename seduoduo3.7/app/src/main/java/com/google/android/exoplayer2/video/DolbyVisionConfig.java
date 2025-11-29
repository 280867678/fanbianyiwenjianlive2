package com.google.android.exoplayer2.video;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* loaded from: classes.dex */
public final class DolbyVisionConfig {

    /* renamed from: a */
    public final int f19638a;

    /* renamed from: b */
    public final int f19639b;

    /* renamed from: c */
    public final String f19640c;

    public DolbyVisionConfig(int i, int i2, String str) {
        this.f19638a = i;
        this.f19639b = i2;
        this.f19640c = str;
    }

    @Nullable
    /* renamed from: a */
    public static DolbyVisionConfig m25213a(ParsableByteArray parsableByteArray) {
        String str;
        parsableByteArray.m25497g(2);
        int w = parsableByteArray.m25481w();
        int i = w >> 1;
        int w2 = ((parsableByteArray.m25481w() >> 3) & 31) | ((w & 1) << 5);
        if (i == 4 || i == 5 || i == 7) {
            str = "dvhe";
        } else if (i == 8) {
            str = "hev1";
        } else if (i != 9) {
            return null;
        } else {
            str = "avc3";
        }
        String str2 = w2 < 10 ? ".0" : ".";
        StringBuilder sb = new StringBuilder(str.length() + 24 + str2.length());
        sb.append(str);
        sb.append(".0");
        sb.append(i);
        sb.append(str2);
        sb.append(w2);
        return new DolbyVisionConfig(i, w2, sb.toString());
    }
}
