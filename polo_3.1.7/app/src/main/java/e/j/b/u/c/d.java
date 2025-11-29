package e.j.b.u.c;

import com.flurry.android.Constants;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import e.j.b.o.b;
import e.j.b.o.m.a;
import e.j.b.o.m.c;
import java.util.Map;

/* compiled from: Decoder.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final c f11341a = new c(a.l);

    public e.j.b.o.d a(b bVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        ChecksumException e2;
        a aVar = new a(bVar);
        FormatException e3 = null;
        try {
            return a(aVar, map);
        } catch (ChecksumException e4) {
            e2 = e4;
            try {
                aVar.e();
                aVar.a(true);
                aVar.d();
                aVar.c();
                aVar.a();
                e.j.b.o.d a2 = a(aVar, map);
                a2.a(new f(true));
                return a2;
            } catch (ChecksumException | FormatException unused) {
                if (e3 != null) {
                    throw e3;
                }
                throw e2;
            }
        } catch (FormatException e5) {
            e3 = e5;
            e2 = null;
            aVar.e();
            aVar.a(true);
            aVar.d();
            aVar.c();
            aVar.a();
            e.j.b.o.d a22 = a(aVar, map);
            a22.a(new f(true));
            return a22;
        }
    }

    public final e.j.b.o.d a(a aVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        g d2 = aVar.d();
        ErrorCorrectionLevel b2 = aVar.c().b();
        b[] a2 = b.a(aVar.b(), d2, b2);
        int i2 = 0;
        for (b bVar : a2) {
            i2 += bVar.b();
        }
        byte[] bArr = new byte[i2];
        int length = a2.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            b bVar2 = a2[i3];
            byte[] a3 = bVar2.a();
            int b3 = bVar2.b();
            a(a3, b3);
            for (int i5 = 0; i5 < b3; i5++) {
                i4++;
                bArr[i4] = a3[i5];
            }
            i3++;
            i4 = i4;
        }
        return c.a(bArr, d2, b2, map);
    }

    public final void a(byte[] bArr, int i2) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = bArr[i3] & Constants.UNKNOWN;
        }
        try {
            this.f11341a.a(iArr, bArr.length - i2);
            for (int i4 = 0; i4 < i2; i4++) {
                bArr[i4] = (byte) iArr[i4];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
