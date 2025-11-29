package p063c.p120j.p121a.p122a.p156n2.p165v;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.n2.v.f */
/* loaded from: classes.dex */
public final class C2408f {

    /* renamed from: f */
    private int f10180f;

    /* renamed from: h */
    private int f10182h;

    /* renamed from: o */
    private float f10189o;

    /* renamed from: a */
    private String f10175a = "";

    /* renamed from: b */
    private String f10176b = "";

    /* renamed from: c */
    private Set<String> f10177c = Collections.emptySet();

    /* renamed from: d */
    private String f10178d = "";

    /* renamed from: e */
    private String f10179e = null;

    /* renamed from: g */
    private boolean f10181g = false;

    /* renamed from: i */
    private boolean f10183i = false;

    /* renamed from: j */
    private int f10184j = -1;

    /* renamed from: k */
    private int f10185k = -1;

    /* renamed from: l */
    private int f10186l = -1;

    /* renamed from: m */
    private int f10187m = -1;

    /* renamed from: n */
    private int f10188n = -1;

    /* renamed from: p */
    private int f10190p = -1;

    /* renamed from: q */
    private boolean f10191q = false;

    /* renamed from: z */
    private static int m18842z(int i, String str, String str2, int i2) {
        if (str.isEmpty() || i == -1) {
            return i;
        }
        if (!str.equals(str2)) {
            return -1;
        }
        return i + i2;
    }

    /* renamed from: a */
    public int m18867a() {
        if (this.f10183i) {
            return this.f10182h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    /* renamed from: b */
    public boolean m18866b() {
        return this.f10191q;
    }

    /* renamed from: c */
    public int m18865c() {
        if (this.f10181g) {
            return this.f10180f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    /* renamed from: d */
    public String m18864d() {
        return this.f10179e;
    }

    /* renamed from: e */
    public float m18863e() {
        return this.f10189o;
    }

    /* renamed from: f */
    public int m18862f() {
        return this.f10188n;
    }

    /* renamed from: g */
    public int m18861g() {
        return this.f10190p;
    }

    /* renamed from: h */
    public int m18860h(String str, String str2, Set<String> set, String str3) {
        if (!this.f10175a.isEmpty() || !this.f10176b.isEmpty() || !this.f10177c.isEmpty() || !this.f10178d.isEmpty()) {
            int m18842z = m18842z(m18842z(m18842z(0, this.f10175a, str, 1073741824), this.f10176b, str2, 2), this.f10178d, str3, 4);
            if (m18842z != -1 && set.containsAll(this.f10177c)) {
                return m18842z + (this.f10177c.size() * 4);
            }
            return 0;
        }
        return TextUtils.isEmpty(str2) ? 1 : 0;
    }

    /* renamed from: i */
    public int m18859i() {
        int i = this.f10186l;
        if (i == -1 && this.f10187m == -1) {
            return -1;
        }
        int i2 = 0;
        int i3 = i == 1 ? 1 : 0;
        if (this.f10187m == 1) {
            i2 = 2;
        }
        return i3 | i2;
    }

    /* renamed from: j */
    public boolean m18858j() {
        return this.f10183i;
    }

    /* renamed from: k */
    public boolean m18857k() {
        return this.f10181g;
    }

    /* renamed from: l */
    public boolean m18856l() {
        return this.f10184j == 1;
    }

    /* renamed from: m */
    public boolean m18855m() {
        return this.f10185k == 1;
    }

    /* renamed from: n */
    public C2408f m18854n(int i) {
        this.f10182h = i;
        this.f10183i = true;
        return this;
    }

    /* renamed from: o */
    public C2408f m18853o(boolean z) {
        this.f10186l = z ? 1 : 0;
        return this;
    }

    /* renamed from: p */
    public C2408f m18852p(boolean z) {
        this.f10191q = z;
        return this;
    }

    /* renamed from: q */
    public C2408f m18851q(int i) {
        this.f10180f = i;
        this.f10181g = true;
        return this;
    }

    /* renamed from: r */
    public C2408f m18850r(String str) {
        this.f10179e = C2500p0.m18421U0(str);
        return this;
    }

    /* renamed from: s */
    public C2408f m18849s(boolean z) {
        this.f10187m = z ? 1 : 0;
        return this;
    }

    /* renamed from: t */
    public C2408f m18848t(int i) {
        this.f10190p = i;
        return this;
    }

    /* renamed from: u */
    public void m18847u(String[] strArr) {
        this.f10177c = new HashSet(Arrays.asList(strArr));
    }

    /* renamed from: v */
    public void m18846v(String str) {
        this.f10175a = str;
    }

    /* renamed from: w */
    public void m18845w(String str) {
        this.f10176b = str;
    }

    /* renamed from: x */
    public void m18844x(String str) {
        this.f10178d = str;
    }

    /* renamed from: y */
    public C2408f m18843y(boolean z) {
        this.f10185k = z ? 1 : 0;
        return this;
    }
}
