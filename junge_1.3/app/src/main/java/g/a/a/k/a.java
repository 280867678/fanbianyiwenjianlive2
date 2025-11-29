package g.a.a.k;

import g.a.a.e;

/* loaded from: classes.dex */
public abstract class a<T> {

    /* renamed from: a  reason: collision with root package name */
    public final g.a.a.a<T, ?> f3529a;

    /* renamed from: b  reason: collision with root package name */
    public final e<T> f3530b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3531c;

    /* renamed from: d  reason: collision with root package name */
    public final String[] f3532d;

    /* renamed from: e  reason: collision with root package name */
    public final Thread f3533e = Thread.currentThread();

    public a(g.a.a.a<T, ?> aVar, String str, String[] strArr) {
        this.f3529a = aVar;
        this.f3530b = new e<>(aVar);
        this.f3531c = str;
        this.f3532d = strArr;
    }
}
