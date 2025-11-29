package tencent.p121d6;

import java.util.Locale;

/* renamed from: tencent.d6.m */
/* loaded from: classes.dex */
public final class UrlTemplate {

    /* renamed from: a */
    public final String[] f7397a;

    /* renamed from: b */
    public final int[] f7398b;

    /* renamed from: c */
    public final String[] f7399c;

    /* renamed from: d */
    public final int f7400d;

    public UrlTemplate(String[] strArr, int[] iArr, String[] strArr2, int i) {
        this.f7397a = strArr;
        this.f7398b = iArr;
        this.f7399c = strArr2;
        this.f7400d = i;
    }

    /* renamed from: a */
    public String m9155a(String str, long j, int i, long j2) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            int i3 = this.f7400d;
            if (i2 < i3) {
                sb.append(this.f7397a[i2]);
                int[] iArr = this.f7398b;
                if (iArr[i2] == 1) {
                    sb.append(str);
                } else if (iArr[i2] == 2) {
                    sb.append(String.format(Locale.US, this.f7399c[i2], Long.valueOf(j)));
                } else if (iArr[i2] == 3) {
                    sb.append(String.format(Locale.US, this.f7399c[i2], Integer.valueOf(i)));
                } else if (iArr[i2] == 4) {
                    sb.append(String.format(Locale.US, this.f7399c[i2], Long.valueOf(j2)));
                }
                i2++;
            } else {
                sb.append(this.f7397a[i3]);
                return sb.toString();
            }
        }
    }
}
