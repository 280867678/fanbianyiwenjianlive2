package com.google.zxing.pdf417.decoder;

import java.util.Formatter;

/* loaded from: classes2.dex */
public class DetectionResultColumn {

    /* renamed from: a */
    public final Codeword[] f28413a;

    /* renamed from: a */
    public final Codeword[] m15075a() {
        return this.f28413a;
    }

    public String toString() {
        Codeword[] codewordArr;
        Formatter formatter = new Formatter();
        int i = 0;
        for (Codeword codeword : this.f28413a) {
            if (codeword == null) {
                i++;
                formatter.format("%3d:    |   %n", Integer.valueOf(i));
            } else {
                i++;
                formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i), Integer.valueOf(codeword.m15077a()), Integer.valueOf(codeword.m15076b()));
            }
        }
        String formatter2 = formatter.toString();
        formatter.close();
        return formatter2;
    }
}
