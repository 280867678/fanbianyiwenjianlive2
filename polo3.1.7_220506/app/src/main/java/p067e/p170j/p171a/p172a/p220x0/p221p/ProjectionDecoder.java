package p067e.p170j.p171a.p172a.p220x0.p221p;

import android.support.annotation.Nullable;
import java.util.ArrayList;
import java.util.zip.Inflater;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableBitArray;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p220x0.p221p.Projection;

/* renamed from: e.j.a.a.x0.p.e */
/* loaded from: classes.dex */
public final class ProjectionDecoder {

    /* renamed from: a */
    public static final int f16595a = C4643i0.m6238b("ytmp");

    /* renamed from: b */
    public static final int f16596b = C4643i0.m6238b("mshp");

    /* renamed from: c */
    public static final int f16597c = C4643i0.m6238b("raw ");

    /* renamed from: d */
    public static final int f16598d = C4643i0.m6238b("dfl8");

    /* renamed from: e */
    public static final int f16599e = C4643i0.m6238b("mesh");

    /* renamed from: f */
    public static final int f16600f = C4643i0.m6238b("proj");

    /* renamed from: a */
    public static int m5961a(int i) {
        return (-(i & 1)) ^ (i >> 1);
    }

    @Nullable
    /* renamed from: a */
    public static Projection m5959a(byte[] bArr, int i) {
        ArrayList<Projection.C4665a> arrayList;
        ParsableByteArray vVar = new ParsableByteArray(bArr);
        try {
            arrayList = m5960a(vVar) ? m5956d(vVar) : m5957c(vVar);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayList = null;
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        if (size == 1) {
            return new Projection(arrayList.get(0), i);
        }
        if (size != 2) {
            return null;
        }
        return new Projection(arrayList.get(0), arrayList.get(1), i);
    }

    @Nullable
    /* renamed from: b */
    public static Projection.C4665a m5958b(ParsableByteArray vVar) {
        int i = vVar.m6110i();
        if (i > 10000) {
            return null;
        }
        float[] fArr = new float[i];
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = vVar.m6111h();
        }
        int i3 = vVar.m6110i();
        if (i3 > 32000) {
            return null;
        }
        double d = 2.0d;
        double log = Math.log(2.0d);
        double d2 = i;
        Double.isNaN(d2);
        int ceil = (int) Math.ceil(Math.log(d2 * 2.0d) / log);
        ParsableBitArray uVar = new ParsableBitArray(vVar.f16474a);
        int i4 = 8;
        uVar.m6141b(vVar.m6120c() * 8);
        float[] fArr2 = new float[i3 * 5];
        int i5 = 5;
        int[] iArr = new int[5];
        int i6 = 0;
        int i7 = 0;
        while (i6 < i3) {
            int i8 = 0;
            while (i8 < i5) {
                int a = iArr[i8] + m5961a(uVar.m6148a(ceil));
                if (a >= i || a < 0) {
                    return null;
                }
                i7++;
                fArr2[i7] = fArr[a];
                iArr[i8] = a;
                i8++;
                i5 = 5;
            }
            i6++;
            i5 = 5;
        }
        uVar.m6141b((uVar.m6135e() + 7) & (-8));
        int i9 = 32;
        int a2 = uVar.m6148a(32);
        Projection.C4666b[] bVarArr = new Projection.C4666b[a2];
        int i10 = 0;
        while (i10 < a2) {
            int a3 = uVar.m6148a(i4);
            int a4 = uVar.m6148a(i4);
            int a5 = uVar.m6148a(i9);
            if (a5 > 128000) {
                return null;
            }
            double d3 = i3;
            Double.isNaN(d3);
            int ceil2 = (int) Math.ceil(Math.log(d3 * d) / log);
            float[] fArr3 = new float[a5 * 3];
            float[] fArr4 = new float[a5 * 2];
            int i11 = 0;
            for (int i12 = 0; i12 < a5; i12++) {
                i11 += m5961a(uVar.m6148a(ceil2));
                if (i11 < 0 || i11 >= i3) {
                    return null;
                }
                int i13 = i12 * 3;
                int i14 = i11 * 5;
                fArr3[i13] = fArr2[i14];
                fArr3[i13 + 1] = fArr2[i14 + 1];
                fArr3[i13 + 2] = fArr2[i14 + 2];
                int i15 = i12 * 2;
                fArr4[i15] = fArr2[i14 + 3];
                fArr4[i15 + 1] = fArr2[i14 + 4];
            }
            bVarArr[i10] = new Projection.C4666b(a3, fArr3, fArr4, a4);
            i10++;
            i9 = 32;
            d = 2.0d;
            i4 = 8;
        }
        return new Projection.C4665a(bVarArr);
    }

    @Nullable
    /* renamed from: c */
    public static ArrayList<Projection.C4665a> m5957c(ParsableByteArray vVar) {
        if (vVar.m6098u() != 0) {
            return null;
        }
        vVar.m6113f(7);
        int i = vVar.m6110i();
        if (i == f16598d) {
            ParsableByteArray vVar2 = new ParsableByteArray();
            Inflater inflater = new Inflater(true);
            try {
                if (!C4643i0.m6267a(vVar, vVar2, inflater)) {
                    return null;
                }
                inflater.end();
                vVar = vVar2;
            } finally {
                inflater.end();
            }
        } else if (i != f16597c) {
            return null;
        }
        return m5955e(vVar);
    }

    @Nullable
    /* renamed from: d */
    public static ArrayList<Projection.C4665a> m5956d(ParsableByteArray vVar) {
        int i;
        vVar.m6113f(8);
        int c = vVar.m6120c();
        int d = vVar.m6118d();
        while (c < d && (i = vVar.m6110i() + c) > c && i <= d) {
            int i2 = vVar.m6110i();
            if (i2 == f16595a || i2 == f16596b) {
                vVar.m6117d(i);
                return m5957c(vVar);
            }
            vVar.m6115e(i);
            c = i;
        }
        return null;
    }

    @Nullable
    /* renamed from: e */
    public static ArrayList<Projection.C4665a> m5955e(ParsableByteArray vVar) {
        ArrayList<Projection.C4665a> arrayList = new ArrayList<>();
        int c = vVar.m6120c();
        int d = vVar.m6118d();
        while (c < d) {
            int i = vVar.m6110i() + c;
            if (i <= c || i > d) {
                return null;
            }
            if (vVar.m6110i() == f16599e) {
                Projection.C4665a b = m5958b(vVar);
                if (b == null) {
                    return null;
                }
                arrayList.add(b);
            }
            vVar.m6115e(i);
            c = i;
        }
        return arrayList;
    }

    /* renamed from: a */
    public static boolean m5960a(ParsableByteArray vVar) {
        vVar.m6113f(4);
        int i = vVar.m6110i();
        vVar.m6115e(0);
        return i == f16600f;
    }
}
