package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.video.a */
/* loaded from: classes.dex */
public final class AvcConfig {

    /* renamed from: a */
    public final List<byte[]> f20563a;

    /* renamed from: b */
    public final int f20564b;

    /* renamed from: c */
    public final int f20565c;

    /* renamed from: d */
    public final int f20566d;

    /* renamed from: e */
    public final float f20567e;

    /* renamed from: a */
    public static AvcConfig m22682a(ParsableByteArray qVar) throws ParserException {
        float f;
        int i;
        int i2;
        try {
            qVar.m22773d(4);
            int h = (qVar.m22767h() & 3) + 1;
            if (h != 3) {
                ArrayList arrayList = new ArrayList();
                int h2 = qVar.m22767h() & 31;
                for (int i3 = 0; i3 < h2; i3++) {
                    arrayList.add(m22681b(qVar));
                }
                int h3 = qVar.m22767h();
                for (int i4 = 0; i4 < h3; i4++) {
                    arrayList.add(m22681b(qVar));
                }
                if (h2 > 0) {
                    NalUnitUtil.C2861b a = NalUnitUtil.m22815a((byte[]) arrayList.get(0), h, ((byte[]) arrayList.get(0)).length);
                    int i5 = a.f20495b;
                    int i6 = a.f20496c;
                    f = a.f20497d;
                    i2 = i5;
                    i = i6;
                } else {
                    i2 = -1;
                    i = -1;
                    f = 1.0f;
                }
                return new AvcConfig(arrayList, h, i2, i, f);
            }
            throw new IllegalStateException();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing AVC config", e);
        }
    }

    private AvcConfig(List<byte[]> list, int i, int i2, int i3, float f) {
        this.f20563a = list;
        this.f20564b = i;
        this.f20565c = i2;
        this.f20566d = i3;
        this.f20567e = f;
    }

    /* renamed from: b */
    private static byte[] m22681b(ParsableByteArray qVar) {
        int i = qVar.m22766i();
        int d = qVar.m22774d();
        qVar.m22773d(i);
        return CodecSpecificDataUtil.m22880a(qVar.f20508a, d, i);
    }
}
