package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.ImageViewTargetFactory;
import com.bumptech.glide.request.target.ViewTarget;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class GlideContext extends ContextWrapper {
    @VisibleForTesting

    /* renamed from: a */
    public static final TransitionOptions<?, ?> f11207a = new GenericTransitionOptions();

    /* renamed from: b */
    public final ArrayPool f11208b;

    /* renamed from: c */
    public final Registry f11209c;

    /* renamed from: d */
    public final ImageViewTargetFactory f11210d;

    /* renamed from: e */
    public final Glide.RequestOptionsFactory f11211e;

    /* renamed from: f */
    public final List<RequestListener<Object>> f11212f;

    /* renamed from: g */
    public final Map<Class<?>, TransitionOptions<?, ?>> f11213g;

    /* renamed from: h */
    public final Engine f11214h;

    /* renamed from: i */
    public final GlideExperiments f11215i;

    /* renamed from: j */
    public final int f11216j;
    @Nullable

    /* renamed from: k */
    public RequestOptions f11217k;

    public GlideContext(@NonNull Context context, @NonNull ArrayPool arrayPool, @NonNull Registry registry, @NonNull ImageViewTargetFactory imageViewTargetFactory, @NonNull Glide.RequestOptionsFactory requestOptionsFactory, @NonNull Map<Class<?>, TransitionOptions<?, ?>> map, @NonNull List<RequestListener<Object>> list, @NonNull Engine engine, @NonNull GlideExperiments glideExperiments, int i) {
        super(context.getApplicationContext());
        this.f11208b = arrayPool;
        this.f11209c = registry;
        this.f11210d = imageViewTargetFactory;
        this.f11211e = requestOptionsFactory;
        this.f11212f = list;
        this.f11213g = map;
        this.f11214h = engine;
        this.f11215i = glideExperiments;
        this.f11216j = i;
    }

    @NonNull
    /* renamed from: a */
    public <T> TransitionOptions<?, T> m33192a(@NonNull Class<T> cls) {
        TransitionOptions<?, T> transitionOptions = (TransitionOptions<?, T>) this.f11213g.get(cls);
        if (transitionOptions == null) {
            for (Map.Entry<Class<?>, TransitionOptions<?, ?>> entry : this.f11213g.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    transitionOptions = (TransitionOptions<?, T>) entry.getValue();
                }
            }
        }
        return transitionOptions == null ? (TransitionOptions<?, T>) f11207a : transitionOptions;
    }

    /* renamed from: b */
    public List<RequestListener<Object>> m33191b() {
        return this.f11212f;
    }

    /* renamed from: c */
    public synchronized RequestOptions m33190c() {
        if (this.f11217k == null) {
            this.f11217k = this.f11211e.build().mo14625J();
        }
        return this.f11217k;
    }

    @NonNull
    /* renamed from: d */
    public Engine m33189d() {
        return this.f11214h;
    }

    /* renamed from: e */
    public GlideExperiments m33188e() {
        return this.f11215i;
    }

    /* renamed from: f */
    public int m33187f() {
        return this.f11216j;
    }

    @NonNull
    /* renamed from: g */
    public Registry m33186g() {
        return this.f11209c;
    }

    @NonNull
    /* renamed from: a */
    public <X> ViewTarget<ImageView, X> m33193a(@NonNull ImageView imageView, @NonNull Class<X> cls) {
        return this.f11210d.m32157a(imageView, cls);
    }

    @NonNull
    /* renamed from: a */
    public ArrayPool m33194a() {
        return this.f11208b;
    }
}
