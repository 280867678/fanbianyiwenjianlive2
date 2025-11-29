package com.google.zxing.p249c;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.zxing.c.b */
/* loaded from: classes2.dex */
public final class GenericMultipleBarcodeReader implements MultipleBarcodeReader {

    /* renamed from: a */
    private static final int f25762a = 100;

    /* renamed from: b */
    private static final int f25763b = 4;

    /* renamed from: c */
    private final Reader f25764c;

    public GenericMultipleBarcodeReader(Reader jVar) {
        this.f25764c = jVar;
    }

    @Override // com.google.zxing.p249c.MultipleBarcodeReader
    /* renamed from: a_ */
    public Result[] mo15122a_(BinaryBitmap bVar) throws NotFoundException {
        return mo15121a_(bVar, null);
    }

    @Override // com.google.zxing.p249c.MultipleBarcodeReader
    /* renamed from: a_ */
    public Result[] mo15121a_(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        ArrayList arrayList = new ArrayList();
        m15891a(bVar, map, arrayList, 0, 0, 0);
        if (!arrayList.isEmpty()) {
            return (Result[]) arrayList.toArray(new Result[arrayList.size()]);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private void m15891a(BinaryBitmap bVar, Map<DecodeHintType, ?> map, List<Result> list, int i, int i2, int i3) {
        boolean z;
        int i4;
        int i5;
        float f;
        if (i3 <= 4) {
            try {
                Result a = this.f25764c.mo15041a(bVar, map);
                Iterator<Result> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().m15263a().equals(a.m15263a())) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    list.add(m15890a(a, i, i2));
                }
                ResultPoint[] d = a.m15257d();
                if (!(d == null || d.length == 0)) {
                    int a2 = bVar.m15923a();
                    int b = bVar.m15920b();
                    float f2 = a2;
                    float f3 = b;
                    float f4 = 0.0f;
                    float f5 = 0.0f;
                    for (ResultPoint lVar : d) {
                        if (lVar != null) {
                            float a3 = lVar.m15253a();
                            float b2 = lVar.m15249b();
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
                        m15891a(bVar.m15922a(0, 0, (int) f2, b), map, list, i, i2, i3 + 1);
                    } else {
                        f = f3;
                        i5 = b;
                        i4 = a2;
                    }
                    if (f > 100.0f) {
                        m15891a(bVar.m15922a(0, 0, i4, (int) f), map, list, i, i2, i3 + 1);
                    }
                    if (f4 < i4 - 100) {
                        int i6 = (int) f4;
                        m15891a(bVar.m15922a(i6, 0, i4 - i6, i5), map, list, i + i6, i2, i3 + 1);
                    }
                    if (f5 < i5 - 100) {
                        int i7 = (int) f5;
                        m15891a(bVar.m15922a(0, i7, i4, i5 - i7), map, list, i, i2 + i7, i3 + 1);
                    }
                }
            } catch (ReaderException unused) {
            }
        }
    }

    /* renamed from: a */
    private static Result m15890a(Result kVar, int i, int i2) {
        ResultPoint[] d = kVar.m15257d();
        if (d == null) {
            return kVar;
        }
        ResultPoint[] lVarArr = new ResultPoint[d.length];
        for (int i3 = 0; i3 < d.length; i3++) {
            ResultPoint lVar = d[i3];
            if (lVar != null) {
                lVarArr[i3] = new ResultPoint(lVar.m15253a() + i, lVar.m15249b() + i2);
            }
        }
        Result kVar2 = new Result(kVar.m15263a(), kVar.m15259b(), kVar.m15258c(), lVarArr, kVar.m15256e(), kVar.m15254g());
        kVar2.m15261a(kVar.m15255f());
        return kVar2;
    }
}
