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
import com.alipay.sdk.util.C1705g;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.p153d.GifDrawable;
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
import com.bumptech.glide.request.p155a.CustomViewTarget;
import com.bumptech.glide.request.p155a.Target;
import com.bumptech.glide.request.p156b.Transition;
import com.bumptech.glide.util.C2281l;
import java.io.File;
import java.net.URL;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.bumptech.glide.i */
/* loaded from: classes.dex */
public class RequestManager implements ComponentCallbacks2, ModelTypes<RequestBuilder<Drawable>>, LifecycleListener {

    /* renamed from: d */
    private static final RequestOptions f13172d = RequestOptions.m27435b(Bitmap.class).mo11954t();

    /* renamed from: e */
    private static final RequestOptions f13173e = RequestOptions.m27435b(GifDrawable.class).mo11954t();

    /* renamed from: f */
    private static final RequestOptions f13174f = RequestOptions.m27437b(DiskCacheStrategy.f13700c).mo11939a(Priority.LOW).mo11858d(true);

    /* renamed from: a */
    protected final Glide f13175a;

    /* renamed from: b */
    protected final Context f13176b;

    /* renamed from: c */
    final Lifecycle f13177c;
    @GuardedBy("this")

    /* renamed from: g */
    private final RequestTracker f13178g;
    @GuardedBy("this")

    /* renamed from: h */
    private final RequestManagerTreeNode f13179h;
    @GuardedBy("this")

    /* renamed from: i */
    private final TargetTracker f13180i;

    /* renamed from: j */
    private final Runnable f13181j;

    /* renamed from: k */
    private final Handler f13182k;

    /* renamed from: l */
    private final ConnectivityMonitor f13183l;

    /* renamed from: m */
    private final CopyOnWriteArrayList<RequestListener<Object>> f13184m;
    @GuardedBy("this")

    /* renamed from: n */
    private RequestOptions f13185n;

    /* renamed from: o */
    private boolean f13186o;

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    public RequestManager(@NonNull Glide cVar, @NonNull Lifecycle hVar, @NonNull RequestManagerTreeNode lVar, @NonNull Context context) {
        this(cVar, hVar, lVar, new RequestTracker(), cVar.m28633e(), context);
    }

    RequestManager(Glide cVar, Lifecycle hVar, RequestManagerTreeNode lVar, RequestTracker mVar, ConnectivityMonitorFactory dVar, Context context) {
        this.f13180i = new TargetTracker();
        this.f13181j = new Runnable() { // from class: com.bumptech.glide.i.1
            @Override // java.lang.Runnable
            public void run() {
                RequestManager.this.f13177c.mo27637a(RequestManager.this);
            }
        };
        this.f13182k = new Handler(Looper.getMainLooper());
        this.f13175a = cVar;
        this.f13177c = hVar;
        this.f13179h = lVar;
        this.f13178g = mVar;
        this.f13176b = context;
        this.f13183l = dVar.mo27638a(context.getApplicationContext(), new C2041b(mVar));
        if (C2281l.m27295d()) {
            this.f13182k.post(this.f13181j);
        } else {
            hVar.mo27637a(this);
        }
        hVar.mo27637a(this.f13183l);
        this.f13184m = new CopyOnWriteArrayList<>(cVar.m28631f().m28572a());
        mo11821a(cVar.m28631f().m28569b());
        cVar.m28645a(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public synchronized void mo11821a(@NonNull RequestOptions gVar) {
        this.f13185n = gVar.clone().mo11952u();
    }

    /* renamed from: d */
    private synchronized void m28473d(@NonNull RequestOptions gVar) {
        this.f13185n = this.f13185n.mo11897b(gVar);
    }

    @NonNull
    /* renamed from: b */
    public synchronized RequestManager mo11809b(@NonNull RequestOptions gVar) {
        m28473d(gVar);
        return this;
    }

    @NonNull
    /* renamed from: c */
    public synchronized RequestManager mo11799c(@NonNull RequestOptions gVar) {
        mo11821a(gVar);
        return this;
    }

    /* renamed from: a */
    public RequestManager mo11822a(RequestListener<Object> fVar) {
        this.f13184m.add(fVar);
        return this;
    }

    /* renamed from: a */
    public void m28477a(boolean z) {
        this.f13186o = z;
    }

    /* renamed from: a */
    public synchronized boolean m28481a() {
        return this.f13178g.m27613a();
    }

    /* renamed from: e */
    public synchronized void m28472e() {
        this.f13178g.m27611b();
    }

    /* renamed from: f */
    public synchronized void m28471f() {
        this.f13178g.m27609c();
    }

    /* renamed from: g */
    public synchronized void m28470g() {
        m28471f();
        for (RequestManager iVar : this.f13179h.mo27591a()) {
            iVar.m28471f();
        }
    }

    /* renamed from: h */
    public synchronized void m28469h() {
        m28472e();
        for (RequestManager iVar : this.f13179h.mo27591a()) {
            iVar.m28472e();
        }
    }

    /* renamed from: i */
    public synchronized void m28468i() {
        this.f13178g.m27607d();
    }

    /* renamed from: j */
    public synchronized void m28467j() {
        C2281l.m27317a();
        m28468i();
        for (RequestManager iVar : this.f13179h.mo27591a()) {
            iVar.m28468i();
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public synchronized void mo27458b() {
        m28468i();
        this.f13180i.mo27458b();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public synchronized void mo27456c() {
        m28472e();
        this.f13180i.mo27456c();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public synchronized void mo27454d() {
        this.f13180i.mo27454d();
        for (Target<?> pVar : this.f13180i.m27590a()) {
            m28479a(pVar);
        }
        this.f13180i.m27587e();
        this.f13178g.m27606e();
        this.f13177c.mo27636b(this);
        this.f13177c.mo27636b(this.f13183l);
        this.f13182k.removeCallbacks(this.f13181j);
        this.f13175a.m28638b(this);
    }

    @NonNull
    @CheckResult
    /* renamed from: k */
    public RequestBuilder<Bitmap> mo11787k() {
        return mo11819a(Bitmap.class).mo11930a((BaseRequestOptions<?>) f13172d);
    }

    @NonNull
    @CheckResult
    /* renamed from: l */
    public RequestBuilder<GifDrawable> mo11786l() {
        return mo11819a(GifDrawable.class).mo11930a((BaseRequestOptions<?>) f13173e);
    }

    @NonNull
    @CheckResult
    /* renamed from: m */
    public RequestBuilder<Drawable> mo11785m() {
        return mo11819a(Drawable.class);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<Drawable> mo11825a(@Nullable Bitmap bitmap) {
        return mo11785m().mo11825a(bitmap);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<Drawable> mo11824a(@Nullable Drawable drawable) {
        return mo11785m().mo11824a(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<Drawable> mo11816a(@Nullable String str) {
        return mo11785m().mo11816a(str);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<Drawable> mo11823a(@Nullable Uri uri) {
        return mo11785m().mo11823a(uri);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<Drawable> mo11820a(@Nullable File file) {
        return mo11785m().mo11820a(file);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<Drawable> mo11818a(@Nullable @DrawableRes @RawRes Integer num) {
        return mo11785m().mo11818a(num);
    }

    @CheckResult
    @Deprecated
    /* renamed from: b */
    public RequestBuilder<Drawable> mo11815a(@Nullable URL url) {
        return mo11785m().mo11815a(url);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<Drawable> mo11814a(@Nullable byte[] bArr) {
        return mo11785m().mo11814a(bArr);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<Drawable> mo11817a(@Nullable Object obj) {
        return mo11785m().mo11817a(obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: n */
    public RequestBuilder<File> mo11784n() {
        return mo11819a(File.class).mo11930a((BaseRequestOptions<?>) f13174f);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public RequestBuilder<File> mo11795c(@Nullable Object obj) {
        return mo11784n().mo11817a(obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: o */
    public RequestBuilder<File> mo11783o() {
        return mo11819a(File.class).mo11930a((BaseRequestOptions<?>) RequestOptions.m27431e(true));
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public <ResourceType> RequestBuilder<ResourceType> mo11819a(@NonNull Class<ResourceType> cls) {
        return new RequestBuilder<>(this.f13175a, this, cls, this.f13176b);
    }

    /* renamed from: a */
    public void m28480a(@NonNull View view) {
        m28479a((Target<?>) new C2040a(view));
    }

    /* renamed from: a */
    public void m28479a(@Nullable Target<?> pVar) {
        if (pVar != null) {
            m28474c(pVar);
        }
    }

    /* renamed from: c */
    private void m28474c(@NonNull Target<?> pVar) {
        boolean b = m28476b(pVar);
        Request a = pVar.mo27463a();
        if (!b && !this.f13175a.m28644a(pVar) && a != null) {
            pVar.mo27460a((Request) null);
            a.mo27401b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized boolean m28476b(@NonNull Target<?> pVar) {
        Request a = pVar.mo27463a();
        if (a == null) {
            return true;
        }
        if (!this.f13178g.m27608c(a)) {
            return false;
        }
        this.f13180i.m27588b(pVar);
        pVar.mo27460a((Request) null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m28478a(@NonNull Target<?> pVar, @NonNull Request dVar) {
        this.f13180i.m27589a(pVar);
        this.f13178g.m27612a(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public List<RequestListener<Object>> m28466p() {
        return this.f13184m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public synchronized RequestOptions m28465q() {
        return this.f13185n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: b */
    public <T> TransitionOptions<?, T> m28475b(Class<T> cls) {
        return this.f13175a.m28631f().m28570a(cls);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f13178g + ", treeNode=" + this.f13179h + C1705g.f11538d;
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.f13186o) {
            m28470g();
        }
    }

    /* compiled from: RequestManager.java */
    /* renamed from: com.bumptech.glide.i$b */
    /* loaded from: classes.dex */
    private class C2041b implements ConnectivityMonitor.AbstractC2242a {
        @GuardedBy("RequestManager.this")

        /* renamed from: b */
        private final RequestTracker f13189b;

        C2041b(RequestTracker mVar) {
            this.f13189b = mVar;
        }

        @Override // com.bumptech.glide.manager.ConnectivityMonitor.AbstractC2242a
        /* renamed from: a */
        public void mo27642a(boolean z) {
            if (z) {
                synchronized (RequestManager.this) {
                    this.f13189b.m27605f();
                }
            }
        }
    }

    /* compiled from: RequestManager.java */
    /* renamed from: com.bumptech.glide.i$a */
    /* loaded from: classes.dex */
    private static class C2040a extends CustomViewTarget<View, Object> {
        @Override // com.bumptech.glide.request.p155a.Target
        /* renamed from: a */
        public void mo7038a(@NonNull Object obj, @Nullable Transition<? super Object> fVar) {
        }

        @Override // com.bumptech.glide.request.p155a.Target
        /* renamed from: b */
        public void mo7037b(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.p155a.CustomViewTarget
        /* renamed from: d */
        protected void mo27291d(@Nullable Drawable drawable) {
        }

        C2040a(@NonNull View view) {
            super(view);
        }
    }
}
