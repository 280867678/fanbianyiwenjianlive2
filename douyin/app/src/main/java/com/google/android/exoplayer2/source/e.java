package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.util.b0;
import java.io.IOException;
import java.util.HashMap;

/* compiled from: CompositeMediaSource.java */
/* loaded from: classes.dex */
public abstract class e<T> extends com.google.android.exoplayer2.source.c {
    private final HashMap<T, c> t0 = new HashMap<>();
    private g u0;
    private Handler v0;

    /* compiled from: CompositeMediaSource.java */
    /* loaded from: classes.dex */
    class a implements s.b {
        final /* synthetic */ Object o0;

        a(Object obj) {
            this.o0 = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.source.s.b
        public void a(s sVar, a0 a0Var, @Nullable Object obj) {
            e.this.a(this.o0, sVar, a0Var, obj);
        }
    }

    /* compiled from: CompositeMediaSource.java */
    /* loaded from: classes.dex */
    private static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final s f5197a;

        /* renamed from: b  reason: collision with root package name */
        public final s.b f5198b;

        /* renamed from: c  reason: collision with root package name */
        public final t f5199c;

        public c(s sVar, s.b bVar, t tVar) {
            this.f5197a = sVar;
            this.f5198b = bVar;
            this.f5199c = tVar;
        }
    }

    protected int a(@Nullable T t, int i) {
        return i;
    }

    protected long a(@Nullable T t, long j) {
        return j;
    }

    @Nullable
    protected s.a a(@Nullable T t, s.a aVar) {
        return aVar;
    }

    @Override // com.google.android.exoplayer2.source.c
    @CallSuper
    public void a(g gVar, boolean z) {
        this.u0 = gVar;
        this.v0 = new Handler();
    }

    protected abstract void a(@Nullable T t, s sVar, a0 a0Var, @Nullable Object obj);

    @Override // com.google.android.exoplayer2.source.c
    @CallSuper
    public void c() {
        for (c cVar : this.t0.values()) {
            cVar.f5197a.a(cVar.f5198b);
            cVar.f5197a.a(cVar.f5199c);
        }
        this.t0.clear();
        this.u0 = null;
    }

    /* compiled from: CompositeMediaSource.java */
    /* loaded from: classes.dex */
    private final class b implements t {
        @Nullable
        private final T o0;
        private t.a p0;

        public b(@Nullable T t) {
            this.p0 = e.this.a((s.a) null);
            this.o0 = t;
        }

        private boolean d(int i, @Nullable s.a aVar) {
            s.a aVar2;
            if (aVar != null) {
                aVar2 = e.this.a((e) this.o0, aVar);
                if (aVar2 == null) {
                    return false;
                }
            } else {
                aVar2 = null;
            }
            int a2 = e.this.a((e) this.o0, i);
            t.a aVar3 = this.p0;
            if (aVar3.f5300a == a2 && b0.a(aVar3.f5301b, aVar2)) {
                return true;
            }
            this.p0 = e.this.a(a2, aVar2, 0L);
            return true;
        }

        @Override // com.google.android.exoplayer2.source.t
        public void a(int i, @Nullable s.a aVar, t.b bVar, t.c cVar) {
            if (d(i, aVar)) {
                this.p0.b(bVar, a(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.t
        public void b(int i, s.a aVar) {
            if (d(i, aVar)) {
                this.p0.b();
            }
        }

        @Override // com.google.android.exoplayer2.source.t
        public void c(int i, s.a aVar) {
            if (d(i, aVar)) {
                this.p0.a();
            }
        }

        @Override // com.google.android.exoplayer2.source.t
        public void a(int i, @Nullable s.a aVar, t.b bVar, t.c cVar, IOException iOException, boolean z) {
            if (d(i, aVar)) {
                this.p0.a(bVar, a(cVar), iOException, z);
            }
        }

        @Override // com.google.android.exoplayer2.source.t
        public void b(int i, @Nullable s.a aVar, t.b bVar, t.c cVar) {
            if (d(i, aVar)) {
                this.p0.a(bVar, a(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.t
        public void c(int i, @Nullable s.a aVar, t.b bVar, t.c cVar) {
            if (d(i, aVar)) {
                this.p0.c(bVar, a(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.t
        public void b(int i, @Nullable s.a aVar, t.c cVar) {
            if (d(i, aVar)) {
                this.p0.a(a(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.t
        public void a(int i, s.a aVar) {
            if (d(i, aVar)) {
                this.p0.c();
            }
        }

        @Override // com.google.android.exoplayer2.source.t
        public void a(int i, @Nullable s.a aVar, t.c cVar) {
            if (d(i, aVar)) {
                this.p0.b(a(cVar));
            }
        }

        private t.c a(t.c cVar) {
            long a2 = e.this.a((e) this.o0, cVar.f);
            long a3 = e.this.a((e) this.o0, cVar.g);
            return (a2 == cVar.f && a3 == cVar.g) ? cVar : new t.c(cVar.f5310a, cVar.f5311b, cVar.f5312c, cVar.f5313d, cVar.e, a2, a3);
        }
    }

    @Override // com.google.android.exoplayer2.source.s
    @CallSuper
    public void a() throws IOException {
        for (c cVar : this.t0.values()) {
            cVar.f5197a.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(@Nullable T t, s sVar) {
        com.google.android.exoplayer2.util.a.a(!this.t0.containsKey(t));
        a aVar = new a(t);
        b bVar = new b(t);
        this.t0.put(t, new c(sVar, aVar, bVar));
        sVar.a(this.v0, bVar);
        sVar.a(this.u0, false, aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(@Nullable T t) {
        c remove = this.t0.remove(t);
        remove.f5197a.a(remove.f5198b);
        remove.f5197a.a(remove.f5199c);
    }
}
