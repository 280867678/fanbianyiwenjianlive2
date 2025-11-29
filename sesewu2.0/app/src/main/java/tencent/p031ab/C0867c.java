package tencent.p031ab;

import tencent.p716wa.WriterException;
import tencent.p809za.ErrorCorrectionLevel;
import tencent.p809za.Version;

/* compiled from: Encoder.java */
/* renamed from: tencent.ab.c */
/* loaded from: classes.dex */
public final class C0867c {

    /* renamed from: a */
    public static final int[] f5447a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* renamed from: a */
    public static Version m9896a(int i, ErrorCorrectionLevel aVar) {
        for (int i2 = 1; i2 <= 40; i2++) {
            Version b = Version.m107b(i2);
            int i3 = b.f27433d;
            Version.C7200b bVar = b.f27432c[aVar.ordinal()];
            if (i3 - (bVar.m106a() * bVar.f27436a) >= (i + 7) / 8) {
                return b;
            }
        }
        throw new WriterException("Data too big");
    }

    /* renamed from: b */
    public static int m9895b(int i) {
        int[] iArr = f5447a;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }
}
