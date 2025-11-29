package com.google.zxing;

import com.google.zxing.aztec.C7008b;
import com.google.zxing.datamatrix.C7076a;
import com.google.zxing.oned.C7132o;
import com.google.zxing.p219a.C7001a;
import com.google.zxing.pdf417.C7175b;
import com.google.zxing.qrcode.C7198a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* renamed from: com.google.zxing.f */
/* loaded from: classes4.dex */
public final class C7101f implements AbstractC7106j {

    /* renamed from: a */
    private static final AbstractC7106j[] f23370a = new AbstractC7106j[0];

    /* renamed from: b */
    private Map<DecodeHintType, ?> f23371b;

    /* renamed from: c */
    private AbstractC7106j[] f23372c;

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public C7107k mo46149a(C7019b bVar) throws NotFoundException {
        m46563a((Map<DecodeHintType, ?>) null);
        return m46561c(bVar);
    }

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public C7107k mo46148a(C7019b bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        m46563a(map);
        return m46561c(bVar);
    }

    /* renamed from: b */
    public C7107k m46562b(C7019b bVar) throws NotFoundException {
        if (this.f23372c == null) {
            m46563a((Map<DecodeHintType, ?>) null);
        }
        return m46561c(bVar);
    }

    /* renamed from: a */
    public void m46563a(Map<DecodeHintType, ?> map) {
        this.f23371b = map;
        boolean z = true;
        boolean z2 = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (!collection.contains(BarcodeFormat.UPC_A) && !collection.contains(BarcodeFormat.UPC_E) && !collection.contains(BarcodeFormat.EAN_13) && !collection.contains(BarcodeFormat.EAN_8) && !collection.contains(BarcodeFormat.CODABAR) && !collection.contains(BarcodeFormat.CODE_39) && !collection.contains(BarcodeFormat.CODE_93) && !collection.contains(BarcodeFormat.CODE_128) && !collection.contains(BarcodeFormat.ITF) && !collection.contains(BarcodeFormat.RSS_14) && !collection.contains(BarcodeFormat.RSS_EXPANDED)) {
                z = false;
            }
            if (z && !z2) {
                arrayList.add(new C7132o(map));
            }
            if (collection.contains(BarcodeFormat.QR_CODE)) {
                arrayList.add(new C7198a());
            }
            if (collection.contains(BarcodeFormat.DATA_MATRIX)) {
                arrayList.add(new C7076a());
            }
            if (collection.contains(BarcodeFormat.AZTEC)) {
                arrayList.add(new C7008b());
            }
            if (collection.contains(BarcodeFormat.PDF_417)) {
                arrayList.add(new C7175b());
            }
            if (collection.contains(BarcodeFormat.MAXICODE)) {
                arrayList.add(new C7001a());
            }
            if (z && z2) {
                arrayList.add(new C7132o(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z2) {
                arrayList.add(new C7132o(map));
            }
            arrayList.add(new C7198a());
            arrayList.add(new C7076a());
            arrayList.add(new C7008b());
            arrayList.add(new C7175b());
            arrayList.add(new C7001a());
            if (z2) {
                arrayList.add(new C7132o(map));
            }
        }
        this.f23372c = (AbstractC7106j[]) arrayList.toArray(f23370a);
    }

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public void mo46150a() {
        AbstractC7106j[] jVarArr = this.f23372c;
        if (jVarArr != null) {
            for (AbstractC7106j jVar : jVarArr) {
                jVar.mo46150a();
            }
        }
    }

    /* renamed from: c */
    private C7107k m46561c(C7019b bVar) throws NotFoundException {
        AbstractC7106j[] jVarArr = this.f23372c;
        if (jVarArr != null) {
            for (AbstractC7106j jVar : jVarArr) {
                try {
                    return jVar.mo46148a(bVar, this.f23371b);
                } catch (ReaderException unused) {
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
