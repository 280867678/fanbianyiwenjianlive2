package com.one.cucumber.p282e;

/* renamed from: com.one.cucumber.e.b */
/* loaded from: classes3.dex */
public class C8940b {

    /* renamed from: com.one.cucumber.e.b$a */
    /* loaded from: classes4.dex */
    public static class C8941a {

        /* renamed from: a */
        public static final int f29466a = 1;

        /* renamed from: b */
        public static final int f29467b = 2;
    }

    /* renamed from: a */
    public static <T> C8949d<T> m41306a(String str, Class<T> cls) {
        return new C8949d().m41251a(str, (Class) cls);
    }

    /* renamed from: a */
    public static C8949d<String> m41307a(String str) {
        return new C8949d().m41251a(str, String.class);
    }

    /* renamed from: b */
    public static <T> C8949d<T> m41304b(String str, Class<T> cls) {
        return m41306a(str, cls);
    }

    /* renamed from: b */
    public static C8949d<String> m41305b(String str) {
        return m41307a(str);
    }

    /* renamed from: c */
    public static <T> C8949d<T> m41302c(String str, Class<T> cls) {
        return m41306a(str, cls).m41248b();
    }

    /* renamed from: c */
    public static C8949d<String> m41303c(String str) {
        return m41302c(str, String.class);
    }
}
