package e.j.b.q;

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
import e.j.b.o.d;
import e.j.b.q.b.c;
import java.util.Map;

/* compiled from: MaxiCodeReader.java */
/* loaded from: classes.dex */
public final class a implements i {

    /* renamed from: b  reason: collision with root package name */
    public static final k[] f11151b = new k[0];

    /* renamed from: a  reason: collision with root package name */
    public final c f11152a = new c();

    @Override // e.j.b.i
    public j a(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            throw NotFoundException.getNotFoundInstance();
        }
        d a2 = this.f11152a.a(a(bVar.a()), map);
        j jVar = new j(a2.h(), a2.e(), f11151b, BarcodeFormat.MAXICODE);
        String b2 = a2.b();
        if (b2 != null) {
            jVar.a(ResultMetadataType.ERROR_CORRECTION_LEVEL, b2);
        }
        return jVar;
    }

    @Override // e.j.b.i
    public void reset() {
    }

    public static e.j.b.o.b a(e.j.b.o.b bVar) throws NotFoundException {
        int[] c2 = bVar.c();
        if (c2 != null) {
            int i2 = c2[0];
            int i3 = c2[1];
            int i4 = c2[2];
            int i5 = c2[3];
            e.j.b.o.b bVar2 = new e.j.b.o.b(30, 33);
            for (int i6 = 0; i6 < 33; i6++) {
                int i7 = (((i6 * i5) + (i5 / 2)) / 33) + i3;
                for (int i8 = 0; i8 < 30; i8++) {
                    if (bVar.b(((((i8 * i4) + (i4 / 2)) + (((i6 & 1) * i4) / 2)) / 30) + i2, i7)) {
                        bVar2.c(i8, i6);
                    }
                }
            }
            return bVar2;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
