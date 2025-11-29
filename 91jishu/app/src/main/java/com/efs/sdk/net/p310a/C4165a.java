package com.efs.sdk.net.p310a;

import java.util.HashMap;

/* renamed from: com.efs.sdk.net.a.a */
/* loaded from: classes.dex */
public final class C4165a {

    /* renamed from: c */
    private static C4165a f15409c;

    /* renamed from: a */
    private HashMap<String, C4180b> f15410a;

    /* renamed from: b */
    private HashMap<String, C4181c> f15411b;

    private C4165a() {
        m12474b();
    }

    /* renamed from: a */
    public static C4165a m12476a() {
        if (f15409c == null) {
            f15409c = new C4165a();
        }
        return f15409c;
    }

    /* renamed from: b */
    private void m12474b() {
        if (this.f15410a == null) {
            this.f15410a = new HashMap<>();
        }
        this.f15410a.clear();
    }

    /* renamed from: a */
    public final C4180b m12475a(String str) {
        if (this.f15410a == null) {
            m12474b();
        }
        C4180b c4180b = this.f15410a.get(str);
        if (c4180b == null) {
            C4180b c4180b2 = new C4180b();
            c4180b2.f15429a = str;
            c4180b2.f15430b = System.currentTimeMillis();
            this.f15410a.put(str, c4180b2);
            return c4180b2;
        }
        return c4180b;
    }

    /* renamed from: b */
    public final void m12473b(String str) {
        HashMap<String, C4180b> hashMap = this.f15410a;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return;
        }
        this.f15410a.remove(str);
    }

    /* renamed from: c */
    public final C4181c m12472c(String str) {
        if (this.f15411b == null) {
            this.f15411b = new HashMap<>();
        }
        if (this.f15411b.containsKey(str)) {
            return this.f15411b.get(str);
        }
        C4181c c4181c = new C4181c();
        c4181c.f15464A = str;
        c4181c.f15466C = System.currentTimeMillis();
        this.f15411b.put(str, c4181c);
        return c4181c;
    }

    /* renamed from: d */
    public final void m12471d(String str) {
        HashMap<String, C4181c> hashMap = this.f15411b;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return;
        }
        this.f15411b.remove(str);
    }
}
