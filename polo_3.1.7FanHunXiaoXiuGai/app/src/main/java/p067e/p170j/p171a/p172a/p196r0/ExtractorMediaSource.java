package p067e.p170j.p171a.p172a.p196r0;

import android.net.Uri;
import android.support.annotation.Nullable;
import java.io.IOException;
import p067e.p170j.p171a.p172a.ExoPlayer;
import p067e.p170j.p171a.p172a.p179m0.DefaultExtractorsFactory;
import p067e.p170j.p171a.p172a.p179m0.ExtractorsFactory;
import p067e.p170j.p171a.p172a.p196r0.ExtractorMediaPeriod;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p196r0.p197h0.AdsMediaSource;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.Allocator;
import p067e.p170j.p171a.p172a.p217v0.DefaultLoadErrorHandlingPolicy;
import p067e.p170j.p171a.p172a.p217v0.LoadErrorHandlingPolicy;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.r0.v */
/* loaded from: classes.dex */
public final class ExtractorMediaSource extends BaseMediaSource implements ExtractorMediaPeriod.AbstractC4566c {

    /* renamed from: g */
    public final Uri f15682g;

    /* renamed from: h */
    public final AbstractC4625j.AbstractC4626a f15683h;

    /* renamed from: i */
    public final ExtractorsFactory f15684i;

    /* renamed from: j */
    public final LoadErrorHandlingPolicy f15685j;

    /* renamed from: k */
    public final String f15686k;

    /* renamed from: l */
    public final int f15687l;
    @Nullable

    /* renamed from: m */
    public final Object f15688m;

    /* renamed from: n */
    public long f15689n;

    /* renamed from: o */
    public boolean f15690o;
    @Nullable

    /* renamed from: p */
    public AbstractC4617a0 f15691p;

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public void mo7015a() throws IOException {
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.BaseMediaSource
    /* renamed from: a */
    public void mo7044a(ExoPlayer jVar, boolean z, @Nullable AbstractC4617a0 a0Var) {
        this.f15691p = a0Var;
        m7053b(this.f15689n, false);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.BaseMediaSource
    /* renamed from: b */
    public void mo7054b() {
    }

    /* renamed from: b */
    public final void m7053b(long j, boolean z) {
        this.f15689n = j;
        this.f15690o = z;
        m7116a(new SinglePeriodTimeline(this.f15689n, this.f15690o, false, this.f15688m), (Object) null);
    }

    /* compiled from: ExtractorMediaSource.java */
    /* renamed from: e.j.a.a.r0.v$b */
    /* loaded from: classes.dex */
    public static final class C4570b implements AdsMediaSource {

        /* renamed from: a */
        public final AbstractC4625j.AbstractC4626a f15692a;
        @Nullable

        /* renamed from: b */
        public ExtractorsFactory f15693b;
        @Nullable

        /* renamed from: c */
        public String f15694c;
        @Nullable

        /* renamed from: d */
        public Object f15695d;

        /* renamed from: e */
        public LoadErrorHandlingPolicy f15696e = new DefaultLoadErrorHandlingPolicy();

        /* renamed from: f */
        public int f15697f = 1048576;

        /* renamed from: g */
        public boolean f15698g;

        public C4570b(AbstractC4625j.AbstractC4626a aVar) {
            this.f15692a = aVar;
        }

        /* renamed from: a */
        public C4570b m7051a(ExtractorsFactory jVar) {
            Assertions.m6341b(!this.f15698g);
            this.f15693b = jVar;
            return this;
        }

        /* renamed from: a */
        public ExtractorMediaSource m7052a(Uri uri) {
            this.f15698g = true;
            if (this.f15693b == null) {
                this.f15693b = new DefaultExtractorsFactory();
            }
            return new ExtractorMediaSource(uri, this.f15692a, this.f15693b, this.f15696e, this.f15694c, this.f15697f, this.f15695d);
        }
    }

    public ExtractorMediaSource(Uri uri, AbstractC4625j.AbstractC4626a aVar, ExtractorsFactory jVar, LoadErrorHandlingPolicy vVar, @Nullable String str, int i, @Nullable Object obj) {
        this.f15682g = uri;
        this.f15683h = aVar;
        this.f15684i = jVar;
        this.f15685j = vVar;
        this.f15686k = str;
        this.f15687l = i;
        this.f15689n = -9223372036854775807L;
        this.f15688m = obj;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public MediaPeriod mo7010a(MediaSource.C4574a aVar, Allocator dVar) {
        AbstractC4625j a = this.f15683h.mo6417a();
        AbstractC4617a0 a0Var = this.f15691p;
        if (a0Var != null) {
            a.mo6399a(a0Var);
        }
        return new ExtractorMediaPeriod(this.f15682g, a, this.f15684i.mo7806a(), this.f15685j, m7115a(aVar), this, dVar, this.f15686k, this.f15687l);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public void mo7011a(MediaPeriod yVar) {
        ((ExtractorMediaPeriod) yVar).m7070o();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.ExtractorMediaPeriod.AbstractC4566c
    /* renamed from: a */
    public void mo7055a(long j, boolean z) {
        if (j == -9223372036854775807L) {
            j = this.f15689n;
        }
        if (this.f15689n != j || this.f15690o != z) {
            m7053b(j, z);
        }
    }
}
