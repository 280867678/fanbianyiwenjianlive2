package p067e.p170j.p171a.p172a.p205s0.p213s;

import android.text.Layout;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.s0.s.d */
/* loaded from: classes.dex */
public final class WebvttCssStyle {

    /* renamed from: a */
    public String f16005a;

    /* renamed from: b */
    public String f16006b;

    /* renamed from: c */
    public List<String> f16007c;

    /* renamed from: d */
    public String f16008d;

    /* renamed from: e */
    public String f16009e;

    /* renamed from: f */
    public int f16010f;

    /* renamed from: g */
    public boolean f16011g;

    /* renamed from: h */
    public int f16012h;

    /* renamed from: i */
    public boolean f16013i;

    /* renamed from: j */
    public int f16014j;

    /* renamed from: k */
    public int f16015k;

    /* renamed from: l */
    public int f16016l;

    /* renamed from: m */
    public int f16017m;

    /* renamed from: n */
    public int f16018n;

    /* renamed from: o */
    public float f16019o;

    /* renamed from: p */
    public Layout.Alignment f16020p;

    public WebvttCssStyle() {
        m6728l();
    }

    /* renamed from: a */
    public void m6745a(String[] strArr) {
        this.f16007c = Arrays.asList(strArr);
    }

    /* renamed from: b */
    public void m6742b(String str) {
        this.f16005a = str;
    }

    /* renamed from: c */
    public void m6739c(String str) {
        this.f16006b = str;
    }

    /* renamed from: d */
    public void m6736d(String str) {
        this.f16008d = str;
    }

    /* renamed from: e */
    public int m6735e() {
        return this.f16018n;
    }

    /* renamed from: f */
    public int m6734f() {
        if (this.f16016l == -1 && this.f16017m == -1) {
            return -1;
        }
        int i = 0;
        int i2 = this.f16016l == 1 ? 1 : 0;
        if (this.f16017m == 1) {
            i = 2;
        }
        return i2 | i;
    }

    /* renamed from: g */
    public Layout.Alignment m6733g() {
        return this.f16020p;
    }

    /* renamed from: h */
    public boolean m6732h() {
        return this.f16013i;
    }

    /* renamed from: i */
    public boolean m6731i() {
        return this.f16011g;
    }

    /* renamed from: j */
    public boolean m6730j() {
        return this.f16014j == 1;
    }

    /* renamed from: k */
    public boolean m6729k() {
        return this.f16015k == 1;
    }

    /* renamed from: l */
    public void m6728l() {
        this.f16005a = "";
        this.f16006b = "";
        this.f16007c = Collections.emptyList();
        this.f16008d = "";
        this.f16009e = null;
        this.f16011g = false;
        this.f16013i = false;
        this.f16014j = -1;
        this.f16015k = -1;
        this.f16016l = -1;
        this.f16017m = -1;
        this.f16018n = -1;
        this.f16020p = null;
    }

    /* renamed from: a */
    public int m6747a(String str, String str2, String[] strArr, String str3) {
        if (this.f16005a.isEmpty() && this.f16006b.isEmpty() && this.f16007c.isEmpty() && this.f16008d.isEmpty()) {
            return str2.isEmpty() ? 1 : 0;
        }
        int a = m6749a(m6749a(m6749a(0, this.f16005a, str, (int) AntiCollisionHashMap.MAXIMUM_CAPACITY), this.f16006b, str2, 2), this.f16008d, str3, 4);
        if (a == -1 || !Arrays.asList(strArr).containsAll(this.f16007c)) {
            return 0;
        }
        return a + (this.f16007c.size() * 4);
    }

    /* renamed from: b */
    public WebvttCssStyle m6741b(boolean z) {
        this.f16017m = z ? 1 : 0;
        return this;
    }

    /* renamed from: c */
    public WebvttCssStyle m6738c(boolean z) {
        this.f16015k = z ? 1 : 0;
        return this;
    }

    /* renamed from: d */
    public float m6737d() {
        return this.f16019o;
    }

    /* renamed from: b */
    public int m6744b() {
        if (this.f16011g) {
            return this.f16010f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    /* renamed from: c */
    public String m6740c() {
        return this.f16009e;
    }

    /* renamed from: b */
    public WebvttCssStyle m6743b(int i) {
        this.f16010f = i;
        this.f16011g = true;
        return this;
    }

    /* renamed from: a */
    public WebvttCssStyle m6746a(boolean z) {
        this.f16016l = z ? 1 : 0;
        return this;
    }

    /* renamed from: a */
    public WebvttCssStyle m6748a(String str) {
        this.f16009e = C4643i0.m6219j(str);
        return this;
    }

    /* renamed from: a */
    public int m6751a() {
        if (this.f16013i) {
            return this.f16012h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    /* renamed from: a */
    public WebvttCssStyle m6750a(int i) {
        this.f16012h = i;
        this.f16013i = true;
        return this;
    }

    /* renamed from: a */
    public static int m6749a(int i, String str, String str2, int i2) {
        if (str.isEmpty() || i == -1) {
            return i;
        }
        if (str.equals(str2)) {
            return i + i2;
        }
        return -1;
    }
}
