package com.google.android.exoplayer2.video.spherical;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.spherical.Projection;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class ProjectionDecoder {
    /* renamed from: a */
    public static int m25045a(int i) {
        return (-(i & 1)) ^ (i >> 1);
    }

    @Nullable
    /* renamed from: a */
    public static Projection m25043a(byte[] bArr, int i) {
        ArrayList<Projection.Mesh> arrayList;
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        try {
            arrayList = m25044a(parsableByteArray) ? m25040d(parsableByteArray) : m25041c(parsableByteArray);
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
    public static Projection.Mesh m25042b(ParsableByteArray parsableByteArray) {
        int j = parsableByteArray.m25494j();
        if (j > 10000) {
            return null;
        }
        float[] fArr = new float[j];
        for (int i = 0; i < j; i++) {
            fArr[i] = parsableByteArray.m25495i();
        }
        int j2 = parsableByteArray.m25494j();
        if (j2 > 32000) {
            return null;
        }
        double d = 2.0d;
        double log = Math.log(2.0d);
        int ceil = (int) Math.ceil(Math.log(j * 2.0d) / log);
        ParsableBitArray parsableBitArray = new ParsableBitArray(parsableByteArray.m25506c());
        int i2 = 8;
        parsableBitArray.m25527c(parsableByteArray.m25504d() * 8);
        float[] fArr2 = new float[j2 * 5];
        int i3 = 5;
        int[] iArr = new int[5];
        int i4 = 0;
        int i5 = 0;
        while (i4 < j2) {
            int i6 = 0;
            while (i6 < i3) {
                int a = iArr[i6] + m25045a(parsableBitArray.m25538a(ceil));
                if (a >= j || a < 0) {
                    return null;
                }
                i5++;
                fArr2[i5] = fArr[a];
                iArr[i6] = a;
                i6++;
                i3 = 5;
            }
            i4++;
            i3 = 5;
        }
        parsableBitArray.m25527c((parsableBitArray.m25524e() + 7) & (-8));
        int i7 = 32;
        int a2 = parsableBitArray.m25538a(32);
        Projection.SubMesh[] subMeshArr = new Projection.SubMesh[a2];
        int i8 = 0;
        while (i8 < a2) {
            int a3 = parsableBitArray.m25538a(i2);
            int a4 = parsableBitArray.m25538a(i2);
            int a5 = parsableBitArray.m25538a(i7);
            if (a5 > 128000) {
                return null;
            }
            int ceil2 = (int) Math.ceil(Math.log(j2 * d) / log);
            float[] fArr3 = new float[a5 * 3];
            float[] fArr4 = new float[a5 * 2];
            int i9 = 0;
            for (int i10 = 0; i10 < a5; i10++) {
                i9 += m25045a(parsableBitArray.m25538a(ceil2));
                if (i9 < 0 || i9 >= j2) {
                    return null;
                }
                int i11 = i10 * 3;
                int i12 = i9 * 5;
                fArr3[i11] = fArr2[i12];
                fArr3[i11 + 1] = fArr2[i12 + 1];
                fArr3[i11 + 2] = fArr2[i12 + 2];
                int i13 = i10 * 2;
                fArr4[i13] = fArr2[i12 + 3];
                fArr4[i13 + 1] = fArr2[i12 + 4];
            }
            subMeshArr[i8] = new Projection.SubMesh(a3, fArr3, fArr4, a4);
            i8++;
            i7 = 32;
            d = 2.0d;
            i2 = 8;
        }
        return new Projection.Mesh(subMeshArr);
    }

    @Nullable
    /* renamed from: c */
    public static ArrayList<Projection.Mesh> m25041c(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m25481w() != 0) {
            return null;
        }
        parsableByteArray.m25497g(7);
        int j = parsableByteArray.m25494j();
        if (j == 1684433976) {
            ParsableByteArray parsableByteArray2 = new ParsableByteArray();
            Inflater inflater = new Inflater(true);
            try {
                if (!Util.m25339a(parsableByteArray, parsableByteArray2, inflater)) {
                    return null;
                }
                inflater.end();
                parsableByteArray = parsableByteArray2;
            } finally {
                inflater.end();
            }
        } else if (j != 1918990112) {
            return null;
        }
        return m25039e(parsableByteArray);
    }

    @Nullable
    /* renamed from: d */
    public static ArrayList<Projection.Mesh> m25040d(ParsableByteArray parsableByteArray) {
        int j;
        parsableByteArray.m25497g(8);
        int d = parsableByteArray.m25504d();
        int e = parsableByteArray.m25502e();
        while (d < e && (j = parsableByteArray.m25494j() + d) > d && j <= e) {
            int j2 = parsableByteArray.m25494j();
            if (j2 == 2037673328 || j2 == 1836279920) {
                parsableByteArray.m25501e(j);
                return m25041c(parsableByteArray);
            }
            parsableByteArray.m25499f(j);
            d = j;
        }
        return null;
    }

    @Nullable
    /* renamed from: e */
    public static ArrayList<Projection.Mesh> m25039e(ParsableByteArray parsableByteArray) {
        ArrayList<Projection.Mesh> arrayList = new ArrayList<>();
        int d = parsableByteArray.m25504d();
        int e = parsableByteArray.m25502e();
        while (d < e) {
            int j = parsableByteArray.m25494j() + d;
            if (j <= d || j > e) {
                return null;
            }
            if (parsableByteArray.m25494j() == 1835365224) {
                Projection.Mesh b = m25042b(parsableByteArray);
                if (b == null) {
                    return null;
                }
                arrayList.add(b);
            }
            parsableByteArray.m25499f(j);
            d = j;
        }
        return arrayList;
    }

    /* renamed from: a */
    public static boolean m25044a(ParsableByteArray parsableByteArray) {
        parsableByteArray.m25497g(4);
        int j = parsableByteArray.m25494j();
        parsableByteArray.m25499f(0);
        return j == 1886547818;
    }
}
