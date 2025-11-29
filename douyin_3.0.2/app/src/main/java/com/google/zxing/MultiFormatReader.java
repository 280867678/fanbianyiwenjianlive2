package com.google.zxing;

import com.google.zxing.datamatrix.DataMatrixReader;
import com.google.zxing.p223a.AztecReader;
import com.google.zxing.p227b.MaxiCodeReader;
import com.google.zxing.p233d.MultiFormatOneDReader;
import com.google.zxing.pdf417.PDF417Reader;
import com.google.zxing.qrcode.QRCodeReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* renamed from: com.google.zxing.f */
/* loaded from: classes.dex */
public final class MultiFormatReader implements Reader {

    /* renamed from: a */
    private Map<DecodeHintType, ?> f24230a;

    /* renamed from: b */
    private Reader[] f24231b;

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo12457a(BinaryBitmap bVar) throws NotFoundException {
        m12689a((Map<DecodeHintType, ?>) null);
        return m12687c(bVar);
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo12456a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        m12689a(map);
        return m12687c(bVar);
    }

    /* renamed from: b */
    public Result m12688b(BinaryBitmap bVar) throws NotFoundException {
        if (this.f24231b == null) {
            m12689a((Map<DecodeHintType, ?>) null);
        }
        return m12687c(bVar);
    }

    /* renamed from: a */
    public void m12689a(Map<DecodeHintType, ?> map) {
        this.f24230a = map;
        boolean z = true;
        boolean z2 = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (!collection.contains(BarcodeFormat.UPC_A) && !collection.contains(BarcodeFormat.UPC_E) && !collection.contains(BarcodeFormat.EAN_13) && !collection.contains(BarcodeFormat.EAN_8) && !collection.contains(BarcodeFormat.CODABAR) && !collection.contains(BarcodeFormat.CODE_39) && !collection.contains(BarcodeFormat.CODE_93) && !collection.contains(BarcodeFormat.CODE_128) && !collection.contains(BarcodeFormat.ITF) && !collection.contains(BarcodeFormat.RSS_14) && !collection.contains(BarcodeFormat.RSS_EXPANDED)) {
                z = false;
            }
            if (z && !z2) {
                arrayList.add(new MultiFormatOneDReader(map));
            }
            if (collection.contains(BarcodeFormat.QR_CODE)) {
                arrayList.add(new QRCodeReader());
            }
            if (collection.contains(BarcodeFormat.DATA_MATRIX)) {
                arrayList.add(new DataMatrixReader());
            }
            if (collection.contains(BarcodeFormat.AZTEC)) {
                arrayList.add(new AztecReader());
            }
            if (collection.contains(BarcodeFormat.PDF_417)) {
                arrayList.add(new PDF417Reader());
            }
            if (collection.contains(BarcodeFormat.MAXICODE)) {
                arrayList.add(new MaxiCodeReader());
            }
            if (z && z2) {
                arrayList.add(new MultiFormatOneDReader(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z2) {
                arrayList.add(new MultiFormatOneDReader(map));
            }
            arrayList.add(new QRCodeReader());
            arrayList.add(new DataMatrixReader());
            arrayList.add(new AztecReader());
            arrayList.add(new PDF417Reader());
            arrayList.add(new MaxiCodeReader());
            if (z2) {
                arrayList.add(new MultiFormatOneDReader(map));
            }
        }
        this.f24231b = (Reader[]) arrayList.toArray(new Reader[arrayList.size()]);
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public void mo12458a() {
        Reader[] jVarArr = this.f24231b;
        if (jVarArr != null) {
            for (Reader jVar : jVarArr) {
                jVar.mo12458a();
            }
        }
    }

    /* renamed from: c */
    private Result m12687c(BinaryBitmap bVar) throws NotFoundException {
        Reader[] jVarArr = this.f24231b;
        if (jVarArr != null) {
            for (Reader jVar : jVarArr) {
                try {
                    return jVar.mo12456a(bVar, this.f24230a);
                } catch (ReaderException unused) {
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
