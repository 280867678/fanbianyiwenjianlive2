package e.j.b.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import e.j.b.j;
import e.j.b.o.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* compiled from: MultiFormatUPCEANReader.java */
/* loaded from: classes.dex */
public final class p extends q {

    /* renamed from: a  reason: collision with root package name */
    public final x[] f11237a;

    public p(Map<DecodeHintType, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13)) {
                arrayList.add(new h());
            } else if (collection.contains(BarcodeFormat.UPC_A)) {
                arrayList.add(new s());
            }
            if (collection.contains(BarcodeFormat.EAN_8)) {
                arrayList.add(new j());
            }
            if (collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new z());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new h());
            arrayList.add(new j());
            arrayList.add(new z());
        }
        this.f11237a = (x[]) arrayList.toArray(new x[arrayList.size()]);
    }

    @Override // e.j.b.s.q
    public j a(int i2, a aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z;
        int[] a2 = x.a(aVar);
        for (x xVar : this.f11237a) {
            try {
                j a3 = xVar.a(i2, aVar, a2, map);
                boolean z2 = a3.a() == BarcodeFormat.EAN_13 && a3.e().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                if (collection != null && !collection.contains(BarcodeFormat.UPC_A)) {
                    z = false;
                    if (z2 || !z) {
                        return a3;
                    }
                    j jVar = new j(a3.e().substring(1), a3.b(), a3.d(), BarcodeFormat.UPC_A);
                    jVar.a(a3.c());
                    return jVar;
                }
                z = true;
                if (z2) {
                }
                return a3;
            } catch (ReaderException unused) {
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // e.j.b.s.q, e.j.b.i
    public void reset() {
        for (x xVar : this.f11237a) {
            xVar.reset();
        }
    }
}
