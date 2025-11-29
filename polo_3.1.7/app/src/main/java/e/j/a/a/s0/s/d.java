package e.j.a.a.s0.s;

import android.text.Layout;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import e.j.a.a.w0.i0;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: WebvttCssStyle.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public String f10542a;

    /* renamed from: b  reason: collision with root package name */
    public String f10543b;

    /* renamed from: c  reason: collision with root package name */
    public List<String> f10544c;

    /* renamed from: d  reason: collision with root package name */
    public String f10545d;

    /* renamed from: e  reason: collision with root package name */
    public String f10546e;

    /* renamed from: f  reason: collision with root package name */
    public int f10547f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f10548g;

    /* renamed from: h  reason: collision with root package name */
    public int f10549h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f10550i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public float o;
    public Layout.Alignment p;

    public d() {
        l();
    }

    public void a(String[] strArr) {
        this.f10544c = Arrays.asList(strArr);
    }

    public void b(String str) {
        this.f10542a = str;
    }

    public void c(String str) {
        this.f10543b = str;
    }

    public void d(String str) {
        this.f10545d = str;
    }

    public int e() {
        return this.n;
    }

    public int f() {
        if (this.l == -1 && this.m == -1) {
            return -1;
        }
        int i2 = 0;
        int i3 = this.l == 1 ? 1 : 0;
        if (this.m == 1) {
            i2 = 2;
        }
        return i3 | i2;
    }

    public Layout.Alignment g() {
        return this.p;
    }

    public boolean h() {
        return this.f10550i;
    }

    public boolean i() {
        return this.f10548g;
    }

    public boolean j() {
        return this.j == 1;
    }

    public boolean k() {
        return this.k == 1;
    }

    public void l() {
        this.f10542a = "";
        this.f10543b = "";
        this.f10544c = Collections.emptyList();
        this.f10545d = "";
        this.f10546e = null;
        this.f10548g = false;
        this.f10550i = false;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.p = null;
    }

    public int a(String str, String str2, String[] strArr, String str3) {
        if (this.f10542a.isEmpty() && this.f10543b.isEmpty() && this.f10544c.isEmpty() && this.f10545d.isEmpty()) {
            return str2.isEmpty() ? 1 : 0;
        }
        int a2 = a(a(a(0, this.f10542a, str, (int) AntiCollisionHashMap.MAXIMUM_CAPACITY), this.f10543b, str2, 2), this.f10545d, str3, 4);
        if (a2 == -1 || !Arrays.asList(strArr).containsAll(this.f10544c)) {
            return 0;
        }
        return a2 + (this.f10544c.size() * 4);
    }

    public d b(boolean z) {
        this.m = z ? 1 : 0;
        return this;
    }

    public d c(boolean z) {
        this.k = z ? 1 : 0;
        return this;
    }

    public float d() {
        return this.o;
    }

    public int b() {
        if (this.f10548g) {
            return this.f10547f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    public String c() {
        return this.f10546e;
    }

    public d b(int i2) {
        this.f10547f = i2;
        this.f10548g = true;
        return this;
    }

    public d a(boolean z) {
        this.l = z ? 1 : 0;
        return this;
    }

    public d a(String str) {
        this.f10546e = i0.j(str);
        return this;
    }

    public int a() {
        if (this.f10550i) {
            return this.f10549h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public d a(int i2) {
        this.f10549h = i2;
        this.f10550i = true;
        return this;
    }

    public static int a(int i2, String str, String str2, int i3) {
        if (str.isEmpty() || i2 == -1) {
            return i2;
        }
        if (str.equals(str2)) {
            return i2 + i3;
        }
        return -1;
    }
}
