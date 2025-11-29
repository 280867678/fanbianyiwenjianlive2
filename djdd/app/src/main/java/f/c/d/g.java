package f.c.d;

import f.d.h.a;

/* compiled from: MethodEnum.java */
/* loaded from: classes.dex */
public enum g {
    GET("GET"),
    POST(a.b.POST),
    HEAD("HEAD"),
    PATCH("PATCH");
    

    /* renamed from: a  reason: collision with root package name */
    private String f11524a;

    g(String str) {
        this.f11524a = str;
    }

    public final String a() {
        return this.f11524a;
    }
}
