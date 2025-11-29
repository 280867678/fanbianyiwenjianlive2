package com.bumptech.glide;

import android.content.Context;
import android.support.p025v4.p033f.ArrayMap;
import com.bumptech.glide.load.p245b.Engine;
import com.bumptech.glide.load.p245b.p246a.ArrayPool;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import com.bumptech.glide.load.p245b.p246a.BitmapPoolAdapter;
import com.bumptech.glide.load.p245b.p246a.LruArrayPool;
import com.bumptech.glide.load.p245b.p246a.LruBitmapPool;
import com.bumptech.glide.load.p245b.p247b.DiskCache;
import com.bumptech.glide.load.p245b.p247b.InternalCacheDiskCacheFactory;
import com.bumptech.glide.load.p245b.p247b.LruResourceCache;
import com.bumptech.glide.load.p245b.p247b.MemoryCache;
import com.bumptech.glide.load.p245b.p247b.MemorySizeCalculator;
import com.bumptech.glide.load.p245b.p248c.GlideExecutor;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.p237e.RequestListener;
import com.bumptech.glide.p237e.RequestOptions;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.d */
/* loaded from: classes.dex */
public final class GlideBuilder {

    /* renamed from: b */
    private Engine f13467b;

    /* renamed from: c */
    private BitmapPool f13468c;

    /* renamed from: d */
    private ArrayPool f13469d;

    /* renamed from: e */
    private MemoryCache f13470e;

    /* renamed from: f */
    private GlideExecutor f13471f;

    /* renamed from: g */
    private GlideExecutor f13472g;

    /* renamed from: h */
    private DiskCache.AbstractC2761a f13473h;

    /* renamed from: i */
    private MemorySizeCalculator f13474i;

    /* renamed from: j */
    private ConnectivityMonitorFactory f13475j;

    /* renamed from: m */
    private RequestManagerRetriever.AbstractC2908a f13478m;

    /* renamed from: n */
    private GlideExecutor f13479n;

    /* renamed from: o */
    private boolean f13480o;

    /* renamed from: p */
    private List<RequestListener<Object>> f13481p;

    /* renamed from: q */
    private boolean f13482q;

    /* renamed from: a */
    private final Map<Class<?>, TransitionOptions<?, ?>> f13466a = new ArrayMap();

    /* renamed from: k */
    private int f13476k = 4;

    /* renamed from: l */
    private RequestOptions f13477l = new RequestOptions();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m11451a(RequestManagerRetriever.AbstractC2908a aVar) {
        this.f13478m = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Glide m11452a(Context context) {
        if (this.f13471f == null) {
            this.f13471f = GlideExecutor.m10953b();
        }
        if (this.f13472g == null) {
            this.f13472g = GlideExecutor.m10956a();
        }
        if (this.f13479n == null) {
            this.f13479n = GlideExecutor.m10950d();
        }
        if (this.f13474i == null) {
            this.f13474i = new MemorySizeCalculator.C2768a(context).m10963a();
        }
        if (this.f13475j == null) {
            this.f13475j = new DefaultConnectivityMonitorFactory();
        }
        if (this.f13468c == null) {
            int b = this.f13474i.m10965b();
            if (b > 0) {
                this.f13468c = new LruBitmapPool(b);
            } else {
                this.f13468c = new BitmapPoolAdapter();
            }
        }
        if (this.f13469d == null) {
            this.f13469d = new LruArrayPool(this.f13474i.m10964c());
        }
        if (this.f13470e == null) {
            this.f13470e = new LruResourceCache(this.f13474i.m10969a());
        }
        if (this.f13473h == null) {
            this.f13473h = new InternalCacheDiskCacheFactory(context);
        }
        if (this.f13467b == null) {
            this.f13467b = new Engine(this.f13470e, this.f13473h, this.f13472g, this.f13471f, GlideExecutor.m10951c(), GlideExecutor.m10950d(), this.f13480o);
        }
        List<RequestListener<Object>> list = this.f13481p;
        if (list == null) {
            this.f13481p = Collections.emptyList();
        } else {
            this.f13481p = Collections.unmodifiableList(list);
        }
        return new Glide(context, this.f13467b, this.f13470e, this.f13468c, this.f13469d, new RequestManagerRetriever(this.f13478m), this.f13475j, this.f13476k, this.f13477l.m11374l(), this.f13466a, this.f13481p, this.f13482q);
    }
}
