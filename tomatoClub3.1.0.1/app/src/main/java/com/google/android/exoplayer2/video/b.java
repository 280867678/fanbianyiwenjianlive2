package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.l;
import com.google.android.exoplayer2.util.o;
import java.util.Collections;
import java.util.List;

/* compiled from: HevcConfig.java */
/* loaded from: classes.dex */
public final class b {
    public final List<byte[]> a;
    public final int b;

    private b(List<byte[]> list, int i) {
        this.a = list;
        this.b = i;
    }

    public static b a(o oVar) throws ParserException {
        try {
            oVar.f(21);
            int s = oVar.s() & 3;
            int s2 = oVar.s();
            int c = oVar.c();
            int i = 0;
            int i2 = 0;
            while (i < s2) {
                oVar.f(1);
                int y = oVar.y();
                int i3 = i2;
                for (int i4 = 0; i4 < y; i4++) {
                    int y2 = oVar.y();
                    i3 += y2 + 4;
                    oVar.f(y2);
                }
                i++;
                i2 = i3;
            }
            oVar.e(c);
            byte[] bArr = new byte[i2];
            int i5 = 0;
            int i6 = 0;
            while (i5 < s2) {
                oVar.f(1);
                int y3 = oVar.y();
                int i7 = i6;
                for (int i8 = 0; i8 < y3; i8++) {
                    int y4 = oVar.y();
                    System.arraycopy(l.a, 0, bArr, i7, l.a.length);
                    int length = i7 + l.a.length;
                    System.arraycopy(oVar.a, oVar.c(), bArr, length, y4);
                    i7 = length + y4;
                    oVar.f(y4);
                }
                i5++;
                i6 = i7;
            }
            return new b(i2 == 0 ? null : Collections.singletonList(bArr), s + 1);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing HEVC config", e);
        }
    }
}
