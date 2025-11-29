package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.z.b;
import com.bumptech.glide.request.f;
import com.bumptech.glide.request.g;
import com.bumptech.glide.request.k.k;
import com.bumptech.glide.request.k.r;
import java.util.List;
import java.util.Map;

/* compiled from: GlideContext.java */
/* loaded from: classes.dex */
public class e extends ContextWrapper {
    @VisibleForTesting
    static final j<?, ?> k = new b();

    /* renamed from: a  reason: collision with root package name */
    private final b f3669a;

    /* renamed from: b  reason: collision with root package name */
    private final Registry f3670b;

    /* renamed from: c  reason: collision with root package name */
    private final k f3671c;

    /* renamed from: d  reason: collision with root package name */
    private final c.a f3672d;
    private final List<f<Object>> e;
    private final Map<Class<?>, j<?, ?>> f;
    private final com.bumptech.glide.load.engine.k g;
    private final boolean h;
    private final int i;
    @Nullable
    @GuardedBy("this")
    private g j;

    public e(@NonNull Context context, @NonNull b bVar, @NonNull Registry registry, @NonNull k kVar, @NonNull c.a aVar, @NonNull Map<Class<?>, j<?, ?>> map, @NonNull List<f<Object>> list, @NonNull com.bumptech.glide.load.engine.k kVar2, boolean z, int i) {
        super(context.getApplicationContext());
        this.f3669a = bVar;
        this.f3670b = registry;
        this.f3671c = kVar;
        this.f3672d = aVar;
        this.e = list;
        this.f = map;
        this.g = kVar2;
        this.h = z;
        this.i = i;
    }

    @NonNull
    public <T> j<?, T> a(@NonNull Class<T> cls) {
        j<?, T> jVar = (j<?, T>) this.f.get(cls);
        if (jVar == null) {
            for (Map.Entry<Class<?>, j<?, ?>> entry : this.f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    jVar = (j<?, T>) entry.getValue();
                }
            }
        }
        return jVar == null ? (j<?, T>) k : jVar;
    }

    public List<f<Object>> b() {
        return this.e;
    }

    public synchronized g c() {
        if (this.j == null) {
            this.j = this.f3672d.a().T();
        }
        return this.j;
    }

    @NonNull
    public com.bumptech.glide.load.engine.k d() {
        return this.g;
    }

    public int e() {
        return this.i;
    }

    @NonNull
    public Registry f() {
        return this.f3670b;
    }

    public boolean g() {
        return this.h;
    }

    @NonNull
    public <X> r<ImageView, X> a(@NonNull ImageView imageView, @NonNull Class<X> cls) {
        return this.f3671c.a(imageView, cls);
    }

    @NonNull
    public b a() {
        return this.f3669a;
    }
}
