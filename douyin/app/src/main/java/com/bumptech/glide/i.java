package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.load.engine.j;
import com.bumptech.glide.manager.c;
import com.bumptech.glide.manager.h;
import com.bumptech.glide.manager.l;
import com.bumptech.glide.manager.m;
import com.bumptech.glide.manager.o;
import com.bumptech.glide.request.d;
import com.bumptech.glide.request.f;
import com.bumptech.glide.request.g;
import com.bumptech.glide.request.k.p;
import java.io.File;
import java.net.URL;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: RequestManager.java */
/* loaded from: classes.dex */
public class i implements ComponentCallbacks2, com.bumptech.glide.manager.i, g<h<Drawable>> {
    private static final g A0 = g.b(Bitmap.class).T();
    private static final g B0 = g.b(com.bumptech.glide.load.l.g.c.class).T();
    private static final g C0 = g.b(j.f3830c).a(Priority.LOW).b(true);
    protected final com.bumptech.glide.c o0;
    protected final Context p0;
    final h q0;
    @GuardedBy("this")
    private final m r0;
    @GuardedBy("this")
    private final l s0;
    @GuardedBy("this")
    private final o t0;
    private final Runnable u0;
    private final Handler v0;
    private final com.bumptech.glide.manager.c w0;
    private final CopyOnWriteArrayList<f<Object>> x0;
    @GuardedBy("this")
    private g y0;
    private boolean z0;

    /* compiled from: RequestManager.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i iVar = i.this;
            iVar.q0.a(iVar);
        }
    }

    /* compiled from: RequestManager.java */
    /* loaded from: classes.dex */
    private static class b extends com.bumptech.glide.request.k.f<View, Object> {
        b(@NonNull View view) {
            super(view);
        }

        @Override // com.bumptech.glide.request.k.p
        public void a(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.k.p
        public void a(@NonNull Object obj, @Nullable com.bumptech.glide.request.l.f<? super Object> fVar) {
        }

        @Override // com.bumptech.glide.request.k.f
        protected void d(@Nullable Drawable drawable) {
        }
    }

    /* compiled from: RequestManager.java */
    /* loaded from: classes.dex */
    private class c implements c.a {
        @GuardedBy("RequestManager.this")

        /* renamed from: a  reason: collision with root package name */
        private final m f3696a;

        c(@NonNull m mVar) {
            this.f3696a = mVar;
        }

        @Override // com.bumptech.glide.manager.c.a
        public void a(boolean z) {
            if (z) {
                synchronized (i.this) {
                    this.f3696a.e();
                }
            }
        }
    }

    public i(@NonNull com.bumptech.glide.c cVar, @NonNull h hVar, @NonNull l lVar, @NonNull Context context) {
        this(cVar, hVar, lVar, new m(), cVar.e(), context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized void c(@NonNull g gVar) {
        this.y0 = gVar.clone().c();
    }

    @NonNull
    @CheckResult
    public h<File> e() {
        return a(File.class).a((com.bumptech.glide.request.a<?>) g.e(true));
    }

    @NonNull
    @CheckResult
    public h<com.bumptech.glide.load.l.g.c> f() {
        return a(com.bumptech.glide.load.l.g.c.class).a((com.bumptech.glide.request.a<?>) B0);
    }

    @NonNull
    @CheckResult
    public h<File> g() {
        return a(File.class).a((com.bumptech.glide.request.a<?>) C0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<f<Object>> h() {
        return this.x0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized g i() {
        return this.y0;
    }

    public synchronized boolean j() {
        return this.r0.b();
    }

    public synchronized void k() {
        this.r0.c();
    }

    public synchronized void l() {
        k();
        for (i iVar : this.s0.a()) {
            iVar.k();
        }
    }

    public synchronized void m() {
        this.r0.d();
    }

    public synchronized void n() {
        m();
        for (i iVar : this.s0.a()) {
            iVar.m();
        }
    }

    public synchronized void o() {
        this.r0.f();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // com.bumptech.glide.manager.i
    public synchronized void onStart() {
        o();
        this.t0.onStart();
    }

    @Override // com.bumptech.glide.manager.i
    public synchronized void onStop() {
        m();
        this.t0.onStop();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.z0) {
            l();
        }
    }

    public synchronized void p() {
        com.bumptech.glide.util.l.b();
        o();
        for (i iVar : this.s0.a()) {
            iVar.o();
        }
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.r0 + ", treeNode=" + this.s0 + com.alipay.sdk.util.g.f3195d;
    }

    private synchronized void d(@NonNull g gVar) {
        this.y0 = this.y0.a(gVar);
    }

    @NonNull
    public synchronized i b(@NonNull g gVar) {
        c(gVar);
        return this;
    }

    private void c(@NonNull p<?> pVar) {
        boolean b2 = b(pVar);
        d c2 = pVar.c();
        if (!b2 && !this.o0.a(pVar) && c2 != null) {
            pVar.a((d) null);
            c2.clear();
        }
    }

    i(com.bumptech.glide.c cVar, h hVar, l lVar, m mVar, com.bumptech.glide.manager.d dVar, Context context) {
        this.t0 = new o();
        this.u0 = new a();
        this.v0 = new Handler(Looper.getMainLooper());
        this.o0 = cVar;
        this.q0 = hVar;
        this.s0 = lVar;
        this.r0 = mVar;
        this.p0 = context;
        this.w0 = dVar.a(context.getApplicationContext(), new c(mVar));
        if (com.bumptech.glide.util.l.c()) {
            this.v0.post(this.u0);
        } else {
            hVar.a(this);
        }
        hVar.a(this.w0);
        this.x0 = new CopyOnWriteArrayList<>(cVar.g().b());
        c(cVar.g().c());
        cVar.a(this);
    }

    @NonNull
    @CheckResult
    public h<Bitmap> b() {
        return a(Bitmap.class).a((com.bumptech.glide.request.a<?>) A0);
    }

    @NonNull
    @CheckResult
    public h<Drawable> d() {
        return a(Drawable.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.g
    @NonNull
    @CheckResult
    public h<Drawable> b(@Nullable byte[] bArr) {
        return d().b(bArr);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.g
    @NonNull
    @CheckResult
    public h<Drawable> d(@Nullable Drawable drawable) {
        return d().d(drawable);
    }

    @NonNull
    @CheckResult
    public h<File> b(@Nullable Object obj) {
        return g().a(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean b(@NonNull p<?> pVar) {
        d c2 = pVar.c();
        if (c2 == null) {
            return true;
        }
        if (!this.r0.b(c2)) {
            return false;
        }
        this.t0.b(pVar);
        pVar.a((d) null);
        return true;
    }

    @NonNull
    public synchronized i a(@NonNull g gVar) {
        d(gVar);
        return this;
    }

    public i a(f<Object> fVar) {
        this.x0.add(fVar);
        return this;
    }

    public void a(boolean z) {
        this.z0 = z;
    }

    @Override // com.bumptech.glide.manager.i
    public synchronized void a() {
        this.t0.a();
        for (p<?> pVar : this.t0.d()) {
            a(pVar);
        }
        this.t0.b();
        this.r0.a();
        this.q0.b(this);
        this.q0.b(this.w0);
        this.v0.removeCallbacks(this.u0);
        this.o0.b(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public <T> j<?, T> b(Class<T> cls) {
        return this.o0.g().a(cls);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.g
    @NonNull
    @CheckResult
    public h<Drawable> a(@Nullable Bitmap bitmap) {
        return d().a(bitmap);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.g
    @NonNull
    @CheckResult
    public h<Drawable> a(@Nullable String str) {
        return d().a(str);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.g
    @NonNull
    @CheckResult
    public h<Drawable> a(@Nullable Uri uri) {
        return d().a(uri);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.g
    @NonNull
    @CheckResult
    public h<Drawable> a(@Nullable File file) {
        return d().a(file);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.g
    @NonNull
    @CheckResult
    public h<Drawable> a(@Nullable @DrawableRes @RawRes Integer num) {
        return d().a(num);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.g
    @CheckResult
    @Deprecated
    public h<Drawable> a(@Nullable URL url) {
        return d().a(url);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.g
    @NonNull
    @CheckResult
    public h<Drawable> a(@Nullable Object obj) {
        return d().a(obj);
    }

    @NonNull
    @CheckResult
    public <ResourceType> h<ResourceType> a(@NonNull Class<ResourceType> cls) {
        return new h<>(this.o0, this, cls, this.p0);
    }

    public void a(@NonNull View view) {
        a((p<?>) new b(view));
    }

    public void a(@Nullable p<?> pVar) {
        if (pVar != null) {
            c(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(@NonNull p<?> pVar, @NonNull d dVar) {
        this.t0.a(pVar);
        this.r0.c(dVar);
    }
}
