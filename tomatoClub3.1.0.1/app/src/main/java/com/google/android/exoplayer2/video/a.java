package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.c;
import com.google.android.exoplayer2.util.l;
import com.google.android.exoplayer2.util.o;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AvcConfig.java */
/* loaded from: classes.dex */
public final class a {
    public final List<byte[]> a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    private a(List<byte[]> list, int i, int i2, int i3, float f) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f;
    }

    private static byte[] a(o oVar) {
        int y = oVar.y();
        int c = oVar.c();
        oVar.f(y);
        return c.a(oVar.a, c, y);
    }

    public static a b(o oVar) throws ParserException {
        float f;
        int i;
        int i2;
        try {
            oVar.f(4);
            int s = (oVar.s() & 3) + 1;
            if (s != 3) {
                ArrayList arrayList = new ArrayList();
                int s2 = oVar.s() & 31;
                for (int i3 = 0; i3 < s2; i3++) {
                    arrayList.add(a(oVar));
                }
                int s3 = oVar.s();
                for (int i4 = 0; i4 < s3; i4++) {
                    arrayList.add(a(oVar));
                }
                if (s2 > 0) {
                    l.b c = l.c((byte[]) arrayList.get(0), s, ((byte[]) arrayList.get(0)).length);
                    int i5 = c.b;
                    int i6 = c.c;
                    f = c.d;
                    i2 = i5;
                    i = i6;
                } else {
                    i2 = -1;
                    i = -1;
                    f = 1.0f;
                }
                return new a(arrayList, s, i2, i, f);
            }
            throw new IllegalStateException();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing AVC config", e);
        }
    }
}
