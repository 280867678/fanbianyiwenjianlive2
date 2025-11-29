package com.google.zxing.r;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.j;
import com.google.zxing.k;
import com.google.zxing.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: GenericMultipleBarcodeReader.java */
/* loaded from: classes2.dex */
public final class b implements c {

    /* renamed from: b  reason: collision with root package name */
    private static final int f7541b = 100;

    /* renamed from: c  reason: collision with root package name */
    private static final int f7542c = 4;

    /* renamed from: a  reason: collision with root package name */
    private final j f7543a;

    public b(j jVar) {
        this.f7543a = jVar;
    }

    private void a(com.google.zxing.b bVar, Map<DecodeHintType, ?> map, List<k> list, int i, int i2, int i3) {
        boolean z;
        int i4;
        int i5;
        float f;
        if (i3 <= 4) {
            try {
                k a2 = this.f7543a.a(bVar, map);
                Iterator<k> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().f().equals(a2.f())) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    list.add(a(a2, i, i2));
                }
                l[] e = a2.e();
                if (!(e == null || e.length == 0)) {
                    int c2 = bVar.c();
                    int b2 = bVar.b();
                    float f2 = c2;
                    float f3 = b2;
                    float f4 = 0.0f;
                    float f5 = 0.0f;
                    for (l lVar : e) {
                        if (lVar != null) {
                            float a3 = lVar.a();
                            float b3 = lVar.b();
                            if (a3 < f2) {
                                f2 = a3;
                            }
                            if (b3 < f3) {
                                f3 = b3;
                            }
                            if (a3 > f4) {
                                f4 = a3;
                            }
                            if (b3 > f5) {
                                f5 = b3;
                            }
                        }
                    }
                    if (f2 > 100.0f) {
                        f = f3;
                        i5 = b2;
                        i4 = c2;
                        a(bVar.a(0, 0, (int) f2, b2), map, list, i, i2, i3 + 1);
                    } else {
                        f = f3;
                        i5 = b2;
                        i4 = c2;
                    }
                    if (f > 100.0f) {
                        a(bVar.a(0, 0, i4, (int) f), map, list, i, i2, i3 + 1);
                    }
                    if (f4 < i4 - 100) {
                        int i6 = (int) f4;
                        a(bVar.a(i6, 0, i4 - i6, i5), map, list, i + i6, i2, i3 + 1);
                    }
                    if (f5 < i5 - 100) {
                        int i7 = (int) f5;
                        a(bVar.a(0, i7, i4, i5 - i7), map, list, i, i2 + i7, i3 + 1);
                    }
                }
            } catch (ReaderException unused) {
            }
        }
    }

    @Override // com.google.zxing.r.c
    public k[] b(com.google.zxing.b bVar) throws NotFoundException {
        return b(bVar, null);
    }

    @Override // com.google.zxing.r.c
    public k[] b(com.google.zxing.b bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        ArrayList arrayList = new ArrayList();
        a(bVar, map, arrayList, 0, 0, 0);
        if (!arrayList.isEmpty()) {
            return (k[]) arrayList.toArray(new k[arrayList.size()]);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static k a(k kVar, int i, int i2) {
        l[] e = kVar.e();
        if (e == null) {
            return kVar;
        }
        l[] lVarArr = new l[e.length];
        for (int i3 = 0; i3 < e.length; i3++) {
            l lVar = e[i3];
            if (lVar != null) {
                lVarArr[i3] = new l(lVar.a() + i, lVar.b() + i2);
            }
        }
        k kVar2 = new k(kVar.f(), kVar.c(), kVar.b(), lVarArr, kVar.a(), kVar.g());
        kVar2.a(kVar.d());
        return kVar2;
    }
}
