package com.google.zxing.qrcode.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.b;
import com.google.zxing.common.d;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.common.reedsolomon.a;
import com.google.zxing.common.reedsolomon.c;
import java.util.Map;

/* compiled from: Decoder.java */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final c f7526a = new c(a.l);

    public d a(boolean[][] zArr) throws ChecksumException, FormatException {
        return a(zArr, (Map<DecodeHintType, ?>) null);
    }

    public d a(boolean[][] zArr, Map<DecodeHintType, ?> map) throws ChecksumException, FormatException {
        return a(b.a(zArr), map);
    }

    public d a(b bVar) throws ChecksumException, FormatException {
        return a(bVar, (Map<DecodeHintType, ?>) null);
    }

    public d a(b bVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        ChecksumException e;
        a aVar = new a(bVar);
        FormatException e2 = null;
        try {
            return a(aVar, map);
        } catch (ChecksumException e3) {
            e = e3;
            try {
                aVar.e();
                aVar.a(true);
                aVar.d();
                aVar.c();
                aVar.a();
                d a2 = a(aVar, map);
                a2.a(new g(true));
                return a2;
            } catch (ChecksumException | FormatException unused) {
                if (e2 != null) {
                    throw e2;
                }
                throw e;
            }
        } catch (FormatException e4) {
            e2 = e4;
            e = null;
            aVar.e();
            aVar.a(true);
            aVar.d();
            aVar.c();
            aVar.a();
            d a22 = a(aVar, map);
            a22.a(new g(true));
            return a22;
        }
    }

    private d a(a aVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        h d2 = aVar.d();
        ErrorCorrectionLevel b2 = aVar.c().b();
        b[] a2 = b.a(aVar.b(), d2, b2);
        int i = 0;
        for (b bVar : a2) {
            i += bVar.b();
        }
        byte[] bArr = new byte[i];
        int length = a2.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            b bVar2 = a2[i2];
            byte[] a3 = bVar2.a();
            int b3 = bVar2.b();
            a(a3, b3);
            for (int i4 = 0; i4 < b3; i4++) {
                i3++;
                bArr[i3] = a3[i4];
            }
            i2++;
            i3 = i3;
        }
        return d.a(bArr, d2, b2, map);
    }

    private void a(byte[] bArr, int i) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.f7526a.a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
