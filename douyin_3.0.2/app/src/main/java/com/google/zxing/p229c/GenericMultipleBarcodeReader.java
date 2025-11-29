package com.google.zxing.p229c;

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
/* loaded from: classes.dex */
public final class GenericMultipleBarcodeReader implements MultipleBarcodeReader {

    /* renamed from: a */
    private static final int f23736a = 100;

    /* renamed from: b */
    private static final int f23737b = 4;

    /* renamed from: c */
    private final Reader f23738c;

    public GenericMultipleBarcodeReader(Reader jVar) {
        this.f23738c = jVar;
    }

    @Override // com.google.zxing.p229c.MultipleBarcodeReader
    /* renamed from: a_ */
    public Result[] mo12537a_(BinaryBitmap bVar) throws NotFoundException {
        return mo12536a_(bVar, null);
    }

    @Override // com.google.zxing.p229c.MultipleBarcodeReader
    /* renamed from: a_ */
    public Result[] mo12536a_(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        ArrayList arrayList = new ArrayList();
        m13306a(bVar, map, arrayList, 0, 0, 0);
        if (!arrayList.isEmpty()) {
            return (Result[]) arrayList.toArray(new Result[arrayList.size()]);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private void m13306a(BinaryBitmap bVar, Map<DecodeHintType, ?> map, List<Result> list, int i, int i2, int i3) {
        boolean z;
        int i4;
        int i5;
        float f;
        if (i3 <= 4) {
            try {
                Result a = this.f23738c.mo12456a(bVar, map);
                Iterator<Result> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().m12678a().equals(a.m12678a())) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    list.add(m13305a(a, i, i2));
                }
                ResultPoint[] d = a.m12672d();
                if (!(d == null || d.length == 0)) {
                    int a2 = bVar.m13338a();
                    int b = bVar.m13335b();
                    float f2 = a2;
                    float f3 = b;
                    float f4 = 0.0f;
                    float f5 = 0.0f;
                    for (ResultPoint lVar : d) {
                        if (lVar != null) {
                            float a3 = lVar.m12668a();
                            float b2 = lVar.m12664b();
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
                        m13306a(bVar.m13337a(0, 0, (int) f2, b), map, list, i, i2, i3 + 1);
                    } else {
                        f = f3;
                        i5 = b;
                        i4 = a2;
                    }
                    if (f > 100.0f) {
                        m13306a(bVar.m13337a(0, 0, i4, (int) f), map, list, i, i2, i3 + 1);
                    }
                    if (f4 < i4 - 100) {
                        int i6 = (int) f4;
                        m13306a(bVar.m13337a(i6, 0, i4 - i6, i5), map, list, i + i6, i2, i3 + 1);
                    }
                    if (f5 < i5 - 100) {
                        int i7 = (int) f5;
                        m13306a(bVar.m13337a(0, i7, i4, i5 - i7), map, list, i, i2 + i7, i3 + 1);
                    }
                }
            } catch (ReaderException unused) {
            }
        }
    }

    /* renamed from: a */
    private static Result m13305a(Result kVar, int i, int i2) {
        ResultPoint[] d = kVar.m12672d();
        if (d == null) {
            return kVar;
        }
        ResultPoint[] lVarArr = new ResultPoint[d.length];
        for (int i3 = 0; i3 < d.length; i3++) {
            ResultPoint lVar = d[i3];
            if (lVar != null) {
                lVarArr[i3] = new ResultPoint(lVar.m12668a() + i, lVar.m12664b() + i2);
            }
        }
        Result kVar2 = new Result(kVar.m12678a(), kVar.m12674b(), kVar.m12673c(), lVarArr, kVar.m12671e(), kVar.m12669g());
        kVar2.m12676a(kVar.m12670f());
        return kVar2;
    }
}
