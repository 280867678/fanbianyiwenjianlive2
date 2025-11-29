package com.github.mjdev.libaums.e.i;

import android.util.Log;
import com.github.mjdev.libaums.d.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: FAT.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: e  reason: collision with root package name */
    private static final String f5216e = "b";

    /* renamed from: f  reason: collision with root package name */
    private static final int f5217f = 268435448;

    /* renamed from: a  reason: collision with root package name */
    private a f5218a;

    /* renamed from: b  reason: collision with root package name */
    private long[] f5219b;

    /* renamed from: c  reason: collision with root package name */
    private int[] f5220c;

    /* renamed from: d  reason: collision with root package name */
    private j f5221d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar, c cVar, j jVar) {
        this.f5218a = aVar;
        this.f5221d = jVar;
        int i2 = 0;
        if (!cVar.m()) {
            byte k2 = cVar.k();
            this.f5220c = new int[]{k2};
            String str = f5216e;
            Log.i(str, m4267("곛뿰霦\uffdf곔뿢靲ﾑ곒뿥靲ﾒ곔뿣霠ﾐ곏뿴霶ￓ겝뿷霳ﾋ겝").intern() + ((int) k2) + m4267("겝뿸霡\uffdf곋뿰霾ﾖ곙").intern());
        } else {
            int d2 = cVar.d();
            this.f5220c = new int[d2];
            for (int i3 = 0; i3 < d2; i3++) {
                this.f5220c[i3] = i3;
            }
            String str2 = f5216e;
            Log.i(str2, m4267("곛뿰霦\uffdf곔뿢靲ﾒ곔뿣霠ﾐ곏뿴霶ￓ겝뿷霳ﾋ겝뿲霽ﾊ곓뿥靨\uffdf").intern() + d2);
        }
        this.f5219b = new long[this.f5220c.length];
        while (true) {
            long[] jArr = this.f5219b;
            if (i2 < jArr.length) {
                jArr[i2] = cVar.a(this.f5220c[i2]);
                i2++;
            } else {
                return;
            }
        }
    }

    /* renamed from: ًًًًٌٍٍٍُِّّْْْٟٖٕٜٕٕٜٟٔٞٚٔٚٓٙٔٙٔٓٓٛٚٝ٘ٗ  reason: not valid java name and contains not printable characters */
    private static String m4267(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 44221));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49041));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38738));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌُُْٕٕٜٕٕٖٟٜٕٞٞٞٙٗٝٝٚٝٛٙٔٗ٘ٔٙ٘ٔٞٗٗ٘  reason: not valid java name and contains not printable characters */
    private static int m4268(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 456113261;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Long[] a(long j2) throws IOException {
        if (j2 == 0) {
            return new Long[0];
        }
        ArrayList arrayList = new ArrayList();
        int a2 = this.f5218a.a() * 2;
        ByteBuffer allocate = ByteBuffer.allocate(a2);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        long j3 = -1;
        do {
            arrayList.add(Long.valueOf(j2));
            long[] jArr = this.f5219b;
            long j4 = j2 * 4;
            long j5 = a2;
            long j6 = ((jArr[0] + j4) / j5) * j5;
            long j7 = (jArr[0] + j4) % j5;
            if (j3 != j6) {
                allocate.clear();
                this.f5218a.a(j6, allocate);
                j3 = j6;
            }
            j2 = allocate.getInt((int) j7);
        } while (j2 < 268435448);
        return (Long[]) arrayList.toArray(new Long[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Long[] b(Long[] lArr, int i2) throws IOException {
        int i3;
        int length = lArr.length - i2;
        int a2 = this.f5218a.a() * 2;
        ByteBuffer allocate = ByteBuffer.allocate(a2);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        if (length >= 0) {
            long j2 = -1;
            for (int i4 = length; i4 < lArr.length; i4++) {
                long longValue = lArr[i4].longValue();
                long[] jArr = this.f5219b;
                long j3 = longValue * 4;
                long j4 = a2;
                long j5 = ((jArr[0] + j3) / j4) * j4;
                long j6 = (jArr[0] + j3) % j4;
                if (j2 != j5) {
                    if (j2 != -1) {
                        allocate.clear();
                        this.f5218a.b(j2, allocate);
                    }
                    allocate.clear();
                    this.f5218a.a(j5, allocate);
                    j2 = j5;
                }
                allocate.putInt((int) j6, 0);
            }
            if (length > 0) {
                long longValue2 = lArr[length - 1].longValue();
                long[] jArr2 = this.f5219b;
                long j7 = longValue2 * 4;
                long j8 = a2;
                i3 = length;
                long j9 = ((jArr2[0] + j7) / j8) * j8;
                long j10 = (jArr2[0] + j7) % j8;
                if (j2 != j9) {
                    allocate.clear();
                    this.f5218a.b(j2, allocate);
                    allocate.clear();
                    this.f5218a.a(j9, allocate);
                }
                allocate.putInt((int) j10, f5217f);
                allocate.clear();
                this.f5218a.b(j9, allocate);
            } else {
                i3 = length;
                allocate.clear();
                this.f5218a.b(j2, allocate);
            }
            Log.i(f5216e, m4267("곛뿣霷ﾚ곙뾱").intern() + i2 + m4267("겝뿲霾ﾊ곎뿥霷ﾍ곎").intern());
            this.f5221d.a((long) (-i2));
            this.f5221d.c();
            return (Long[]) Arrays.copyOfRange(lArr, 0, i3);
        }
        throw new IllegalStateException(m4267("곉뿣霫ﾖ곓뿶靲ﾋ곒뾱霠ﾚ곐뿾霤ﾚ겝뿼霽ﾍ곘뾱霱ﾓ곈뿢霦ﾚ곏뿢靲ﾖ곓뾱霱ﾗ곜뿸霼\uffdf곉뿹霳ﾑ겝뿲霧ﾍ곏뿴霼ﾋ곑뿨靲ﾚ곅뿸霡ﾋ겜").intern());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Long[] a(Long[] lArr, int i2) throws IOException {
        Long[] lArr2;
        ArrayList arrayList = new ArrayList(lArr.length + i2);
        arrayList.addAll(Arrays.asList(lArr));
        int a2 = this.f5218a.a() * 2;
        ByteBuffer allocate = ByteBuffer.allocate(a2);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        long longValue = lArr.length != 0 ? lArr[lArr.length - 1].longValue() : -1L;
        long b2 = this.f5221d.b();
        if (b2 == j.f5267d) {
            b2 = 2;
        }
        int i3 = i2;
        long j2 = -1;
        while (i3 > 0) {
            b2++;
            long[] jArr = this.f5219b;
            long j3 = 4 * b2;
            long j4 = a2;
            long j5 = ((jArr[0] + j3) / j4) * j4;
            long j6 = (jArr[0] + j3) % j4;
            if (j2 != j5) {
                allocate.clear();
                this.f5218a.a(j5, allocate);
                j2 = j5;
            }
            if (allocate.getInt((int) j6) == 0) {
                arrayList.add(Long.valueOf(b2));
                i3--;
            }
        }
        if (longValue != -1) {
            long[] jArr2 = this.f5219b;
            long j7 = longValue * 4;
            long j8 = a2;
            long j9 = ((jArr2[0] + j7) / j8) * j8;
            long j10 = (jArr2[0] + j7) % j8;
            if (j2 != j9) {
                allocate.clear();
                this.f5218a.a(j9, allocate);
                j2 = j9;
            }
            int i4 = (int) j10;
            lArr2 = lArr;
            allocate.putInt(i4, (int) ((Long) arrayList.get(lArr2.length)).longValue());
        } else {
            lArr2 = lArr;
        }
        int length = lArr2.length;
        while (length < arrayList.size() - 1) {
            long longValue2 = ((Long) arrayList.get(length)).longValue();
            long[] jArr3 = this.f5219b;
            long j11 = longValue2 * 4;
            long j12 = a2;
            long j13 = ((jArr3[0] + j11) / j12) * j12;
            long j14 = (jArr3[0] + j11) % j12;
            if (j2 != j13) {
                allocate.clear();
                this.f5218a.b(j2, allocate);
                allocate.clear();
                this.f5218a.a(j13, allocate);
                j2 = j13;
            }
            length++;
            allocate.putInt((int) j14, (int) ((Long) arrayList.get(length)).longValue());
        }
        long longValue3 = ((Long) arrayList.get(arrayList.size() - 1)).longValue();
        long[] jArr4 = this.f5219b;
        long j15 = 4 * longValue3;
        long j16 = a2;
        long j17 = ((jArr4[0] + j15) / j16) * j16;
        long j18 = (jArr4[0] + j15) % j16;
        if (j2 != j17) {
            allocate.clear();
            this.f5218a.b(j2, allocate);
            allocate.clear();
            this.f5218a.a(j17, allocate);
        }
        allocate.putInt((int) j18, f5217f);
        allocate.clear();
        this.f5218a.b(j17, allocate);
        this.f5221d.c(longValue3);
        this.f5221d.a(i2);
        this.f5221d.c();
        Log.i(f5216e, m4267("곜뿽霾ﾐ곞뿰霦ﾖ곓뿶靲ﾜ곑뿤霡ﾋ곘뿣霡\uffdf곛뿸霼ﾖ곎뿹霷ﾛ").intern());
        return (Long[]) arrayList.toArray(new Long[0]);
    }
}
