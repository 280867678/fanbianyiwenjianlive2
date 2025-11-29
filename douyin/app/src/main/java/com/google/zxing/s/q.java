package com.google.zxing.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.common.a;
import com.google.zxing.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* compiled from: MultiFormatUPCEANReader.java */
/* loaded from: classes2.dex */
public final class q extends r {

    /* renamed from: a  reason: collision with root package name */
    private final y[] f7632a;

    public q(Map<DecodeHintType, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13)) {
                arrayList.add(new i());
            } else if (collection.contains(BarcodeFormat.UPC_A)) {
                arrayList.add(new t());
            }
            if (collection.contains(BarcodeFormat.EAN_8)) {
                arrayList.add(new k());
            }
            if (collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new a0());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new i());
            arrayList.add(new k());
            arrayList.add(new a0());
        }
        this.f7632a = (y[]) arrayList.toArray(new y[arrayList.size()]);
    }

    @Override // com.google.zxing.s.r
    public k a(int i, a aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z;
        int[] a2 = y.a(aVar);
        for (y yVar : this.f7632a) {
            try {
                k a3 = yVar.a(i, aVar, a2, map);
                boolean z2 = a3.a() == BarcodeFormat.EAN_13 && a3.f().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                if (collection != null && !collection.contains(BarcodeFormat.UPC_A)) {
                    z = false;
                    if (z2 || !z) {
                        return a3;
                    }
                    k kVar = new k(a3.f().substring(1), a3.c(), a3.e(), BarcodeFormat.UPC_A);
                    kVar.a(a3.d());
                    return kVar;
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

    @Override // com.google.zxing.s.r, com.google.zxing.j
    public void a() {
        for (y yVar : this.f7632a) {
            yVar.a();
        }
    }
}
