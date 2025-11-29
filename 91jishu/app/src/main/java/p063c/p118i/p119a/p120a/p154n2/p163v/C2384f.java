package p063c.p118i.p119a.p120a.p154n2.p163v;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.n2.v.f */
/* loaded from: classes.dex */
public final class C2384f {

    /* renamed from: f */
    private int f10152f;

    /* renamed from: h */
    private int f10154h;

    /* renamed from: o */
    private float f10161o;

    /* renamed from: a */
    private String f10147a = "";

    /* renamed from: b */
    private String f10148b = "";

    /* renamed from: c */
    private Set<String> f10149c = Collections.emptySet();

    /* renamed from: d */
    private String f10150d = "";

    /* renamed from: e */
    private String f10151e = null;

    /* renamed from: g */
    private boolean f10153g = false;

    /* renamed from: i */
    private boolean f10155i = false;

    /* renamed from: j */
    private int f10156j = -1;

    /* renamed from: k */
    private int f10157k = -1;

    /* renamed from: l */
    private int f10158l = -1;

    /* renamed from: m */
    private int f10159m = -1;

    /* renamed from: n */
    private int f10160n = -1;

    /* renamed from: p */
    private int f10162p = -1;

    /* renamed from: q */
    private boolean f10163q = false;

    /* renamed from: z */
    private static int m17835z(int i, String str, String str2, int i2) {
        if (str.isEmpty() || i == -1) {
            return i;
        }
        if (!str.equals(str2)) {
            return -1;
        }
        return i + i2;
    }

    /* renamed from: a */
    public int m17860a() {
        if (this.f10155i) {
            return this.f10154h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    /* renamed from: b */
    public boolean m17859b() {
        return this.f10163q;
    }

    /* renamed from: c */
    public int m17858c() {
        if (this.f10153g) {
            return this.f10152f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    /* renamed from: d */
    public String m17857d() {
        return this.f10151e;
    }

    /* renamed from: e */
    public float m17856e() {
        return this.f10161o;
    }

    /* renamed from: f */
    public int m17855f() {
        return this.f10160n;
    }

    /* renamed from: g */
    public int m17854g() {
        return this.f10162p;
    }

    /* renamed from: h */
    public int m17853h(String str, String str2, Set<String> set, String str3) {
        if (!this.f10147a.isEmpty() || !this.f10148b.isEmpty() || !this.f10149c.isEmpty() || !this.f10150d.isEmpty()) {
            int m17835z = m17835z(m17835z(m17835z(0, this.f10147a, str, 1073741824), this.f10148b, str2, 2), this.f10150d, str3, 4);
            if (m17835z != -1 && set.containsAll(this.f10149c)) {
                return m17835z + (this.f10149c.size() * 4);
            }
            return 0;
        }
        return TextUtils.isEmpty(str2) ? 1 : 0;
    }

    /* renamed from: i */
    public int m17852i() {
        int i = this.f10158l;
        if (i == -1 && this.f10159m == -1) {
            return -1;
        }
        int i2 = 0;
        int i3 = i == 1 ? 1 : 0;
        if (this.f10159m == 1) {
            i2 = 2;
        }
        return i3 | i2;
    }

    /* renamed from: j */
    public boolean m17851j() {
        return this.f10155i;
    }

    /* renamed from: k */
    public boolean m17850k() {
        return this.f10153g;
    }

    /* renamed from: l */
    public boolean m17849l() {
        return this.f10156j == 1;
    }

    /* renamed from: m */
    public boolean m17848m() {
        return this.f10157k == 1;
    }

    /* renamed from: n */
    public C2384f m17847n(int i) {
        this.f10154h = i;
        this.f10155i = true;
        return this;
    }

    /* renamed from: o */
    public C2384f m17846o(boolean z) {
        this.f10158l = z ? 1 : 0;
        return this;
    }

    /* renamed from: p */
    public C2384f m17845p(boolean z) {
        this.f10163q = z;
        return this;
    }

    /* renamed from: q */
    public C2384f m17844q(int i) {
        this.f10152f = i;
        this.f10153g = true;
        return this;
    }

    /* renamed from: r */
    public C2384f m17843r(String str) {
        this.f10151e = C2476p0.m17414U0(str);
        return this;
    }

    /* renamed from: s */
    public C2384f m17842s(boolean z) {
        this.f10159m = z ? 1 : 0;
        return this;
    }

    /* renamed from: t */
    public C2384f m17841t(int i) {
        this.f10162p = i;
        return this;
    }

    /* renamed from: u */
    public void m17840u(String[] strArr) {
        this.f10149c = new HashSet(Arrays.asList(strArr));
    }

    /* renamed from: v */
    public void m17839v(String str) {
        this.f10147a = str;
    }

    /* renamed from: w */
    public void m17838w(String str) {
        this.f10148b = str;
    }

    /* renamed from: x */
    public void m17837x(String str) {
        this.f10150d = str;
    }

    /* renamed from: y */
    public C2384f m17836y(boolean z) {
        this.f10157k = z ? 1 : 0;
        return this;
    }
}
