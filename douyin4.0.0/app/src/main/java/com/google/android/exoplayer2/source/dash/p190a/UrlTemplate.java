package com.google.android.exoplayer2.source.dash.p190a;

import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.source.dash.a.l */
/* loaded from: classes.dex */
public final class UrlTemplate {

    /* renamed from: a */
    private static final String f18093a = "RepresentationID";

    /* renamed from: b */
    private static final String f18094b = "Number";

    /* renamed from: c */
    private static final String f18095c = "Bandwidth";

    /* renamed from: d */
    private static final String f18096d = "Time";

    /* renamed from: e */
    private static final String f18097e = "$$";

    /* renamed from: f */
    private static final String f18098f = "%01d";

    /* renamed from: g */
    private static final int f18099g = 1;

    /* renamed from: h */
    private static final int f18100h = 2;

    /* renamed from: i */
    private static final int f18101i = 3;

    /* renamed from: j */
    private static final int f18102j = 4;

    /* renamed from: k */
    private final String[] f18103k;

    /* renamed from: l */
    private final int[] f18104l;

    /* renamed from: m */
    private final String[] f18105m;

    /* renamed from: n */
    private final int f18106n;

    /* renamed from: a */
    public static UrlTemplate m24562a(String str) {
        String[] strArr = new String[5];
        int[] iArr = new int[4];
        String[] strArr2 = new String[4];
        return new UrlTemplate(strArr, iArr, strArr2, m24560a(str, strArr, iArr, strArr2));
    }

    private UrlTemplate(String[] strArr, int[] iArr, String[] strArr2, int i) {
        this.f18103k = strArr;
        this.f18104l = iArr;
        this.f18105m = strArr2;
        this.f18106n = i;
    }

    /* renamed from: a */
    public String m24561a(String str, long j, int i, long j2) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            int i3 = this.f18106n;
            if (i2 < i3) {
                sb.append(this.f18103k[i2]);
                int[] iArr = this.f18104l;
                if (iArr[i2] == 1) {
                    sb.append(str);
                } else if (iArr[i2] == 2) {
                    sb.append(String.format(Locale.US, this.f18105m[i2], Long.valueOf(j)));
                } else if (iArr[i2] == 3) {
                    sb.append(String.format(Locale.US, this.f18105m[i2], Integer.valueOf(i)));
                } else if (iArr[i2] == 4) {
                    sb.append(String.format(Locale.US, this.f18105m[i2], Long.valueOf(j2)));
                }
                i2++;
            } else {
                sb.append(this.f18103k[i3]);
                return sb.toString();
            }
        }
    }

    /* renamed from: a */
    private static int m24560a(String str, String[] strArr, int[] iArr, String[] strArr2) {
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
            } else if (str.startsWith(f18097e, i)) {
                strArr[i2] = strArr[i2] + "$";
                i += 2;
            } else {
                int i3 = i + 1;
                int indexOf2 = str.indexOf("$", i3);
                String substring = str.substring(i3, indexOf2);
                if (substring.equals(f18093a)) {
                    iArr[i2] = 1;
                } else {
                    int indexOf3 = substring.indexOf("%0");
                    String str2 = f18098f;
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
                            if (hashCode == 38199441 && substring.equals(f18095c)) {
                                c = 1;
                            }
                        } else if (substring.equals(f18096d)) {
                            c = 2;
                        }
                    } else if (substring.equals(f18094b)) {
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
