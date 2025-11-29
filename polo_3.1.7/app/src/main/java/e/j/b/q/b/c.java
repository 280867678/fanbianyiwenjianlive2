package e.j.b.q.b;

import com.flurry.android.Constants;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import e.j.b.o.b;
import e.j.b.o.d;
import e.j.b.o.m.a;
import java.util.Map;

/* compiled from: Decoder.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final e.j.b.o.m.c f11156a = new e.j.b.o.m.c(a.o);

    public d a(b bVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        byte[] bArr;
        byte[] a2 = new a(bVar).a();
        a(a2, 0, 10, 10, 0);
        int i2 = a2[0] & 15;
        if (i2 == 2 || i2 == 3 || i2 == 4) {
            a(a2, 20, 84, 40, 1);
            a(a2, 20, 84, 40, 2);
            bArr = new byte[94];
        } else if (i2 == 5) {
            a(a2, 20, 68, 56, 1);
            a(a2, 20, 68, 56, 2);
            bArr = new byte[78];
        } else {
            throw FormatException.getFormatInstance();
        }
        System.arraycopy(a2, 0, bArr, 0, 10);
        System.arraycopy(a2, 20, bArr, 10, bArr.length - 10);
        return b.a(bArr, i2);
    }

    public final void a(byte[] bArr, int i2, int i3, int i4, int i5) throws ChecksumException {
        int i6 = i3 + i4;
        int i7 = i5 == 0 ? 1 : 2;
        int[] iArr = new int[i6 / i7];
        for (int i8 = 0; i8 < i6; i8++) {
            if (i5 == 0 || i8 % 2 == i5 - 1) {
                iArr[i8 / i7] = bArr[i8 + i2] & Constants.UNKNOWN;
            }
        }
        try {
            this.f11156a.a(iArr, i4 / i7);
            for (int i9 = 0; i9 < i3; i9++) {
                if (i5 == 0 || i9 % 2 == i5 - 1) {
                    bArr[i9 + i2] = (byte) iArr[i9 / i7];
                }
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
