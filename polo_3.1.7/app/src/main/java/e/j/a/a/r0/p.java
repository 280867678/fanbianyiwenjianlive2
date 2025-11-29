package e.j.a.a.r0;

import android.os.Handler;
import android.support.annotation.CallSuper;
import android.support.annotation.Nullable;
import e.j.a.a.g0;
import e.j.a.a.j;
import e.j.a.a.r0.a0;
import e.j.a.a.r0.z;
import e.j.a.a.v0.a0;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import java.io.IOException;
import java.util.HashMap;

/* compiled from: CompositeMediaSource.java */
/* loaded from: classes.dex */
public abstract class p<T> extends n {

    /* renamed from: g  reason: collision with root package name */
    public final HashMap<T, b> f10311g = new HashMap<>();
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public j f10312h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public Handler f10313i;
    @Nullable
    public a0 j;

    /* compiled from: CompositeMediaSource.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final z f10317a;

        /* renamed from: b  reason: collision with root package name */
        public final z.b f10318b;

        /* renamed from: c  reason: collision with root package name */
        public final a0 f10319c;

        public b(z zVar, z.b bVar, a0 a0Var) {
            this.f10317a = zVar;
            this.f10318b = bVar;
            this.f10319c = a0Var;
        }
    }

    public int a(T t, int i2) {
        return i2;
    }

    public long a(@Nullable T t, long j) {
        return j;
    }

    @Nullable
    public abstract z.a a(T t, z.a aVar);

    @Override // e.j.a.a.r0.n
    @CallSuper
    public void a(j jVar, boolean z, @Nullable a0 a0Var) {
        this.f10312h = jVar;
        this.j = a0Var;
        this.f10313i = new Handler();
    }

    @Override // e.j.a.a.r0.n
    @CallSuper
    public void b() {
        for (b bVar : this.f10311g.values()) {
            bVar.f10317a.a(bVar.f10318b);
            bVar.f10317a.a(bVar.f10319c);
        }
        this.f10311g.clear();
        this.f10312h = null;
    }

    /* renamed from: b */
    public abstract void a(T t, z zVar, g0 g0Var, @Nullable Object obj);

    @Override // e.j.a.a.r0.z
    @CallSuper
    public void a() throws IOException {
        for (b bVar : this.f10311g.values()) {
            bVar.f10317a.a();
        }
    }

    /* compiled from: CompositeMediaSource.java */
    /* loaded from: classes.dex */
    public final class a implements a0 {

        /* renamed from: b  reason: collision with root package name */
        public final T f10314b;

        /* renamed from: c  reason: collision with root package name */
        public a0.a f10315c;

        public a(T t) {
            this.f10315c = p.this.a((z.a) null);
            this.f10314b = t;
        }

        public final boolean a(int i2, @Nullable z.a aVar) {
            z.a aVar2;
            if (aVar != null) {
                aVar2 = p.this.a((p) this.f10314b, aVar);
                if (aVar2 == null) {
                    return false;
                }
            } else {
                aVar2 = null;
            }
            p.this.a((p) this.f10314b, i2);
            a0.a aVar3 = this.f10315c;
            if (aVar3.f9834a == i2 && i0.a(aVar3.f9835b, aVar2)) {
                return true;
            }
            this.f10315c = p.this.a(i2, aVar2, 0L);
            return true;
        }

        @Override // e.j.a.a.r0.a0
        public void onDownstreamFormatChanged(int i2, @Nullable z.a aVar, a0.c cVar) {
            if (a(i2, aVar)) {
                this.f10315c.a(a(cVar));
            }
        }

        @Override // e.j.a.a.r0.a0
        public void onLoadCanceled(int i2, @Nullable z.a aVar, a0.b bVar, a0.c cVar) {
            if (a(i2, aVar)) {
                this.f10315c.a(bVar, a(cVar));
            }
        }

        @Override // e.j.a.a.r0.a0
        public void onLoadCompleted(int i2, @Nullable z.a aVar, a0.b bVar, a0.c cVar) {
            if (a(i2, aVar)) {
                this.f10315c.b(bVar, a(cVar));
            }
        }

        @Override // e.j.a.a.r0.a0
        public void onLoadError(int i2, @Nullable z.a aVar, a0.b bVar, a0.c cVar, IOException iOException, boolean z) {
            if (a(i2, aVar)) {
                this.f10315c.a(bVar, a(cVar), iOException, z);
            }
        }

        @Override // e.j.a.a.r0.a0
        public void onLoadStarted(int i2, @Nullable z.a aVar, a0.b bVar, a0.c cVar) {
            if (a(i2, aVar)) {
                this.f10315c.c(bVar, a(cVar));
            }
        }

        @Override // e.j.a.a.r0.a0
        public void onMediaPeriodCreated(int i2, z.a aVar) {
            if (a(i2, aVar)) {
                this.f10315c.a();
            }
        }

        @Override // e.j.a.a.r0.a0
        public void onMediaPeriodReleased(int i2, z.a aVar) {
            if (a(i2, aVar)) {
                this.f10315c.b();
            }
        }

        @Override // e.j.a.a.r0.a0
        public void onReadingStarted(int i2, z.a aVar) {
            if (a(i2, aVar)) {
                this.f10315c.c();
            }
        }

        @Override // e.j.a.a.r0.a0
        public void onUpstreamDiscarded(int i2, @Nullable z.a aVar, a0.c cVar) {
            if (a(i2, aVar)) {
                this.f10315c.b(a(cVar));
            }
        }

        public final a0.c a(a0.c cVar) {
            p pVar = p.this;
            T t = this.f10314b;
            long j = cVar.f9845f;
            pVar.a((p) t, j);
            p pVar2 = p.this;
            T t2 = this.f10314b;
            long j2 = cVar.f9846g;
            pVar2.a((p) t2, j2);
            return (j == cVar.f9845f && j2 == cVar.f9846g) ? cVar : new a0.c(cVar.f9840a, cVar.f9841b, cVar.f9842c, cVar.f9843d, cVar.f9844e, j, j2);
        }
    }

    public final void a(final T t, z zVar) {
        e.a(!this.f10311g.containsKey(t));
        z.b aVar = new z.b() { // from class: e.j.a.a.r0.a
            @Override // e.j.a.a.r0.z.b
            public final void a(z zVar2, g0 g0Var, Object obj) {
                p.this.a(t, zVar2, g0Var, obj);
            }
        };
        a aVar2 = new a(t);
        this.f10311g.put(t, new b(zVar, aVar, aVar2));
        Handler handler = this.f10313i;
        e.a(handler);
        zVar.a(handler, aVar2);
        j jVar = this.f10312h;
        e.a(jVar);
        zVar.a(jVar, false, aVar, this.j);
    }
}
