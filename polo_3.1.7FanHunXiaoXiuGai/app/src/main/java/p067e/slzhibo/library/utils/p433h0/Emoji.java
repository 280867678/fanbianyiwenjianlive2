package p067e.slzhibo.library.utils.p433h0;

import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.List;

/* renamed from: e.t.a.i.h0.b */
/* loaded from: classes2.dex */
public class Emoji {

    /* renamed from: a */
    public final String f20076a;

    /* renamed from: b */
    public final boolean f20077b;

    /* renamed from: c */
    public final List<String> f20078c;

    /* renamed from: d */
    public final List<String> f20079d;

    /* renamed from: e */
    public final String f20080e;

    /* renamed from: f */
    public final String f20081f;

    /* renamed from: g */
    public final String f20082g;

    public Emoji(String str, boolean z, List<String> list, List<String> list2, byte... bArr) {
        this.f20076a = str;
        this.f20077b = z;
        this.f20078c = Collections.unmodifiableList(list);
        this.f20079d = Collections.unmodifiableList(list2);
        try {
            this.f20080e = new String(bArr, "UTF-8");
            int length = m1514c().length();
            String[] strArr = new String[length];
            String[] strArr2 = new String[length];
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int codePointAt = m1514c().codePointAt(i);
                strArr[i2] = String.format("&#%d;", Integer.valueOf(codePointAt));
                i2++;
                strArr2[i2] = String.format("&#x%x;", Integer.valueOf(codePointAt));
                i += Character.charCount(codePointAt);
            }
            this.f20081f = m1516a(strArr, i2);
            this.f20082g = m1516a(strArr2, i2);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public final String m1516a(String[] strArr, int i) {
        String str = "";
        for (int i2 = 0; i2 < i; i2++) {
            str = str + strArr[i2];
        }
        return str;
    }

    /* renamed from: b */
    public List<String> m1515b() {
        return this.f20079d;
    }

    /* renamed from: c */
    public String m1514c() {
        return this.f20080e;
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof Emoji) && ((Emoji) obj).m1514c().equals(m1514c());
    }

    public int hashCode() {
        return this.f20080e.hashCode();
    }

    public String toString() {
        return "Emoji{description='" + this.f20076a + "', supportsFitzpatrick=" + this.f20077b + ", aliases=" + this.f20078c + ", tags=" + this.f20079d + ", unicode='" + this.f20080e + "', htmlDec='" + this.f20081f + "', htmlHex='" + this.f20082g + "'}";
    }

    /* renamed from: a */
    public List<String> m1517a() {
        return this.f20078c;
    }
}
