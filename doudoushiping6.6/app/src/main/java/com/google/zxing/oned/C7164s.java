package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7019b;
import com.google.zxing.C7107k;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7057a;
import java.util.Map;

/* renamed from: com.google.zxing.oned.s */
/* loaded from: classes4.dex */
public final class C7164s extends AbstractC7169x {

    /* renamed from: a */
    private final AbstractC7169x f23585a = new C7125h();

    @Override // com.google.zxing.oned.AbstractC7169x
    /* renamed from: a */
    public C7107k mo46368a(int i, C7057a aVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        return m46380a(this.f23585a.mo46368a(i, aVar, iArr, map));
    }

    @Override // com.google.zxing.oned.AbstractC7169x, com.google.zxing.oned.AbstractC7134q
    /* renamed from: a */
    public C7107k mo46369a(int i, C7057a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        return m46380a(this.f23585a.mo46369a(i, aVar, map));
    }

    @Override // com.google.zxing.oned.AbstractC7134q, com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public C7107k mo46149a(C7019b bVar) throws NotFoundException, FormatException {
        return m46380a(this.f23585a.mo46149a(bVar));
    }

    @Override // com.google.zxing.oned.AbstractC7134q, com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public C7107k mo46148a(C7019b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        return m46380a(this.f23585a.mo46148a(bVar, map));
    }

    @Override // com.google.zxing.oned.AbstractC7169x
    /* renamed from: b */
    BarcodeFormat mo46356b() {
        return BarcodeFormat.UPC_A;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.zxing.oned.AbstractC7169x
    /* renamed from: a */
    public int mo46359a(C7057a aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        return this.f23585a.mo46359a(aVar, iArr, sb);
    }

    /* renamed from: a */
    private static C7107k m46380a(C7107k kVar) throws FormatException {
        String a = kVar.m46555a();
        if (a.charAt(0) == '0') {
            C7107k kVar2 = new C7107k(a.substring(1), null, kVar.m46549d(), BarcodeFormat.UPC_A);
            if (kVar.m46547f() != null) {
                kVar2.m46553a(kVar.m46547f());
            }
            return kVar2;
        }
        throw FormatException.getFormatInstance();
    }
}
