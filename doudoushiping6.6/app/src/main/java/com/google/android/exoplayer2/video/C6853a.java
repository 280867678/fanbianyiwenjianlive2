package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.C6818d;
import com.google.android.exoplayer2.util.C6830o;
import com.google.android.exoplayer2.util.C6836r;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.video.a */
/* loaded from: classes4.dex */
public final class C6853a {

    /* renamed from: a */
    public final List<byte[]> f22691a;

    /* renamed from: b */
    public final int f22692b;

    /* renamed from: c */
    public final int f22693c;

    /* renamed from: d */
    public final int f22694d;

    /* renamed from: e */
    public final float f22695e;

    /* renamed from: a */
    public static C6853a m47515a(C6836r rVar) throws ParserException {
        float f;
        int i;
        int i2;
        try {
            rVar.m47594d(4);
            int h = (rVar.m47588h() & 3) + 1;
            if (h != 3) {
                ArrayList arrayList = new ArrayList();
                int h2 = rVar.m47588h() & 31;
                for (int i3 = 0; i3 < h2; i3++) {
                    arrayList.add(m47514b(rVar));
                }
                int h3 = rVar.m47588h();
                for (int i4 = 0; i4 < h3; i4++) {
                    arrayList.add(m47514b(rVar));
                }
                if (h2 > 0) {
                    C6830o.C6832b a = C6830o.m47638a((byte[]) arrayList.get(0), h, ((byte[]) arrayList.get(0)).length);
                    int i5 = a.f22614b;
                    int i6 = a.f22615c;
                    f = a.f22616d;
                    i2 = i5;
                    i = i6;
                } else {
                    i2 = -1;
                    i = -1;
                    f = 1.0f;
                }
                return new C6853a(arrayList, h, i2, i, f);
            }
            throw new IllegalStateException();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing AVC config", e);
        }
    }

    private C6853a(List<byte[]> list, int i, int i2, int i3, float f) {
        this.f22691a = list;
        this.f22692b = i;
        this.f22693c = i2;
        this.f22694d = i3;
        this.f22695e = f;
    }

    /* renamed from: b */
    private static byte[] m47514b(C6836r rVar) {
        int i = rVar.m47587i();
        int d = rVar.m47595d();
        rVar.m47594d(i);
        return C6818d.m47703a(rVar.f22633a, d, i);
    }
}
