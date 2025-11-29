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
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.p155a.ImageViewTargetFactory;
import com.bumptech.glide.request.p155a.ViewTarget;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.e */
/* loaded from: classes.dex */
public class GlideContext extends ContextWrapper {
    @VisibleForTesting

    /* renamed from: a */
    static final TransitionOptions<?, ?> f13043a = new GenericTransitionOptions();

    /* renamed from: b */
    private final ArrayPool f13044b;

    /* renamed from: c */
    private final Registry f13045c;

    /* renamed from: d */
    private final ImageViewTargetFactory f13046d;

    /* renamed from: e */
    private final Glide.AbstractC2026a f13047e;

    /* renamed from: f */
    private final List<RequestListener<Object>> f13048f;

    /* renamed from: g */
    private final Map<Class<?>, TransitionOptions<?, ?>> f13049g;

    /* renamed from: h */
    private final Engine f13050h;

    /* renamed from: i */
    private final boolean f13051i;

    /* renamed from: j */
    private final int f13052j;
    @Nullable
    @GuardedBy("this")

    /* renamed from: k */
    private RequestOptions f13053k;

    public GlideContext(@NonNull Context context, @NonNull ArrayPool bVar, @NonNull Registry registry, @NonNull ImageViewTargetFactory kVar, @NonNull Glide.AbstractC2026a aVar, @NonNull Map<Class<?>, TransitionOptions<?, ?>> map, @NonNull List<RequestListener<Object>> list, @NonNull Engine kVar2, boolean z, int i) {
        super(context.getApplicationContext());
        this.f13044b = bVar;
        this.f13045c = registry;
        this.f13046d = kVar;
        this.f13047e = aVar;
        this.f13048f = list;
        this.f13049g = map;
        this.f13050h = kVar2;
        this.f13051i = z;
        this.f13052j = i;
    }

    /* renamed from: a */
    public List<RequestListener<Object>> m28572a() {
        return this.f13048f;
    }

    /* renamed from: b */
    public synchronized RequestOptions m28569b() {
        if (this.f13053k == null) {
            this.f13053k = this.f13047e.mo28580a().mo11954t();
        }
        return this.f13053k;
    }

    @NonNull
    /* renamed from: a */
    public <T> TransitionOptions<?, T> m28570a(@NonNull Class<T> cls) {
        TransitionOptions<?, T> jVar = (TransitionOptions<?, T>) this.f13049g.get(cls);
        if (jVar == null) {
            for (Map.Entry<Class<?>, TransitionOptions<?, ?>> entry : this.f13049g.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    jVar = (TransitionOptions<?, T>) entry.getValue();
                }
            }
        }
        return jVar == null ? (TransitionOptions<?, T>) f13043a : jVar;
    }

    @NonNull
    /* renamed from: a */
    public <X> ViewTarget<ImageView, X> m28571a(@NonNull ImageView imageView, @NonNull Class<X> cls) {
        return this.f13046d.m27512a(imageView, cls);
    }

    @NonNull
    /* renamed from: c */
    public Engine m28568c() {
        return this.f13050h;
    }

    @NonNull
    /* renamed from: d */
    public Registry m28567d() {
        return this.f13045c;
    }

    /* renamed from: e */
    public int m28566e() {
        return this.f13052j;
    }

    @NonNull
    /* renamed from: f */
    public ArrayPool m28565f() {
        return this.f13044b;
    }

    /* renamed from: g */
    public boolean m28564g() {
        return this.f13051i;
    }
}
