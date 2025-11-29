package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.video.b */
/* loaded from: classes.dex */
public final class HevcConfig {

    /* renamed from: a */
    public final List<byte[]> f20568a;

    /* renamed from: b */
    public final int f20569b;

    /* renamed from: a */
    public static HevcConfig m22680a(ParsableByteArray qVar) throws ParserException {
        try {
            qVar.m22773d(21);
            int h = qVar.m22767h() & 3;
            int h2 = qVar.m22767h();
            int d = qVar.m22774d();
            int i = 0;
            int i2 = 0;
            while (i < h2) {
                qVar.m22773d(1);
                int i3 = qVar.m22766i();
                int i4 = i2;
                for (int i5 = 0; i5 < i3; i5++) {
                    int i6 = qVar.m22766i();
                    i4 += i6 + 4;
                    qVar.m22773d(i6);
                }
                i++;
                i2 = i4;
            }
            qVar.m22775c(d);
            byte[] bArr = new byte[i2];
            int i7 = 0;
            int i8 = 0;
            while (i7 < h2) {
                qVar.m22773d(1);
                int i9 = qVar.m22766i();
                for (int i10 = 0; i10 < i9; i10++) {
                    int i11 = qVar.m22766i();
                    System.arraycopy(NalUnitUtil.f20482a, 0, bArr, i8, NalUnitUtil.f20482a.length);
                    int length = i8 + NalUnitUtil.f20482a.length;
                    System.arraycopy(qVar.f20508a, qVar.m22774d(), bArr, length, i11);
                    i8 = length + i11;
                    qVar.m22773d(i11);
                }
                i7++;
                i8 = i8;
            }
            return new HevcConfig(i2 == 0 ? null : Collections.singletonList(bArr), h + 1);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing HEVC config", e);
        }
    }

    private HevcConfig(List<byte[]> list, int i) {
        this.f20568a = list;
        this.f20569b = i;
    }
}
