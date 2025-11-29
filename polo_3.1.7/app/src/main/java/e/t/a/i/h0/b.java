package e.t.a.i.h0;

import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.List;

/* compiled from: Emoji.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public final String f13874a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f13875b;

    /* renamed from: c  reason: collision with root package name */
    public final List<String> f13876c;

    /* renamed from: d  reason: collision with root package name */
    public final List<String> f13877d;

    /* renamed from: e  reason: collision with root package name */
    public final String f13878e;

    /* renamed from: f  reason: collision with root package name */
    public final String f13879f;

    /* renamed from: g  reason: collision with root package name */
    public final String f13880g;

    public b(String str, boolean z, List<String> list, List<String> list2, byte... bArr) {
        this.f13874a = str;
        this.f13875b = z;
        this.f13876c = Collections.unmodifiableList(list);
        this.f13877d = Collections.unmodifiableList(list2);
        try {
            this.f13878e = new String(bArr, "UTF-8");
            int length = c().length();
            String[] strArr = new String[length];
            String[] strArr2 = new String[length];
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                int codePointAt = c().codePointAt(i2);
                strArr[i3] = String.format("&#%d;", Integer.valueOf(codePointAt));
                i3++;
                strArr2[i3] = String.format("&#x%x;", Integer.valueOf(codePointAt));
                i2 += Character.charCount(codePointAt);
            }
            this.f13879f = a(strArr, i3);
            this.f13880g = a(strArr2, i3);
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException(e2);
        }
    }

    public final String a(String[] strArr, int i2) {
        String str = "";
        for (int i3 = 0; i3 < i2; i3++) {
            str = str + strArr[i3];
        }
        return str;
    }

    public List<String> b() {
        return this.f13877d;
    }

    public String c() {
        return this.f13878e;
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof b) && ((b) obj).c().equals(c());
    }

    public int hashCode() {
        return this.f13878e.hashCode();
    }

    public String toString() {
        return "Emoji{description='" + this.f13874a + "', supportsFitzpatrick=" + this.f13875b + ", aliases=" + this.f13876c + ", tags=" + this.f13877d + ", unicode='" + this.f13878e + "', htmlDec='" + this.f13879f + "', htmlHex='" + this.f13880g + "'}";
    }

    public List<String> a() {
        return this.f13876c;
    }
}
