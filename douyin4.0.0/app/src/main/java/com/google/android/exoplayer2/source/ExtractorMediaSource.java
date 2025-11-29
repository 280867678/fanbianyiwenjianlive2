package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.source.ExtractorMediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.o */
/* loaded from: classes.dex */
public final class ExtractorMediaSource extends BaseMediaSource implements ExtractorMediaPeriod.AbstractC2720c {

    /* renamed from: a */
    public static final int f18660a = 3;

    /* renamed from: b */
    public static final int f18661b = 6;

    /* renamed from: c */
    public static final int f18662c = -1;

    /* renamed from: d */
    public static final int f18663d = 1048576;

    /* renamed from: e */
    private final Uri f18664e;

    /* renamed from: f */
    private final DataSource.AbstractC2848a f18665f;

    /* renamed from: g */
    private final ExtractorsFactory f18666g;

    /* renamed from: h */
    private final int f18667h;

    /* renamed from: i */
    private final String f18668i;

    /* renamed from: j */
    private final int f18669j;
    @Nullable

    /* renamed from: k */
    private final Object f18670k;

    /* renamed from: l */
    private long f18671l;

    /* renamed from: m */
    private boolean f18672m;

    /* compiled from: ExtractorMediaSource.java */
    @Deprecated
    /* renamed from: com.google.android.exoplayer2.source.o$a */
    /* loaded from: classes.dex */
    public interface AbstractC2723a {
        /* renamed from: a */
        void m24162a(IOException iOException);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24091a() {
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo24083b() throws IOException {
    }

    /* compiled from: ExtractorMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.o$c */
    /* loaded from: classes.dex */
    public static final class C2725c implements AdsMediaSource.AbstractC2656d {

        /* renamed from: a */
        private final DataSource.AbstractC2848a f18674a;
        @Nullable

        /* renamed from: b */
        private ExtractorsFactory f18675b;
        @Nullable

        /* renamed from: c */
        private String f18676c;
        @Nullable

        /* renamed from: d */
        private Object f18677d;

        /* renamed from: e */
        private int f18678e = -1;

        /* renamed from: f */
        private int f18679f = 1048576;

        /* renamed from: g */
        private boolean f18680g;

        public C2725c(DataSource.AbstractC2848a aVar) {
            this.f18674a = aVar;
        }

        /* renamed from: a */
        public C2725c m24158a(ExtractorsFactory hVar) {
            Assertions.m22985b(!this.f18680g);
            this.f18675b = hVar;
            return this;
        }

        /* renamed from: a */
        public C2725c m24156a(String str) {
            Assertions.m22985b(!this.f18680g);
            this.f18676c = str;
            return this;
        }

        /* renamed from: a */
        public C2725c m24157a(Object obj) {
            Assertions.m22985b(!this.f18680g);
            this.f18677d = obj;
            return this;
        }

        /* renamed from: a */
        public C2725c m24161a(int i) {
            Assertions.m22985b(!this.f18680g);
            this.f18678e = i;
            return this;
        }

        /* renamed from: b */
        public C2725c m24155b(int i) {
            Assertions.m22985b(!this.f18680g);
            this.f18679f = i;
            return this;
        }

        /* renamed from: a */
        public ExtractorMediaSource mo24069b(Uri uri) {
            this.f18680g = true;
            if (this.f18675b == null) {
                this.f18675b = new DefaultExtractorsFactory();
            }
            return new ExtractorMediaSource(uri, this.f18674a, this.f18675b, this.f18678e, this.f18676c, this.f18679f, this.f18677d);
        }

        @Deprecated
        /* renamed from: a */
        public ExtractorMediaSource m24159a(Uri uri, @Nullable Handler handler, @Nullable MediaSourceEventListener tVar) {
            ExtractorMediaSource a = mo24069b(uri);
            if (!(handler == null || tVar == null)) {
                a.mo24136a(handler, tVar);
            }
            return a;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.AbstractC2656d
        /* renamed from: a */
        public int[] mo24079a() {
            return new int[]{3};
        }
    }

    @Deprecated
    public ExtractorMediaSource(Uri uri, DataSource.AbstractC2848a aVar, ExtractorsFactory hVar, Handler handler, AbstractC2723a aVar2) {
        this(uri, aVar, hVar, handler, aVar2, null);
    }

    @Deprecated
    public ExtractorMediaSource(Uri uri, DataSource.AbstractC2848a aVar, ExtractorsFactory hVar, Handler handler, AbstractC2723a aVar2, String str) {
        this(uri, aVar, hVar, -1, handler, aVar2, str, 1048576);
    }

    @Deprecated
    public ExtractorMediaSource(Uri uri, DataSource.AbstractC2848a aVar, ExtractorsFactory hVar, int i, Handler handler, AbstractC2723a aVar2, String str, int i2) {
        this(uri, aVar, hVar, i, str, i2, null);
        if (aVar2 != null && handler != null) {
            mo24136a(handler, new C2724b(aVar2));
        }
    }

    private ExtractorMediaSource(Uri uri, DataSource.AbstractC2848a aVar, ExtractorsFactory hVar, int i, @Nullable String str, int i2, @Nullable Object obj) {
        this.f18664e = uri;
        this.f18665f = aVar;
        this.f18666g = hVar;
        this.f18667h = i;
        this.f18668i = str;
        this.f18669j = i2;
        this.f18671l = C2423C.f15137b;
        this.f18670k = obj;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24090a(ExoPlayer hVar, boolean z) {
        m24163b(this.f18671l, false);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo24088a(MediaSource.C2729a aVar, Allocator bVar) {
        Assertions.m22987a(aVar.f18689a == 0);
        return new ExtractorMediaPeriod(this.f18664e, this.f18665f.mo23015a(), this.f18666g.mo25388a(), this.f18667h, m24676a(aVar), this, bVar, this.f18668i, this.f18669j);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo24089a(MediaPeriod rVar) {
        ((ExtractorMediaPeriod) rVar).m24182f();
    }

    @Override // com.google.android.exoplayer2.source.ExtractorMediaPeriod.AbstractC2720c
    /* renamed from: a */
    public void mo24164a(long j, boolean z) {
        if (j == C2423C.f15137b) {
            j = this.f18671l;
        }
        if (this.f18671l != j || this.f18672m != z) {
            m24163b(j, z);
        }
    }

    /* renamed from: b */
    private void m24163b(long j, boolean z) {
        this.f18671l = j;
        this.f18672m = z;
        m24677a(new SinglePeriodTimeline(this.f18671l, this.f18672m, false, this.f18670k), (Object) null);
    }

    /* compiled from: ExtractorMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.o$b */
    /* loaded from: classes.dex */
    private static final class C2724b extends DefaultMediaSourceEventListener {

        /* renamed from: a */
        private final AbstractC2723a f18673a;

        public C2724b(AbstractC2723a aVar) {
            this.f18673a = (AbstractC2723a) Assertions.m22991a(aVar);
        }

        @Override // com.google.android.exoplayer2.source.DefaultMediaSourceEventListener, com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo430a(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar, IOException iOException, boolean z) {
            this.f18673a.m24162a(iOException);
        }
    }
}
