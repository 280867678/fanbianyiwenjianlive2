package p063c.p118i.p119a.p120a.p165p2;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: c.i.a.a.p2.i */
/* loaded from: classes.dex */
public final class C2440i {

    /* renamed from: a */
    private static final byte[] f10433a = {0, 0, 0, 1};

    /* renamed from: b */
    private static final String[] f10434b = {"", "A", "B", "C"};

    /* renamed from: a */
    public static String m11810a(int i, int i2, int i3) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    /* renamed from: b */
    public static List<byte[]> m11811b(boolean z) {
        return Collections.singletonList(z ? new byte[]{1} : new byte[]{0});
    }

    /* renamed from: c */
    public static String m11812c(C2421c0 c2421c0) {
        c2421c0.mo8902l(24);
        int mo8897e = c2421c0.mo8897e(2);
        boolean mo8896d = c2421c0.mo8896d();
        int mo8897e2 = c2421c0.mo8897e(5);
        int i = 0;
        for (int i2 = 0; i2 < 32; i2++) {
            if (c2421c0.mo8896d()) {
                i |= 1 << i2;
            }
        }
        int i3 = 6;
        int[] iArr = new int[6];
        for (int i4 = 0; i4 < 6; i4++) {
            iArr[i4] = c2421c0.mo8897e(8);
        }
        int mo8897e3 = c2421c0.mo8897e(8);
        Object[] objArr = new Object[5];
        objArr[0] = f10434b[mo8897e];
        objArr[1] = Integer.valueOf(mo8897e2);
        objArr[2] = Integer.valueOf(i);
        objArr[3] = Character.valueOf(mo8896d ? 'H' : 'L');
        objArr[4] = Integer.valueOf(mo8897e3);
        StringBuilder sb = new StringBuilder(C2458p0.m11898C("hvc1.%s%d.%X.%c%d", objArr));
        while (i3 > 0 && iArr[i3 - 1] == 0) {
            i3--;
        }
        for (int i5 = 0; i5 < i3; i5++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i5])));
        }
        return sb.toString();
    }

    /* renamed from: d */
    public static byte[] m11813d(byte[] bArr, int i, int i2) {
        byte[] bArr2 = f10433a;
        byte[] bArr3 = new byte[bArr2.length + i2];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i, bArr3, bArr2.length, i2);
        return bArr3;
    }

    /* renamed from: e */
    private static int m11814e(byte[] bArr, int i) {
        int length = bArr.length - f10433a.length;
        while (i <= length) {
            if (m11815f(bArr, i)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: f */
    private static boolean m11815f(byte[] bArr, int i) {
        if (bArr.length - i <= f10433a.length) {
            return false;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = f10433a;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
            i2++;
        }
    }

    /* renamed from: g */
    public static Pair<Integer, Integer> m11816g(byte[] bArr) {
        C2419b0 c2419b0 = new C2419b0(bArr);
        c2419b0.mo8865P(9);
        int mo8853D = c2419b0.mo8853D();
        c2419b0.mo8865P(20);
        return Pair.create(Integer.valueOf(c2419b0.mo8857H()), Integer.valueOf(mo8853D));
    }

    /* renamed from: h */
    public static boolean m11817h(List<byte[]> list) {
        return list.size() == 1 && list.get(0).length == 1 && list.get(0)[0] == 1;
    }

    /* renamed from: i */
    public static byte[][] m11818i(byte[] bArr) {
        if (!m11815f(bArr, 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            arrayList.add(Integer.valueOf(i));
            i = m11814e(bArr, i + f10433a.length);
        } while (i != -1);
        byte[][] bArr2 = new byte[arrayList.size()];
        int i2 = 0;
        while (i2 < arrayList.size()) {
            int intValue = ((Integer) arrayList.get(i2)).intValue();
            int intValue2 = (i2 < arrayList.size() + (-1) ? ((Integer) arrayList.get(i2 + 1)).intValue() : bArr.length) - intValue;
            byte[] bArr3 = new byte[intValue2];
            System.arraycopy(bArr, intValue, bArr3, 0, intValue2);
            bArr2[i2] = bArr3;
            i2++;
        }
        return bArr2;
    }
}
