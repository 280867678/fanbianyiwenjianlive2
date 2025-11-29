package com.google.zxing.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.b;
import com.google.zxing.common.a;
import com.google.zxing.k;
import java.util.Map;

/* compiled from: UPCAReader.java */
/* loaded from: classes2.dex */
public final class t extends y {
    private final y k = new i();

    @Override // com.google.zxing.s.y
    public k a(int i, a aVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        return a(this.k.a(i, aVar, iArr, map));
    }

    @Override // com.google.zxing.s.y
    BarcodeFormat b() {
        return BarcodeFormat.UPC_A;
    }

    @Override // com.google.zxing.s.y, com.google.zxing.s.r
    public k a(int i, a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        return a(this.k.a(i, aVar, map));
    }

    @Override // com.google.zxing.s.r, com.google.zxing.j
    public k a(b bVar) throws NotFoundException, FormatException {
        return a(this.k.a(bVar));
    }

    @Override // com.google.zxing.s.r, com.google.zxing.j
    public k a(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        return a(this.k.a(bVar, map));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.zxing.s.y
    public int a(a aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        return this.k.a(aVar, iArr, sb);
    }

    private static k a(k kVar) throws FormatException {
        String f = kVar.f();
        if (f.charAt(0) == '0') {
            k kVar2 = new k(f.substring(1), null, kVar.e(), BarcodeFormat.UPC_A);
            if (kVar.d() != null) {
                kVar2.a(kVar.d());
            }
            return kVar2;
        }
        throw FormatException.getFormatInstance();
    }
}
