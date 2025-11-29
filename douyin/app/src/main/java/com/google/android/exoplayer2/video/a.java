package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.d;
import com.google.android.exoplayer2.util.o;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AvcConfig.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final List<byte[]> f5702a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5703b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5704c;

    /* renamed from: d  reason: collision with root package name */
    public final int f5705d;
    public final float e;

    private a(List<byte[]> list, int i, int i2, int i3, float f) {
        this.f5702a = list;
        this.f5703b = i;
        this.f5704c = i2;
        this.f5705d = i3;
        this.e = f;
    }

    private static byte[] a(q qVar) {
        int D = qVar.D();
        int c2 = qVar.c();
        qVar.f(D);
        return d.a(qVar.f5683a, c2, D);
    }

    public static a b(q qVar) throws ParserException {
        float f;
        int i;
        int i2;
        try {
            qVar.f(4);
            int x = (qVar.x() & 3) + 1;
            if (x != 3) {
                ArrayList arrayList = new ArrayList();
                int x2 = qVar.x() & 31;
                for (int i3 = 0; i3 < x2; i3++) {
                    arrayList.add(a(qVar));
                }
                int x3 = qVar.x();
                for (int i4 = 0; i4 < x3; i4++) {
                    arrayList.add(a(qVar));
                }
                if (x2 > 0) {
                    o.b c2 = o.c((byte[]) arrayList.get(0), x, ((byte[]) arrayList.get(0)).length);
                    int i5 = c2.f5676b;
                    int i6 = c2.f5677c;
                    f = c2.f5678d;
                    i2 = i5;
                    i = i6;
                } else {
                    i2 = -1;
                    i = -1;
                    f = 1.0f;
                }
                return new a(arrayList, x, i2, i, f);
            }
            throw new IllegalStateException();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing AVC config", e);
        }
    }
}
