package com.efs.sdk.net.p311a;

import java.util.HashMap;

/* renamed from: com.efs.sdk.net.a.a */
/* loaded from: classes.dex */
public final class C4143a {

    /* renamed from: c */
    private static C4143a f15397c;

    /* renamed from: a */
    private HashMap<String, C4158b> f15398a;

    /* renamed from: b */
    private HashMap<String, C4159c> f15399b;

    private C4143a() {
        m17966b();
    }

    /* renamed from: a */
    public static C4143a m17965a() {
        if (f15397c == null) {
            f15397c = new C4143a();
        }
        return f15397c;
    }

    /* renamed from: b */
    private void m17966b() {
        if (this.f15398a == null) {
            this.f15398a = new HashMap<>();
        }
        this.f15398a.clear();
    }

    /* renamed from: a */
    public final C4158b mo14651a(String str) {
        if (this.f15398a == null) {
            m17966b();
        }
        C4158b c4158b = this.f15398a.get(str);
        if (c4158b == null) {
            C4158b c4158b2 = new C4158b();
            c4158b2.f15417a = str;
            c4158b2.f15418b = System.currentTimeMillis();
            this.f15398a.put(str, c4158b2);
            return c4158b2;
        }
        return c4158b;
    }

    /* renamed from: b */
    public final void mo14652b(String str) {
        HashMap<String, C4158b> hashMap = this.f15398a;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return;
        }
        this.f15398a.remove(str);
    }

    /* renamed from: c */
    public final C4159c mo14653c(String str) {
        if (this.f15399b == null) {
            this.f15399b = new HashMap<>();
        }
        if (this.f15399b.containsKey(str)) {
            return this.f15399b.get(str);
        }
        C4159c c4159c = new C4159c();
        c4159c.f15452A = str;
        c4159c.f15454C = System.currentTimeMillis();
        this.f15399b.put(str, c4159c);
        return c4159c;
    }

    /* renamed from: d */
    public final void mo14654d(String str) {
        HashMap<String, C4159c> hashMap = this.f15399b;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return;
        }
        this.f15399b.remove(str);
    }
}
