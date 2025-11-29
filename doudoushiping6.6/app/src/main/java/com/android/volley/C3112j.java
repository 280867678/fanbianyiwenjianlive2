package com.android.volley;

import com.android.volley.AbstractC3098b;

/* renamed from: com.android.volley.j */
/* loaded from: classes2.dex */
public class C3112j<T> {

    /* renamed from: a */
    public final T f9339a;

    /* renamed from: b */
    public final AbstractC3098b.C3099a f9340b;

    /* renamed from: c */
    public final VolleyError f9341c;

    /* renamed from: d */
    public boolean f9342d;

    /* renamed from: com.android.volley.j$a */
    /* loaded from: classes2.dex */
    public interface AbstractC3113a {
        /* renamed from: a */
        void mo61590a(VolleyError volleyError);
    }

    /* renamed from: com.android.volley.j$b */
    /* loaded from: classes2.dex */
    public interface AbstractC3114b<T> {
        /* renamed from: a */
        void mo61588a(T t);
    }

    /* renamed from: a */
    public static <T> C3112j<T> m61709a(T t, AbstractC3098b.C3099a aVar) {
        return new C3112j<>(t, aVar);
    }

    /* renamed from: a */
    public static <T> C3112j<T> m61710a(VolleyError volleyError) {
        return new C3112j<>(volleyError);
    }

    /* renamed from: a */
    public boolean m61711a() {
        return this.f9341c == null;
    }

    private C3112j(T t, AbstractC3098b.C3099a aVar) {
        this.f9342d = false;
        this.f9339a = t;
        this.f9340b = aVar;
        this.f9341c = null;
    }

    private C3112j(VolleyError volleyError) {
        this.f9342d = false;
        this.f9339a = null;
        this.f9340b = null;
        this.f9341c = volleyError;
    }
}
