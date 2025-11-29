package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.io.IOException;
import java.util.HashMap;

/* renamed from: com.google.android.exoplayer2.source.e */
/* loaded from: classes.dex */
public abstract class CompositeMediaSource<T> extends BaseMediaSource {

    /* renamed from: a */
    private final HashMap<T, C2328b> f16204a = new HashMap<>();

    /* renamed from: b */
    private ExoPlayer f16205b;

    /* renamed from: c */
    private Handler f16206c;

    /* renamed from: a */
    protected int mo21829a(@Nullable T t, int i) {
        return i;
    }

    /* renamed from: a */
    protected long mo21850a(@Nullable T t, long j) {
        return j;
    }

    @Nullable
    /* renamed from: a */
    protected MediaSource.C2367a mo21828a(@Nullable T t, MediaSource.C2367a aVar) {
        return aVar;
    }

    /* renamed from: a */
    protected abstract void mo21564a(@Nullable T t, MediaSource sVar, Timeline acVar, @Nullable Object obj);

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    @CallSuper
    /* renamed from: a */
    public void mo21505a(ExoPlayer hVar, boolean z) {
        this.f16205b = hVar;
        this.f16206c = new Handler();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    @CallSuper
    /* renamed from: b */
    public void mo21498b() throws IOException {
        for (C2328b bVar : this.f16204a.values()) {
            bVar.f16212a.mo21498b();
        }
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    @CallSuper
    /* renamed from: a */
    public void mo21506a() {
        for (C2328b bVar : this.f16204a.values()) {
            bVar.f16212a.mo21549a(bVar.f16213b);
            bVar.f16212a.mo21548a(bVar.f16214c);
        }
        this.f16204a.clear();
        this.f16205b = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m21849a(@Nullable final T t, MediaSource sVar) {
        Assertions.m20402a(!this.f16204a.containsKey(t));
        MediaSource.AbstractC2368b bVar = new MediaSource.AbstractC2368b() { // from class: com.google.android.exoplayer2.source.e.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.exoplayer2.source.MediaSource.AbstractC2368b
            /* renamed from: a */
            public void mo21545a(MediaSource sVar2, Timeline acVar, @Nullable Object obj) {
                CompositeMediaSource.this.mo21564a(t, sVar2, acVar, obj);
            }
        };
        C2327a aVar = new C2327a(t);
        this.f16204a.put(t, new C2328b(sVar, bVar, aVar));
        sVar.mo21551a(this.f16206c, aVar);
        sVar.mo21550a(this.f16205b, false, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m21851a(@Nullable T t) {
        C2328b remove = this.f16204a.remove(t);
        remove.f16212a.mo21549a(remove.f16213b);
        remove.f16212a.mo21548a(remove.f16214c);
    }

    /* compiled from: CompositeMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.e$b */
    /* loaded from: classes.dex */
    private static final class C2328b {

        /* renamed from: a */
        public final MediaSource f16212a;

        /* renamed from: b */
        public final MediaSource.AbstractC2368b f16213b;

        /* renamed from: c */
        public final MediaSourceEventListener f16214c;

        public C2328b(MediaSource sVar, MediaSource.AbstractC2368b bVar, MediaSourceEventListener tVar) {
            this.f16212a = sVar;
            this.f16213b = bVar;
            this.f16214c = tVar;
        }
    }

    /* compiled from: CompositeMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.e$a */
    /* loaded from: classes.dex */
    private final class C2327a implements MediaSourceEventListener {
        @Nullable

        /* renamed from: b */
        private final T f16210b;

        /* renamed from: c */
        private MediaSourceEventListener.C2383a f16211c;

        public C2327a(T t) {
            this.f16211c = CompositeMediaSource.this.m22091a((MediaSource.C2367a) null);
            this.f16210b = t;
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo432a(int i, MediaSource.C2367a aVar) {
            if (m21847d(i, aVar)) {
                this.f16211c.m21451a();
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: b */
        public void mo417b(int i, MediaSource.C2367a aVar) {
            if (m21847d(i, aVar)) {
                this.f16211c.m21434b();
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo431a(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar) {
            if (m21847d(i, aVar)) {
                this.f16211c.m21444a(bVar, m21848a(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: b */
        public void mo416b(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar) {
            if (m21847d(i, aVar)) {
                this.f16211c.m21433b(bVar, m21848a(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: c */
        public void mo409c(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar) {
            if (m21847d(i, aVar)) {
                this.f16211c.m21428c(bVar, m21848a(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo430a(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar, IOException iOException, boolean z) {
            if (m21847d(i, aVar)) {
                this.f16211c.m21443a(bVar, m21848a(cVar), iOException, z);
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: c */
        public void mo410c(int i, MediaSource.C2367a aVar) {
            if (m21847d(i, aVar)) {
                this.f16211c.m21429c();
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo429a(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2395c cVar) {
            if (m21847d(i, aVar)) {
                this.f16211c.m21442a(m21848a(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: b */
        public void mo415b(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2395c cVar) {
            if (m21847d(i, aVar)) {
                this.f16211c.m21432b(m21848a(cVar));
            }
        }

        /* renamed from: d */
        private boolean m21847d(int i, @Nullable MediaSource.C2367a aVar) {
            MediaSource.C2367a aVar2;
            if (aVar != null) {
                aVar2 = CompositeMediaSource.this.mo21828a((CompositeMediaSource) this.f16210b, aVar);
                if (aVar2 == null) {
                    return false;
                }
            } else {
                aVar2 = null;
            }
            int a = CompositeMediaSource.this.mo21829a((CompositeMediaSource) this.f16210b, i);
            if (this.f16211c.f16837a == a && C2493ab.m20370a(this.f16211c.f16838b, aVar2)) {
                return true;
            }
            this.f16211c = CompositeMediaSource.this.m22093a(a, aVar2, 0L);
            return true;
        }

        /* renamed from: a */
        private MediaSourceEventListener.C2395c m21848a(MediaSourceEventListener.C2395c cVar) {
            long a = CompositeMediaSource.this.mo21850a((CompositeMediaSource) this.f16210b, cVar.f16882f);
            long a2 = CompositeMediaSource.this.mo21850a((CompositeMediaSource) this.f16210b, cVar.f16883g);
            return (a == cVar.f16882f && a2 == cVar.f16883g) ? cVar : new MediaSourceEventListener.C2395c(cVar.f16877a, cVar.f16878b, cVar.f16879c, cVar.f16880d, cVar.f16881e, a, a2);
        }
    }
}
