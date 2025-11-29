package com.bumptech.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.a0.a;
import com.bumptech.glide.load.engine.a0.h;
import com.bumptech.glide.load.engine.a0.i;
import com.bumptech.glide.load.engine.a0.j;
import com.bumptech.glide.load.engine.a0.l;
import com.bumptech.glide.load.engine.k;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.manager.k;
import com.bumptech.glide.request.f;
import com.bumptech.glide.request.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: GlideBuilder.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: b  reason: collision with root package name */
    private k f3663b;

    /* renamed from: c  reason: collision with root package name */
    private e f3664c;

    /* renamed from: d  reason: collision with root package name */
    private com.bumptech.glide.load.engine.z.b f3665d;
    private j e;
    private com.bumptech.glide.load.engine.b0.a f;
    private com.bumptech.glide.load.engine.b0.a g;
    private a.AbstractC0141a h;
    private l i;
    private com.bumptech.glide.manager.d j;
    @Nullable
    private k.b m;
    private com.bumptech.glide.load.engine.b0.a n;
    private boolean o;
    @Nullable
    private List<f<Object>> p;
    private boolean q;
    private boolean r;

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, j<?, ?>> f3662a = new b.b.a();
    private int k = 4;
    private c.a l = new a();

    /* compiled from: GlideBuilder.java */
    /* loaded from: classes.dex */
    class a implements c.a {
        a() {
        }

        @Override // com.bumptech.glide.c.a
        @NonNull
        public g a() {
            return new g();
        }
    }

    /* compiled from: GlideBuilder.java */
    /* loaded from: classes.dex */
    class b implements c.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f3667a;

        b(g gVar) {
            this.f3667a = gVar;
        }

        @Override // com.bumptech.glide.c.a
        @NonNull
        public g a() {
            g gVar = this.f3667a;
            return gVar != null ? gVar : new g();
        }
    }

    @NonNull
    public d a(@Nullable e eVar) {
        this.f3664c = eVar;
        return this;
    }

    @NonNull
    public d b(@Nullable com.bumptech.glide.load.engine.b0.a aVar) {
        this.g = aVar;
        return this;
    }

    @Deprecated
    public d c(@Nullable com.bumptech.glide.load.engine.b0.a aVar) {
        return d(aVar);
    }

    @NonNull
    public d d(@Nullable com.bumptech.glide.load.engine.b0.a aVar) {
        this.f = aVar;
        return this;
    }

    @NonNull
    public d a(@Nullable com.bumptech.glide.load.engine.z.b bVar) {
        this.f3665d = bVar;
        return this;
    }

    @NonNull
    public d b(boolean z) {
        this.o = z;
        return this;
    }

    public d c(boolean z) {
        this.q = z;
        return this;
    }

    @NonNull
    public d a(@Nullable j jVar) {
        this.e = jVar;
        return this;
    }

    @NonNull
    public d a(@Nullable a.AbstractC0141a aVar) {
        this.h = aVar;
        return this;
    }

    @NonNull
    public d a(@Nullable com.bumptech.glide.load.engine.b0.a aVar) {
        this.n = aVar;
        return this;
    }

    @NonNull
    public d a(@Nullable g gVar) {
        return a(new b(gVar));
    }

    @NonNull
    public d a(@NonNull c.a aVar) {
        this.l = (c.a) com.bumptech.glide.util.k.a(aVar);
        return this;
    }

    @NonNull
    public <T> d a(@NonNull Class<T> cls, @Nullable j<?, T> jVar) {
        this.f3662a.put(cls, jVar);
        return this;
    }

    @NonNull
    public d a(@NonNull l.a aVar) {
        return a(aVar.a());
    }

    @NonNull
    public d a(@Nullable l lVar) {
        this.i = lVar;
        return this;
    }

    @NonNull
    public d a(@Nullable com.bumptech.glide.manager.d dVar) {
        this.j = dVar;
        return this;
    }

    @NonNull
    public d a(int i) {
        if (i < 2 || i > 6) {
            throw new IllegalArgumentException("Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR");
        }
        this.k = i;
        return this;
    }

    @NonNull
    public d a(@NonNull f<Object> fVar) {
        if (this.p == null) {
            this.p = new ArrayList();
        }
        this.p.add(fVar);
        return this;
    }

    public d a(boolean z) {
        if (!androidx.core.os.a.f()) {
            return this;
        }
        this.r = z;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@Nullable k.b bVar) {
        this.m = bVar;
    }

    d a(com.bumptech.glide.load.engine.k kVar) {
        this.f3663b = kVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public c a(@NonNull Context context) {
        if (this.f == null) {
            this.f = com.bumptech.glide.load.engine.b0.a.g();
        }
        if (this.g == null) {
            this.g = com.bumptech.glide.load.engine.b0.a.e();
        }
        if (this.n == null) {
            this.n = com.bumptech.glide.load.engine.b0.a.c();
        }
        if (this.i == null) {
            this.i = new l.a(context).a();
        }
        if (this.j == null) {
            this.j = new com.bumptech.glide.manager.f();
        }
        if (this.f3664c == null) {
            int b2 = this.i.b();
            if (b2 > 0) {
                this.f3664c = new com.bumptech.glide.load.engine.z.k(b2);
            } else {
                this.f3664c = new com.bumptech.glide.load.engine.z.f();
            }
        }
        if (this.f3665d == null) {
            this.f3665d = new com.bumptech.glide.load.engine.z.j(this.i.a());
        }
        if (this.e == null) {
            this.e = new i(this.i.c());
        }
        if (this.h == null) {
            this.h = new h(context);
        }
        if (this.f3663b == null) {
            this.f3663b = new com.bumptech.glide.load.engine.k(this.e, this.h, this.g, this.f, com.bumptech.glide.load.engine.b0.a.h(), this.n, this.o);
        }
        List<f<Object>> list = this.p;
        if (list == null) {
            this.p = Collections.emptyList();
        } else {
            this.p = Collections.unmodifiableList(list);
        }
        return new c(context, this.f3663b, this.e, this.f3664c, this.f3665d, new com.bumptech.glide.manager.k(this.m), this.j, this.k, this.l, this.f3662a, this.p, this.q, this.r);
    }
}
