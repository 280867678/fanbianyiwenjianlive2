package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.manager.ConnectivityMonitor;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.Lifecycle;
import com.bumptech.glide.manager.LifecycleListener;
import com.bumptech.glide.manager.RequestManagerTreeNode;
import com.bumptech.glide.manager.RequestTracker;
import com.bumptech.glide.manager.TargetTracker;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomViewTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Util;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class RequestManager implements ComponentCallbacks2, LifecycleListener, ModelTypes<RequestBuilder<Drawable>> {

    /* renamed from: a */
    public static final RequestOptions f11271a = RequestOptions.m32223b(Bitmap.class).mo14625J();

    /* renamed from: b */
    public static final RequestOptions f11272b = RequestOptions.m32223b(GifDrawable.class).mo14625J();

    /* renamed from: c */
    public static final RequestOptions f11273c = RequestOptions.m32224b(DiskCacheStrategy.f11561c).mo14620a(Priority.LOW).mo14609a(true);

    /* renamed from: d */
    public final Glide f11274d;

    /* renamed from: e */
    public final Context f11275e;

    /* renamed from: f */
    public final Lifecycle f11276f;

    /* renamed from: g */
    public final RequestTracker f11277g;

    /* renamed from: h */
    public final RequestManagerTreeNode f11278h;

    /* renamed from: i */
    public final TargetTracker f11279i;

    /* renamed from: j */
    public final Runnable f11280j;

    /* renamed from: k */
    public final ConnectivityMonitor f11281k;

    /* renamed from: l */
    public final CopyOnWriteArrayList<RequestListener<Object>> f11282l;

    /* renamed from: m */
    public RequestOptions f11283m;

    /* renamed from: n */
    public boolean f11284n;

    /* loaded from: classes.dex */
    private static class ClearTarget extends CustomViewTarget<View, Object> {
        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: a */
        public void mo32050a(@NonNull Object obj, @Nullable Transition<? super Object> transition) {
        }

        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: c */
        public void mo32049c(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.CustomViewTarget
        /* renamed from: d */
        public void mo32048d(@Nullable Drawable drawable) {
        }
    }

    /* loaded from: classes.dex */
    private class RequestManagerConnectivityListener implements ConnectivityMonitor.ConnectivityListener {

        /* renamed from: a */
        public final RequestTracker f11285a;

        public RequestManagerConnectivityListener(@NonNull RequestTracker requestTracker) {
            this.f11285a = requestTracker;
        }

        @Override // com.bumptech.glide.manager.ConnectivityMonitor.ConnectivityListener
        /* renamed from: a */
        public void mo32360a(boolean z) {
            if (z) {
                synchronized (RequestManager.this) {
                    this.f11285a.m32319d();
                }
            }
        }
    }

    public RequestManager(@NonNull Glide glide, @NonNull Lifecycle lifecycle, @NonNull RequestManagerTreeNode requestManagerTreeNode, @NonNull Context context) {
        this(glide, lifecycle, requestManagerTreeNode, new RequestTracker(), glide.m33202d(), context);
    }

    /* renamed from: a */
    public synchronized void mo14605a(@NonNull RequestOptions requestOptions) {
        this.f11283m = requestOptions.clone().mo14628a();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public synchronized void mo32160b() {
        m33133j();
        this.f11279i.mo32160b();
    }

    /* renamed from: c */
    public final void m33138c(@NonNull Target<?> target) {
        boolean b = m33140b(target);
        Request c = target.mo32144c();
        if (!b && !this.f11274d.m33210a(target) && c != null) {
            target.mo32149a((Request) null);
            c.clear();
        }
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public RequestBuilder<Bitmap> mo14602d() {
        return mo14604a(Bitmap.class).mo14614a((BaseRequestOptions<?>) f11271a);
    }

    @NonNull
    @CheckResult
    /* renamed from: e */
    public RequestBuilder<Drawable> mo14601e() {
        return mo14604a(Drawable.class);
    }

    /* renamed from: f */
    public List<RequestListener<Object>> m33137f() {
        return this.f11282l;
    }

    /* renamed from: g */
    public synchronized RequestOptions m33136g() {
        return this.f11283m;
    }

    /* renamed from: h */
    public synchronized void m33135h() {
        this.f11277g.m32322b();
    }

    /* renamed from: i */
    public synchronized void m33134i() {
        m33135h();
        for (RequestManager requestManager : this.f11278h.mo32304a()) {
            requestManager.m33135h();
        }
    }

    /* renamed from: j */
    public synchronized void m33133j() {
        this.f11277g.m32320c();
    }

    /* renamed from: k */
    public synchronized void m33132k() {
        this.f11277g.m32318e();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public synchronized void onDestroy() {
        this.f11279i.onDestroy();
        for (Target<?> target : this.f11279i.m32300e()) {
            m33142a(target);
        }
        this.f11279i.m32301d();
        this.f11277g.m32324a();
        this.f11276f.mo32354a(this);
        this.f11276f.mo32354a(this.f11281k);
        Util.m32057b(this.f11280j);
        this.f11274d.m33205b(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.f11284n) {
            m33134i();
        }
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f11277g + ", treeNode=" + this.f11278h + "}";
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: a */
    public synchronized void mo32161a() {
        m33132k();
        this.f11279i.mo32161a();
    }

    public RequestManager(Glide glide, Lifecycle lifecycle, RequestManagerTreeNode requestManagerTreeNode, RequestTracker requestTracker, ConnectivityMonitorFactory connectivityMonitorFactory, Context context) {
        this.f11279i = new TargetTracker();
        this.f11280j = new Runnable() { // from class: com.bumptech.glide.RequestManager.1
            @Override // java.lang.Runnable
            public void run() {
                RequestManager requestManager = RequestManager.this;
                requestManager.f11276f.mo32353b(requestManager);
            }
        };
        this.f11274d = glide;
        this.f11276f = lifecycle;
        this.f11278h = requestManagerTreeNode;
        this.f11277g = requestTracker;
        this.f11275e = context;
        this.f11281k = connectivityMonitorFactory.mo32356a(context.getApplicationContext(), new RequestManagerConnectivityListener(requestTracker));
        if (Util.m32054d()) {
            Util.m32066a(this.f11280j);
        } else {
            lifecycle.mo32353b(this);
        }
        lifecycle.mo32353b(this.f11281k);
        this.f11282l = new CopyOnWriteArrayList<>(glide.m33199f().m33191b());
        mo14605a(glide.m33199f().m33190c());
        glide.m33211a(this);
    }

    /* renamed from: b */
    public synchronized boolean m33140b(@NonNull Target<?> target) {
        Request c = target.mo32144c();
        if (c == null) {
            return true;
        }
        if (!this.f11277g.m32323a(c)) {
            return false;
        }
        this.f11279i.m32302b(target);
        target.mo32149a((Request) null);
        return true;
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public RequestBuilder<Drawable> mo14603a(@Nullable String str) {
        return mo14601e().mo14610a(str);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public <ResourceType> RequestBuilder<ResourceType> mo14604a(@NonNull Class<ResourceType> cls) {
        return new RequestBuilder<>(this.f11274d, this, cls, this.f11275e);
    }

    /* renamed from: a */
    public void m33142a(@Nullable Target<?> target) {
        if (target != null) {
            m33138c(target);
        }
    }

    /* renamed from: a */
    public synchronized void m33141a(@NonNull Target<?> target, @NonNull Request request) {
        this.f11279i.m32303a(target);
        this.f11277g.m32321b(request);
    }

    @NonNull
    /* renamed from: b */
    public <T> TransitionOptions<?, T> m33139b(Class<T> cls) {
        return this.f11274d.m33199f().m33192a(cls);
    }
}
