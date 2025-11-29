package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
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
public final class ExtractorMediaSource extends BaseMediaSource implements ExtractorMediaPeriod.AbstractC2358c {

    /* renamed from: a */
    public static final int f16634a = 3;

    /* renamed from: b */
    public static final int f16635b = 6;

    /* renamed from: c */
    public static final int f16636c = -1;

    /* renamed from: d */
    public static final int f16637d = 1048576;

    /* renamed from: e */
    private final Uri f16638e;

    /* renamed from: f */
    private final DataSource.AbstractC2486a f16639f;

    /* renamed from: g */
    private final ExtractorsFactory f16640g;

    /* renamed from: h */
    private final int f16641h;

    /* renamed from: i */
    private final String f16642i;

    /* renamed from: j */
    private final int f16643j;
    @Nullable

    /* renamed from: k */
    private final Object f16644k;

    /* renamed from: l */
    private long f16645l;

    /* renamed from: m */
    private boolean f16646m;

    /* compiled from: ExtractorMediaSource.java */
    @Deprecated
    /* renamed from: com.google.android.exoplayer2.source.o$a */
    /* loaded from: classes.dex */
    public interface AbstractC2361a {
        /* renamed from: a */
        void m21577a(IOException iOException);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21506a() {
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo21498b() throws IOException {
    }

    /* compiled from: ExtractorMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.o$c */
    /* loaded from: classes.dex */
    public static final class C2363c implements AdsMediaSource.AbstractC2294d {

        /* renamed from: a */
        private final DataSource.AbstractC2486a f16648a;
        @Nullable

        /* renamed from: b */
        private ExtractorsFactory f16649b;
        @Nullable

        /* renamed from: c */
        private String f16650c;
        @Nullable

        /* renamed from: d */
        private Object f16651d;

        /* renamed from: e */
        private int f16652e = -1;

        /* renamed from: f */
        private int f16653f = 1048576;

        /* renamed from: g */
        private boolean f16654g;

        public C2363c(DataSource.AbstractC2486a aVar) {
            this.f16648a = aVar;
        }

        /* renamed from: a */
        public C2363c m21573a(ExtractorsFactory hVar) {
            Assertions.m20400b(!this.f16654g);
            this.f16649b = hVar;
            return this;
        }

        /* renamed from: a */
        public C2363c m21571a(String str) {
            Assertions.m20400b(!this.f16654g);
            this.f16650c = str;
            return this;
        }

        /* renamed from: a */
        public C2363c m21572a(Object obj) {
            Assertions.m20400b(!this.f16654g);
            this.f16651d = obj;
            return this;
        }

        /* renamed from: a */
        public C2363c m21576a(int i) {
            Assertions.m20400b(!this.f16654g);
            this.f16652e = i;
            return this;
        }

        /* renamed from: b */
        public C2363c m21570b(int i) {
            Assertions.m20400b(!this.f16654g);
            this.f16653f = i;
            return this;
        }

        /* renamed from: a */
        public ExtractorMediaSource mo21484b(Uri uri) {
            this.f16654g = true;
            if (this.f16649b == null) {
                this.f16649b = new DefaultExtractorsFactory();
            }
            return new ExtractorMediaSource(uri, this.f16648a, this.f16649b, this.f16652e, this.f16650c, this.f16653f, this.f16651d);
        }

        @Deprecated
        /* renamed from: a */
        public ExtractorMediaSource m21574a(Uri uri, @Nullable Handler handler, @Nullable MediaSourceEventListener tVar) {
            ExtractorMediaSource a = mo21484b(uri);
            if (!(handler == null || tVar == null)) {
                a.mo21551a(handler, tVar);
            }
            return a;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.AbstractC2294d
        /* renamed from: a */
        public int[] mo21494a() {
            return new int[]{3};
        }
    }

    @Deprecated
    public ExtractorMediaSource(Uri uri, DataSource.AbstractC2486a aVar, ExtractorsFactory hVar, Handler handler, AbstractC2361a aVar2) {
        this(uri, aVar, hVar, handler, aVar2, null);
    }

    @Deprecated
    public ExtractorMediaSource(Uri uri, DataSource.AbstractC2486a aVar, ExtractorsFactory hVar, Handler handler, AbstractC2361a aVar2, String str) {
        this(uri, aVar, hVar, -1, handler, aVar2, str, 1048576);
    }

    @Deprecated
    public ExtractorMediaSource(Uri uri, DataSource.AbstractC2486a aVar, ExtractorsFactory hVar, int i, Handler handler, AbstractC2361a aVar2, String str, int i2) {
        this(uri, aVar, hVar, i, str, i2, null);
        if (aVar2 != null && handler != null) {
            mo21551a(handler, new C2362b(aVar2));
        }
    }

    private ExtractorMediaSource(Uri uri, DataSource.AbstractC2486a aVar, ExtractorsFactory hVar, int i, @Nullable String str, int i2, @Nullable Object obj) {
        this.f16638e = uri;
        this.f16639f = aVar;
        this.f16640g = hVar;
        this.f16641h = i;
        this.f16642i = str;
        this.f16643j = i2;
        this.f16645l = C2061C.f13111b;
        this.f16644k = obj;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21505a(ExoPlayer hVar, boolean z) {
        m21578b(this.f16645l, false);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo21503a(MediaSource.C2367a aVar, Allocator bVar) {
        Assertions.m20402a(aVar.f16663a == 0);
        return new ExtractorMediaPeriod(this.f16638e, this.f16639f.mo20430a(), this.f16640g.mo22803a(), this.f16641h, m22091a(aVar), this, bVar, this.f16642i, this.f16643j);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo21504a(MediaPeriod rVar) {
        ((ExtractorMediaPeriod) rVar).m21597f();
    }

    @Override // com.google.android.exoplayer2.source.ExtractorMediaPeriod.AbstractC2358c
    /* renamed from: a */
    public void mo21579a(long j, boolean z) {
        if (j == C2061C.f13111b) {
            j = this.f16645l;
        }
        if (this.f16645l != j || this.f16646m != z) {
            m21578b(j, z);
        }
    }

    /* renamed from: b */
    private void m21578b(long j, boolean z) {
        this.f16645l = j;
        this.f16646m = z;
        m22092a(new SinglePeriodTimeline(this.f16645l, this.f16646m, false, this.f16644k), (Object) null);
    }

    /* compiled from: ExtractorMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.o$b */
    /* loaded from: classes.dex */
    private static final class C2362b extends DefaultMediaSourceEventListener {

        /* renamed from: a */
        private final AbstractC2361a f16647a;

        public C2362b(AbstractC2361a aVar) {
            this.f16647a = (AbstractC2361a) Assertions.m20406a(aVar);
        }

        @Override // com.google.android.exoplayer2.source.DefaultMediaSourceEventListener, com.google.android.exoplayer2.source.MediaSourceEventListener
        /* renamed from: a */
        public void mo430a(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar, IOException iOException, boolean z) {
            this.f16647a.m21577a(iOException);
        }
    }
}
