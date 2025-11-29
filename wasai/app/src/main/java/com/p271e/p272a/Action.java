package com.p271e.p272a;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.p271e.p272a.Picasso;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: com.e.a.a */
/* loaded from: classes.dex */
abstract class Action<T> {

    /* renamed from: a */
    final Picasso f14569a;

    /* renamed from: b */
    final C2999w f14570b;

    /* renamed from: c */
    final WeakReference<T> f14571c;

    /* renamed from: d */
    final boolean f14572d;

    /* renamed from: e */
    final int f14573e;

    /* renamed from: f */
    final int f14574f;

    /* renamed from: g */
    final int f14575g;

    /* renamed from: h */
    final Drawable f14576h;

    /* renamed from: i */
    final String f14577i;

    /* renamed from: j */
    final Object f14578j;

    /* renamed from: k */
    boolean f14579k;

    /* renamed from: l */
    boolean f14580l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo10122a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo10121a(Bitmap bitmap, Picasso.EnumC2994d dVar);

    /* compiled from: Action.java */
    /* renamed from: com.e.a.a$a */
    /* loaded from: classes.dex */
    static class C2956a<M> extends WeakReference<M> {

        /* renamed from: a */
        final Action f14581a;

        public C2956a(Action aVar, M m, ReferenceQueue<? super M> referenceQueue) {
            super(m, referenceQueue);
            this.f14581a = aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Action(Picasso tVar, T t, C2999w wVar, int i, int i2, int i3, Drawable drawable, String str, Object obj, boolean z) {
        this.f14569a = tVar;
        this.f14570b = wVar;
        this.f14571c = t == null ? null : new C2956a(this, t, tVar.f14722i);
        this.f14573e = i;
        this.f14574f = i2;
        this.f14572d = z;
        this.f14575g = i3;
        this.f14576h = drawable;
        this.f14577i = str;
        this.f14578j = obj == null ? this : obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo10120b() {
        this.f14580l = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C2999w m10239c() {
        return this.f14570b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public T m10238d() {
        WeakReference<T> weakReference = this.f14571c;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public String m10237e() {
        return this.f14577i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m10236f() {
        return this.f14580l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean m10235g() {
        return this.f14579k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m10234h() {
        return this.f14573e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int m10233i() {
        return this.f14574f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public Picasso m10232j() {
        return this.f14569a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public Picasso.EnumC2995e m10231k() {
        return this.f14570b.f14782r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public Object m10230l() {
        return this.f14578j;
    }
}
