package e.j.b.u;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import e.j.b.b;
import e.j.b.i;
import e.j.b.j;
import e.j.b.k;
import e.j.b.o.f;
import e.j.b.u.c.d;
import e.j.b.u.d.c;
import java.util.List;
import java.util.Map;

/* compiled from: QRCodeReader.java */
/* loaded from: classes.dex */
public class a implements i {

    /* renamed from: b  reason: collision with root package name */
    public static final k[] f11331b = new k[0];

    /* renamed from: a  reason: collision with root package name */
    public final d f11332a = new d();

    @Override // e.j.b.i
    public final j a(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        k[] kVarArr;
        e.j.b.o.d dVar;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            f a2 = new c(bVar.a()).a(map);
            dVar = this.f11332a.a(a2.a(), map);
            kVarArr = a2.b();
        } else {
            dVar = this.f11332a.a(a(bVar.a()), map);
            kVarArr = f11331b;
        }
        if (dVar.d() instanceof e.j.b.u.c.f) {
            ((e.j.b.u.c.f) dVar.d()).a(kVarArr);
        }
        j jVar = new j(dVar.h(), dVar.e(), kVarArr, BarcodeFormat.QR_CODE);
        List<byte[]> a3 = dVar.a();
        if (a3 != null) {
            jVar.a(ResultMetadataType.BYTE_SEGMENTS, a3);
        }
        String b2 = dVar.b();
        if (b2 != null) {
            jVar.a(ResultMetadataType.ERROR_CORRECTION_LEVEL, b2);
        }
        if (dVar.i()) {
            jVar.a(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(dVar.g()));
            jVar.a(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(dVar.f()));
        }
        return jVar;
    }

    @Override // e.j.b.i
    public void reset() {
    }

    public static e.j.b.o.b a(e.j.b.o.b bVar) throws NotFoundException {
        int[] e2 = bVar.e();
        int[] b2 = bVar.b();
        if (e2 == null || b2 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        float a2 = a(e2, bVar);
        int i2 = e2[1];
        int i3 = b2[1];
        int i4 = e2[0];
        int i5 = b2[0];
        if (i4 >= i5 || i2 >= i3) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i6 = i3 - i2;
        if (i6 == i5 - i4 || (i5 = i4 + i6) < bVar.f()) {
            int round = Math.round(((i5 - i4) + 1) / a2);
            int round2 = Math.round((i6 + 1) / a2);
            if (round <= 0 || round2 <= 0) {
                throw NotFoundException.getNotFoundInstance();
            } else if (round2 == round) {
                int i7 = (int) (a2 / 2.0f);
                int i8 = i2 + i7;
                int i9 = i4 + i7;
                int i10 = (((int) ((round - 1) * a2)) + i9) - i5;
                if (i10 > 0) {
                    if (i10 <= i7) {
                        i9 -= i10;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                }
                int i11 = (((int) ((round2 - 1) * a2)) + i8) - i3;
                if (i11 > 0) {
                    if (i11 <= i7) {
                        i8 -= i11;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                }
                e.j.b.o.b bVar2 = new e.j.b.o.b(round, round2);
                for (int i12 = 0; i12 < round2; i12++) {
                    int i13 = ((int) (i12 * a2)) + i8;
                    for (int i14 = 0; i14 < round; i14++) {
                        if (bVar.b(((int) (i14 * a2)) + i9, i13)) {
                            bVar2.c(i14, i12);
                        }
                    }
                }
                return bVar2;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        } else {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    public static float a(int[] iArr, e.j.b.o.b bVar) throws NotFoundException {
        int d2 = bVar.d();
        int f2 = bVar.f();
        int i2 = iArr[0];
        boolean z = true;
        int i3 = iArr[1];
        int i4 = 0;
        while (i2 < f2 && i3 < d2) {
            if (z != bVar.b(i2, i3)) {
                i4++;
                if (i4 == 5) {
                    break;
                }
                z = !z;
            }
            i2++;
            i3++;
        }
        if (i2 != f2 && i3 != d2) {
            return (i2 - iArr[0]) / 7.0f;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
