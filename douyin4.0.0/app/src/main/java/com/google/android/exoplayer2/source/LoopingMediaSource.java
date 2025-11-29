package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.source.q */
/* loaded from: classes.dex */
public final class LoopingMediaSource extends CompositeMediaSource<Void> {

    /* renamed from: a */
    private final MediaSource f18682a;

    /* renamed from: b */
    private final int f18683b;

    /* renamed from: c */
    private int f18684c;

    public LoopingMediaSource(MediaSource sVar) {
        this(sVar, Integer.MAX_VALUE);
    }

    public LoopingMediaSource(MediaSource sVar, int i) {
        Assertions.m22987a(i > 0);
        this.f18682a = sVar;
        this.f18683b = i;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24090a(ExoPlayer hVar, boolean z) {
        super.mo24090a(hVar, z);
        m24434a((LoopingMediaSource) null, this.f18682a);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo24088a(MediaSource.C2729a aVar, Allocator bVar) {
        if (this.f18683b != Integer.MAX_VALUE) {
            return this.f18682a.mo24088a(aVar.m24131a(aVar.f18689a % this.f18684c), bVar);
        }
        return this.f18682a.mo24088a(aVar, bVar);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo24089a(MediaPeriod rVar) {
        this.f18682a.mo24089a(rVar);
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24091a() {
        super.mo24091a();
        this.f18684c = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo24149a(Void r1, MediaSource sVar, Timeline acVar, @Nullable Object obj) {
        this.f18684c = acVar.mo24141c();
        int i = this.f18683b;
        m24677a(i != Integer.MAX_VALUE ? new C2727b(acVar, i) : new C2726a(acVar), obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LoopingMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.q$b */
    /* loaded from: classes.dex */
    public static final class C2727b extends AbstractConcatenatedTimeline {

        /* renamed from: b */
        private final Timeline f18685b;

        /* renamed from: c */
        private final int f18686c;

        /* renamed from: d */
        private final int f18687d;

        /* renamed from: e */
        private final int f18688e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2727b(Timeline acVar, int i) {
            super(false, new ShuffleOrder.C2763b(i));
            boolean z = false;
            this.f18685b = acVar;
            this.f18686c = acVar.mo24141c();
            this.f18687d = acVar.mo24144b();
            this.f18688e = i;
            int i2 = this.f18686c;
            if (i2 > 0) {
                Assertions.m22984b(i <= Integer.MAX_VALUE / i2 ? true : z, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo24144b() {
            return this.f18687d * this.f18688e;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: c */
        public int mo24141c() {
            return this.f18686c * this.f18688e;
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: a */
        protected int mo24145a(int i) {
            return i / this.f18686c;
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: b */
        protected int mo24143b(int i) {
            return i / this.f18687d;
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: b */
        protected int mo24142b(Object obj) {
            if (!(obj instanceof Integer)) {
                return -1;
            }
            return ((Integer) obj).intValue();
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: c */
        protected Timeline mo24140c(int i) {
            return this.f18685b;
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: d */
        protected int mo24139d(int i) {
            return i * this.f18686c;
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: e */
        protected int mo24138e(int i) {
            return i * this.f18687d;
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: f */
        protected Object mo24137f(int i) {
            return Integer.valueOf(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LoopingMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.q$a */
    /* loaded from: classes.dex */
    public static final class C2726a extends ForwardingTimeline {
        public C2726a(Timeline acVar) {
            super(acVar);
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo24147a(int i, int i2, boolean z) {
            int a = this.f18681b.mo24147a(i, i2, z);
            return a == -1 ? mo24150b(z) : a;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo24146b(int i, int i2, boolean z) {
            int b = this.f18681b.mo24146b(i, i2, z);
            return b == -1 ? mo24151a(z) : b;
        }
    }
}
