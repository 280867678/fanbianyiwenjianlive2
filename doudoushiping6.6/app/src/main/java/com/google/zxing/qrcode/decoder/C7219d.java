package com.google.zxing.qrcode.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.C7061b;
import com.google.zxing.common.C7063d;
import com.google.zxing.common.reedsolomon.C7071a;
import com.google.zxing.common.reedsolomon.C7073c;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import java.util.Map;

/* renamed from: com.google.zxing.qrcode.decoder.d */
/* loaded from: classes4.dex */
public final class C7219d {

    /* renamed from: a */
    private final C7073c f23813a = new C7073c(C7071a.f23273e);

    /* renamed from: a */
    public C7063d m46047a(boolean[][] zArr) throws ChecksumException, FormatException {
        return m46046a(zArr, (Map<DecodeHintType, ?>) null);
    }

    /* renamed from: a */
    public C7063d m46046a(boolean[][] zArr, Map<DecodeHintType, ?> map) throws ChecksumException, FormatException {
        return m46050a(C7061b.m46787a(zArr), map);
    }

    /* renamed from: a */
    public C7063d m46051a(C7061b bVar) throws ChecksumException, FormatException {
        return m46050a(bVar, (Map<DecodeHintType, ?>) null);
    }

    /* renamed from: a */
    public C7063d m46050a(C7061b bVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        ChecksumException e;
        C7215a aVar = new C7215a(bVar);
        FormatException e2 = null;
        try {
            return m46049a(aVar, map);
        } catch (ChecksumException e3) {
            e = e3;
            try {
                aVar.m46064d();
                aVar.m46067a(true);
                aVar.m46066b();
                aVar.m46069a();
                aVar.m46063e();
                C7063d a = m46049a(aVar, map);
                a.m46765a(new C7221f(true));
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
            aVar.m46064d();
            aVar.m46067a(true);
            aVar.m46066b();
            aVar.m46069a();
            aVar.m46063e();
            C7063d a2 = m46049a(aVar, map);
            a2.m46765a(new C7221f(true));
            return a2;
        }
    }

    /* renamed from: a */
    private C7063d m46049a(C7215a aVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        C7222g b = aVar.m46066b();
        ErrorCorrectionLevel a = aVar.m46069a().m46045a();
        C7216b[] a2 = C7216b.m46061a(aVar.m46065c(), b, a);
        int i = 0;
        for (C7216b bVar : a2) {
            i += bVar.m46062a();
        }
        byte[] bArr = new byte[i];
        int length = a2.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            C7216b bVar2 = a2[i2];
            byte[] b2 = bVar2.m46060b();
            int a3 = bVar2.m46062a();
            m46048a(b2, a3);
            int i4 = i3;
            for (int i5 = 0; i5 < a3; i5++) {
                i4++;
                bArr[i4] = b2[i5];
            }
            i2++;
            i3 = i4;
        }
        return C7217c.m46054a(bArr, b, a, map);
    }

    /* renamed from: a */
    private void m46048a(byte[] bArr, int i) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.f23813a.m46706a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
