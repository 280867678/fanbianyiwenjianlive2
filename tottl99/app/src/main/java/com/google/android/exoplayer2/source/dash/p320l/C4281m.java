package com.google.android.exoplayer2.source.dash.p320l;

import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.source.dash.l.m */
/* loaded from: classes.dex */
public final class C4281m {

    /* renamed from: a */
    private final String[] f16122a;

    /* renamed from: b */
    private final int[] f16123b;

    /* renamed from: c */
    private final String[] f16124c;

    /* renamed from: d */
    private final int f16125d;

    private C4281m(String[] strArr, int[] iArr, String[] strArr2, int i) {
        this.f16122a = strArr;
        this.f16123b = iArr;
        this.f16124c = strArr2;
        this.f16125d = i;
    }

    /* renamed from: b */
    public static C4281m m18533b(String str) {
        String[] strArr = new String[5];
        int[] iArr = new int[4];
        String[] strArr2 = new String[4];
        return new C4281m(strArr, iArr, strArr2, m18534c(str, strArr, iArr, strArr2));
    }

    /* renamed from: c */
    private static int m18534c(String str, String[] strArr, int[] iArr, String[] strArr2) {
        String str2;
        strArr[0] = "";
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int indexOf = str.indexOf("$", i);
            char c = 65535;
            if (indexOf == -1) {
                String valueOf = String.valueOf(strArr[i2]);
                String valueOf2 = String.valueOf(str.substring(i));
                strArr[i2] = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
                i = str.length();
            } else if (indexOf != i) {
                String valueOf3 = String.valueOf(strArr[i2]);
                String valueOf4 = String.valueOf(str.substring(i, indexOf));
                strArr[i2] = valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3);
                i = indexOf;
            } else if (str.startsWith("$$", i)) {
                strArr[i2] = String.valueOf(strArr[i2]).concat("$");
                i += 2;
            } else {
                int i3 = i + 1;
                int indexOf2 = str.indexOf("$", i3);
                String substring = str.substring(i3, indexOf2);
                if (substring.equals("RepresentationID")) {
                    iArr[i2] = 1;
                } else {
                    int indexOf3 = substring.indexOf("%0");
                    if (indexOf3 != -1) {
                        str2 = substring.substring(indexOf3);
                        if (!str2.endsWith("d") && !str2.endsWith("x")) {
                            str2 = str2.concat("d");
                        }
                        substring = substring.substring(0, indexOf3);
                    } else {
                        str2 = "%01d";
                    }
                    substring.hashCode();
                    switch (substring.hashCode()) {
                        case -1950496919:
                            if (substring.equals("Number")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 2606829:
                            if (substring.equals("Time")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 38199441:
                            if (substring.equals("Bandwidth")) {
                                c = 2;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            iArr[i2] = 2;
                            break;
                        case 1:
                            iArr[i2] = 4;
                            break;
                        case 2:
                            iArr[i2] = 3;
                            break;
                        default:
                            throw new IllegalArgumentException(str.length() != 0 ? "Invalid template: ".concat(str) : new String("Invalid template: "));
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

    /* renamed from: a */
    public String mo15173a(String str, long j, int i, long j2) {
        String format;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            int i3 = this.f16125d;
            if (i2 >= i3) {
                sb.append(this.f16122a[i3]);
                return sb.toString();
            }
            sb.append(this.f16122a[i2]);
            int[] iArr = this.f16123b;
            if (iArr[i2] == 1) {
                sb.append(str);
            } else {
                if (iArr[i2] == 2) {
                    format = String.format(Locale.US, this.f16124c[i2], Long.valueOf(j));
                } else if (iArr[i2] == 3) {
                    format = String.format(Locale.US, this.f16124c[i2], Integer.valueOf(i));
                } else if (iArr[i2] == 4) {
                    format = String.format(Locale.US, this.f16124c[i2], Long.valueOf(j2));
                }
                sb.append(format);
            }
            i2++;
        }
    }
}
