package com.bumptech.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p033os.BuildCompat;
import androidx.p013b.ArrayMap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.load.engine.p146a.BitmapPoolAdapter;
import com.bumptech.glide.load.engine.p146a.LruArrayPool;
import com.bumptech.glide.load.engine.p146a.LruBitmapPool;
import com.bumptech.glide.load.engine.p147b.DiskCache;
import com.bumptech.glide.load.engine.p147b.InternalCacheDiskCacheFactory;
import com.bumptech.glide.load.engine.p147b.LruResourceCache;
import com.bumptech.glide.load.engine.p147b.MemoryCache;
import com.bumptech.glide.load.engine.p147b.MemorySizeCalculator;
import com.bumptech.glide.load.engine.p148c.GlideExecutor;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.util.C2280k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.d */
/* loaded from: classes.dex */
public final class GlideBuilder {

    /* renamed from: b */
    private Engine f13014b;

    /* renamed from: c */
    private BitmapPool f13015c;

    /* renamed from: d */
    private ArrayPool f13016d;

    /* renamed from: e */
    private MemoryCache f13017e;

    /* renamed from: f */
    private GlideExecutor f13018f;

    /* renamed from: g */
    private GlideExecutor f13019g;

    /* renamed from: h */
    private DiskCache.AbstractC2141a f13020h;

    /* renamed from: i */
    private MemorySizeCalculator f13021i;

    /* renamed from: j */
    private ConnectivityMonitorFactory f13022j;
    @Nullable

    /* renamed from: m */
    private RequestManagerRetriever.AbstractC2245a f13025m;

    /* renamed from: n */
    private GlideExecutor f13026n;

    /* renamed from: o */
    private boolean f13027o;
    @Nullable

    /* renamed from: p */
    private List<RequestListener<Object>> f13028p;

    /* renamed from: q */
    private boolean f13029q;

    /* renamed from: r */
    private boolean f13030r;

    /* renamed from: a */
    private final Map<Class<?>, TransitionOptions<?, ?>> f13013a = new ArrayMap();

    /* renamed from: k */
    private int f13023k = 4;

    /* renamed from: l */
    private Glide.AbstractC2026a f13024l = new Glide.AbstractC2026a() { // from class: com.bumptech.glide.d.1
        @Override // com.bumptech.glide.Glide.AbstractC2026a
        @NonNull
        /* renamed from: a */
        public RequestOptions mo28580a() {
            return new RequestOptions();
        }
    };

    @NonNull
    /* renamed from: a */
    public GlideBuilder m28598a(@Nullable BitmapPool eVar) {
        this.f13015c = eVar;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m28599a(@Nullable ArrayPool bVar) {
        this.f13016d = bVar;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m28596a(@Nullable MemoryCache jVar) {
        this.f13017e = jVar;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m28597a(@Nullable DiskCache.AbstractC2141a aVar) {
        this.f13020h = aVar;
        return this;
    }

    @Deprecated
    /* renamed from: a */
    public GlideBuilder m28593a(@Nullable GlideExecutor aVar) {
        return m28585b(aVar);
    }

    @NonNull
    /* renamed from: b */
    public GlideBuilder m28585b(@Nullable GlideExecutor aVar) {
        this.f13018f = aVar;
        return this;
    }

    @NonNull
    /* renamed from: c */
    public GlideBuilder m28583c(@Nullable GlideExecutor aVar) {
        this.f13019g = aVar;
        return this;
    }

    @NonNull
    /* renamed from: d */
    public GlideBuilder m28581d(@Nullable GlideExecutor aVar) {
        this.f13026n = aVar;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m28588a(@Nullable final RequestOptions gVar) {
        return m28600a(new Glide.AbstractC2026a() { // from class: com.bumptech.glide.d.2
            @Override // com.bumptech.glide.Glide.AbstractC2026a
            @NonNull
            /* renamed from: a */
            public RequestOptions mo28580a() {
                RequestOptions gVar2 = gVar;
                return gVar2 != null ? gVar2 : new RequestOptions();
            }
        });
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m28600a(@NonNull Glide.AbstractC2026a aVar) {
        this.f13024l = (Glide.AbstractC2026a) C2280k.m27322a(aVar);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public <T> GlideBuilder m28587a(@NonNull Class<T> cls, @Nullable TransitionOptions<?, T> jVar) {
        this.f13013a.put(cls, jVar);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m28595a(@NonNull MemorySizeCalculator.C2153a aVar) {
        return m28594a(aVar.m28131a());
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m28594a(@Nullable MemorySizeCalculator lVar) {
        this.f13021i = lVar;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m28591a(@Nullable ConnectivityMonitorFactory dVar) {
        this.f13022j = dVar;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m28602a(int i) {
        if (i < 2 || i > 6) {
            throw new IllegalArgumentException("Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR");
        }
        this.f13023k = i;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m28586a(boolean z) {
        this.f13027o = z;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public GlideBuilder m28589a(@NonNull RequestListener<Object> fVar) {
        if (this.f13028p == null) {
            this.f13028p = new ArrayList();
        }
        this.f13028p.add(fVar);
        return this;
    }

    /* renamed from: b */
    public GlideBuilder m28584b(boolean z) {
        this.f13029q = z;
        return this;
    }

    /* renamed from: c */
    public GlideBuilder m28582c(boolean z) {
        if (!BuildCompat.m39306f()) {
            return this;
        }
        this.f13030r = z;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m28590a(@Nullable RequestManagerRetriever.AbstractC2245a aVar) {
        this.f13025m = aVar;
    }

    /* renamed from: a */
    GlideBuilder m28592a(Engine kVar) {
        this.f13014b = kVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public Glide m28601a(@NonNull Context context) {
        if (this.f13018f == null) {
            this.f13018f = GlideExecutor.m28109d();
        }
        if (this.f13019g == null) {
            this.f13019g = GlideExecutor.m28113b();
        }
        if (this.f13026n == null) {
            this.f13026n = GlideExecutor.m28106g();
        }
        if (this.f13021i == null) {
            this.f13021i = new MemorySizeCalculator.C2153a(context).m28131a();
        }
        if (this.f13022j == null) {
            this.f13022j = new DefaultConnectivityMonitorFactory();
        }
        if (this.f13015c == null) {
            int b = this.f13021i.m28133b();
            if (b > 0) {
                this.f13015c = new LruBitmapPool(b);
            } else {
                this.f13015c = new BitmapPoolAdapter();
            }
        }
        if (this.f13016d == null) {
            this.f13016d = new LruArrayPool(this.f13021i.m28132c());
        }
        if (this.f13017e == null) {
            this.f13017e = new LruResourceCache(this.f13021i.m28137a());
        }
        if (this.f13020h == null) {
            this.f13020h = new InternalCacheDiskCacheFactory(context);
        }
        if (this.f13014b == null) {
            this.f13014b = new Engine(this.f13017e, this.f13020h, this.f13019g, this.f13018f, GlideExecutor.m28108e(), this.f13026n, this.f13027o);
        }
        List<RequestListener<Object>> list = this.f13028p;
        if (list == null) {
            this.f13028p = Collections.emptyList();
        } else {
            this.f13028p = Collections.unmodifiableList(list);
        }
        return new Glide(context, this.f13014b, this.f13017e, this.f13015c, this.f13016d, new RequestManagerRetriever(this.f13025m), this.f13022j, this.f13023k, this.f13024l, this.f13013a, this.f13028p, this.f13029q, this.f13030r);
    }
}
