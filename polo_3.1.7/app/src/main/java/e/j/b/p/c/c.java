package e.j.b.p.c;

import com.flurry.android.Constants;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.datamatrix.decoder.DecodedBitStreamParser;
import e.j.b.o.b;
import e.j.b.o.d;
import e.j.b.o.m.a;

/* compiled from: Decoder.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final e.j.b.o.m.c f11112a = new e.j.b.o.m.c(a.m);

    public d a(b bVar) throws FormatException, ChecksumException {
        a aVar = new a(bVar);
        b[] a2 = b.a(aVar.b(), aVar.a());
        int i2 = 0;
        for (b bVar2 : a2) {
            i2 += bVar2.b();
        }
        byte[] bArr = new byte[i2];
        int length = a2.length;
        for (int i3 = 0; i3 < length; i3++) {
            b bVar3 = a2[i3];
            byte[] a3 = bVar3.a();
            int b2 = bVar3.b();
            a(a3, b2);
            for (int i4 = 0; i4 < b2; i4++) {
                bArr[(i4 * length) + i3] = a3[i4];
            }
        }
        return DecodedBitStreamParser.a(bArr);
    }

    public final void a(byte[] bArr, int i2) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = bArr[i3] & Constants.UNKNOWN;
        }
        try {
            this.f11112a.a(iArr, bArr.length - i2);
            for (int i4 = 0; i4 < i2; i4++) {
                bArr[i4] = (byte) iArr[i4];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
