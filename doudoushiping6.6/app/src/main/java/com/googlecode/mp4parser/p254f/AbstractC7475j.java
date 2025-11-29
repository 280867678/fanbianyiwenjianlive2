package com.googlecode.mp4parser.p254f;

/* renamed from: com.googlecode.mp4parser.f.j */
/* loaded from: classes4.dex */
public abstract class AbstractC7475j {
    /* renamed from: a */
    public abstract void mo45116a(String str);

    /* renamed from: b */
    public abstract void mo45115b(String str);

    /* renamed from: c */
    public abstract void mo45114c(String str);

    /* renamed from: a */
    public static AbstractC7475j m45117a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            return new C7464a(cls.getSimpleName());
        }
        return new C7472h(cls.getSimpleName());
    }
}
