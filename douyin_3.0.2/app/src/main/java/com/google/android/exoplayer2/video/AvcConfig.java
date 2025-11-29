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
    public final List<byte[]> f18537a;

    /* renamed from: b */
    public final int f18538b;

    /* renamed from: c */
    public final int f18539c;

    /* renamed from: d */
    public final int f18540d;

    /* renamed from: e */
    public final float f18541e;

    /* renamed from: a */
    public static AvcConfig m20097a(ParsableByteArray qVar) throws ParserException {
        float f;
        int i;
        int i2;
        try {
            qVar.m20188d(4);
            int h = (qVar.m20182h() & 3) + 1;
            if (h != 3) {
                ArrayList arrayList = new ArrayList();
                int h2 = qVar.m20182h() & 31;
                for (int i3 = 0; i3 < h2; i3++) {
                    arrayList.add(m20096b(qVar));
                }
                int h3 = qVar.m20182h();
                for (int i4 = 0; i4 < h3; i4++) {
                    arrayList.add(m20096b(qVar));
                }
                if (h2 > 0) {
                    NalUnitUtil.C2499b a = NalUnitUtil.m20230a((byte[]) arrayList.get(0), h, ((byte[]) arrayList.get(0)).length);
                    int i5 = a.f18469b;
                    int i6 = a.f18470c;
                    f = a.f18471d;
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
        this.f18537a = list;
        this.f18538b = i;
        this.f18539c = i2;
        this.f18540d = i3;
        this.f18541e = f;
    }

    /* renamed from: b */
    private static byte[] m20096b(ParsableByteArray qVar) {
        int i = qVar.m20181i();
        int d = qVar.m20189d();
        qVar.m20188d(i);
        return CodecSpecificDataUtil.m20295a(qVar.f18482a, d, i);
    }
}
