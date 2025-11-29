package p067e.p170j.p222b.p232q.p233b;

import com.flurry.android.Constants;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import java.util.Map;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p226o.DecoderResult;
import p067e.p170j.p222b.p226o.p228m.GenericGF;
import p067e.p170j.p222b.p226o.p228m.ReedSolomonDecoder;

/* compiled from: Decoder.java */
/* renamed from: e.j.b.q.b.c */
/* loaded from: classes.dex */
public final class C4681c {

    /* renamed from: a */
    public final ReedSolomonDecoder f16784a = new ReedSolomonDecoder(GenericGF.f16720o);

    /* renamed from: a */
    public DecoderResult m5619a(BitMatrix bVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        byte[] bArr;
        byte[] a = new C4680a(bVar).m5629a();
        m5618a(a, 0, 10, 10, 0);
        int i = a[0] & 15;
        if (i == 2 || i == 3 || i == 4) {
            m5618a(a, 20, 84, 40, 1);
            m5618a(a, 20, 84, 40, 2);
            bArr = new byte[94];
        } else if (i == 5) {
            m5618a(a, 20, 68, 56, 1);
            m5618a(a, 20, 68, 56, 2);
            bArr = new byte[78];
        } else {
            throw FormatException.getFormatInstance();
        }
        System.arraycopy(a, 0, bArr, 0, 10);
        System.arraycopy(a, 20, bArr, 10, bArr.length - 10);
        return DecodedBitStreamParser.m5626a(bArr, i);
    }

    /* renamed from: a */
    public final void m5618a(byte[] bArr, int i, int i2, int i3, int i4) throws ChecksumException {
        int i5 = i2 + i3;
        int i6 = i4 == 0 ? 1 : 2;
        int[] iArr = new int[i5 / i6];
        for (int i7 = 0; i7 < i5; i7++) {
            if (i4 == 0 || i7 % 2 == i4 - 1) {
                iArr[i7 / i6] = bArr[i7 + i] & Constants.UNKNOWN;
            }
        }
        try {
            this.f16784a.m5739a(iArr, i3 / i6);
            for (int i8 = 0; i8 < i2; i8++) {
                if (i4 == 0 || i8 % 2 == i4 - 1) {
                    bArr[i8 + i] = (byte) iArr[i8 / i6];
                }
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
