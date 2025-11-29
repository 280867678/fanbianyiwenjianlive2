package com.google.zxing.multi;

import com.google.zxing.AbstractC7106j;
import com.google.zxing.C7019b;
import com.google.zxing.C7107k;
import com.google.zxing.C7108l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.zxing.multi.b */
/* loaded from: classes4.dex */
public final class C7111b implements AbstractC7112c {

    /* renamed from: a */
    static final C7107k[] f23395a = new C7107k[0];

    /* renamed from: b */
    private static final int f23396b = 100;

    /* renamed from: c */
    private static final int f23397c = 4;

    /* renamed from: d */
    private final AbstractC7106j f23398d;

    public C7111b(AbstractC7106j jVar) {
        this.f23398d = jVar;
    }

    @Override // com.google.zxing.multi.AbstractC7112c
    /* renamed from: a_ */
    public C7107k[] mo46339a_(C7019b bVar) throws NotFoundException {
        return mo46338a_(bVar, null);
    }

    @Override // com.google.zxing.multi.AbstractC7112c
    /* renamed from: a_ */
    public C7107k[] mo46338a_(C7019b bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        ArrayList arrayList = new ArrayList();
        m46539a(bVar, map, arrayList, 0, 0, 0);
        if (!arrayList.isEmpty()) {
            return (C7107k[]) arrayList.toArray(f23395a);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private void m46539a(C7019b bVar, Map<DecodeHintType, ?> map, List<C7107k> list, int i, int i2, int i3) {
        boolean z;
        int i4;
        int i5;
        float f;
        if (i3 <= 4) {
            try {
                C7107k a = this.f23398d.mo46148a(bVar, map);
                Iterator<C7107k> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (it2.next().m46555a().equals(a.m46555a())) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    list.add(m46538a(a, i, i2));
                }
                C7108l[] d = a.m46549d();
                if (!(d == null || d.length == 0)) {
                    int a2 = bVar.m47003a();
                    int b = bVar.m47000b();
                    float f2 = a2;
                    float f3 = b;
                    float f4 = 0.0f;
                    float f5 = 0.0f;
                    for (C7108l lVar : d) {
                        if (lVar != null) {
                            float a3 = lVar.m46545a();
                            float b2 = lVar.m46541b();
                            if (a3 < f2) {
                                f2 = a3;
                            }
                            if (b2 < f3) {
                                f3 = b2;
                            }
                            if (a3 > f4) {
                                f4 = a3;
                            }
                            if (b2 > f5) {
                                f5 = b2;
                            }
                        }
                    }
                    if (f2 > 100.0f) {
                        f = f3;
                        i5 = b;
                        i4 = a2;
                        m46539a(bVar.m47002a(0, 0, (int) f2, b), map, list, i, i2, i3 + 1);
                    } else {
                        f = f3;
                        i5 = b;
                        i4 = a2;
                    }
                    if (f > 100.0f) {
                        m46539a(bVar.m47002a(0, 0, i4, (int) f), map, list, i, i2, i3 + 1);
                    }
                    if (f4 < i4 - 100) {
                        int i6 = (int) f4;
                        m46539a(bVar.m47002a(i6, 0, i4 - i6, i5), map, list, i + i6, i2, i3 + 1);
                    }
                    if (f5 < i5 - 100) {
                        int i7 = (int) f5;
                        m46539a(bVar.m47002a(0, i7, i4, i5 - i7), map, list, i, i2 + i7, i3 + 1);
                    }
                }
            } catch (ReaderException unused) {
            }
        }
    }

    /* renamed from: a */
    private static C7107k m46538a(C7107k kVar, int i, int i2) {
        C7108l[] d = kVar.m46549d();
        if (d == null) {
            return kVar;
        }
        C7108l[] lVarArr = new C7108l[d.length];
        for (int i3 = 0; i3 < d.length; i3++) {
            C7108l lVar = d[i3];
            if (lVar != null) {
                lVarArr[i3] = new C7108l(lVar.m46545a() + i, lVar.m46541b() + i2);
            }
        }
        C7107k kVar2 = new C7107k(kVar.m46555a(), kVar.m46551b(), kVar.m46550c(), lVarArr, kVar.m46548e(), kVar.m46546g());
        kVar2.m46553a(kVar.m46547f());
        return kVar2;
    }
}
