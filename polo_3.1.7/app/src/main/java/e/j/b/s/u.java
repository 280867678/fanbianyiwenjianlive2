package e.j.b.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import e.j.b.j;
import e.j.b.k;
import e.j.b.o.a;
import java.util.EnumMap;
import java.util.Map;

/* compiled from: UPCEANExtension2Support.java */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    public final int[] f11240a = new int[4];

    /* renamed from: b  reason: collision with root package name */
    public final StringBuilder f11241b = new StringBuilder();

    public j a(int i2, a aVar, int[] iArr) throws NotFoundException {
        StringBuilder sb = this.f11241b;
        sb.setLength(0);
        int a2 = a(aVar, iArr, sb);
        String sb2 = sb.toString();
        Map<ResultMetadataType, Object> a3 = a(sb2);
        float f2 = i2;
        j jVar = new j(sb2, null, new k[]{new k((iArr[0] + iArr[1]) / 2.0f, f2), new k(a2, f2)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (a3 != null) {
            jVar.a(a3);
        }
        return jVar;
    }

    public final int a(a aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f11240a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int c2 = aVar.c();
        int i2 = iArr[1];
        int i3 = 0;
        int i4 = 0;
        while (i3 < 2 && i2 < c2) {
            int a2 = x.a(aVar, iArr2, i2, x.f11252h);
            sb.append((char) ((a2 % 10) + 48));
            int i5 = i2;
            for (int i6 : iArr2) {
                i5 += i6;
            }
            if (a2 >= 10) {
                i4 = (1 << (1 - i3)) | i4;
            }
            i2 = i3 != 1 ? aVar.d(aVar.c(i5)) : i5;
            i3++;
        }
        if (sb.length() != 2) {
            throw NotFoundException.getNotFoundInstance();
        } else if (Integer.parseInt(sb.toString()) % 4 == i4) {
            return i2;
        } else {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    public static Map<ResultMetadataType, Object> a(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put((EnumMap) ResultMetadataType.ISSUE_NUMBER, (ResultMetadataType) Integer.valueOf(str));
        return enumMap;
    }
}
