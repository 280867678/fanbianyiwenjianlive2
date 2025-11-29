package p067e.p170j.p222b.p229p.p230c;

import com.flurry.android.Constants;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.datamatrix.decoder.DecodedBitStreamParser;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p226o.DecoderResult;
import p067e.p170j.p222b.p226o.p228m.GenericGF;
import p067e.p170j.p222b.p226o.p228m.ReedSolomonDecoder;

/* compiled from: Decoder.java */
/* renamed from: e.j.b.p.c.c */
/* loaded from: classes.dex */
public final class C4674c {

    /* renamed from: a */
    public final ReedSolomonDecoder f16740a = new ReedSolomonDecoder(GenericGF.f16718m);

    /* renamed from: a */
    public DecoderResult m5719a(BitMatrix bVar) throws FormatException, ChecksumException {
        BitMatrixParser aVar = new BitMatrixParser(bVar);
        DataBlock[] a = DataBlock.m5721a(aVar.m5728b(), aVar.m5732a());
        int i = 0;
        for (DataBlock bVar2 : a) {
            i += bVar2.m5720b();
        }
        byte[] bArr = new byte[i];
        int length = a.length;
        for (int i2 = 0; i2 < length; i2++) {
            DataBlock bVar3 = a[i2];
            byte[] a2 = bVar3.m5722a();
            int b = bVar3.m5720b();
            m5718a(a2, b);
            for (int i3 = 0; i3 < b; i3++) {
                bArr[(i3 * length) + i2] = a2[i3];
            }
        }
        return DecodedBitStreamParser.m18840a(bArr);
    }

    /* renamed from: a */
    public final void m5718a(byte[] bArr, int i) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & Constants.UNKNOWN;
        }
        try {
            this.f16740a.m5739a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
