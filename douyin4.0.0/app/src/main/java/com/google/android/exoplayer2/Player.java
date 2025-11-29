package com.google.android.exoplayer2;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.video.VideoListener;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public interface Player {

    /* renamed from: h */
    public static final int f15232h = 1;

    /* renamed from: i */
    public static final int f15233i = 2;

    /* renamed from: j */
    public static final int f15234j = 3;

    /* renamed from: k */
    public static final int f15235k = 4;

    /* renamed from: l */
    public static final int f15236l = 0;

    /* renamed from: m */
    public static final int f15237m = 1;

    /* renamed from: n */
    public static final int f15238n = 2;

    /* renamed from: o */
    public static final int f15239o = 0;

    /* renamed from: p */
    public static final int f15240p = 1;

    /* renamed from: q */
    public static final int f15241q = 2;

    /* renamed from: r */
    public static final int f15242r = 3;

    /* renamed from: s */
    public static final int f15243s = 4;

    /* renamed from: t */
    public static final int f15244t = 0;

    /* renamed from: u */
    public static final int f15245u = 1;

    /* renamed from: v */
    public static final int f15246v = 2;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface DiscontinuityReason {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface RepeatMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface TimelineChangeReason {
    }

    /* renamed from: com.google.android.exoplayer2.Player$b */
    /* loaded from: classes.dex */
    public interface AbstractC2426b {
        /* renamed from: a */
        void mo354a();

        /* renamed from: a */
        void mo352a(ExoPlaybackException exoPlaybackException);

        /* renamed from: a */
        void mo330a(Timeline acVar, @Nullable Object obj, int i);

        /* renamed from: a */
        void mo329a(TrackGroupArray trackGroupArray, TrackSelectionArray gVar);

        /* renamed from: a */
        void mo327a(PlaybackParameters uVar);

        /* renamed from: a */
        void mo325a(boolean z);

        /* renamed from: a */
        void mo324a(boolean z, int i);

        /* renamed from: b */
        void mo323b(int i);

        /* renamed from: b */
        void mo315b(boolean z);

        /* renamed from: c_ */
        void mo311c_(int i);
    }

    /* renamed from: com.google.android.exoplayer2.Player$c */
    /* loaded from: classes.dex */
    public interface AbstractC2427c {
        /* renamed from: a */
        void mo26280a(TextOutput hVar);

        /* renamed from: b */
        void mo26265b(TextOutput hVar);
    }

    /* renamed from: com.google.android.exoplayer2.Player$d */
    /* loaded from: classes.dex */
    public interface AbstractC2428d {
        /* renamed from: H */
        int mo26310H();

        /* renamed from: I */
        void mo26309I();

        /* renamed from: a */
        void mo26296a(Surface surface);

        /* renamed from: a */
        void mo26294a(SurfaceHolder surfaceHolder);

        /* renamed from: a */
        void mo26293a(SurfaceView surfaceView);

        /* renamed from: a */
        void mo26292a(TextureView textureView);

        /* renamed from: a */
        void mo26279a(VideoListener eVar);

        /* renamed from: b */
        void mo26276b(Surface surface);

        /* renamed from: b */
        void mo26275b(SurfaceHolder surfaceHolder);

        /* renamed from: b */
        void mo26274b(SurfaceView surfaceView);

        /* renamed from: b */
        void mo26273b(TextureView textureView);

        /* renamed from: b */
        void mo26264b(VideoListener eVar);

        /* renamed from: d */
        void mo26257d(int i);
    }

    /* renamed from: A */
    int mo25341A();

    /* renamed from: B */
    long mo25340B();

    /* renamed from: C */
    int mo25339C();

    /* renamed from: D */
    TrackGroupArray mo25338D();

    /* renamed from: E */
    TrackSelectionArray mo25337E();

    /* renamed from: F */
    Timeline mo25336F();

    @Nullable
    /* renamed from: G */
    Object mo25335G();

    /* renamed from: a */
    void mo25332a(int i);

    /* renamed from: a */
    void mo25331a(int i, long j);

    /* renamed from: a */
    void mo25330a(long j);

    /* renamed from: a */
    void mo25328a(AbstractC2426b bVar);

    /* renamed from: a */
    void mo25322a(@Nullable PlaybackParameters uVar);

    /* renamed from: a */
    void mo25320a(boolean z);

    @Nullable
    /* renamed from: b */
    AbstractC2428d mo25317b();

    /* renamed from: b */
    void mo25316b(int i);

    /* renamed from: b */
    void mo25314b(AbstractC2426b bVar);

    /* renamed from: b */
    void mo25313b(boolean z);

    /* renamed from: c */
    int mo25310c(int i);

    @Nullable
    /* renamed from: c */
    AbstractC2427c mo25311c();

    /* renamed from: c */
    void mo25309c(boolean z);

    /* renamed from: d */
    int mo25308d();

    @Nullable
    /* renamed from: e */
    ExoPlaybackException mo25307e();

    /* renamed from: f */
    boolean mo25306f();

    /* renamed from: g */
    int mo25305g();

    /* renamed from: h */
    boolean mo25304h();

    /* renamed from: i */
    boolean mo25303i();

    /* renamed from: j */
    void mo25302j();

    /* renamed from: k */
    PlaybackParameters mo25301k();

    @Nullable
    /* renamed from: l */
    Object mo25300l();

    /* renamed from: m */
    void mo25299m();

    /* renamed from: n */
    void mo25298n();

    /* renamed from: o */
    int mo25297o();

    /* renamed from: p */
    int mo25296p();

    /* renamed from: q */
    int mo25295q();

    /* renamed from: r */
    int mo25294r();

    /* renamed from: s */
    long mo25293s();

    /* renamed from: t */
    long mo25292t();

    /* renamed from: u */
    long mo25291u();

    /* renamed from: v */
    int mo25290v();

    /* renamed from: w */
    boolean mo25289w();

    /* renamed from: x */
    boolean mo25288x();

    /* renamed from: y */
    boolean mo25287y();

    /* renamed from: z */
    int mo25286z();

    /* renamed from: com.google.android.exoplayer2.Player$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2425a implements AbstractC2426b {
        @Override // com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: a */
        public void mo354a() {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: a */
        public void mo352a(ExoPlaybackException exoPlaybackException) {
        }

        @Deprecated
        /* renamed from: a */
        public void m26349a(Timeline acVar, @Nullable Object obj) {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: a */
        public void mo329a(TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: a */
        public void mo327a(PlaybackParameters uVar) {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: a */
        public void mo325a(boolean z) {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: a */
        public void mo324a(boolean z, int i) {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: b */
        public void mo323b(int i) {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: b */
        public void mo315b(boolean z) {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: c_ */
        public void mo311c_(int i) {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: a */
        public void mo330a(Timeline acVar, @Nullable Object obj, int i) {
            m26349a(acVar, obj);
        }
    }
}
