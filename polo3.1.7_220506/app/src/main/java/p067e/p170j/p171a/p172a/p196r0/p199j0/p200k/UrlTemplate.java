package p067e.p170j.p171a.p172a.p196r0.p199j0.p200k;

import java.util.Locale;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.PhotoMetadataUtils;

/* renamed from: e.j.a.a.r0.j0.k.l */
/* loaded from: classes.dex */
public final class UrlTemplate {

    /* renamed from: a */
    public final String[] f15263a;

    /* renamed from: b */
    public final int[] f15264b;

    /* renamed from: c */
    public final String[] f15265c;

    /* renamed from: d */
    public final int f15266d;

    public UrlTemplate(String[] strArr, int[] iArr, String[] strArr2, int i) {
        this.f15263a = strArr;
        this.f15264b = iArr;
        this.f15265c = strArr2;
        this.f15266d = i;
    }

    /* renamed from: a */
    public static UrlTemplate m7330a(String str) {
        String[] strArr = new String[5];
        int[] iArr = new int[4];
        String[] strArr2 = new String[4];
        return new UrlTemplate(strArr, iArr, strArr2, m7328a(str, strArr, iArr, strArr2));
    }

    /* renamed from: a */
    public String m7329a(String str, long j, int i, long j2) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            int i3 = this.f15266d;
            if (i2 < i3) {
                sb.append(this.f15263a[i2]);
                int[] iArr = this.f15264b;
                if (iArr[i2] == 1) {
                    sb.append(str);
                } else if (iArr[i2] == 2) {
                    sb.append(String.format(Locale.US, this.f15265c[i2], Long.valueOf(j)));
                } else if (iArr[i2] == 3) {
                    sb.append(String.format(Locale.US, this.f15265c[i2], Integer.valueOf(i)));
                } else if (iArr[i2] == 4) {
                    sb.append(String.format(Locale.US, this.f15265c[i2], Long.valueOf(j2)));
                }
                i2++;
            } else {
                sb.append(this.f15263a[i3]);
                return sb.toString();
            }
        }
    }

    /* renamed from: a */
    public static int m7328a(String str, String[] strArr, int[] iArr, String[] strArr2) {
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
            } else if (str.startsWith("$$", i)) {
                strArr[i2] = strArr[i2] + "$";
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
                        if (!str2.endsWith(PhotoMetadataUtils.f19744a)) {
                            str2 = str2 + PhotoMetadataUtils.f19744a;
                        }
                        substring = substring.substring(0, indexOf3);
                    } else {
                        str2 = "%01d";
                    }
                    int hashCode = substring.hashCode();
                    if (hashCode != -1950496919) {
                        if (hashCode != 2606829) {
                            if (hashCode == 38199441 && substring.equals("Bandwidth")) {
                                c = 1;
                            }
                        } else if (substring.equals("Time")) {
                            c = 2;
                        }
                    } else if (substring.equals("Number")) {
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
