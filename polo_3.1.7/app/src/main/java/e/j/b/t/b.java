package e.j.b.t;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import e.j.b.i;
import e.j.b.j;
import e.j.b.k;
import e.j.b.o.d;
import e.j.b.r.a;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: PDF417Reader.java */
/* loaded from: classes.dex */
public final class b implements i, a {
    public static int b(k kVar, k kVar2) {
        if (kVar == null || kVar2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(kVar.a() - kVar2.a());
    }

    @Override // e.j.b.i
    public j a(e.j.b.b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        j[] a2 = a(bVar, map, false);
        if (a2 != null && a2.length != 0 && a2[0] != null) {
            return a2[0];
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // e.j.b.i
    public void reset() {
    }

    public static int b(k[] kVarArr) {
        return Math.min(Math.min(b(kVarArr[0], kVarArr[4]), (b(kVarArr[6], kVarArr[2]) * 17) / 18), Math.min(b(kVarArr[1], kVarArr[5]), (b(kVarArr[7], kVarArr[3]) * 17) / 18));
    }

    public static j[] a(e.j.b.b bVar, Map<DecodeHintType, ?> map, boolean z) throws NotFoundException, FormatException, ChecksumException {
        ArrayList arrayList = new ArrayList();
        e.j.b.t.f.b a2 = e.j.b.t.f.a.a(bVar, map, z);
        for (k[] kVarArr : a2.b()) {
            d a3 = e.j.b.t.e.i.a(a2.a(), kVarArr[4], kVarArr[5], kVarArr[6], kVarArr[7], b(kVarArr), a(kVarArr));
            j jVar = new j(a3.h(), a3.e(), kVarArr, BarcodeFormat.PDF_417);
            jVar.a(ResultMetadataType.ERROR_CORRECTION_LEVEL, a3.b());
            c cVar = (c) a3.d();
            if (cVar != null) {
                jVar.a(ResultMetadataType.PDF417_EXTRA_METADATA, cVar);
            }
            arrayList.add(jVar);
        }
        return (j[]) arrayList.toArray(new j[arrayList.size()]);
    }

    public static int a(k kVar, k kVar2) {
        if (kVar == null || kVar2 == null) {
            return 0;
        }
        return (int) Math.abs(kVar.a() - kVar2.a());
    }

    public static int a(k[] kVarArr) {
        return Math.max(Math.max(a(kVarArr[0], kVarArr[4]), (a(kVarArr[6], kVarArr[2]) * 17) / 18), Math.max(a(kVarArr[1], kVarArr[5]), (a(kVarArr[7], kVarArr[3]) * 17) / 18));
    }
}
