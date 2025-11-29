package com.google.android.exoplayer2.source.dash.k;

import java.util.Locale;

/* compiled from: UrlTemplate.java */
/* loaded from: classes.dex */
public final class l {
    private static final String e = "RepresentationID";
    private static final String f = "Number";
    private static final String g = "Bandwidth";
    private static final String h = "Time";
    private static final String i = "$$";
    private static final String j = "%01d";
    private static final int k = 1;
    private static final int l = 2;
    private static final int m = 3;
    private static final int n = 4;

    /* renamed from: a  reason: collision with root package name */
    private final String[] f5188a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f5189b;

    /* renamed from: c  reason: collision with root package name */
    private final String[] f5190c;

    /* renamed from: d  reason: collision with root package name */
    private final int f5191d;

    private l(String[] strArr, int[] iArr, String[] strArr2, int i2) {
        this.f5188a = strArr;
        this.f5189b = iArr;
        this.f5190c = strArr2;
        this.f5191d = i2;
    }

    public static l a(String str) {
        String[] strArr = new String[5];
        int[] iArr = new int[4];
        String[] strArr2 = new String[4];
        return new l(strArr, iArr, strArr2, a(str, strArr, iArr, strArr2));
    }

    public String a(String str, long j2, int i2, long j3) {
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        while (true) {
            int i4 = this.f5191d;
            if (i3 < i4) {
                sb.append(this.f5188a[i3]);
                int[] iArr = this.f5189b;
                if (iArr[i3] == 1) {
                    sb.append(str);
                } else if (iArr[i3] == 2) {
                    sb.append(String.format(Locale.US, this.f5190c[i3], Long.valueOf(j2)));
                } else if (iArr[i3] == 3) {
                    sb.append(String.format(Locale.US, this.f5190c[i3], Integer.valueOf(i2)));
                } else if (iArr[i3] == 4) {
                    sb.append(String.format(Locale.US, this.f5190c[i3], Long.valueOf(j3)));
                }
                i3++;
            } else {
                sb.append(this.f5188a[i4]);
                return sb.toString();
            }
        }
    }

    private static int a(String str, String[] strArr, int[] iArr, String[] strArr2) {
        String str2;
        strArr[0] = "";
        int i2 = 0;
        int i3 = 0;
        while (i2 < str.length()) {
            int indexOf = str.indexOf("$", i2);
            char c2 = 65535;
            if (indexOf == -1) {
                strArr[i3] = strArr[i3] + str.substring(i2);
                i2 = str.length();
            } else if (indexOf != i2) {
                strArr[i3] = strArr[i3] + str.substring(i2, indexOf);
                i2 = indexOf;
            } else if (str.startsWith(i, i2)) {
                strArr[i3] = strArr[i3] + "$";
                i2 += 2;
            } else {
                int i4 = i2 + 1;
                int indexOf2 = str.indexOf("$", i4);
                String substring = str.substring(i4, indexOf2);
                if (substring.equals(e)) {
                    iArr[i3] = 1;
                } else {
                    int indexOf3 = substring.indexOf("%0");
                    if (indexOf3 != -1) {
                        str2 = substring.substring(indexOf3);
                        if (!str2.endsWith("d")) {
                            str2 = str2 + "d";
                        }
                        substring = substring.substring(0, indexOf3);
                    } else {
                        str2 = j;
                    }
                    int hashCode = substring.hashCode();
                    if (hashCode != -1950496919) {
                        if (hashCode != 2606829) {
                            if (hashCode == 38199441 && substring.equals(g)) {
                                c2 = 1;
                            }
                        } else if (substring.equals(h)) {
                            c2 = 2;
                        }
                    } else if (substring.equals(f)) {
                        c2 = 0;
                    }
                    if (c2 == 0) {
                        iArr[i3] = 2;
                    } else if (c2 == 1) {
                        iArr[i3] = 3;
                    } else if (c2 == 2) {
                        iArr[i3] = 4;
                    } else {
                        throw new IllegalArgumentException("Invalid template: " + str);
                    }
                    strArr2[i3] = str2;
                }
                i3++;
                strArr[i3] = "";
                i2 = indexOf2 + 1;
            }
        }
        return i3;
    }
}
