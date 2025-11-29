package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7107k;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.common.C7057a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* renamed from: com.google.zxing.oned.p */
/* loaded from: classes4.dex */
public final class C7133p extends AbstractC7134q {

    /* renamed from: a */
    private static final AbstractC7169x[] f23494a = new AbstractC7169x[0];

    /* renamed from: b */
    private final AbstractC7169x[] f23495b;

    public C7133p(Map<DecodeHintType, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13)) {
                arrayList.add(new C7125h());
            } else if (collection.contains(BarcodeFormat.UPC_A)) {
                arrayList.add(new C7164s());
            }
            if (collection.contains(BarcodeFormat.EAN_8)) {
                arrayList.add(new C7127j());
            }
            if (collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new C7171z());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C7125h());
            arrayList.add(new C7127j());
            arrayList.add(new C7171z());
        }
        this.f23495b = (AbstractC7169x[]) arrayList.toArray(f23494a);
    }

    @Override // com.google.zxing.oned.AbstractC7134q
    /* renamed from: a */
    public C7107k mo46369a(int i, C7057a aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z;
        int[] a = AbstractC7169x.m46367a(aVar);
        for (AbstractC7169x xVar : this.f23495b) {
            try {
                C7107k a2 = xVar.mo46368a(i, aVar, a, map);
                boolean z2 = a2.m46548e() == BarcodeFormat.EAN_13 && a2.m46555a().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                if (collection != null && !collection.contains(BarcodeFormat.UPC_A)) {
                    z = false;
                    if (z2 || !z) {
                        return a2;
                    }
                    C7107k kVar = new C7107k(a2.m46555a().substring(1), a2.m46551b(), a2.m46549d(), BarcodeFormat.UPC_A);
                    kVar.m46553a(a2.m46547f());
                    return kVar;
                }
                z = true;
                if (z2) {
                }
                return a2;
            } catch (ReaderException unused) {
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.oned.AbstractC7134q, com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public void mo46150a() {
        for (AbstractC7169x xVar : this.f23495b) {
            xVar.mo46150a();
        }
    }
}
