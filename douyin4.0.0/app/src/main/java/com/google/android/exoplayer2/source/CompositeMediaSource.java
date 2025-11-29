package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.io.IOException;
import java.util.HashMap;

/* renamed from: com.google.android.exoplayer2.source.e */
/* loaded from: classes.dex */
public abstract class CompositeMediaSource<T> extends BaseMediaSource {

    /* renamed from: a */
    private final HashMap<T, C2690b> f18230a = new HashMap<>();

    /* renamed from: b */
    private ExoPlayer f18231b;

    /* renamed from: c */
    private Handler f18232c;

    /* renamed from: a */
    protected int mo24414a(@Nullable T t, int i) {
        return i;
    }

    /* renamed from: a */
    protected long mo24435a(@Nullable T t, long j) {
        return j;
    }

    @Nullable
    /* renamed from: a */
    protected MediaSource.C2729a mo24413a(@Nullable T t, MediaSource.C2729a aVar) {
        return aVar;
    }

    /* renamed from: a */
    protected abstract void mo24149a(@Nullable T t, MediaSource sVar, Timeline acVar, @Nullable Object obj);

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    @CallSuper
    /* renamed from: a */
    public void mo24090a(ExoPlayer hVar, boolean z) {
        this.f18231b = hVar;
        this.f18232c = new Handler();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    @CallSuper
    /* renamed from: b */
    public void mo24083b() throws IOException {
        for (C2690b bVar : this.f18230a.values()) {
            bVar.f18238a.mo24083b();
        }
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    @CallSuper
    /* renamed from: a */
    public void mo24091a() {
        for (C2690b bVar : this.f18230a.values()) {
            bVar.f18238a.mo24134a(bVar.f18239b);
            bVar.f18238a.mo24133a(bVar.f18240c);
        }
        this.f18230a.clear();
        this.f18231b = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m24434a(@Nullable final T t, MediaSource sVar) {
        Assertions.m22987a(!this.f18230a.containsKey(t));
        MediaSource.AbstractC2730b bVar = new MediaSource.AbstractC2730b() { // from class: com.google.android.exoplayer2.source.e.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.exoplayer2.source.MediaSource.AbstractC2730b
            /* renamed from: a */
            public void mo24130a(MediaSource sVar2, Timeline acVar, @Nullable Object obj) {
                CompositeMediaSource.this.mo24149a(t, sVar2, acVar, obj);
            }
        };
        C2689a aVar = new C2689a(t);
        this.f18230a.put(t, new C2690b(sVar, bVar, aVar));
        sVar.mo24136a(this.f18232c, aVar);
        sVar.mo24135a(this.f18231b, false, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m24436a(@Nullable T t) {
        C2690b remove = this.f18230a.remove(t);
        remove.f18238a.mo24134a(remove.f18239b);
        remove.f18238a.mo24133a(remove.f18240c);
    }

    /* compiled from: CompositeMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.e$b */
    /* loaded from: classes.dex */
    private static final class C2690b {

        /* renamed from: a */
        public final MediaSource f18238a;

        /* renamed from: b */
        public final MediaSource.AbstractC2730b f18239b;

        /* renamed from: c */
        public final MediaSourceEventListener f18240c;

        public C2690b(MediaSource sVar, MediaSource.AbstractC2730b bVar, MediaSourceEventListener tVar) {
            this.f18238a = sVar;
            this.f18239b = bVar;
            this.f18240c = tVar;
        }
    }

    /* compiled from: CompositeMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.e$a */
    /* loaded from: classes.dex */
    private final class C2689a implements MediaSourceEventListener {
        @Nullable

        /* renamed from: b */
        private final T f18236b;

        /* renamed from: c */
        private MediaSourceEventListener.C2745a f18237c;

        public C2689a(T t) {
            this.f18237c = CompositeMediaSource.this.m24676a((MediaSource.C2729a) null);
            this.f18236b = t;
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo432a(int i, MediaSource.C2729a aVar) {
            if (m24432d(i, aVar)) {
                this.f18237c.m24036a();
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: b */
        public void mo417b(int i, MediaSource.C2729a aVar) {
            if (m24432d(i, aVar)) {
                this.f18237c.m24019b();
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo431a(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar) {
            if (m24432d(i, aVar)) {
                this.f18237c.m24029a(bVar, m24433a(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: b */
        public void mo416b(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar) {
            if (m24432d(i, aVar)) {
                this.f18237c.m24018b(bVar, m24433a(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: c */
        public void mo409c(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar) {
            if (m24432d(i, aVar)) {
                this.f18237c.m24013c(bVar, m24433a(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo430a(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar, IOException iOException, boolean z) {
            if (m24432d(i, aVar)) {
                this.f18237c.m24028a(bVar, m24433a(cVar), iOException, z);
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: c */
        public void mo410c(int i, MediaSource.C2729a aVar) {
            if (m24432d(i, aVar)) {
                this.f18237c.m24014c();
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo429a(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2757c cVar) {
            if (m24432d(i, aVar)) {
                this.f18237c.m24027a(m24433a(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: b */
        public void mo415b(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2757c cVar) {
            if (m24432d(i, aVar)) {
                this.f18237c.m24017b(m24433a(cVar));
            }
        }

        /* renamed from: d */
        private boolean m24432d(int i, @Nullable MediaSource.C2729a aVar) {
            MediaSource.C2729a aVar2;
            if (aVar != null) {
                aVar2 = CompositeMediaSource.this.mo24413a((CompositeMediaSource) this.f18236b, aVar);
                if (aVar2 == null) {
                    return false;
                }
            } else {
                aVar2 = null;
            }
            int a = CompositeMediaSource.this.mo24414a((CompositeMediaSource) this.f18236b, i);
            if (this.f18237c.f18863a == a && C2855ab.m22955a(this.f18237c.f18864b, aVar2)) {
                return true;
            }
            this.f18237c = CompositeMediaSource.this.m24678a(a, aVar2, 0L);
            return true;
        }

        /* renamed from: a */
        private MediaSourceEventListener.C2757c m24433a(MediaSourceEventListener.C2757c cVar) {
            long a = CompositeMediaSource.this.mo24435a((CompositeMediaSource) this.f18236b, cVar.f18908f);
            long a2 = CompositeMediaSource.this.mo24435a((CompositeMediaSource) this.f18236b, cVar.f18909g);
            return (a == cVar.f18908f && a2 == cVar.f18909g) ? cVar : new MediaSourceEventListener.C2757c(cVar.f18903a, cVar.f18904b, cVar.f18905c, cVar.f18906d, cVar.f18907e, a, a2);
        }
    }
}
