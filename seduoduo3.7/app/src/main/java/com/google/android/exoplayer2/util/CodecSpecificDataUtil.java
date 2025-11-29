package com.google.android.exoplayer2.util;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class CodecSpecificDataUtil {

    /* renamed from: a */
    public static final byte[] f19437a = {0, 0, 0, 1};

    /* renamed from: b */
    public static final String[] f19438b = {"", "A", "B", "C"};

    /* renamed from: a */
    public static Pair<Integer, Integer> m25698a(byte[] bArr) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        parsableByteArray.m25499f(9);
        int w = parsableByteArray.m25481w();
        parsableByteArray.m25499f(20);
        return Pair.create(Integer.valueOf(parsableByteArray.m25520A()), Integer.valueOf(w));
    }

    @Nullable
    /* renamed from: b */
    public static byte[][] m25695b(byte[] bArr) {
        if (!m25694b(bArr, 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            arrayList.add(Integer.valueOf(i));
            i = m25697a(bArr, i + f19437a.length);
        } while (i != -1);
        byte[][] bArr2 = new byte[arrayList.size()];
        int i2 = 0;
        while (i2 < arrayList.size()) {
            int intValue = ((Integer) arrayList.get(i2)).intValue();
            byte[] bArr3 = new byte[(i2 < arrayList.size() + (-1) ? ((Integer) arrayList.get(i2 + 1)).intValue() : bArr.length) - intValue];
            System.arraycopy(bArr, intValue, bArr3, 0, bArr3.length);
            bArr2[i2] = bArr3;
            i2++;
        }
        return bArr2;
    }

    /* renamed from: a */
    public static List<byte[]> m25699a(boolean z) {
        return Collections.singletonList(z ? new byte[]{1} : new byte[]{0});
    }

    /* renamed from: a */
    public static boolean m25700a(List<byte[]> list) {
        return list.size() == 1 && list.get(0).length == 1 && list.get(0)[0] == 1;
    }

    /* renamed from: a */
    public static String m25702a(int i, int i2, int i3) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    /* renamed from: b */
    public static boolean m25694b(byte[] bArr, int i) {
        if (bArr.length - i <= f19437a.length) {
            return false;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = f19437a;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
            i2++;
        }
    }

    /* renamed from: a */
    public static String m25701a(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        parsableNalUnitBitArray.m25469d(24);
        int b = parsableNalUnitBitArray.m25473b(2);
        boolean c = parsableNalUnitBitArray.m25472c();
        int b2 = parsableNalUnitBitArray.m25473b(5);
        int i = 0;
        for (int i2 = 0; i2 < 32; i2++) {
            if (parsableNalUnitBitArray.m25472c()) {
                i |= 1 << i2;
            }
        }
        int[] iArr = new int[6];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = parsableNalUnitBitArray.m25473b(8);
        }
        int b3 = parsableNalUnitBitArray.m25473b(8);
        Object[] objArr = new Object[5];
        objArr[0] = f19438b[b];
        objArr[1] = Integer.valueOf(b2);
        objArr[2] = Integer.valueOf(i);
        objArr[3] = Character.valueOf(c ? 'H' : 'L');
        objArr[4] = Integer.valueOf(b3);
        StringBuilder sb = new StringBuilder(Util.m25329a("hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i4 = 0; i4 < length; i4++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i4])));
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static byte[] m25696a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = f19437a;
        byte[] bArr3 = new byte[bArr2.length + i2];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i, bArr3, f19437a.length, i2);
        return bArr3;
    }

    /* renamed from: a */
    public static int m25697a(byte[] bArr, int i) {
        int length = bArr.length - f19437a.length;
        while (i <= length) {
            if (m25694b(bArr, i)) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
