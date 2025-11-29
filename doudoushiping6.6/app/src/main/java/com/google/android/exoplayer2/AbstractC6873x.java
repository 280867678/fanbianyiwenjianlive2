package com.google.android.exoplayer2;

import android.support.annotation.AbstractC0209ag;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.AbstractC6667j;
import com.google.android.exoplayer2.trackselection.C6689g;
import com.google.android.exoplayer2.video.AbstractC6862e;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.google.android.exoplayer2.x */
/* loaded from: classes4.dex */
public interface AbstractC6873x {

    /* renamed from: h */
    public static final int f22797h = 1;

    /* renamed from: i */
    public static final int f22798i = 2;

    /* renamed from: j */
    public static final int f22799j = 3;

    /* renamed from: k */
    public static final int f22800k = 4;

    /* renamed from: l */
    public static final int f22801l = 0;

    /* renamed from: m */
    public static final int f22802m = 1;

    /* renamed from: n */
    public static final int f22803n = 2;

    /* renamed from: o */
    public static final int f22804o = 0;

    /* renamed from: p */
    public static final int f22805p = 1;

    /* renamed from: q */
    public static final int f22806q = 2;

    /* renamed from: r */
    public static final int f22807r = 3;

    /* renamed from: s */
    public static final int f22808s = 4;

    /* renamed from: t */
    public static final int f22809t = 0;

    /* renamed from: u */
    public static final int f22810u = 1;

    /* renamed from: v */
    public static final int f22811v = 2;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.x$b */
    /* loaded from: classes3.dex */
    public @interface AbstractC6875b {
    }

    /* renamed from: com.google.android.exoplayer2.x$c */
    /* loaded from: classes3.dex */
    public interface AbstractC6876c {
        void onLoadingChanged(boolean z);

        void onPlaybackParametersChanged(C6849v vVar);

        void onPlayerError(ExoPlaybackException exoPlaybackException);

        void onPlayerStateChanged(boolean z, int i);

        void onPositionDiscontinuity(int i);

        void onRepeatModeChanged(int i);

        void onSeekProcessed();

        void onShuffleModeEnabledChanged(boolean z);

        void onTimelineChanged(AbstractC5959af afVar, @AbstractC0209ag Object obj, int i);

        void onTracksChanged(TrackGroupArray trackGroupArray, C6689g gVar);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.x$d */
    /* loaded from: classes3.dex */
    public @interface AbstractC6877d {
    }

    /* renamed from: com.google.android.exoplayer2.x$e */
    /* loaded from: classes4.dex */
    public interface AbstractC6878e {
        /* renamed from: a */
        void mo47394a(AbstractC6667j jVar);

        /* renamed from: b */
        void mo47393b(AbstractC6667j jVar);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.x$f */
    /* loaded from: classes3.dex */
    public @interface AbstractC6879f {
    }

    /* renamed from: com.google.android.exoplayer2.x$g */
    /* loaded from: classes4.dex */
    public interface AbstractC6880g {
        /* renamed from: H */
        int mo47392H();

        /* renamed from: I */
        void mo47391I();

        /* renamed from: a */
        void mo47390a(Surface surface);

        /* renamed from: a */
        void mo47389a(SurfaceHolder surfaceHolder);

        /* renamed from: a */
        void mo47388a(SurfaceView surfaceView);

        /* renamed from: a */
        void mo47387a(TextureView textureView);

        /* renamed from: a */
        void mo47386a(AbstractC6862e eVar);

        /* renamed from: b */
        void mo47385b(Surface surface);

        /* renamed from: b */
        void mo47384b(SurfaceHolder surfaceHolder);

        /* renamed from: b */
        void mo47383b(SurfaceView surfaceView);

        /* renamed from: b */
        void mo47382b(TextureView textureView);

        /* renamed from: b */
        void mo47381b(AbstractC6862e eVar);

        /* renamed from: d */
        void mo47380d(int i);
    }

    /* renamed from: A */
    int mo47438A();

    /* renamed from: B */
    long mo47437B();

    /* renamed from: C */
    int mo47436C();

    /* renamed from: D */
    TrackGroupArray mo47435D();

    /* renamed from: E */
    C6689g mo47434E();

    /* renamed from: F */
    AbstractC5959af mo47433F();

    @AbstractC0209ag
    /* renamed from: G */
    Object mo47432G();

    /* renamed from: a */
    void mo47431a(int i);

    /* renamed from: a */
    void mo47430a(int i, long j);

    /* renamed from: a */
    void mo47429a(long j);

    /* renamed from: a */
    void mo47428a(@AbstractC0209ag C6849v vVar);

    /* renamed from: a */
    void mo47427a(AbstractC6876c cVar);

    /* renamed from: a */
    void mo47426a(boolean z);

    @AbstractC0209ag
    /* renamed from: b */
    AbstractC6880g mo47425b();

    /* renamed from: b */
    void mo47424b(int i);

    /* renamed from: b */
    void mo47423b(AbstractC6876c cVar);

    /* renamed from: b */
    void mo47422b(boolean z);

    /* renamed from: c */
    int mo47420c(int i);

    @AbstractC0209ag
    /* renamed from: c */
    AbstractC6878e mo47421c();

    /* renamed from: c */
    void mo47419c(boolean z);

    /* renamed from: d */
    int mo47418d();

    @AbstractC0209ag
    /* renamed from: e */
    ExoPlaybackException mo47417e();

    /* renamed from: f */
    boolean mo47416f();

    /* renamed from: g */
    int mo47415g();

    /* renamed from: h */
    boolean mo47414h();

    /* renamed from: i */
    boolean mo47413i();

    /* renamed from: j */
    void mo47412j();

    /* renamed from: k */
    C6849v mo47411k();

    @AbstractC0209ag
    /* renamed from: l */
    Object mo47410l();

    /* renamed from: m */
    void mo47409m();

    /* renamed from: n */
    void mo47408n();

    /* renamed from: o */
    int mo47407o();

    /* renamed from: p */
    int mo47406p();

    /* renamed from: q */
    int mo47405q();

    /* renamed from: r */
    int mo47404r();

    /* renamed from: s */
    long mo47403s();

    /* renamed from: t */
    long mo47402t();

    /* renamed from: u */
    long mo47401u();

    /* renamed from: v */
    int mo47400v();

    /* renamed from: w */
    boolean mo47399w();

    /* renamed from: x */
    boolean mo47398x();

    /* renamed from: y */
    boolean mo47397y();

    /* renamed from: z */
    int mo47396z();

    /* renamed from: com.google.android.exoplayer2.x$a */
    /* loaded from: classes4.dex */
    public static abstract class AbstractC6874a implements AbstractC6876c {
        @Deprecated
        /* renamed from: a */
        public void m47395a(AbstractC5959af afVar, @AbstractC0209ag Object obj) {
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onLoadingChanged(boolean z) {
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onPlaybackParametersChanged(C6849v vVar) {
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onPlayerError(ExoPlaybackException exoPlaybackException) {
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onPlayerStateChanged(boolean z, int i) {
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onPositionDiscontinuity(int i) {
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onRepeatModeChanged(int i) {
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onSeekProcessed() {
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onShuffleModeEnabledChanged(boolean z) {
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onTracksChanged(TrackGroupArray trackGroupArray, C6689g gVar) {
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onTimelineChanged(AbstractC5959af afVar, @AbstractC0209ag Object obj, int i) {
            m47395a(afVar, obj);
        }
    }
}
