package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.p148a.ImageViewTargetFactory;
import com.bumptech.glide.request.p148a.ViewTarget;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.e */
/* loaded from: classes.dex */
public class GlideContext extends ContextWrapper {
    @VisibleForTesting

    /* renamed from: a */
    static final TransitionOptions<?, ?> f11299a = new GenericTransitionOptions();

    /* renamed from: b */
    private final ArrayPool f11300b;

    /* renamed from: c */
    private final Registry f11301c;

    /* renamed from: d */
    private final ImageViewTargetFactory f11302d;

    /* renamed from: e */
    private final Glide.AbstractC1742a f11303e;

    /* renamed from: f */
    private final List<RequestListener<Object>> f11304f;

    /* renamed from: g */
    private final Map<Class<?>, TransitionOptions<?, ?>> f11305g;

    /* renamed from: h */
    private final Engine f11306h;

    /* renamed from: i */
    private final boolean f11307i;

    /* renamed from: j */
    private final int f11308j;
    @Nullable
    @GuardedBy("this")

    /* renamed from: k */
    private RequestOptions f11309k;

    public GlideContext(@NonNull Context context, @NonNull ArrayPool bVar, @NonNull Registry registry, @NonNull ImageViewTargetFactory kVar, @NonNull Glide.AbstractC1742a aVar, @NonNull Map<Class<?>, TransitionOptions<?, ?>> map, @NonNull List<RequestListener<Object>> list, @NonNull Engine kVar2, boolean z, int i) {
        super(context.getApplicationContext());
        this.f11300b = bVar;
        this.f11301c = registry;
        this.f11302d = kVar;
        this.f11303e = aVar;
        this.f11304f = list;
        this.f11305g = map;
        this.f11306h = kVar2;
        this.f11307i = z;
        this.f11308j = i;
    }

    /* renamed from: a */
    public List<RequestListener<Object>> m25439a() {
        return this.f11304f;
    }

    /* renamed from: b */
    public synchronized RequestOptions m25436b() {
        if (this.f11309k == null) {
            this.f11309k = this.f11303e.mo25447a().mo9574t();
        }
        return this.f11309k;
    }

    @NonNull
    /* renamed from: a */
    public <T> TransitionOptions<?, T> m25437a(@NonNull Class<T> cls) {
        TransitionOptions<?, T> jVar = (TransitionOptions<?, T>) this.f11305g.get(cls);
        if (jVar == null) {
            for (Map.Entry<Class<?>, TransitionOptions<?, ?>> entry : this.f11305g.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    jVar = (TransitionOptions<?, T>) entry.getValue();
                }
            }
        }
        return jVar == null ? (TransitionOptions<?, T>) f11299a : jVar;
    }

    @NonNull
    /* renamed from: a */
    public <X> ViewTarget<ImageView, X> m25438a(@NonNull ImageView imageView, @NonNull Class<X> cls) {
        return this.f11302d.m24379a(imageView, cls);
    }

    @NonNull
    /* renamed from: c */
    public Engine m25435c() {
        return this.f11306h;
    }

    @NonNull
    /* renamed from: d */
    public Registry m25434d() {
        return this.f11301c;
    }

    /* renamed from: e */
    public int m25433e() {
        return this.f11308j;
    }

    @NonNull
    /* renamed from: f */
    public ArrayPool m25432f() {
        return this.f11300b;
    }

    /* renamed from: g */
    public boolean m25431g() {
        return this.f11307i;
    }
}
