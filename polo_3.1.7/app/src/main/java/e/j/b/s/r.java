package e.j.b.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import e.j.b.m;
import e.j.b.o.b;
import java.util.Map;

/* compiled from: OneDimensionalCodeWriter.java */
/* loaded from: classes.dex */
public abstract class r implements m {
    public int a() {
        return 10;
    }

    @Override // e.j.b.m
    public b a(String str, BarcodeFormat barcodeFormat, int i2, int i3, Map<EncodeHintType, ?> map) throws WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        } else if (i2 < 0 || i3 < 0) {
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i2 + 'x' + i3);
        } else {
            int a2 = a();
            if (map != null && map.containsKey(EncodeHintType.MARGIN)) {
                a2 = Integer.parseInt(map.get(EncodeHintType.MARGIN).toString());
            }
            return a(a(str), i2, i3, a2);
        }
    }

    public abstract boolean[] a(String str);

    public static b a(boolean[] zArr, int i2, int i3, int i4) {
        int length = zArr.length;
        int i5 = i4 + length;
        int max = Math.max(i2, i5);
        int max2 = Math.max(1, i3);
        int i6 = max / i5;
        b bVar = new b(max, max2);
        int i7 = (max - (length * i6)) / 2;
        int i8 = 0;
        while (i8 < length) {
            if (zArr[i8]) {
                bVar.a(i7, 0, i6, max2);
            }
            i8++;
            i7 += i6;
        }
        return bVar;
    }

    public static int a(boolean[] zArr, int i2, int[] iArr, boolean z) {
        int length = iArr.length;
        int i3 = i2;
        boolean z2 = z;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int i6 = iArr[i4];
            for (int i7 = 0; i7 < i6; i7++) {
                i3++;
                zArr[i3] = z2;
            }
            i5 += i6;
            z2 = !z2;
            i4++;
            i3 = i3;
        }
        return i5;
    }
}
