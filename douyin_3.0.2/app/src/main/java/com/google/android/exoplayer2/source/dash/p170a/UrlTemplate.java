package com.google.android.exoplayer2.source.dash.p170a;

import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.source.dash.a.l */
/* loaded from: classes.dex */
public final class UrlTemplate {

    /* renamed from: a */
    private static final String f16067a = "RepresentationID";

    /* renamed from: b */
    private static final String f16068b = "Number";

    /* renamed from: c */
    private static final String f16069c = "Bandwidth";

    /* renamed from: d */
    private static final String f16070d = "Time";

    /* renamed from: e */
    private static final String f16071e = "$$";

    /* renamed from: f */
    private static final String f16072f = "%01d";

    /* renamed from: g */
    private static final int f16073g = 1;

    /* renamed from: h */
    private static final int f16074h = 2;

    /* renamed from: i */
    private static final int f16075i = 3;

    /* renamed from: j */
    private static final int f16076j = 4;

    /* renamed from: k */
    private final String[] f16077k;

    /* renamed from: l */
    private final int[] f16078l;

    /* renamed from: m */
    private final String[] f16079m;

    /* renamed from: n */
    private final int f16080n;

    /* renamed from: a */
    public static UrlTemplate m21977a(String str) {
        String[] strArr = new String[5];
        int[] iArr = new int[4];
        String[] strArr2 = new String[4];
        return new UrlTemplate(strArr, iArr, strArr2, m21975a(str, strArr, iArr, strArr2));
    }

    private UrlTemplate(String[] strArr, int[] iArr, String[] strArr2, int i) {
        this.f16077k = strArr;
        this.f16078l = iArr;
        this.f16079m = strArr2;
        this.f16080n = i;
    }

    /* renamed from: a */
    public String m21976a(String str, long j, int i, long j2) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            int i3 = this.f16080n;
            if (i2 < i3) {
                sb.append(this.f16077k[i2]);
                int[] iArr = this.f16078l;
                if (iArr[i2] == 1) {
                    sb.append(str);
                } else if (iArr[i2] == 2) {
                    sb.append(String.format(Locale.US, this.f16079m[i2], Long.valueOf(j)));
                } else if (iArr[i2] == 3) {
                    sb.append(String.format(Locale.US, this.f16079m[i2], Integer.valueOf(i)));
                } else if (iArr[i2] == 4) {
                    sb.append(String.format(Locale.US, this.f16079m[i2], Long.valueOf(j2)));
                }
                i2++;
            } else {
                sb.append(this.f16077k[i3]);
                return sb.toString();
            }
        }
    }

    /* renamed from: a */
    private static int m21975a(String str, String[] strArr, int[] iArr, String[] strArr2) {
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
            } else if (str.startsWith(f16071e, i)) {
                strArr[i2] = strArr[i2] + "$";
                i += 2;
            } else {
                int i3 = i + 1;
                int indexOf2 = str.indexOf("$", i3);
                String substring = str.substring(i3, indexOf2);
                if (substring.equals(f16067a)) {
                    iArr[i2] = 1;
                } else {
                    int indexOf3 = substring.indexOf("%0");
                    String str2 = f16072f;
                    if (indexOf3 != -1) {
                        str2 = substring.substring(indexOf3);
                        if (!str2.endsWith("d")) {
                            str2 = str2 + "d";
                        }
                        substring = substring.substring(0, indexOf3);
                    }
                    int hashCode = substring.hashCode();
                    if (hashCode != -1950496919) {
                        if (hashCode != 2606829) {
                            if (hashCode == 38199441 && substring.equals(f16069c)) {
                                c = 1;
                            }
                        } else if (substring.equals(f16070d)) {
                            c = 2;
                        }
                    } else if (substring.equals(f16068b)) {
                        c = 0;
                    }
                    switch (c) {
                        case 0:
                            iArr[i2] = 2;
                            break;
                        case 1:
                            iArr[i2] = 3;
                            break;
                        case 2:
                            iArr[i2] = 4;
                            break;
                        default:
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
