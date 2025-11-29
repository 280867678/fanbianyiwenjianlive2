package com.google.zxing.datamatrix.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.C7061b;
import com.google.zxing.common.C7063d;
import com.google.zxing.common.reedsolomon.C7071a;
import com.google.zxing.common.reedsolomon.C7073c;
import com.google.zxing.common.reedsolomon.ReedSolomonException;

/* renamed from: com.google.zxing.datamatrix.decoder.c */
/* loaded from: classes4.dex */
public final class C7082c {

    /* renamed from: a */
    private final C7073c f23306a = new C7073c(C7071a.f23274f);

    /* renamed from: a */
    public C7063d m46665a(boolean[][] zArr) throws FormatException, ChecksumException {
        return m46667a(C7061b.m46787a(zArr));
    }

    /* renamed from: a */
    public C7063d m46667a(C7061b bVar) throws FormatException, ChecksumException {
        C7080a aVar = new C7080a(bVar);
        C7081b[] a = C7081b.m46669a(aVar.m46676b(), aVar.m46680a());
        int i = 0;
        for (C7081b bVar2 : a) {
            i += bVar2.m46670a();
        }
        byte[] bArr = new byte[i];
        int length = a.length;
        for (int i2 = 0; i2 < length; i2++) {
            C7081b bVar3 = a[i2];
            byte[] b = bVar3.m46668b();
            int a2 = bVar3.m46670a();
            m46666a(b, a2);
            for (int i3 = 0; i3 < a2; i3++) {
                bArr[(i3 * length) + i2] = b[i3];
            }
        }
        return DecodedBitStreamParser.m46684a(bArr);
    }

    /* renamed from: a */
    private void m46666a(byte[] bArr, int i) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.f23306a.m46706a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
