package p063c.p118i.p119a.p120a.p154n2.p163v;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.n2.v.f */
/* loaded from: classes.dex */
public final class C2366f {

    /* renamed from: f */
    private int f10146f;

    /* renamed from: h */
    private int f10148h;

    /* renamed from: o */
    private float f10155o;

    /* renamed from: a */
    private String f10141a = "";

    /* renamed from: b */
    private String f10142b = "";

    /* renamed from: c */
    private Set<String> f10143c = Collections.emptySet();

    /* renamed from: d */
    private String f10144d = "";

    /* renamed from: e */
    private String f10145e = null;

    /* renamed from: g */
    private boolean f10147g = false;

    /* renamed from: i */
    private boolean f10149i = false;

    /* renamed from: j */
    private int f10150j = -1;

    /* renamed from: k */
    private int f10151k = -1;

    /* renamed from: l */
    private int f10152l = -1;

    /* renamed from: m */
    private int f10153m = -1;

    /* renamed from: n */
    private int f10154n = -1;

    /* renamed from: p */
    private int f10156p = -1;

    /* renamed from: q */
    private boolean f10157q = false;

    /* renamed from: z */
    private static int m11422z(int i, String str, String str2, int i2) {
        if (str.isEmpty() || i == -1) {
            return i;
        }
        if (!str.equals(str2)) {
            return -1;
        }
        return i + i2;
    }

    /* renamed from: a */
    public int mo8684a() {
        if (this.f10149i) {
            return this.f10148h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    /* renamed from: b */
    public boolean mo8685b() {
        return this.f10157q;
    }

    /* renamed from: c */
    public int mo8686c() {
        if (this.f10147g) {
            return this.f10146f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    /* renamed from: d */
    public String mo8687d() {
        return this.f10145e;
    }

    /* renamed from: e */
    public float mo8688e() {
        return this.f10155o;
    }

    /* renamed from: f */
    public int mo8689f() {
        return this.f10154n;
    }

    /* renamed from: g */
    public int mo8690g() {
        return this.f10156p;
    }

    /* renamed from: h */
    public int mo8691h(String str, String str2, Set<String> set, String str3) {
        if (!this.f10141a.isEmpty() || !this.f10142b.isEmpty() || !this.f10143c.isEmpty() || !this.f10144d.isEmpty()) {
            int m11422z = m11422z(m11422z(m11422z(0, this.f10141a, str, 1073741824), this.f10142b, str2, 2), this.f10144d, str3, 4);
            if (m11422z != -1 && set.containsAll(this.f10143c)) {
                return m11422z + (this.f10143c.size() * 4);
            }
            return 0;
        }
        return TextUtils.isEmpty(str2) ? 1 : 0;
    }

    /* renamed from: i */
    public int mo8692i() {
        int i = this.f10152l;
        if (i == -1 && this.f10153m == -1) {
            return -1;
        }
        int i2 = 0;
        int i3 = i == 1 ? 1 : 0;
        if (this.f10153m == 1) {
            i2 = 2;
        }
        return i3 | i2;
    }

    /* renamed from: j */
    public boolean mo8693j() {
        return this.f10149i;
    }

    /* renamed from: k */
    public boolean mo8694k() {
        return this.f10147g;
    }

    /* renamed from: l */
    public boolean mo8695l() {
        return this.f10150j == 1;
    }

    /* renamed from: m */
    public boolean mo8696m() {
        return this.f10151k == 1;
    }

    /* renamed from: n */
    public C2366f mo8697n(int i) {
        this.f10148h = i;
        this.f10149i = true;
        return this;
    }

    /* renamed from: o */
    public C2366f mo8698o(boolean z) {
        this.f10152l = z ? 1 : 0;
        return this;
    }

    /* renamed from: p */
    public C2366f mo8699p(boolean z) {
        this.f10157q = z;
        return this;
    }

    /* renamed from: q */
    public C2366f mo8700q(int i) {
        this.f10146f = i;
        this.f10147g = true;
        return this;
    }

    /* renamed from: r */
    public C2366f mo8701r(String str) {
        this.f10145e = C2458p0.m11935U0(str);
        return this;
    }

    /* renamed from: s */
    public C2366f mo8702s(boolean z) {
        this.f10153m = z ? 1 : 0;
        return this;
    }

    /* renamed from: t */
    public C2366f mo8703t(int i) {
        this.f10156p = i;
        return this;
    }

    /* renamed from: u */
    public void mo8704u(String[] strArr) {
        this.f10143c = new HashSet(Arrays.asList(strArr));
    }

    /* renamed from: v */
    public void mo8705v(String str) {
        this.f10141a = str;
    }

    /* renamed from: w */
    public void mo8706w(String str) {
        this.f10142b = str;
    }

    /* renamed from: x */
    public void mo8707x(String str) {
        this.f10144d = str;
    }

    /* renamed from: y */
    public C2366f mo8708y(boolean z) {
        this.f10151k = z ? 1 : 0;
        return this;
    }
}
