package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.C6830o;
import com.google.android.exoplayer2.util.C6836r;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.video.b */
/* loaded from: classes4.dex */
public final class C6854b {

    /* renamed from: a */
    public final List<byte[]> f22696a;

    /* renamed from: b */
    public final int f22697b;

    /* renamed from: a */
    public static C6854b m47513a(C6836r rVar) throws ParserException {
        try {
            rVar.m47594d(21);
            int h = rVar.m47588h() & 3;
            int h2 = rVar.m47588h();
            int d = rVar.m47595d();
            int i = 0;
            int i2 = 0;
            while (i < h2) {
                rVar.m47594d(1);
                int i3 = rVar.m47587i();
                int i4 = i2;
                for (int i5 = 0; i5 < i3; i5++) {
                    int i6 = rVar.m47587i();
                    i4 += i6 + 4;
                    rVar.m47594d(i6);
                }
                i++;
                i2 = i4;
            }
            rVar.m47596c(d);
            byte[] bArr = new byte[i2];
            int i7 = 0;
            int i8 = 0;
            while (i7 < h2) {
                rVar.m47594d(1);
                int i9 = rVar.m47587i();
                int i10 = i8;
                for (int i11 = 0; i11 < i9; i11++) {
                    int i12 = rVar.m47587i();
                    System.arraycopy(C6830o.f22601a, 0, bArr, i10, C6830o.f22601a.length);
                    int length = i10 + C6830o.f22601a.length;
                    System.arraycopy(rVar.f22633a, rVar.m47595d(), bArr, length, i12);
                    i10 = length + i12;
                    rVar.m47594d(i12);
                }
                i7++;
                i8 = i10;
            }
            return new C6854b(i2 == 0 ? null : Collections.singletonList(bArr), h + 1);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing HEVC config", e);
        }
    }

    private C6854b(List<byte[]> list, int i) {
        this.f22696a = list;
        this.f22697b = i;
    }
}
