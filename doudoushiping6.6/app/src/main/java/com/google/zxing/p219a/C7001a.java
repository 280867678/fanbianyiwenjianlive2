package com.google.zxing.p219a;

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
import com.google.zxing.common.C7061b;
import com.google.zxing.common.C7063d;
import com.google.zxing.p219a.p220a.C7004c;
import java.util.Map;

/* renamed from: com.google.zxing.a.a */
/* loaded from: classes4.dex */
public final class C7001a implements AbstractC7106j {

    /* renamed from: a */
    private static final C7108l[] f23008a = new C7108l[0];

    /* renamed from: b */
    private static final int f23009b = 30;

    /* renamed from: c */
    private static final int f23010c = 33;

    /* renamed from: d */
    private final C7004c f23011d = new C7004c();

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public void mo46150a() {
    }

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public C7107k mo46149a(C7019b bVar) throws NotFoundException, ChecksumException, FormatException {
        return mo46148a(bVar, null);
    }

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public C7107k mo46148a(C7019b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        C7063d a = this.f23011d.m47085a(m47097a(bVar.m46999c()), map);
        C7107k kVar = new C7107k(a.m46762c(), a.m46768a(), f23008a, BarcodeFormat.MAXICODE);
        String e = a.m46760e();
        if (e != null) {
            kVar.m46554a(ResultMetadataType.ERROR_CORRECTION_LEVEL, e);
        }
        return kVar;
    }

    /* renamed from: a */
    private static C7061b m47097a(C7061b bVar) throws NotFoundException {
        int[] c = bVar.m46782c();
        if (c != null) {
            int i = c[0];
            int i2 = c[1];
            int i3 = c[2];
            int i4 = c[3];
            C7061b bVar2 = new C7061b(30, 33);
            for (int i5 = 0; i5 < 33; i5++) {
                int i6 = (((i5 * i4) + (i4 / 2)) / 33) + i2;
                for (int i7 = 0; i7 < 30; i7++) {
                    if (bVar.m46793a(((((i7 * i3) + (i3 / 2)) + (((i5 & 1) * i3) / 2)) / 30) + i, i6)) {
                        bVar2.m46785b(i7, i5);
                    }
                }
            }
            return bVar2;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
