package tencent.p805z6;

import java.util.Collections;
import java.util.List;
import tencent.p679v4.ParserException;
import tencent.p774y6.CodecSpecificDataUtil;
import tencent.p774y6.NalUnitUtil;
import tencent.p774y6.ParsableByteArray;
import tencent.p774y6.ParsableNalUnitBitArray;

/* renamed from: tencent.z6.q */
/* loaded from: classes.dex */
public final class HevcConfig {

    /* renamed from: a */
    public final List<byte[]> f27306a;

    /* renamed from: b */
    public final int f27307b;

    /* renamed from: c */
    public final String f27308c;

    public HevcConfig(List<byte[]> list, int i, String str) {
        this.f27306a = list;
        this.f27307b = i;
        this.f27308c = str;
    }

    /* renamed from: a */
    public static HevcConfig m177a(ParsableByteArray b0Var) {
        try {
            b0Var.m731F(21);
            int t = b0Var.m711t() & 3;
            int t2 = b0Var.m711t();
            int i = b0Var.f26284b;
            int i2 = 0;
            for (int i3 = 0; i3 < t2; i3++) {
                b0Var.m731F(1);
                int y = b0Var.m706y();
                for (int i4 = 0; i4 < y; i4++) {
                    int y2 = b0Var.m706y();
                    i2 += y2 + 4;
                    b0Var.m731F(y2);
                }
            }
            b0Var.m732E(i);
            byte[] bArr = new byte[i2];
            int i5 = 0;
            String str = null;
            for (int i6 = 0; i6 < t2; i6++) {
                int t3 = b0Var.m711t() & 127;
                int y3 = b0Var.m706y();
                for (int i7 = 0; i7 < y3; i7++) {
                    int y4 = b0Var.m706y();
                    byte[] bArr2 = NalUnitUtil.f26397a;
                    System.arraycopy(bArr2, 0, bArr, i5, bArr2.length);
                    int length = i5 + bArr2.length;
                    System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr, length, y4);
                    if (t3 == 33 && i7 == 0) {
                        str = CodecSpecificDataUtil.m680b(new ParsableNalUnitBitArray(bArr, length, length + y4));
                    }
                    i5 = length + y4;
                    b0Var.m731F(y4);
                }
            }
            return new HevcConfig(i2 == 0 ? null : Collections.singletonList(bArr), t + 1, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing HEVC config", e);
        }
    }
}
