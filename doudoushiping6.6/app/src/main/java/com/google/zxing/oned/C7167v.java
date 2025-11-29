package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7107k;
import com.google.zxing.C7108l;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.common.C7057a;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.oned.v */
/* loaded from: classes4.dex */
public final class C7167v {

    /* renamed from: a */
    private static final int[] f23589a = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* renamed from: b */
    private final int[] f23590b = new int[4];

    /* renamed from: c */
    private final StringBuilder f23591c = new StringBuilder();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7107k m46375a(int i, C7057a aVar, int[] iArr) throws NotFoundException {
        StringBuilder sb = this.f23591c;
        sb.setLength(0);
        int a = m46374a(aVar, iArr, sb);
        String sb2 = sb.toString();
        Map<ResultMetadataType, Object> a2 = m46372a(sb2);
        float f = i;
        C7107k kVar = new C7107k(sb2, null, new C7108l[]{new C7108l((iArr[0] + iArr[1]) / 2.0f, f), new C7108l(a, f)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (a2 != null) {
            kVar.m46553a(a2);
        }
        return kVar;
    }

    /* renamed from: a */
    private int m46374a(C7057a aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f23590b;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int a = aVar.m46826a();
        int i = iArr[1];
        int i2 = 0;
        int i3 = 0;
        while (i2 < 5 && i < a) {
            int a2 = AbstractC7169x.m46364a(aVar, iArr2, i, AbstractC7169x.f23600f);
            sb.append((char) ((a2 % 10) + 48));
            int i4 = i;
            for (int i5 : iArr2) {
                i4 += i5;
            }
            if (a2 >= 10) {
                i3 |= 1 << (4 - i2);
            }
            i = i2 != 4 ? aVar.m46809e(aVar.m46811d(i4)) : i4;
            i2++;
        }
        if (sb.length() == 5) {
            if (m46373a((CharSequence) sb.toString()) == m46376a(i3)) {
                return i;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private static int m46373a(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        for (int i2 = length - 2; i2 >= 0; i2 -= 2) {
            i += charSequence.charAt(i2) - '0';
        }
        int i3 = i * 3;
        for (int i4 = length - 1; i4 >= 0; i4 -= 2) {
            i3 += charSequence.charAt(i4) - '0';
        }
        return (i3 * 3) % 10;
    }

    /* renamed from: a */
    private static int m46376a(int i) throws NotFoundException {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == f23589a[i2]) {
                return i2;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private static Map<ResultMetadataType, Object> m46372a(String str) {
        String b;
        if (str.length() != 5 || (b = m46371b(str)) == null) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put((EnumMap) ResultMetadataType.SUGGESTED_PRICE, (ResultMetadataType) b);
        return enumMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
        if (r6.equals("90000") != false) goto L19;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String m46371b(java.lang.String r6) {
        /*
            r0 = 0
            char r1 = r6.charAt(r0)
            r2 = 48
            java.lang.String r3 = ""
            r4 = 1
            if (r1 == r2) goto L4f
            r2 = 53
            if (r1 == r2) goto L4c
            r2 = 57
            if (r1 == r2) goto L15
            goto L51
        L15:
            r1 = -1
            int r2 = r6.hashCode()
            r5 = 2
            switch(r2) {
                case 54118329: goto L33;
                case 54395376: goto L29;
                case 54395377: goto L1f;
                default: goto L1e;
            }
        L1e:
            goto L3c
        L1f:
            java.lang.String r0 = "99991"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L3c
            r0 = 1
            goto L3d
        L29:
            java.lang.String r0 = "99990"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L3c
            r0 = 2
            goto L3d
        L33:
            java.lang.String r2 = "90000"
            boolean r2 = r6.equals(r2)
            if (r2 == 0) goto L3c
            goto L3d
        L3c:
            r0 = -1
        L3d:
            if (r0 == 0) goto L4a
            if (r0 == r4) goto L47
            if (r0 == r5) goto L44
            goto L51
        L44:
            java.lang.String r6 = "Used"
            return r6
        L47:
            java.lang.String r6 = "0.00"
            return r6
        L4a:
            r6 = 0
            return r6
        L4c:
            java.lang.String r3 = "$"
            goto L51
        L4f:
            java.lang.String r3 = "£"
        L51:
            java.lang.String r6 = r6.substring(r4)
            int r6 = java.lang.Integer.parseInt(r6)
            int r0 = r6 / 100
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r6 = r6 % 100
            r1 = 10
            if (r6 >= r1) goto L70
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r1 = "0"
            java.lang.String r6 = r1.concat(r6)
            goto L74
        L70:
            java.lang.String r6 = java.lang.String.valueOf(r6)
        L74:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            r1.append(r0)
            r0 = 46
            r1.append(r0)
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.C7167v.m46371b(java.lang.String):java.lang.String");
    }
}
