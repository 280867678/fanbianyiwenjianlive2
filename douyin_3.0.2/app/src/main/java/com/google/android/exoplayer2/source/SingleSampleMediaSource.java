package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.ac */
/* loaded from: classes.dex */
public final class SingleSampleMediaSource extends BaseMediaSource {

    /* renamed from: a */
    public static final int f15874a = 3;

    /* renamed from: b */
    private final DataSpec f15875b;

    /* renamed from: c */
    private final DataSource.AbstractC2486a f15876c;

    /* renamed from: d */
    private final Format f15877d;

    /* renamed from: e */
    private final long f15878e;

    /* renamed from: f */
    private final int f15879f;

    /* renamed from: g */
    private final boolean f15880g;

    /* renamed from: h */
    private final Timeline f15881h;

    /* compiled from: SingleSampleMediaSource.java */
    @Deprecated
    /* renamed from: com.google.android.exoplayer2.source.ac$a */
    /* loaded from: classes.dex */
    public interface AbstractC2280a {
        /* renamed from: a */
        void m22151a(int i, IOException iOException);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21506a() {
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo21498b() throws IOException {
    }

    /* compiled from: SingleSampleMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.ac$c */
    /* loaded from: classes.dex */
    public static final class C2282c {

        /* renamed from: a */
        private final DataSource.AbstractC2486a f15884a;

        /* renamed from: b */
        private int f15885b = 3;

        /* renamed from: c */
        private boolean f15886c;

        /* renamed from: d */
        private boolean f15887d;
        @Nullable

        /* renamed from: e */
        private Object f15888e;

        public C2282c(DataSource.AbstractC2486a aVar) {
            this.f15884a = (DataSource.AbstractC2486a) Assertions.m20406a(aVar);
        }

        /* renamed from: a */
        public C2282c m22147a(Object obj) {
            Assertions.m20400b(!this.f15887d);
            this.f15888e = obj;
            return this;
        }

        /* renamed from: a */
        public C2282c m22150a(int i) {
            Assertions.m20400b(!this.f15887d);
            this.f15885b = i;
            return this;
        }

        /* renamed from: a */
        public C2282c m22146a(boolean z) {
            Assertions.m20400b(!this.f15887d);
            this.f15886c = z;
            return this;
        }

        /* renamed from: a */
        public SingleSampleMediaSource m22149a(Uri uri, Format format, long j) {
            this.f15887d = true;
            return new SingleSampleMediaSource(uri, this.f15884a, format, j, this.f15885b, this.f15886c, this.f15888e);
        }

        @Deprecated
        /* renamed from: a */
        public SingleSampleMediaSource m22148a(Uri uri, Format format, long j, @Nullable Handler handler, @Nullable MediaSourceEventListener tVar) {
            SingleSampleMediaSource a = m22149a(uri, format, j);
            if (!(handler == null || tVar == null)) {
                a.mo21551a(handler, tVar);
            }
            return a;
        }
    }

    @Deprecated
    public SingleSampleMediaSource(Uri uri, DataSource.AbstractC2486a aVar, Format format, long j) {
        this(uri, aVar, format, j, 3);
    }

    @Deprecated
    public SingleSampleMediaSource(Uri uri, DataSource.AbstractC2486a aVar, Format format, long j, int i) {
        this(uri, aVar, format, j, i, false, null);
    }

    @Deprecated
    public SingleSampleMediaSource(Uri uri, DataSource.AbstractC2486a aVar, Format format, long j, int i, Handler handler, AbstractC2280a aVar2, int i2, boolean z) {
        this(uri, aVar, format, j, i, z, null);
        if (handler != null && aVar2 != null) {
            mo21551a(handler, new C2281b(aVar2, i2));
        }
    }

    private SingleSampleMediaSource(Uri uri, DataSource.AbstractC2486a aVar, Format format, long j, int i, boolean z, @Nullable Object obj) {
        this.f15876c = aVar;
        this.f15877d = format;
        this.f15878e = j;
        this.f15879f = i;
        this.f15880g = z;
        this.f15875b = new DataSpec(uri);
        this.f15881h = new SinglePeriodTimeline(j, true, false, obj);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21505a(ExoPlayer hVar, boolean z) {
        m22092a(this.f15881h, (Object) null);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo21503a(MediaSource.C2367a aVar, Allocator bVar) {
        Assertions.m20402a(aVar.f16663a == 0);
        return new SingleSampleMediaPeriod(this.f15875b, this.f15876c, this.f15877d, this.f15878e, this.f15879f, m22091a(aVar), this.f15880g);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo21504a(MediaPeriod rVar) {
        ((SingleSampleMediaPeriod) rVar).m22156f();
    }

    /* compiled from: SingleSampleMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.ac$b */
    /* loaded from: classes.dex */
    private static final class C2281b extends DefaultMediaSourceEventListener {

        /* renamed from: a */
        private final AbstractC2280a f15882a;

        /* renamed from: b */
        private final int f15883b;

        public C2281b(AbstractC2280a aVar, int i) {
            this.f15882a = (AbstractC2280a) Assertions.m20406a(aVar);
            this.f15883b = i;
        }

        @Override // com.google.android.exoplayer2.source.DefaultMediaSourceEventListener, com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo430a(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar, IOException iOException, boolean z) {
            this.f15882a.m22151a(this.f15883b, iOException);
        }
    }
}
