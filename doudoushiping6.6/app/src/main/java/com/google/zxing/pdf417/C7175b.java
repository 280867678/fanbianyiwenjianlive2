package com.google.zxing.pdf417;

import com.google.zxing.AbstractC7106j;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7019b;
import com.google.zxing.C7107k;
import com.google.zxing.C7108l;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.common.C7063d;
import com.google.zxing.multi.AbstractC7112c;
import com.google.zxing.pdf417.decoder.C7190i;
import com.google.zxing.pdf417.p225a.C7173a;
import com.google.zxing.pdf417.p225a.C7174b;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: com.google.zxing.pdf417.b */
/* loaded from: classes4.dex */
public final class C7175b implements AbstractC7106j, AbstractC7112c {

    /* renamed from: a */
    private static final C7107k[] f23631a = new C7107k[0];

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public void mo46150a() {
    }

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public C7107k mo46149a(C7019b bVar) throws NotFoundException, FormatException, ChecksumException {
        return mo46148a(bVar, (Map<DecodeHintType, ?>) null);
    }

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public C7107k mo46148a(C7019b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        C7107k[] a = m46342a(bVar, map, false);
        if (a.length != 0 && a[0] != null) {
            return a[0];
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.multi.AbstractC7112c
    /* renamed from: a_ */
    public C7107k[] mo46339a_(C7019b bVar) throws NotFoundException {
        return mo46338a_(bVar, null);
    }

    @Override // com.google.zxing.multi.AbstractC7112c
    /* renamed from: a_ */
    public C7107k[] mo46338a_(C7019b bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        try {
            return m46342a(bVar, map, true);
        } catch (ChecksumException | FormatException unused) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    /* renamed from: a */
    private static C7107k[] m46342a(C7019b bVar, Map<DecodeHintType, ?> map, boolean z) throws NotFoundException, FormatException, ChecksumException {
        ArrayList arrayList = new ArrayList();
        C7174b a = C7173a.m46351a(bVar, map, z);
        for (C7108l[] lVarArr : a.m46343b()) {
            C7063d a2 = C7190i.m46210a(a.m46344a(), lVarArr[4], lVarArr[5], lVarArr[6], lVarArr[7], m46336b(lVarArr), m46340a(lVarArr));
            C7107k kVar = new C7107k(a2.m46762c(), a2.m46768a(), lVarArr, BarcodeFormat.PDF_417);
            kVar.m46554a(ResultMetadataType.ERROR_CORRECTION_LEVEL, a2.m46760e());
            C7176c cVar = (C7176c) a2.m46757h();
            if (cVar != null) {
                kVar.m46554a(ResultMetadataType.PDF417_EXTRA_METADATA, cVar);
            }
            arrayList.add(kVar);
        }
        return (C7107k[]) arrayList.toArray(f23631a);
    }

    /* renamed from: a */
    private static int m46341a(C7108l lVar, C7108l lVar2) {
        if (lVar == null || lVar2 == null) {
            return 0;
        }
        return (int) Math.abs(lVar.m46545a() - lVar2.m46545a());
    }

    /* renamed from: b */
    private static int m46337b(C7108l lVar, C7108l lVar2) {
        if (lVar == null || lVar2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(lVar.m46545a() - lVar2.m46545a());
    }

    /* renamed from: a */
    private static int m46340a(C7108l[] lVarArr) {
        return Math.max(Math.max(m46341a(lVarArr[0], lVarArr[4]), (m46341a(lVarArr[6], lVarArr[2]) * 17) / 18), Math.max(m46341a(lVarArr[1], lVarArr[5]), (m46341a(lVarArr[7], lVarArr[3]) * 17) / 18));
    }

    /* renamed from: b */
    private static int m46336b(C7108l[] lVarArr) {
        return Math.min(Math.min(m46337b(lVarArr[0], lVarArr[4]), (m46337b(lVarArr[6], lVarArr[2]) * 17) / 18), Math.min(m46337b(lVarArr[1], lVarArr[5]), (m46337b(lVarArr[7], lVarArr[3]) * 17) / 18));
    }
}
