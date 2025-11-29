package com.google.zxing.multi;

import com.google.zxing.AbstractC7106j;
import com.google.zxing.C7019b;
import com.google.zxing.C7107k;
import com.google.zxing.C7108l;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.Map;

/* renamed from: com.google.zxing.multi.a */
/* loaded from: classes4.dex */
public final class C7110a implements AbstractC7106j {

    /* renamed from: a */
    private final AbstractC7106j f23394a;

    public C7110a(AbstractC7106j jVar) {
        this.f23394a = jVar;
    }

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public C7107k mo46149a(C7019b bVar) throws NotFoundException, ChecksumException, FormatException {
        return mo46148a(bVar, null);
    }

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public C7107k mo46148a(C7019b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int a = bVar.m47003a() / 2;
        int b = bVar.m47000b() / 2;
        try {
            try {
                try {
                    try {
                        return this.f23394a.mo46148a(bVar.m47002a(0, 0, a, b), map);
                    } catch (NotFoundException unused) {
                        int i = a / 2;
                        int i2 = b / 2;
                        C7107k a2 = this.f23394a.mo46148a(bVar.m47002a(i, i2, a, b), map);
                        m46540a(a2.m46549d(), i, i2);
                        return a2;
                    }
                } catch (NotFoundException unused2) {
                    C7107k a3 = this.f23394a.mo46148a(bVar.m47002a(a, b, a, b), map);
                    m46540a(a3.m46549d(), a, b);
                    return a3;
                }
            } catch (NotFoundException unused3) {
                C7107k a4 = this.f23394a.mo46148a(bVar.m47002a(0, b, a, b), map);
                m46540a(a4.m46549d(), 0, b);
                return a4;
            }
        } catch (NotFoundException unused4) {
            C7107k a5 = this.f23394a.mo46148a(bVar.m47002a(a, 0, a, b), map);
            m46540a(a5.m46549d(), a, 0);
            return a5;
        }
    }

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public void mo46150a() {
        this.f23394a.mo46150a();
    }

    /* renamed from: a */
    private static void m46540a(C7108l[] lVarArr, int i, int i2) {
        if (lVarArr != null) {
            for (int i3 = 0; i3 < lVarArr.length; i3++) {
                C7108l lVar = lVarArr[i3];
                if (lVar != null) {
                    lVarArr[i3] = new C7108l(lVar.m46545a() + i, lVar.m46541b() + i2);
                }
            }
        }
    }
}
