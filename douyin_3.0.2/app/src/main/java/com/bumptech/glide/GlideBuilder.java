package com.bumptech.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p030os.BuildCompat;
import androidx.p013b.ArrayMap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.load.engine.p139a.BitmapPoolAdapter;
import com.bumptech.glide.load.engine.p139a.LruArrayPool;
import com.bumptech.glide.load.engine.p139a.LruBitmapPool;
import com.bumptech.glide.load.engine.p140b.DiskCache;
import com.bumptech.glide.load.engine.p140b.InternalCacheDiskCacheFactory;
import com.bumptech.glide.load.engine.p140b.LruResourceCache;
import com.bumptech.glide.load.engine.p140b.MemoryCache;
import com.bumptech.glide.load.engine.p140b.MemorySizeCalculator;
import com.bumptech.glide.load.engine.p141c.GlideExecutor;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.util.C1995k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.d */
/* loaded from: classes.dex */
public final class GlideBuilder {

    /* renamed from: b */
    private Engine f11270b;

    /* renamed from: c */
    private BitmapPool f11271c;

    /* renamed from: d */
    private ArrayPool f11272d;

    /* renamed from: e */
    private MemoryCache f11273e;

    /* renamed from: f */
    private GlideExecutor f11274f;

    /* renamed from: g */
    private GlideExecutor f11275g;

    /* renamed from: h */
    private DiskCache.AbstractC1856a f11276h;

    /* renamed from: i */
    private MemorySizeCalculator f11277i;

    /* renamed from: j */
    private ConnectivityMonitorFactory f11278j;
    @Nullable

    /* renamed from: m */
    private RequestManagerRetriever.AbstractC1960a f11281m;

    /* renamed from: n */
    private GlideExecutor f11282n;

    /* renamed from: o */
    private boolean f11283o;
    @Nullable

    /* renamed from: p */
    private List<RequestListener<Object>> f11284p;

    /* renamed from: q */
    private boolean f11285q;

    /* renamed from: r */
    private boolean f11286r;

    /* renamed from: a */
    private final Map<Class<?>, TransitionOptions<?, ?>> f11269a = new ArrayMap();

    /* renamed from: k */
    private int f11279k = 4;

    /* renamed from: l */
    private Glide.AbstractC1742a f11280l = new Glide.AbstractC1742a() { // from class: com.bumptech.glide.d.1
        @Override // com.bumptech.glide.Glide.AbstractC1742a
        @NonNull
        /* renamed from: a */
        public RequestOptions mo25447a() {
            return new RequestOptions();
        }
    };

    @NonNull
    /* renamed from: a */
    public GlideBuilder m25465a(@Nullable BitmapPool eVar) {
        this.f11271c = eVar;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m25466a(@Nullable ArrayPool bVar) {
        this.f11272d = bVar;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m25463a(@Nullable MemoryCache jVar) {
        this.f11273e = jVar;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m25464a(@Nullable DiskCache.AbstractC1856a aVar) {
        this.f11276h = aVar;
        return this;
    }

    @Deprecated
    /* renamed from: a */
    public GlideBuilder m25460a(@Nullable GlideExecutor aVar) {
        return m25452b(aVar);
    }

    @NonNull
    /* renamed from: b */
    public GlideBuilder m25452b(@Nullable GlideExecutor aVar) {
        this.f11274f = aVar;
        return this;
    }

    @NonNull
    /* renamed from: c */
    public GlideBuilder m25450c(@Nullable GlideExecutor aVar) {
        this.f11275g = aVar;
        return this;
    }

    @NonNull
    /* renamed from: d */
    public GlideBuilder m25448d(@Nullable GlideExecutor aVar) {
        this.f11282n = aVar;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m25455a(@Nullable final RequestOptions gVar) {
        return m25467a(new Glide.AbstractC1742a() { // from class: com.bumptech.glide.d.2
            @Override // com.bumptech.glide.Glide.AbstractC1742a
            @NonNull
            /* renamed from: a */
            public RequestOptions mo25447a() {
                RequestOptions gVar2 = gVar;
                return gVar2 != null ? gVar2 : new RequestOptions();
            }
        });
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m25467a(@NonNull Glide.AbstractC1742a aVar) {
        this.f11280l = (Glide.AbstractC1742a) C1995k.m24189a(aVar);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public <T> GlideBuilder m25454a(@NonNull Class<T> cls, @Nullable TransitionOptions<?, T> jVar) {
        this.f11269a.put(cls, jVar);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m25462a(@NonNull MemorySizeCalculator.C1868a aVar) {
        return m25461a(aVar.m24998a());
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m25461a(@Nullable MemorySizeCalculator lVar) {
        this.f11277i = lVar;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m25458a(@Nullable ConnectivityMonitorFactory dVar) {
        this.f11278j = dVar;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m25469a(int i) {
        if (i < 2 || i > 6) {
            throw new IllegalArgumentException("Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR");
        }
        this.f11279k = i;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m25453a(boolean z) {
        this.f11283o = z;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m25456a(@NonNull RequestListener<Object> fVar) {
        if (this.f11284p == null) {
            this.f11284p = new ArrayList();
        }
        this.f11284p.add(fVar);
        return this;
    }

    /* renamed from: b */
    public GlideBuilder m25451b(boolean z) {
        this.f11285q = z;
        return this;
    }

    /* renamed from: c */
    public GlideBuilder m25449c(boolean z) {
        if (!BuildCompat.m35533f()) {
            return this;
        }
        this.f11286r = z;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25457a(@Nullable RequestManagerRetriever.AbstractC1960a aVar) {
        this.f11281m = aVar;
    }

    /* renamed from: a */
    GlideBuilder m25459a(Engine kVar) {
        this.f11270b = kVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public Glide m25468a(@NonNull Context context) {
        if (this.f11274f == null) {
            this.f11274f = GlideExecutor.m24976d();
        }
        if (this.f11275g == null) {
            this.f11275g = GlideExecutor.m24980b();
        }
        if (this.f11282n == null) {
            this.f11282n = GlideExecutor.m24973g();
        }
        if (this.f11277i == null) {
            this.f11277i = new MemorySizeCalculator.C1868a(context).m24998a();
        }
        if (this.f11278j == null) {
            this.f11278j = new DefaultConnectivityMonitorFactory();
        }
        if (this.f11271c == null) {
            int b = this.f11277i.m25000b();
            if (b > 0) {
                this.f11271c = new LruBitmapPool(b);
            } else {
                this.f11271c = new BitmapPoolAdapter();
            }
        }
        if (this.f11272d == null) {
            this.f11272d = new LruArrayPool(this.f11277i.m24999c());
        }
        if (this.f11273e == null) {
            this.f11273e = new LruResourceCache(this.f11277i.m25004a());
        }
        if (this.f11276h == null) {
            this.f11276h = new InternalCacheDiskCacheFactory(context);
        }
        if (this.f11270b == null) {
            this.f11270b = new Engine(this.f11273e, this.f11276h, this.f11275g, this.f11274f, GlideExecutor.m24975e(), this.f11282n, this.f11283o);
        }
        List<RequestListener<Object>> list = this.f11284p;
        if (list == null) {
            this.f11284p = Collections.emptyList();
        } else {
            this.f11284p = Collections.unmodifiableList(list);
        }
        return new Glide(context, this.f11270b, this.f11273e, this.f11271c, this.f11272d, new RequestManagerRetriever(this.f11281m), this.f11278j, this.f11279k, this.f11280l, this.f11269a, this.f11284p, this.f11285q, this.f11286r);
    }
}
