package com.google.zxing.p249c;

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
/* loaded from: classes2.dex */
public final class ByQuadrantReader implements Reader {

    /* renamed from: a */
    private final Reader f25753a;

    public ByQuadrantReader(Reader jVar) {
        this.f25753a = jVar;
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo15042a(BinaryBitmap bVar) throws NotFoundException, ChecksumException, FormatException {
        return mo15041a(bVar, null);
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo15041a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int a = bVar.m15923a() / 2;
        int b = bVar.m15920b() / 2;
        try {
            try {
                try {
                    try {
                        return this.f25753a.mo15041a(bVar.m15922a(0, 0, a, b), map);
                    } catch (NotFoundException unused) {
                        int i = a / 2;
                        int i2 = b / 2;
                        Result a2 = this.f25753a.mo15041a(bVar.m15922a(i, i2, a, b), map);
                        m15898a(a2.m15257d(), i, i2);
                        return a2;
                    }
                } catch (NotFoundException unused2) {
                    Result a3 = this.f25753a.mo15041a(bVar.m15922a(a, b, a, b), map);
                    m15898a(a3.m15257d(), a, b);
                    return a3;
                }
            } catch (NotFoundException unused3) {
                Result a4 = this.f25753a.mo15041a(bVar.m15922a(0, b, a, b), map);
                m15898a(a4.m15257d(), 0, b);
                return a4;
            }
        } catch (NotFoundException unused4) {
            Result a5 = this.f25753a.mo15041a(bVar.m15922a(a, 0, a, b), map);
            m15898a(a5.m15257d(), a, 0);
            return a5;
        }
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public void mo15043a() {
        this.f25753a.mo15043a();
    }

    /* renamed from: a */
    private static void m15898a(ResultPoint[] lVarArr, int i, int i2) {
        if (lVarArr != null) {
            for (int i3 = 0; i3 < lVarArr.length; i3++) {
                ResultPoint lVar = lVarArr[i3];
                lVarArr[i3] = new ResultPoint(lVar.m15253a() + i, lVar.m15249b() + i2);
            }
        }
    }
}
