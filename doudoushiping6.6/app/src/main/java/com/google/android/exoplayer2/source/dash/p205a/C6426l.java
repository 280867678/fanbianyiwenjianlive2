package com.google.android.exoplayer2.source.dash.p205a;

import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.source.dash.a.l */
/* loaded from: classes4.dex */
public final class C6426l {

    /* renamed from: a */
    private static final String f20186a = "RepresentationID";

    /* renamed from: b */
    private static final String f20187b = "Number";

    /* renamed from: c */
    private static final String f20188c = "Bandwidth";

    /* renamed from: d */
    private static final String f20189d = "Time";

    /* renamed from: e */
    private static final String f20190e = "$$";

    /* renamed from: f */
    private static final String f20191f = "%01d";

    /* renamed from: g */
    private static final int f20192g = 1;

    /* renamed from: h */
    private static final int f20193h = 2;

    /* renamed from: i */
    private static final int f20194i = 3;

    /* renamed from: j */
    private static final int f20195j = 4;

    /* renamed from: k */
    private final String[] f20196k;

    /* renamed from: l */
    private final int[] f20197l;

    /* renamed from: m */
    private final String[] f20198m;

    /* renamed from: n */
    private final int f20199n;

    /* renamed from: a */
    public static C6426l m49424a(String str) {
        String[] strArr = new String[5];
        int[] iArr = new int[4];
        String[] strArr2 = new String[4];
        return new C6426l(strArr, iArr, strArr2, m49422a(str, strArr, iArr, strArr2));
    }

    private C6426l(String[] strArr, int[] iArr, String[] strArr2, int i) {
        this.f20196k = strArr;
        this.f20197l = iArr;
        this.f20198m = strArr2;
        this.f20199n = i;
    }

    /* renamed from: a */
    public String m49423a(String str, long j, int i, long j2) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            int i3 = this.f20199n;
            if (i2 < i3) {
                sb.append(this.f20196k[i2]);
                int[] iArr = this.f20197l;
                if (iArr[i2] == 1) {
                    sb.append(str);
                } else if (iArr[i2] == 2) {
                    sb.append(String.format(Locale.US, this.f20198m[i2], Long.valueOf(j)));
                } else if (iArr[i2] == 3) {
                    sb.append(String.format(Locale.US, this.f20198m[i2], Integer.valueOf(i)));
                } else if (iArr[i2] == 4) {
                    sb.append(String.format(Locale.US, this.f20198m[i2], Long.valueOf(j2)));
                }
                i2++;
            } else {
                sb.append(this.f20196k[i3]);
                return sb.toString();
            }
        }
    }

    /* renamed from: a */
    private static int m49422a(String str, String[] strArr, int[] iArr, String[] strArr2) {
        String str2;
        strArr[0] = "";
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int indexOf = str.indexOf("$", i);
            char c = 65535;
            if (indexOf == -1) {
                strArr[i2] = strArr[i2] + str.substring(i);
                i = str.length();
            } else if (indexOf != i) {
                strArr[i2] = strArr[i2] + str.substring(i, indexOf);
                i = indexOf;
            } else if (str.startsWith(f20190e, i)) {
                strArr[i2] = strArr[i2] + "$";
                i += 2;
            } else {
                int i3 = i + 1;
                int indexOf2 = str.indexOf("$", i3);
                String substring = str.substring(i3, indexOf2);
                if (substring.equals(f20186a)) {
                    iArr[i2] = 1;
                } else {
                    int indexOf3 = substring.indexOf("%0");
                    if (indexOf3 != -1) {
                        str2 = substring.substring(indexOf3);
                        if (!str2.endsWith("d")) {
                            str2 = str2 + "d";
                        }
                        substring = substring.substring(0, indexOf3);
                    } else {
                        str2 = f20191f;
                    }
                    int hashCode = substring.hashCode();
                    if (hashCode != -1950496919) {
                        if (hashCode != 2606829) {
                            if (hashCode == 38199441 && substring.equals(f20188c)) {
                                c = 1;
                            }
                        } else if (substring.equals(f20189d)) {
                            c = 2;
                        }
                    } else if (substring.equals(f20187b)) {
                        c = 0;
                    }
                    if (c == 0) {
                        iArr[i2] = 2;
                    } else if (c == 1) {
                        iArr[i2] = 3;
                    } else if (c == 2) {
                        iArr[i2] = 4;
                    } else {
                        throw new IllegalArgumentException("Invalid template: " + str);
                    }
                    strArr2[i2] = str2;
                }
                i2++;
                strArr[i2] = "";
                i = indexOf2 + 1;
            }
        }
        return i2;
    }
}
