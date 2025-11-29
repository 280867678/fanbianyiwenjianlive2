package com.bumptech.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.bumptech.glide.load.p245b.DiskCacheStrategy;
import com.bumptech.glide.load.p252d.p257e.GifDrawable;
import com.bumptech.glide.manager.AbstractC2906h;
import com.bumptech.glide.manager.ConnectivityMonitor;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.LifecycleListener;
import com.bumptech.glide.manager.RequestManagerTreeNode;
import com.bumptech.glide.manager.RequestTracker;
import com.bumptech.glide.manager.TargetTracker;
import com.bumptech.glide.p237e.AbstractC2707d;
import com.bumptech.glide.p237e.BaseRequestOptions;
import com.bumptech.glide.p237e.RequestListener;
import com.bumptech.glide.p237e.RequestOptions;
import com.bumptech.glide.p237e.p238a.Target;
import com.bumptech.glide.p237e.p238a.ViewTarget;
import com.bumptech.glide.p237e.p239b.AbstractC2705d;
import com.bumptech.glide.p241g.C2726k;
import java.io.File;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.bumptech.glide.j */
/* loaded from: classes.dex */
public class RequestManager implements LifecycleListener {

    /* renamed from: d */
    private static final RequestOptions f13691d = RequestOptions.m11312b(Bitmap.class).m11374l();

    /* renamed from: e */
    private static final RequestOptions f13692e = RequestOptions.m11312b(GifDrawable.class).m11374l();

    /* renamed from: f */
    private static final RequestOptions f13693f = RequestOptions.m11314b(DiskCacheStrategy.f13962c).m11403a(Priority.LOW).m11387b(true);

    /* renamed from: a */
    protected final Glide f13694a;

    /* renamed from: b */
    protected final Context f13695b;

    /* renamed from: c */
    final AbstractC2906h f13696c;

    /* renamed from: g */
    private final RequestTracker f13697g;

    /* renamed from: h */
    private final RequestManagerTreeNode f13698h;

    /* renamed from: i */
    private final TargetTracker f13699i;

    /* renamed from: j */
    private final Runnable f13700j;

    /* renamed from: k */
    private final Handler f13701k;

    /* renamed from: l */
    private final ConnectivityMonitor f13702l;

    /* renamed from: m */
    private final CopyOnWriteArrayList<RequestListener<Object>> f13703m;

    /* renamed from: n */
    private RequestOptions f13704n;

    public RequestManager(Glide cVar, AbstractC2906h hVar, RequestManagerTreeNode lVar, Context context) {
        this(cVar, hVar, lVar, new RequestTracker(), cVar.m11466d(), context);
    }

    RequestManager(Glide cVar, AbstractC2906h hVar, RequestManagerTreeNode lVar, RequestTracker mVar, ConnectivityMonitorFactory dVar, Context context) {
        this.f13699i = new TargetTracker();
        this.f13700j = new Runnable() { // from class: com.bumptech.glide.j.1
            @Override // java.lang.Runnable
            public void run() {
                RequestManager.this.f13696c.mo10444a(RequestManager.this);
            }
        };
        this.f13701k = new Handler(Looper.getMainLooper());
        this.f13694a = cVar;
        this.f13696c = hVar;
        this.f13698h = lVar;
        this.f13697g = mVar;
        this.f13695b = context;
        this.f13702l = dVar.mo10445a(context.getApplicationContext(), new C2736b(mVar));
        if (C2726k.m11189d()) {
            this.f13701k.post(this.f13700j);
        } else {
            hVar.mo10444a(this);
        }
        hVar.mo10444a(this.f13702l);
        this.f13703m = new CopyOnWriteArrayList<>(cVar.m11464e().m11430a());
        m11137a(cVar.m11464e().m11427b());
        cVar.m11473a(this);
    }

    /* renamed from: a */
    protected synchronized void m11137a(RequestOptions hVar) {
        this.f13704n = hVar.clone().m11373m();
    }

    /* renamed from: a */
    public synchronized void m11142a() {
        this.f13697g.m10420a();
    }

    /* renamed from: b */
    public synchronized void m11131b() {
        this.f13697g.m10417b();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public synchronized void mo10409c() {
        m11131b();
        this.f13699i.mo10409c();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public synchronized void mo10408d() {
        m11142a();
        this.f13699i.mo10408d();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: e */
    public synchronized void mo10407e() {
        this.f13699i.mo10407e();
        for (Target<?> hVar : this.f13699i.m10413a()) {
            m11139a(hVar);
        }
        this.f13699i.m10411b();
        this.f13697g.m10415c();
        this.f13696c.mo10443b(this);
        this.f13696c.mo10443b(this.f13702l);
        this.f13701k.removeCallbacks(this.f13700j);
        this.f13694a.m11469b(this);
    }

    /* renamed from: f */
    public RequestBuilder<Bitmap> m11127f() {
        return m11135a(Bitmap.class).m11161a((BaseRequestOptions<?>) f13691d);
    }

    /* renamed from: g */
    public RequestBuilder<GifDrawable> m11126g() {
        return m11135a(GifDrawable.class).m11161a((BaseRequestOptions<?>) f13692e);
    }

    /* renamed from: h */
    public RequestBuilder<Drawable> m11125h() {
        return m11135a(Drawable.class);
    }

    /* renamed from: a */
    public RequestBuilder<Drawable> m11132a(String str) {
        return m11125h().m11154a(str);
    }

    /* renamed from: a */
    public RequestBuilder<Drawable> m11141a(Uri uri) {
        return m11125h().m11168a(uri);
    }

    /* renamed from: a */
    public RequestBuilder<Drawable> m11136a(File file) {
        return m11125h().m11157a(file);
    }

    /* renamed from: a */
    public RequestBuilder<Drawable> m11134a(Integer num) {
        return m11125h().m11156a(num);
    }

    /* renamed from: a */
    public RequestBuilder<Drawable> m11133a(Object obj) {
        return m11125h().m11155a(obj);
    }

    /* renamed from: i */
    public RequestBuilder<File> m11124i() {
        return m11135a(File.class).m11161a((BaseRequestOptions<?>) RequestOptions.m11311c(true));
    }

    /* renamed from: a */
    public <ResourceType> RequestBuilder<ResourceType> m11135a(Class<ResourceType> cls) {
        return new RequestBuilder<>(this.f13694a, this, cls, this.f13695b);
    }

    /* renamed from: a */
    public void m11140a(View view) {
        m11139a((Target<?>) new C2735a(view));
    }

    /* renamed from: a */
    public synchronized void m11139a(Target<?> hVar) {
        if (hVar != null) {
            m11128c(hVar);
        }
    }

    /* renamed from: c */
    private void m11128c(Target<?> hVar) {
        if (!m11130b(hVar) && !this.f13694a.m11474a(hVar) && hVar.mo11323a() != null) {
            AbstractC2707d a = hVar.mo11323a();
            hVar.mo11320a((AbstractC2707d) null);
            a.mo11282b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized boolean m11130b(Target<?> hVar) {
        AbstractC2707d a = hVar.mo11323a();
        if (a == null) {
            return true;
        }
        if (!this.f13697g.m10416b(a)) {
            return false;
        }
        this.f13699i.m10410b(hVar);
        hVar.mo11320a((AbstractC2707d) null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m11138a(Target<?> hVar, AbstractC2707d dVar) {
        this.f13699i.m10412a(hVar);
        this.f13697g.m10419a(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public List<RequestListener<Object>> m11123j() {
        return this.f13703m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public synchronized RequestOptions m11122k() {
        return this.f13704n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public <T> TransitionOptions<?, T> m11129b(Class<T> cls) {
        return this.f13694a.m11464e().m11428a(cls);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f13697g + ", treeNode=" + this.f13698h + "}";
    }

    /* compiled from: RequestManager.java */
    /* renamed from: com.bumptech.glide.j$b */
    /* loaded from: classes.dex */
    private class C2736b implements ConnectivityMonitor.AbstractC2904a {

        /* renamed from: b */
        private final RequestTracker f13707b;

        C2736b(RequestTracker mVar) {
            this.f13707b = mVar;
        }

        @Override // com.bumptech.glide.manager.ConnectivityMonitor.AbstractC2904a
        /* renamed from: a */
        public void mo10449a(boolean z) {
            if (z) {
                synchronized (RequestManager.this) {
                    this.f13707b.m10414d();
                }
            }
        }
    }

    /* compiled from: RequestManager.java */
    /* renamed from: com.bumptech.glide.j$a */
    /* loaded from: classes.dex */
    private static class C2735a extends ViewTarget<View, Object> {
        @Override // com.bumptech.glide.p237e.p238a.Target
        /* renamed from: a */
        public void mo3930a(Object obj, AbstractC2705d<? super Object> dVar) {
        }

        C2735a(View view) {
            super(view);
        }
    }
}
