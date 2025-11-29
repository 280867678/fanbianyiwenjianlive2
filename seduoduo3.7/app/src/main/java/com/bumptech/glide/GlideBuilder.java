package com.bumptech.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideExperiments;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPoolAdapter;
import com.bumptech.glide.load.engine.bitmap_recycle.LruArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.cache.InternalCacheDiskCacheFactory;
import com.bumptech.glide.load.engine.cache.LruResourceCache;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.engine.cache.MemorySizeCalculator;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class GlideBuilder {

    /* renamed from: c */
    public Engine f11191c;

    /* renamed from: d */
    public BitmapPool f11192d;

    /* renamed from: e */
    public ArrayPool f11193e;

    /* renamed from: f */
    public MemoryCache f11194f;

    /* renamed from: g */
    public GlideExecutor f11195g;

    /* renamed from: h */
    public GlideExecutor f11196h;

    /* renamed from: i */
    public DiskCache.Factory f11197i;

    /* renamed from: j */
    public MemorySizeCalculator f11198j;

    /* renamed from: k */
    public ConnectivityMonitorFactory f11199k;
    @Nullable

    /* renamed from: n */
    public RequestManagerRetriever.RequestManagerFactory f11202n;

    /* renamed from: o */
    public GlideExecutor f11203o;

    /* renamed from: p */
    public boolean f11204p;
    @Nullable

    /* renamed from: q */
    public List<RequestListener<Object>> f11205q;

    /* renamed from: a */
    public final Map<Class<?>, TransitionOptions<?, ?>> f11189a = new ArrayMap();

    /* renamed from: b */
    public final GlideExperiments.Builder f11190b = new GlideExperiments.Builder();

    /* renamed from: l */
    public int f11200l = 4;

    /* renamed from: m */
    public Glide.RequestOptionsFactory f11201m = new Glide.RequestOptionsFactory() { // from class: com.bumptech.glide.GlideBuilder.1
        @Override // com.bumptech.glide.Glide.RequestOptionsFactory
        @NonNull
        public RequestOptions build() {
            return new RequestOptions();
        }
    };

    /* renamed from: com.bumptech.glide.GlideBuilder$2 */
    /* loaded from: classes.dex */
    public class C28082 implements Glide.RequestOptionsFactory {

        /* renamed from: a */
        public final /* synthetic */ RequestOptions f11206a;

        @Override // com.bumptech.glide.Glide.RequestOptionsFactory
        @NonNull
        public RequestOptions build() {
            RequestOptions requestOptions = this.f11206a;
            return requestOptions != null ? requestOptions : new RequestOptions();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class EnableImageDecoderForBitmaps implements GlideExperiments.Experiment {
    }

    /* loaded from: classes.dex */
    public static final class LogRequestOrigins implements GlideExperiments.Experiment {
    }

    /* loaded from: classes.dex */
    static final class ManualOverrideHardwareBitmapMaxFdCount implements GlideExperiments.Experiment {
    }

    /* loaded from: classes.dex */
    public static final class WaitForFramesAfterTrimMemory implements GlideExperiments.Experiment {
    }

    /* renamed from: a */
    public void m33195a(@Nullable RequestManagerRetriever.RequestManagerFactory requestManagerFactory) {
        this.f11202n = requestManagerFactory;
    }

    @NonNull
    /* renamed from: a */
    public Glide m33196a(@NonNull Context context) {
        if (this.f11195g == null) {
            this.f11195g = GlideExecutor.m32708g();
        }
        if (this.f11196h == null) {
            this.f11196h = GlideExecutor.m32710e();
        }
        if (this.f11203o == null) {
            this.f11203o = GlideExecutor.m32712c();
        }
        if (this.f11198j == null) {
            this.f11198j = new MemorySizeCalculator.Builder(context).m32719a();
        }
        if (this.f11199k == null) {
            this.f11199k = new DefaultConnectivityMonitorFactory();
        }
        if (this.f11192d == null) {
            int b = this.f11198j.m32721b();
            if (b > 0) {
                this.f11192d = new LruBitmapPool(b);
            } else {
                this.f11192d = new BitmapPoolAdapter();
            }
        }
        if (this.f11193e == null) {
            this.f11193e = new LruArrayPool(this.f11198j.m32725a());
        }
        if (this.f11194f == null) {
            this.f11194f = new LruResourceCache(this.f11198j.m32720c());
        }
        if (this.f11197i == null) {
            this.f11197i = new InternalCacheDiskCacheFactory(context);
        }
        if (this.f11191c == null) {
            this.f11191c = new Engine(this.f11194f, this.f11197i, this.f11196h, this.f11195g, GlideExecutor.m32707h(), this.f11203o, this.f11204p);
        }
        List<RequestListener<Object>> list = this.f11205q;
        if (list == null) {
            this.f11205q = Collections.emptyList();
        } else {
            this.f11205q = Collections.unmodifiableList(list);
        }
        GlideExperiments a = this.f11190b.m33184a();
        return new Glide(context, this.f11191c, this.f11194f, this.f11192d, this.f11193e, new RequestManagerRetriever(this.f11202n, a), this.f11199k, this.f11200l, this.f11201m, this.f11189a, this.f11205q, a);
    }
}
