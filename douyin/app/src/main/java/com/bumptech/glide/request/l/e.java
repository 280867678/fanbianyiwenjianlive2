package com.bumptech.glide.request.l;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.l.f;

/* compiled from: NoTransition.java */
/* loaded from: classes.dex */
public class e<R> implements f<R> {

    /* renamed from: a  reason: collision with root package name */
    static final e<?> f4218a = new e<>();

    /* renamed from: b  reason: collision with root package name */
    private static final g<?> f4219b = new a();

    /* compiled from: NoTransition.java */
    /* loaded from: classes.dex */
    public static class a<R> implements g<R> {
        @Override // com.bumptech.glide.request.l.g
        public f<R> a(DataSource dataSource, boolean z) {
            return e.f4218a;
        }
    }

    public static <R> f<R> a() {
        return f4218a;
    }

    public static <R> g<R> b() {
        return (g<R>) f4219b;
    }

    @Override // com.bumptech.glide.request.l.f
    public boolean a(Object obj, f.a aVar) {
        return false;
    }
}
