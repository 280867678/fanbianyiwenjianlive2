package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.o;
import com.google.android.exoplayer2.util.q;
import java.util.Collections;
import java.util.List;

/* compiled from: HevcConfig.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final List<byte[]> f5706a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5707b;

    private b(List<byte[]> list, int i) {
        this.f5706a = list;
        this.f5707b = i;
    }

    public static b a(q qVar) throws ParserException {
        try {
            qVar.f(21);
            int x = qVar.x() & 3;
            int x2 = qVar.x();
            int c2 = qVar.c();
            int i = 0;
            int i2 = 0;
            while (i < x2) {
                qVar.f(1);
                int D = qVar.D();
                int i3 = i2;
                for (int i4 = 0; i4 < D; i4++) {
                    int D2 = qVar.D();
                    i3 += D2 + 4;
                    qVar.f(D2);
                }
                i++;
                i2 = i3;
            }
            qVar.e(c2);
            byte[] bArr = new byte[i2];
            int i5 = 0;
            int i6 = 0;
            while (i5 < x2) {
                qVar.f(1);
                int D3 = qVar.D();
                for (int i7 = 0; i7 < D3; i7++) {
                    int D4 = qVar.D();
                    System.arraycopy(o.f5669b, 0, bArr, i6, o.f5669b.length);
                    int length = i6 + o.f5669b.length;
                    System.arraycopy(qVar.f5683a, qVar.c(), bArr, length, D4);
                    i6 = length + D4;
                    qVar.f(D4);
                }
                i5++;
                i6 = i6;
            }
            return new b(i2 == 0 ? null : Collections.singletonList(bArr), x + 1);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing HEVC config", e);
        }
    }
}
