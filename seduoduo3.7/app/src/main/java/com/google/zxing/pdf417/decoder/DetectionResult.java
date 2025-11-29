package com.google.zxing.pdf417.decoder;

import java.util.Formatter;

/* loaded from: classes2.dex */
public final class DetectionResult {

    /* renamed from: a */
    public final DetectionResultColumn[] f28411a;

    /* renamed from: b */
    public final int f28412b;

    public String toString() {
        DetectionResultColumn[] detectionResultColumnArr = this.f28411a;
        DetectionResultColumn detectionResultColumn = detectionResultColumnArr[0];
        if (detectionResultColumn == null) {
            detectionResultColumn = detectionResultColumnArr[this.f28412b + 1];
        }
        Formatter formatter = new Formatter();
        for (int i = 0; i < detectionResultColumn.m15075a().length; i++) {
            formatter.format("CW %3d:", Integer.valueOf(i));
            for (int i2 = 0; i2 < this.f28412b + 2; i2++) {
                DetectionResultColumn[] detectionResultColumnArr2 = this.f28411a;
                if (detectionResultColumnArr2[i2] == null) {
                    formatter.format("    |   ", new Object[0]);
                } else {
                    Codeword codeword = detectionResultColumnArr2[i2].m15075a()[i];
                    if (codeword == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        formatter.format(" %3d|%3d", Integer.valueOf(codeword.m15077a()), Integer.valueOf(codeword.m15076b()));
                    }
                }
            }
            formatter.format("%n", new Object[0]);
        }
        String formatter2 = formatter.toString();
        formatter.close();
        return formatter2;
    }
}
