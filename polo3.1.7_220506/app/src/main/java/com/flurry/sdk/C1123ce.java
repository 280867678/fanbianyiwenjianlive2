package com.flurry.sdk;

/* renamed from: com.flurry.sdk.ce */
/* loaded from: classes.dex */
public final class C1123ce {

    /* renamed from: a */
    public C1137cq f2559a = new C1137cq();

    /* renamed from: b */
    public C1130cj f2560b;

    /* renamed from: a */
    public final C1107by m19685a(String str) {
        C1130cj cjVar;
        if (str == null || (cjVar = this.f2560b) == null) {
            return null;
        }
        return cjVar.m19668a(str);
    }

    public final String toString() {
        return "Variant: {" + this.f2560b.toString() + "}";
    }
}
