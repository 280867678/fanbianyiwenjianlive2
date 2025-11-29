package com.google.zxing.r;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.b;
import com.google.zxing.j;
import com.google.zxing.k;
import com.google.zxing.l;
import java.util.Map;

/* compiled from: ByQuadrantReader.java */
/* loaded from: classes2.dex */
public final class a implements j {

    /* renamed from: a  reason: collision with root package name */
    private final j f7540a;

    public a(j jVar) {
        this.f7540a = jVar;
    }

    @Override // com.google.zxing.j
    public k a(b bVar) throws NotFoundException, ChecksumException, FormatException {
        return a(bVar, null);
    }

    @Override // com.google.zxing.j
    public k a(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int c2 = bVar.c() / 2;
        int b2 = bVar.b() / 2;
        try {
            try {
                try {
                    try {
                        return this.f7540a.a(bVar.a(0, 0, c2, b2), map);
                    } catch (NotFoundException unused) {
                        int i = c2 / 2;
                        int i2 = b2 / 2;
                        k a2 = this.f7540a.a(bVar.a(i, i2, c2, b2), map);
                        a(a2.e(), i, i2);
                        return a2;
                    }
                } catch (NotFoundException unused2) {
                    k a3 = this.f7540a.a(bVar.a(c2, b2, c2, b2), map);
                    a(a3.e(), c2, b2);
                    return a3;
                }
            } catch (NotFoundException unused3) {
                k a4 = this.f7540a.a(bVar.a(0, b2, c2, b2), map);
                a(a4.e(), 0, b2);
                return a4;
            }
        } catch (NotFoundException unused4) {
            k a5 = this.f7540a.a(bVar.a(c2, 0, c2, b2), map);
            a(a5.e(), c2, 0);
            return a5;
        }
    }

    @Override // com.google.zxing.j
    public void a() {
        this.f7540a.a();
    }

    private static void a(l[] lVarArr, int i, int i2) {
        if (lVarArr != null) {
            for (int i3 = 0; i3 < lVarArr.length; i3++) {
                l lVar = lVarArr[i3];
                lVarArr[i3] = new l(lVar.a() + i, lVar.b() + i2);
            }
        }
    }
}
