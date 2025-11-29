package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7107k;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.common.C7057a;
import com.google.zxing.oned.rss.C7140e;
import com.google.zxing.oned.rss.expanded.C7144d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* renamed from: com.google.zxing.oned.o */
/* loaded from: classes4.dex */
public final class C7132o extends AbstractC7134q {

    /* renamed from: a */
    private static final AbstractC7134q[] f23492a = new AbstractC7134q[0];

    /* renamed from: b */
    private final AbstractC7134q[] f23493b;

    public C7132o(Map<DecodeHintType, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        boolean z = (map == null || map.get(DecodeHintType.ASSUME_CODE_39_CHECK_DIGIT) == null) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13) || collection.contains(BarcodeFormat.UPC_A) || collection.contains(BarcodeFormat.EAN_8) || collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new C7133p(map));
            }
            if (collection.contains(BarcodeFormat.CODE_39)) {
                arrayList.add(new C7121d(z));
            }
            if (collection.contains(BarcodeFormat.CODE_93)) {
                arrayList.add(new C7123f());
            }
            if (collection.contains(BarcodeFormat.CODE_128)) {
                arrayList.add(new C7120c());
            }
            if (collection.contains(BarcodeFormat.ITF)) {
                arrayList.add(new C7130m());
            }
            if (collection.contains(BarcodeFormat.CODABAR)) {
                arrayList.add(new C7117a());
            }
            if (collection.contains(BarcodeFormat.RSS_14)) {
                arrayList.add(new C7140e());
            }
            if (collection.contains(BarcodeFormat.RSS_EXPANDED)) {
                arrayList.add(new C7144d());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C7133p(map));
            arrayList.add(new C7121d());
            arrayList.add(new C7117a());
            arrayList.add(new C7123f());
            arrayList.add(new C7120c());
            arrayList.add(new C7130m());
            arrayList.add(new C7140e());
            arrayList.add(new C7144d());
        }
        this.f23493b = (AbstractC7134q[]) arrayList.toArray(f23492a);
    }

    @Override // com.google.zxing.oned.AbstractC7134q
    /* renamed from: a */
    public C7107k mo46369a(int i, C7057a aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        for (AbstractC7134q qVar : this.f23493b) {
            try {
                return qVar.mo46369a(i, aVar, map);
            } catch (ReaderException unused) {
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.oned.AbstractC7134q, com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public void mo46150a() {
        for (AbstractC7134q qVar : this.f23493b) {
            qVar.mo46150a();
        }
    }
}
