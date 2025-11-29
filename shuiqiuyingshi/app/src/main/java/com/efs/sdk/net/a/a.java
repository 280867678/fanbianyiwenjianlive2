package com.efs.sdk.net.a;

import java.util.HashMap;

/* loaded from: classes7.dex */
public final class a {
    private static a c;

    /* renamed from: a  reason: collision with root package name */
    private HashMap<String, b> f1280a;

    /* renamed from: b  reason: collision with root package name */
    private HashMap<String, c> f1281b;

    public static a a() {
        if (c == null) {
            c = new a();
        }
        return c;
    }

    private a() {
        b();
    }

    private void b() {
        if (this.f1280a == null) {
            this.f1280a = new HashMap<>();
        }
        this.f1280a.clear();
    }

    public final b a(String str) {
        if (this.f1280a == null) {
            b();
        }
        b bVar = this.f1280a.get(str);
        if (bVar == null) {
            b bVar2 = new b();
            bVar2.f1294a = str;
            bVar2.f1295b = System.currentTimeMillis();
            this.f1280a.put(str, bVar2);
            return bVar2;
        }
        return bVar;
    }

    public final void b(String str) {
        HashMap<String, b> hashMap = this.f1280a;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return;
        }
        this.f1280a.remove(str);
    }

    public final c c(String str) {
        if (this.f1281b == null) {
            this.f1281b = new HashMap<>();
        }
        if (this.f1281b.containsKey(str)) {
            return this.f1281b.get(str);
        }
        c cVar = new c();
        cVar.A = str;
        cVar.C = System.currentTimeMillis();
        this.f1281b.put(str, cVar);
        return cVar;
    }

    public final void d(String str) {
        HashMap<String, c> hashMap = this.f1281b;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return;
        }
        this.f1281b.remove(str);
    }
}
