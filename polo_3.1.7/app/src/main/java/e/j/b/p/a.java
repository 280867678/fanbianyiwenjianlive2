package e.j.b.p;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.datamatrix.detector.Detector;
import e.j.b.b;
import e.j.b.i;
import e.j.b.j;
import e.j.b.k;
import e.j.b.o.d;
import e.j.b.o.f;
import e.j.b.p.c.c;
import java.util.List;
import java.util.Map;

/* compiled from: DataMatrixReader.java */
/* loaded from: classes.dex */
public final class a implements i {

    /* renamed from: b  reason: collision with root package name */
    public static final k[] f11105b = new k[0];

    /* renamed from: a  reason: collision with root package name */
    public final c f11106a = new c();

    @Override // e.j.b.i
    public j a(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        k[] kVarArr;
        d dVar;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            f a2 = new Detector(bVar.a()).a();
            dVar = this.f11106a.a(a2.a());
            kVarArr = a2.b();
        } else {
            dVar = this.f11106a.a(a(bVar.a()));
            kVarArr = f11105b;
        }
        j jVar = new j(dVar.h(), dVar.e(), kVarArr, BarcodeFormat.DATA_MATRIX);
        List<byte[]> a3 = dVar.a();
        if (a3 != null) {
            jVar.a(ResultMetadataType.BYTE_SEGMENTS, a3);
        }
        String b2 = dVar.b();
        if (b2 != null) {
            jVar.a(ResultMetadataType.ERROR_CORRECTION_LEVEL, b2);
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
        int a2 = a(e2, bVar);
        int i2 = e2[1];
        int i3 = b2[1];
        int i4 = e2[0];
        int i5 = ((b2[0] - i4) + 1) / a2;
        int i6 = ((i3 - i2) + 1) / a2;
        if (i5 <= 0 || i6 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i7 = a2 / 2;
        int i8 = i2 + i7;
        int i9 = i4 + i7;
        e.j.b.o.b bVar2 = new e.j.b.o.b(i5, i6);
        for (int i10 = 0; i10 < i6; i10++) {
            int i11 = (i10 * a2) + i8;
            for (int i12 = 0; i12 < i5; i12++) {
                if (bVar.b((i12 * a2) + i9, i11)) {
                    bVar2.c(i12, i10);
                }
            }
        }
        return bVar2;
    }

    public static int a(int[] iArr, e.j.b.o.b bVar) throws NotFoundException {
        int f2 = bVar.f();
        int i2 = iArr[0];
        int i3 = iArr[1];
        while (i2 < f2 && bVar.b(i2, i3)) {
            i2++;
        }
        if (i2 != f2) {
            int i4 = i2 - iArr[0];
            if (i4 != 0) {
                return i4;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
