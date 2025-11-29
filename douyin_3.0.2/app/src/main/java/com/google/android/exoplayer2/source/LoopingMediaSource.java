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
    private final MediaSource f16656a;

    /* renamed from: b */
    private final int f16657b;

    /* renamed from: c */
    private int f16658c;

    public LoopingMediaSource(MediaSource sVar) {
        this(sVar, Integer.MAX_VALUE);
    }

    public LoopingMediaSource(MediaSource sVar, int i) {
        Assertions.m20402a(i > 0);
        this.f16656a = sVar;
        this.f16657b = i;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21505a(ExoPlayer hVar, boolean z) {
        super.mo21505a(hVar, z);
        m21849a((LoopingMediaSource) null, this.f16656a);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo21503a(MediaSource.C2367a aVar, Allocator bVar) {
        if (this.f16657b != Integer.MAX_VALUE) {
            return this.f16656a.mo21503a(aVar.m21546a(aVar.f16663a % this.f16658c), bVar);
        }
        return this.f16656a.mo21503a(aVar, bVar);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo21504a(MediaPeriod rVar) {
        this.f16656a.mo21504a(rVar);
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21506a() {
        super.mo21506a();
        this.f16658c = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo21564a(Void r1, MediaSource sVar, Timeline acVar, @Nullable Object obj) {
        this.f16658c = acVar.mo21556c();
        int i = this.f16657b;
        m22092a(i != Integer.MAX_VALUE ? new C2365b(acVar, i) : new C2364a(acVar), obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LoopingMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.q$b */
    /* loaded from: classes.dex */
    public static final class C2365b extends AbstractConcatenatedTimeline {

        /* renamed from: b */
        private final Timeline f16659b;

        /* renamed from: c */
        private final int f16660c;

        /* renamed from: d */
        private final int f16661d;

        /* renamed from: e */
        private final int f16662e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2365b(Timeline acVar, int i) {
            super(false, new ShuffleOrder.C2401b(i));
            boolean z = false;
            this.f16659b = acVar;
            this.f16660c = acVar.mo21556c();
            this.f16661d = acVar.mo21559b();
            this.f16662e = i;
            int i2 = this.f16660c;
            if (i2 > 0) {
                Assertions.m20399b(i <= Integer.MAX_VALUE / i2 ? true : z, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo21559b() {
            return this.f16661d * this.f16662e;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: c */
        public int mo21556c() {
            return this.f16660c * this.f16662e;
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: a */
        protected int mo21560a(int i) {
            return i / this.f16660c;
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: b */
        protected int mo21558b(int i) {
            return i / this.f16661d;
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: b */
        protected int mo21557b(Object obj) {
            if (!(obj instanceof Integer)) {
                return -1;
            }
            return ((Integer) obj).intValue();
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: c */
        protected Timeline mo21555c(int i) {
            return this.f16659b;
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: d */
        protected int mo21554d(int i) {
            return i * this.f16660c;
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: e */
        protected int mo21553e(int i) {
            return i * this.f16661d;
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: f */
        protected Object mo21552f(int i) {
            return Integer.valueOf(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LoopingMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.q$a */
    /* loaded from: classes.dex */
    public static final class C2364a extends ForwardingTimeline {
        public C2364a(Timeline acVar) {
            super(acVar);
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo21562a(int i, int i2, boolean z) {
            int a = this.f16655b.mo21562a(i, i2, z);
            return a == -1 ? mo21565b(z) : a;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo21561b(int i, int i2, boolean z) {
            int b = this.f16655b.mo21561b(i, i2, z);
            return b == -1 ? mo21566a(z) : b;
        }
    }
}
