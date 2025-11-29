package p067e.p170j.p222b;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p067e.p170j.p222b.p223n.AztecReader;
import p067e.p170j.p222b.p229p.DataMatrixReader;
import p067e.p170j.p222b.p232q.MaxiCodeReader;
import p067e.p170j.p222b.p235s.MultiFormatOneDReader;
import p067e.p170j.p222b.p239t.PDF417Reader;
import p067e.p170j.p222b.p244u.QRCodeReader;

/* renamed from: e.j.b.e */
/* loaded from: classes.dex */
public final class MultiFormatReader implements Reader {

    /* renamed from: a */
    public Map<DecodeHintType, ?> f16621a;

    /* renamed from: b */
    public Reader[] f16622b;

    @Override // p067e.p170j.p222b.Reader
    /* renamed from: a */
    public Result mo5275a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        m5921a(map);
        return m5922a(bVar);
    }

    /* renamed from: b */
    public Result m5920b(BinaryBitmap bVar) throws NotFoundException {
        if (this.f16622b == null) {
            m5921a((Map<DecodeHintType, ?>) null);
        }
        return m5922a(bVar);
    }

    @Override // p067e.p170j.p222b.Reader
    public void reset() {
        Reader[] iVarArr = this.f16622b;
        if (iVarArr != null) {
            for (Reader iVar : iVarArr) {
                iVar.reset();
            }
        }
    }

    /* renamed from: a */
    public void m5921a(Map<DecodeHintType, ?> map) {
        this.f16621a = map;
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
        this.f16622b = (Reader[]) arrayList.toArray(new Reader[arrayList.size()]);
    }

    /* renamed from: a */
    public final Result m5922a(BinaryBitmap bVar) throws NotFoundException {
        Reader[] iVarArr = this.f16622b;
        if (iVarArr != null) {
            for (Reader iVar : iVarArr) {
                try {
                    return iVar.mo5275a(bVar, this.f16621a);
                } catch (ReaderException unused) {
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
