package com.efs.sdk.net.p315a;

import java.util.HashMap;

/* renamed from: com.efs.sdk.net.a.a */
/* loaded from: classes.dex */
public final class C4238a {

    /* renamed from: c */
    private static C4238a f15582c;

    /* renamed from: a */
    private HashMap<String, C4253b> f15583a;

    /* renamed from: b */
    private HashMap<String, C4254c> f15584b;

    private C4238a() {
        m13385b();
    }

    /* renamed from: a */
    public static C4238a m13387a() {
        if (f15582c == null) {
            f15582c = new C4238a();
        }
        return f15582c;
    }

    /* renamed from: b */
    private void m13385b() {
        if (this.f15583a == null) {
            this.f15583a = new HashMap<>();
        }
        this.f15583a.clear();
    }

    /* renamed from: a */
    public final C4253b m13386a(String str) {
        if (this.f15583a == null) {
            m13385b();
        }
        C4253b c4253b = this.f15583a.get(str);
        if (c4253b == null) {
            C4253b c4253b2 = new C4253b();
            c4253b2.f15602a = str;
            c4253b2.f15603b = System.currentTimeMillis();
            this.f15583a.put(str, c4253b2);
            return c4253b2;
        }
        return c4253b;
    }

    /* renamed from: b */
    public final void m13384b(String str) {
        HashMap<String, C4253b> hashMap = this.f15583a;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return;
        }
        this.f15583a.remove(str);
    }

    /* renamed from: c */
    public final C4254c m13383c(String str) {
        if (this.f15584b == null) {
            this.f15584b = new HashMap<>();
        }
        if (this.f15584b.containsKey(str)) {
            return this.f15584b.get(str);
        }
        C4254c c4254c = new C4254c();
        c4254c.f15637A = str;
        c4254c.f15639C = System.currentTimeMillis();
        this.f15584b.put(str, c4254c);
        return c4254c;
    }

    /* renamed from: d */
    public final void m13382d(String str) {
        HashMap<String, C4254c> hashMap = this.f15584b;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return;
        }
        this.f15584b.remove(str);
    }
}
