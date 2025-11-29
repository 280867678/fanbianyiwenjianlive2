package p067e.p170j.p222b.p244u.p245c;

import com.flurry.android.Constants;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import java.util.Map;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p226o.DecoderResult;
import p067e.p170j.p222b.p226o.p228m.GenericGF;
import p067e.p170j.p222b.p226o.p228m.ReedSolomonDecoder;

/* compiled from: Decoder.java */
/* renamed from: e.j.b.u.c.d */
/* loaded from: classes.dex */
public final class C4689d {

    /* renamed from: a */
    public final ReedSolomonDecoder f16985a = new ReedSolomonDecoder(GenericGF.f16717l);

    /* renamed from: a */
    public DecoderResult m5252a(BitMatrix bVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        ChecksumException e;
        C4685a aVar = new C4685a(bVar);
        FormatException e2 = null;
        try {
            return m5251a(aVar, map);
        } catch (ChecksumException e3) {
            e = e3;
            try {
                aVar.m5264e();
                aVar.m5268a(true);
                aVar.m5265d();
                aVar.m5266c();
                aVar.m5270a();
                DecoderResult a = m5251a(aVar, map);
                a.m5801a(new QRCodeDecoderMetaData(true));
                return a;
            } catch (ChecksumException | FormatException unused) {
                if (e2 != null) {
                    throw e2;
                }
                throw e;
            }
        } catch (FormatException e4) {
            e2 = e4;
            e = null;
            aVar.m5264e();
            aVar.m5268a(true);
            aVar.m5265d();
            aVar.m5266c();
            aVar.m5270a();
            DecoderResult a2 = m5251a(aVar, map);
            a2.m5801a(new QRCodeDecoderMetaData(true));
            return a2;
        }
    }

    /* renamed from: a */
    public final DecoderResult m5251a(C4685a aVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        C4690g d = aVar.m5265d();
        ErrorCorrectionLevel b = aVar.m5266c().m5247b();
        C4686b[] a = C4686b.m5262a(aVar.m5267b(), d, b);
        int i = 0;
        for (C4686b bVar : a) {
            i += bVar.m5261b();
        }
        byte[] bArr = new byte[i];
        int length = a.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            C4686b bVar2 = a[i2];
            byte[] a2 = bVar2.m5263a();
            int b2 = bVar2.m5261b();
            m5250a(a2, b2);
            for (int i4 = 0; i4 < b2; i4++) {
                i3++;
                bArr[i3] = a2[i4];
            }
            i2++;
            i3 = i3;
        }
        return C4687c.m5255a(bArr, d, b, map);
    }

    /* renamed from: a */
    public final void m5250a(byte[] bArr, int i) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & Constants.UNKNOWN;
        }
        try {
            this.f16985a.m5739a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
