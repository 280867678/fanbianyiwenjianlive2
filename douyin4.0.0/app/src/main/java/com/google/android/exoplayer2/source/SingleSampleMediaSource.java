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
    public static final int f17900a = 3;

    /* renamed from: b */
    private final DataSpec f17901b;

    /* renamed from: c */
    private final DataSource.AbstractC2848a f17902c;

    /* renamed from: d */
    private final Format f17903d;

    /* renamed from: e */
    private final long f17904e;

    /* renamed from: f */
    private final int f17905f;

    /* renamed from: g */
    private final boolean f17906g;

    /* renamed from: h */
    private final Timeline f17907h;

    /* compiled from: SingleSampleMediaSource.java */
    @Deprecated
    /* renamed from: com.google.android.exoplayer2.source.ac$a */
    /* loaded from: classes.dex */
    public interface AbstractC2642a {
        /* renamed from: a */
        void m24736a(int i, IOException iOException);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24091a() {
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo24083b() throws IOException {
    }

    /* compiled from: SingleSampleMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.ac$c */
    /* loaded from: classes.dex */
    public static final class C2644c {

        /* renamed from: a */
        private final DataSource.AbstractC2848a f17910a;

        /* renamed from: b */
        private int f17911b = 3;

        /* renamed from: c */
        private boolean f17912c;

        /* renamed from: d */
        private boolean f17913d;
        @Nullable

        /* renamed from: e */
        private Object f17914e;

        public C2644c(DataSource.AbstractC2848a aVar) {
            this.f17910a = (DataSource.AbstractC2848a) Assertions.m22991a(aVar);
        }

        /* renamed from: a */
        public C2644c m24732a(Object obj) {
            Assertions.m22985b(!this.f17913d);
            this.f17914e = obj;
            return this;
        }

        /* renamed from: a */
        public C2644c m24735a(int i) {
            Assertions.m22985b(!this.f17913d);
            this.f17911b = i;
            return this;
        }

        /* renamed from: a */
        public C2644c m24731a(boolean z) {
            Assertions.m22985b(!this.f17913d);
            this.f17912c = z;
            return this;
        }

        /* renamed from: a */
        public SingleSampleMediaSource m24734a(Uri uri, Format format, long j) {
            this.f17913d = true;
            return new SingleSampleMediaSource(uri, this.f17910a, format, j, this.f17911b, this.f17912c, this.f17914e);
        }

        @Deprecated
        /* renamed from: a */
        public SingleSampleMediaSource m24733a(Uri uri, Format format, long j, @Nullable Handler handler, @Nullable MediaSourceEventListener tVar) {
            SingleSampleMediaSource a = m24734a(uri, format, j);
            if (!(handler == null || tVar == null)) {
                a.mo24136a(handler, tVar);
            }
            return a;
        }
    }

    @Deprecated
    public SingleSampleMediaSource(Uri uri, DataSource.AbstractC2848a aVar, Format format, long j) {
        this(uri, aVar, format, j, 3);
    }

    @Deprecated
    public SingleSampleMediaSource(Uri uri, DataSource.AbstractC2848a aVar, Format format, long j, int i) {
        this(uri, aVar, format, j, i, false, null);
    }

    @Deprecated
    public SingleSampleMediaSource(Uri uri, DataSource.AbstractC2848a aVar, Format format, long j, int i, Handler handler, AbstractC2642a aVar2, int i2, boolean z) {
        this(uri, aVar, format, j, i, z, null);
        if (handler != null && aVar2 != null) {
            mo24136a(handler, new C2643b(aVar2, i2));
        }
    }

    private SingleSampleMediaSource(Uri uri, DataSource.AbstractC2848a aVar, Format format, long j, int i, boolean z, @Nullable Object obj) {
        this.f17902c = aVar;
        this.f17903d = format;
        this.f17904e = j;
        this.f17905f = i;
        this.f17906g = z;
        this.f17901b = new DataSpec(uri);
        this.f17907h = new SinglePeriodTimeline(j, true, false, obj);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24090a(ExoPlayer hVar, boolean z) {
        m24677a(this.f17907h, (Object) null);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo24088a(MediaSource.C2729a aVar, Allocator bVar) {
        Assertions.m22987a(aVar.f18689a == 0);
        return new SingleSampleMediaPeriod(this.f17901b, this.f17902c, this.f17903d, this.f17904e, this.f17905f, m24676a(aVar), this.f17906g);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo24089a(MediaPeriod rVar) {
        ((SingleSampleMediaPeriod) rVar).m24741f();
    }

    /* compiled from: SingleSampleMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.ac$b */
    /* loaded from: classes.dex */
    private static final class C2643b extends DefaultMediaSourceEventListener {

        /* renamed from: a */
        private final AbstractC2642a f17908a;

        /* renamed from: b */
        private final int f17909b;

        public C2643b(AbstractC2642a aVar, int i) {
            this.f17908a = (AbstractC2642a) Assertions.m22991a(aVar);
            this.f17909b = i;
        }

        @Override // com.google.android.exoplayer2.source.DefaultMediaSourceEventListener, com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo430a(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar, IOException iOException, boolean z) {
            this.f17908a.m24736a(this.f17909b, iOException);
        }
    }
}
