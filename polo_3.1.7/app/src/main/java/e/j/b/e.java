package e.j.b;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import e.j.b.n.b;
import e.j.b.s.o;
import e.j.b.u.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* compiled from: MultiFormatReader.java */
/* loaded from: classes.dex */
public final class e implements i {

    /* renamed from: a  reason: collision with root package name */
    public Map<DecodeHintType, ?> f10999a;

    /* renamed from: b  reason: collision with root package name */
    public i[] f11000b;

    @Override // e.j.b.i
    public j a(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        a(map);
        return a(bVar);
    }

    public j b(b bVar) throws NotFoundException {
        if (this.f11000b == null) {
            a((Map<DecodeHintType, ?>) null);
        }
        return a(bVar);
    }

    @Override // e.j.b.i
    public void reset() {
        i[] iVarArr = this.f11000b;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                iVar.reset();
            }
        }
    }

    public void a(Map<DecodeHintType, ?> map) {
        this.f10999a = map;
        boolean z = true;
        boolean z2 = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (!collection.contains(BarcodeFormat.UPC_A) && !collection.contains(BarcodeFormat.UPC_E) && !collection.contains(BarcodeFormat.EAN_13) && !collection.contains(BarcodeFormat.EAN_8) && !collection.contains(BarcodeFormat.CODABAR) && !collection.contains(BarcodeFormat.CODE_39) && !collection.contains(BarcodeFormat.CODE_93) && !collection.contains(BarcodeFormat.CODE_128) && !collection.contains(BarcodeFormat.ITF) && !collection.contains(BarcodeFormat.RSS_14) && !collection.contains(BarcodeFormat.RSS_EXPANDED)) {
                z = false;
            }
            if (z && !z2) {
                arrayList.add(new o(map));
            }
            if (collection.contains(BarcodeFormat.QR_CODE)) {
                arrayList.add(new a());
            }
            if (collection.contains(BarcodeFormat.DATA_MATRIX)) {
                arrayList.add(new e.j.b.p.a());
            }
            if (collection.contains(BarcodeFormat.AZTEC)) {
                arrayList.add(new b());
            }
            if (collection.contains(BarcodeFormat.PDF_417)) {
                arrayList.add(new e.j.b.t.b());
            }
            if (collection.contains(BarcodeFormat.MAXICODE)) {
                arrayList.add(new e.j.b.q.a());
            }
            if (z && z2) {
                arrayList.add(new o(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z2) {
                arrayList.add(new o(map));
            }
            arrayList.add(new a());
            arrayList.add(new e.j.b.p.a());
            arrayList.add(new b());
            arrayList.add(new e.j.b.t.b());
            arrayList.add(new e.j.b.q.a());
            if (z2) {
                arrayList.add(new o(map));
            }
        }
        this.f11000b = (i[]) arrayList.toArray(new i[arrayList.size()]);
    }

    public final j a(b bVar) throws NotFoundException {
        i[] iVarArr = this.f11000b;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                try {
                    return iVar.a(bVar, this.f10999a);
                } catch (ReaderException unused) {
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
