package p067e.p170j.p222b.p235s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.p */
/* loaded from: classes.dex */
public final class MultiFormatUPCEANReader extends OneDReader {

    /* renamed from: a */
    public final UPCEANReader[] f16879a;

    public MultiFormatUPCEANReader(Map<DecodeHintType, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13)) {
                arrayList.add(new EAN13Reader());
            } else if (collection.contains(BarcodeFormat.UPC_A)) {
                arrayList.add(new UPCAReader());
            }
            if (collection.contains(BarcodeFormat.EAN_8)) {
                arrayList.add(new EAN8Reader());
            }
            if (collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new UPCEReader());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new EAN13Reader());
            arrayList.add(new EAN8Reader());
            arrayList.add(new UPCEReader());
        }
        this.f16879a = (UPCEANReader[]) arrayList.toArray(new UPCEANReader[arrayList.size()]);
    }

    @Override // p067e.p170j.p222b.p235s.OneDReader
    /* renamed from: a */
    public Result mo5467a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z;
        int[] a = UPCEANReader.m5465a(aVar);
        for (UPCEANReader xVar : this.f16879a) {
            try {
                Result a2 = xVar.mo5466a(i, aVar, a, map);
                boolean z2 = a2.m5916a() == BarcodeFormat.EAN_13 && a2.m5909e().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                if (collection != null && !collection.contains(BarcodeFormat.UPC_A)) {
                    z = false;
                    if (z2 || !z) {
                        return a2;
                    }
                    Result jVar = new Result(a2.m5909e().substring(1), a2.m5912b(), a2.m5910d(), BarcodeFormat.UPC_A);
                    jVar.m5914a(a2.m5911c());
                    return jVar;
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

    @Override // p067e.p170j.p222b.p235s.OneDReader, p067e.p170j.p222b.Reader
    public void reset() {
        for (UPCEANReader xVar : this.f16879a) {
            xVar.reset();
        }
    }
}
