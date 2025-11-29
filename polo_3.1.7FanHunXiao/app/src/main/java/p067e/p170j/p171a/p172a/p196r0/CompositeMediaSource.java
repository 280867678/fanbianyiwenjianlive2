package p067e.p170j.p171a.p172a.p196r0;

import android.os.Handler;
import android.support.annotation.CallSuper;
import android.support.annotation.Nullable;
import java.io.IOException;
import java.util.HashMap;
import p067e.p170j.p171a.p172a.ExoPlayer;
import p067e.p170j.p171a.p172a.Timeline;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.r0.p */
/* loaded from: classes.dex */
public abstract class CompositeMediaSource<T> extends BaseMediaSource {

    /* renamed from: g */
    public final HashMap<T, C4563b> f15615g = new HashMap<>();
    @Nullable

    /* renamed from: h */
    public ExoPlayer f15616h;
    @Nullable

    /* renamed from: i */
    public Handler f15617i;
    @Nullable

    /* renamed from: j */
    public AbstractC4617a0 f15618j;

    /* compiled from: CompositeMediaSource.java */
    /* renamed from: e.j.a.a.r0.p$b */
    /* loaded from: classes.dex */
    public static final class C4563b {

        /* renamed from: a */
        public final MediaSource f15622a;

        /* renamed from: b */
        public final MediaSource.AbstractC4575b f15623b;

        /* renamed from: c */
        public final MediaSourceEventListener f15624c;

        public C4563b(MediaSource zVar, MediaSource.AbstractC4575b bVar, MediaSourceEventListener a0Var) {
            this.f15622a = zVar;
            this.f15623b = bVar;
            this.f15624c = a0Var;
        }
    }

    /* renamed from: a */
    public int m7107a(T t, int i) {
        return i;
    }

    /* renamed from: a */
    public long m7106a(@Nullable T t, long j) {
        return j;
    }

    @Nullable
    /* renamed from: a */
    public abstract MediaSource.C4574a mo7043a(T t, MediaSource.C4574a aVar);

    @Override // p067e.p170j.p171a.p172a.p196r0.BaseMediaSource
    @CallSuper
    /* renamed from: a */
    public void mo7044a(ExoPlayer jVar, boolean z, @Nullable AbstractC4617a0 a0Var) {
        this.f15616h = jVar;
        this.f15618j = a0Var;
        this.f15617i = new Handler();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.BaseMediaSource
    @CallSuper
    /* renamed from: b */
    public void mo7054b() {
        for (C4563b bVar : this.f15615g.values()) {
            bVar.f15622a.mo7009a(bVar.f15623b);
            bVar.f15622a.mo7012a(bVar.f15624c);
        }
        this.f15615g.clear();
        this.f15616h = null;
    }

    /* renamed from: b */
    public abstract void m7104a(T t, MediaSource zVar, Timeline g0Var, @Nullable Object obj);

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    @CallSuper
    /* renamed from: a */
    public void mo7015a() throws IOException {
        for (C4563b bVar : this.f15615g.values()) {
            bVar.f15622a.mo7015a();
        }
    }

    /* compiled from: CompositeMediaSource.java */
    /* renamed from: e.j.a.a.r0.p$a */
    /* loaded from: classes.dex */
    public final class C4562a implements MediaSourceEventListener {

        /* renamed from: b */
        public final T f15619b;

        /* renamed from: c */
        public MediaSourceEventListener.C4483a f15620c;

        public C4562a(T t) {
            this.f15620c = CompositeMediaSource.this.m7115a((MediaSource.C4574a) null);
            this.f15619b = t;
        }

        /* renamed from: a */
        public final boolean m7103a(int i, @Nullable MediaSource.C4574a aVar) {
            MediaSource.C4574a aVar2;
            if (aVar != null) {
                aVar2 = CompositeMediaSource.this.mo7043a((CompositeMediaSource) this.f15619b, aVar);
                if (aVar2 == null) {
                    return false;
                }
            } else {
                aVar2 = null;
            }
            CompositeMediaSource.this.m7107a((CompositeMediaSource) this.f15619b, i);
            MediaSourceEventListener.C4483a aVar3 = this.f15620c;
            if (aVar3.f14871a == i && C4643i0.m6264a(aVar3.f14872b, aVar2)) {
                return true;
            }
            this.f15620c = CompositeMediaSource.this.m7117a(i, aVar2, 0L);
            return true;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
        public void onDownstreamFormatChanged(int i, @Nullable MediaSource.C4574a aVar, MediaSourceEventListener.C4486c cVar) {
            if (m7103a(i, aVar)) {
                this.f15620c.m7667a(m7102a(cVar));
            }
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
        public void onLoadCanceled(int i, @Nullable MediaSource.C4574a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar) {
            if (m7103a(i, aVar)) {
                this.f15620c.m7669a(bVar, m7102a(cVar));
            }
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
        public void onLoadCompleted(int i, @Nullable MediaSource.C4574a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar) {
            if (m7103a(i, aVar)) {
                this.f15620c.m7653b(bVar, m7102a(cVar));
            }
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
        public void onLoadError(int i, @Nullable MediaSource.C4574a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar, IOException iOException, boolean z) {
            if (m7103a(i, aVar)) {
                this.f15620c.m7668a(bVar, m7102a(cVar), iOException, z);
            }
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
        public void onLoadStarted(int i, @Nullable MediaSource.C4574a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar) {
            if (m7103a(i, aVar)) {
                this.f15620c.m7646c(bVar, m7102a(cVar));
            }
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
        public void onMediaPeriodCreated(int i, MediaSource.C4574a aVar) {
            if (m7103a(i, aVar)) {
                this.f15620c.m7676a();
            }
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
        public void onMediaPeriodReleased(int i, MediaSource.C4574a aVar) {
            if (m7103a(i, aVar)) {
                this.f15620c.m7654b();
            }
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
        public void onReadingStarted(int i, MediaSource.C4574a aVar) {
            if (m7103a(i, aVar)) {
                this.f15620c.m7647c();
            }
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
        public void onUpstreamDiscarded(int i, @Nullable MediaSource.C4574a aVar, MediaSourceEventListener.C4486c cVar) {
            if (m7103a(i, aVar)) {
                this.f15620c.m7652b(m7102a(cVar));
            }
        }

        /* renamed from: a */
        public final MediaSourceEventListener.C4486c m7102a(MediaSourceEventListener.C4486c cVar) {
            CompositeMediaSource pVar = CompositeMediaSource.this;
            T t = this.f15619b;
            long j = cVar.f14882f;
            pVar.m7106a((CompositeMediaSource) t, j);
            CompositeMediaSource pVar2 = CompositeMediaSource.this;
            T t2 = this.f15619b;
            long j2 = cVar.f14883g;
            pVar2.m7106a((CompositeMediaSource) t2, j2);
            return (j == cVar.f14882f && j2 == cVar.f14883g) ? cVar : new MediaSourceEventListener.C4486c(cVar.f14877a, cVar.f14878b, cVar.f14879c, cVar.f14880d, cVar.f14881e, j, j2);
        }
    }

    /* renamed from: a */
    public final void m7105a(final T t, MediaSource zVar) {
        Assertions.m6343a(!this.f15615g.containsKey(t));
        MediaSource.AbstractC4575b aVar = new MediaSource.AbstractC4575b() { // from class: e.j.a.a.r0.a
            @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource.AbstractC4575b
            /* renamed from: a */
            public final void mo7006a(MediaSource zVar2, Timeline g0Var, Object obj) {
                CompositeMediaSource.this.m7104a(t, zVar2, g0Var, obj);
            }
        };
        C4562a aVar2 = new C4562a(t);
        this.f15615g.put(t, new C4563b(zVar, aVar, aVar2));
        Handler handler = this.f15617i;
        Assertions.m6345a(handler);
        zVar.mo7014a(handler, aVar2);
        ExoPlayer jVar = this.f15616h;
        Assertions.m6345a(jVar);
        zVar.mo7013a(jVar, false, aVar, this.f15618j);
    }
}
