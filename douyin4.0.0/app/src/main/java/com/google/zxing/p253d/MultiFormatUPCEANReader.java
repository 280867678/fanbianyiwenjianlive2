package com.google.zxing.p253d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* renamed from: com.google.zxing.d.q */
/* loaded from: classes2.dex */
public final class MultiFormatUPCEANReader extends OneDReader {

    /* renamed from: a */
    private final UPCEANReader[] f26145a;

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
        this.f26145a = (UPCEANReader[]) arrayList.toArray(new UPCEANReader[arrayList.size()]);
    }

    @Override // com.google.zxing.p253d.OneDReader
    /* renamed from: a */
    public Result mo15429a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z;
        int[] a = UPCEANReader.m15427a(aVar);
        for (UPCEANReader yVar : this.f26145a) {
            try {
                Result a2 = yVar.mo15428a(i, aVar, a, map);
                boolean z2 = a2.m15256e() == BarcodeFormat.EAN_13 && a2.m15263a().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                if (collection != null && !collection.contains(BarcodeFormat.UPC_A)) {
                    z = false;
                    if (z2 || !z) {
                        return a2;
                    }
                    Result kVar = new Result(a2.m15263a().substring(1), a2.m15259b(), a2.m15257d(), BarcodeFormat.UPC_A);
                    kVar.m15261a(a2.m15255f());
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

    @Override // com.google.zxing.p253d.OneDReader, com.google.zxing.Reader
    /* renamed from: a */
    public void mo15043a() {
        for (UPCEANReader yVar : this.f26145a) {
            yVar.mo15043a();
        }
    }
}
