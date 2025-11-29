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
import com.alipay.sdk.util.C1493g;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.p146d.GifDrawable;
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
import com.bumptech.glide.request.p148a.CustomViewTarget;
import com.bumptech.glide.request.p148a.Target;
import com.bumptech.glide.request.p149b.Transition;
import com.bumptech.glide.util.C1996l;
import java.io.File;
import java.net.URL;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.bumptech.glide.i */
/* loaded from: classes.dex */
public class RequestManager implements ComponentCallbacks2, ModelTypes<RequestBuilder<Drawable>>, LifecycleListener {

    /* renamed from: d */
    private static final RequestOptions f11428d = RequestOptions.m24302b(Bitmap.class).mo9574t();

    /* renamed from: e */
    private static final RequestOptions f11429e = RequestOptions.m24302b(GifDrawable.class).mo9574t();

    /* renamed from: f */
    private static final RequestOptions f11430f = RequestOptions.m24304b(DiskCacheStrategy.f11956c).mo9559a(Priority.LOW).mo9478d(true);

    /* renamed from: a */
    protected final Glide f11431a;

    /* renamed from: b */
    protected final Context f11432b;

    /* renamed from: c */
    final Lifecycle f11433c;
    @GuardedBy("this")

    /* renamed from: g */
    private final RequestTracker f11434g;
    @GuardedBy("this")

    /* renamed from: h */
    private final RequestManagerTreeNode f11435h;
    @GuardedBy("this")

    /* renamed from: i */
    private final TargetTracker f11436i;

    /* renamed from: j */
    private final Runnable f11437j;

    /* renamed from: k */
    private final Handler f11438k;

    /* renamed from: l */
    private final ConnectivityMonitor f11439l;

    /* renamed from: m */
    private final CopyOnWriteArrayList<RequestListener<Object>> f11440m;
    @GuardedBy("this")

    /* renamed from: n */
    private RequestOptions f11441n;

    /* renamed from: o */
    private boolean f11442o;

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    public RequestManager(@NonNull Glide cVar, @NonNull Lifecycle hVar, @NonNull RequestManagerTreeNode lVar, @NonNull Context context) {
        this(cVar, hVar, lVar, new RequestTracker(), cVar.m25500e(), context);
    }

    RequestManager(Glide cVar, Lifecycle hVar, RequestManagerTreeNode lVar, RequestTracker mVar, ConnectivityMonitorFactory dVar, Context context) {
        this.f11436i = new TargetTracker();
        this.f11437j = new Runnable() { // from class: com.bumptech.glide.i.1
            @Override // java.lang.Runnable
            public void run() {
                RequestManager.this.f11433c.mo24504a(RequestManager.this);
            }
        };
        this.f11438k = new Handler(Looper.getMainLooper());
        this.f11431a = cVar;
        this.f11433c = hVar;
        this.f11435h = lVar;
        this.f11434g = mVar;
        this.f11432b = context;
        this.f11439l = dVar.mo24505a(context.getApplicationContext(), new C1757b(mVar));
        if (C1996l.m24162d()) {
            this.f11438k.post(this.f11437j);
        } else {
            hVar.mo24504a(this);
        }
        hVar.mo24504a(this.f11439l);
        this.f11440m = new CopyOnWriteArrayList<>(cVar.m25498f().m25439a());
        mo9441a(cVar.m25498f().m25436b());
        cVar.m25512a(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public synchronized void mo9441a(@NonNull RequestOptions gVar) {
        this.f11441n = gVar.clone().mo9572u();
    }

    /* renamed from: d */
    private synchronized void m25340d(@NonNull RequestOptions gVar) {
        this.f11441n = this.f11441n.mo9517b(gVar);
    }

    @NonNull
    /* renamed from: b */
    public synchronized RequestManager mo9429b(@NonNull RequestOptions gVar) {
        m25340d(gVar);
        return this;
    }

    @NonNull
    /* renamed from: c */
    public synchronized RequestManager mo9419c(@NonNull RequestOptions gVar) {
        mo9441a(gVar);
        return this;
    }

    /* renamed from: a */
    public RequestManager mo9442a(RequestListener<Object> fVar) {
        this.f11440m.add(fVar);
        return this;
    }

    /* renamed from: a */
    public void m25344a(boolean z) {
        this.f11442o = z;
    }

    /* renamed from: a */
    public synchronized boolean m25348a() {
        return this.f11434g.m24480a();
    }

    /* renamed from: e */
    public synchronized void m25339e() {
        this.f11434g.m24478b();
    }

    /* renamed from: f */
    public synchronized void m25338f() {
        this.f11434g.m24476c();
    }

    /* renamed from: g */
    public synchronized void m25337g() {
        m25338f();
        for (RequestManager iVar : this.f11435h.mo24458a()) {
            iVar.m25338f();
        }
    }

    /* renamed from: h */
    public synchronized void m25336h() {
        m25339e();
        for (RequestManager iVar : this.f11435h.mo24458a()) {
            iVar.m25339e();
        }
    }

    /* renamed from: i */
    public synchronized void m25335i() {
        this.f11434g.m24474d();
    }

    /* renamed from: j */
    public synchronized void m25334j() {
        C1996l.m24184a();
        m25335i();
        for (RequestManager iVar : this.f11435h.mo24458a()) {
            iVar.m25335i();
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public synchronized void mo24325b() {
        m25335i();
        this.f11436i.mo24325b();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public synchronized void mo24323c() {
        m25339e();
        this.f11436i.mo24323c();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public synchronized void mo24321d() {
        this.f11436i.mo24321d();
        for (Target<?> pVar : this.f11436i.m24457a()) {
            m25346a(pVar);
        }
        this.f11436i.m24454e();
        this.f11434g.m24473e();
        this.f11433c.mo24503b(this);
        this.f11433c.mo24503b(this.f11439l);
        this.f11438k.removeCallbacks(this.f11437j);
        this.f11431a.m25505b(this);
    }

    @NonNull
    @CheckResult
    /* renamed from: k */
    public RequestBuilder<Bitmap> mo9407k() {
        return mo9439a(Bitmap.class).mo9550a((BaseRequestOptions<?>) f11428d);
    }

    @NonNull
    @CheckResult
    /* renamed from: l */
    public RequestBuilder<GifDrawable> mo9406l() {
        return mo9439a(GifDrawable.class).mo9550a((BaseRequestOptions<?>) f11429e);
    }

    @NonNull
    @CheckResult
    /* renamed from: m */
    public RequestBuilder<Drawable> mo9405m() {
        return mo9439a(Drawable.class);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<Drawable> mo9445a(@Nullable Bitmap bitmap) {
        return mo9405m().mo9445a(bitmap);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<Drawable> mo9444a(@Nullable Drawable drawable) {
        return mo9405m().mo9444a(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<Drawable> mo9436a(@Nullable String str) {
        return mo9405m().mo9436a(str);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<Drawable> mo9443a(@Nullable Uri uri) {
        return mo9405m().mo9443a(uri);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<Drawable> mo9440a(@Nullable File file) {
        return mo9405m().mo9440a(file);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<Drawable> mo9438a(@Nullable @DrawableRes @RawRes Integer num) {
        return mo9405m().mo9438a(num);
    }

    @CheckResult
    @Deprecated
    /* renamed from: b */
    public RequestBuilder<Drawable> mo9435a(@Nullable URL url) {
        return mo9405m().mo9435a(url);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<Drawable> mo9434a(@Nullable byte[] bArr) {
        return mo9405m().mo9434a(bArr);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<Drawable> mo9437a(@Nullable Object obj) {
        return mo9405m().mo9437a(obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: n */
    public RequestBuilder<File> mo9404n() {
        return mo9439a(File.class).mo9550a((BaseRequestOptions<?>) f11430f);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public RequestBuilder<File> mo9415c(@Nullable Object obj) {
        return mo9404n().mo9437a(obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: o */
    public RequestBuilder<File> mo9403o() {
        return mo9439a(File.class).mo9550a((BaseRequestOptions<?>) RequestOptions.m24298e(true));
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public <ResourceType> RequestBuilder<ResourceType> mo9439a(@NonNull Class<ResourceType> cls) {
        return new RequestBuilder<>(this.f11431a, this, cls, this.f11432b);
    }

    /* renamed from: a */
    public void m25347a(@NonNull View view) {
        m25346a((Target<?>) new C1756a(view));
    }

    /* renamed from: a */
    public void m25346a(@Nullable Target<?> pVar) {
        if (pVar != null) {
            m25341c(pVar);
        }
    }

    /* renamed from: c */
    private void m25341c(@NonNull Target<?> pVar) {
        boolean b = m25343b(pVar);
        Request a = pVar.mo24330a();
        if (!b && !this.f11431a.m25511a(pVar) && a != null) {
            pVar.mo24327a((Request) null);
            a.mo24268b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized boolean m25343b(@NonNull Target<?> pVar) {
        Request a = pVar.mo24330a();
        if (a == null) {
            return true;
        }
        if (!this.f11434g.m24475c(a)) {
            return false;
        }
        this.f11436i.m24455b(pVar);
        pVar.mo24327a((Request) null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m25345a(@NonNull Target<?> pVar, @NonNull Request dVar) {
        this.f11436i.m24456a(pVar);
        this.f11434g.m24479a(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public List<RequestListener<Object>> m25333p() {
        return this.f11440m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public synchronized RequestOptions m25332q() {
        return this.f11441n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: b */
    public <T> TransitionOptions<?, T> m25342b(Class<T> cls) {
        return this.f11431a.m25498f().m25437a(cls);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f11434g + ", treeNode=" + this.f11435h + C1493g.f10008d;
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.f11442o) {
            m25337g();
        }
    }

    /* compiled from: RequestManager.java */
    /* renamed from: com.bumptech.glide.i$b */
    /* loaded from: classes.dex */
    private class C1757b implements ConnectivityMonitor.AbstractC1957a {
        @GuardedBy("RequestManager.this")

        /* renamed from: b */
        private final RequestTracker f11445b;

        C1757b(RequestTracker mVar) {
            this.f11445b = mVar;
        }

        @Override // com.bumptech.glide.manager.ConnectivityMonitor.AbstractC1957a
        /* renamed from: a */
        public void mo24509a(boolean z) {
            if (z) {
                synchronized (RequestManager.this) {
                    this.f11445b.m24472f();
                }
            }
        }
    }

    /* compiled from: RequestManager.java */
    /* renamed from: com.bumptech.glide.i$a */
    /* loaded from: classes.dex */
    private static class C1756a extends CustomViewTarget<View, Object> {
        @Override // com.bumptech.glide.request.p148a.Target
        /* renamed from: a */
        public void mo7619a(@NonNull Object obj, @Nullable Transition<? super Object> fVar) {
        }

        @Override // com.bumptech.glide.request.p148a.Target
        /* renamed from: b */
        public void mo24158b(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.p148a.CustomViewTarget
        /* renamed from: d */
        protected void mo24157d(@Nullable Drawable drawable) {
        }

        C1756a(@NonNull View view) {
            super(view);
        }
    }
}
