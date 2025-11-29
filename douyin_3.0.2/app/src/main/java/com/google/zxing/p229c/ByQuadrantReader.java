package com.google.zxing.p229c;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import java.util.Map;

/* renamed from: com.google.zxing.c.a */
/* loaded from: classes.dex */
public final class ByQuadrantReader implements Reader {

    /* renamed from: a */
    private final Reader f23727a;

    public ByQuadrantReader(Reader jVar) {
        this.f23727a = jVar;
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo12457a(BinaryBitmap bVar) throws NotFoundException, ChecksumException, FormatException {
        return mo12456a(bVar, null);
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo12456a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int a = bVar.m13338a() / 2;
        int b = bVar.m13335b() / 2;
        try {
            try {
                try {
                    try {
                        return this.f23727a.mo12456a(bVar.m13337a(0, 0, a, b), map);
                    } catch (NotFoundException unused) {
                        int i = a / 2;
                        int i2 = b / 2;
                        Result a2 = this.f23727a.mo12456a(bVar.m13337a(i, i2, a, b), map);
                        m13313a(a2.m12672d(), i, i2);
                        return a2;
                    }
                } catch (NotFoundException unused2) {
                    Result a3 = this.f23727a.mo12456a(bVar.m13337a(a, b, a, b), map);
                    m13313a(a3.m12672d(), a, b);
                    return a3;
                }
            } catch (NotFoundException unused3) {
                Result a4 = this.f23727a.mo12456a(bVar.m13337a(0, b, a, b), map);
                m13313a(a4.m12672d(), 0, b);
                return a4;
            }
        } catch (NotFoundException unused4) {
            Result a5 = this.f23727a.mo12456a(bVar.m13337a(a, 0, a, b), map);
            m13313a(a5.m12672d(), a, 0);
            return a5;
        }
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public void mo12458a() {
        this.f23727a.mo12458a();
    }

    /* renamed from: a */
    private static void m13313a(ResultPoint[] lVarArr, int i, int i2) {
        if (lVarArr != null) {
            for (int i3 = 0; i3 < lVarArr.length; i3++) {
                ResultPoint lVar = lVarArr[i3];
                lVarArr[i3] = new ResultPoint(lVar.m12668a() + i, lVar.m12664b() + i2);
            }
        }
    }
}
