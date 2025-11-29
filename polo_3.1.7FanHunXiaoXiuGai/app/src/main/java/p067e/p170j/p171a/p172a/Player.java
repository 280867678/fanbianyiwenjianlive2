package p067e.p170j.p171a.p172a;

import android.os.Looper;
import android.support.annotation.Nullable;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import p067e.p170j.p171a.p172a.p205s0.TextOutput;
import p067e.p170j.p171a.p172a.p214t0.TrackSelectionArray;
import p067e.p170j.p171a.p172a.p220x0.AbstractC4663n;
import p067e.p170j.p171a.p172a.p220x0.VideoFrameMetadataListener;
import p067e.p170j.p171a.p172a.p220x0.p221p.CameraMotionListener;

/* renamed from: e.j.a.a.w */
/* loaded from: classes.dex */
public interface Player {

    /* compiled from: Player.java */
    /* renamed from: e.j.a.a.w$a */
    /* loaded from: classes.dex */
    public interface AbstractC4631a {
    }

    /* compiled from: Player.java */
    /* renamed from: e.j.a.a.w$b */
    /* loaded from: classes.dex */
    public interface AbstractC4632b {
        void onLoadingChanged(boolean z);

        void onPlaybackParametersChanged(PlaybackParameters uVar);

        void onPlayerError(ExoPlaybackException exoPlaybackException);

        void onPlayerStateChanged(boolean z, int i);

        void onPositionDiscontinuity(int i);

        void onRepeatModeChanged(int i);

        void onSeekProcessed();

        void onShuffleModeEnabledChanged(boolean z);

        void onTimelineChanged(Timeline g0Var, @Nullable Object obj, int i);

        void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray gVar);
    }

    /* compiled from: Player.java */
    /* renamed from: e.j.a.a.w$c */
    /* loaded from: classes.dex */
    public interface AbstractC4633c {
    }

    /* compiled from: Player.java */
    /* renamed from: e.j.a.a.w$d */
    /* loaded from: classes.dex */
    public interface AbstractC4634d {
        /* renamed from: a */
        void mo6369a(TextOutput jVar);

        /* renamed from: b */
        void mo6368b(TextOutput jVar);
    }

    /* compiled from: Player.java */
    /* renamed from: e.j.a.a.w$e */
    /* loaded from: classes.dex */
    public interface AbstractC4635e {
        /* renamed from: a */
        void mo6367a(@Nullable Surface surface);

        /* renamed from: a */
        void mo6366a(SurfaceView surfaceView);

        /* renamed from: a */
        void mo6365a(TextureView textureView);

        /* renamed from: a */
        void mo6364a(VideoFrameMetadataListener kVar);

        /* renamed from: a */
        void mo6363a(AbstractC4663n nVar);

        /* renamed from: a */
        void mo6362a(CameraMotionListener aVar);

        /* renamed from: b */
        void mo6361b(Surface surface);

        /* renamed from: b */
        void mo6360b(SurfaceView surfaceView);

        /* renamed from: b */
        void mo6359b(TextureView textureView);

        /* renamed from: b */
        void mo6358b(VideoFrameMetadataListener kVar);

        /* renamed from: b */
        void mo6357b(AbstractC4663n nVar);

        /* renamed from: b */
        void mo6356b(CameraMotionListener aVar);
    }

    /* renamed from: a */
    int mo6396a(int i);

    /* renamed from: a */
    void mo6395a(int i, long j);

    /* renamed from: a */
    void mo6394a(AbstractC4632b bVar);

    /* renamed from: a */
    void mo6393a(boolean z);

    /* renamed from: b */
    PlaybackParameters mo6392b();

    /* renamed from: b */
    void mo6391b(AbstractC4632b bVar);

    /* renamed from: b */
    void mo6390b(boolean z);

    /* renamed from: c */
    void mo6388c(boolean z);

    /* renamed from: c */
    boolean mo6389c();

    /* renamed from: d */
    long mo6387d();

    /* renamed from: e */
    boolean mo6386e();

    @Nullable
    /* renamed from: f */
    ExoPlaybackException mo6385f();

    /* renamed from: g */
    int mo6384g();

    long getCurrentPosition();

    long getDuration();

    int getPlaybackState();

    int getRepeatMode();

    /* renamed from: h */
    int mo6383h();

    boolean hasNext();

    boolean hasPrevious();

    @Nullable
    /* renamed from: i */
    AbstractC4635e mo6382i();

    /* renamed from: j */
    long mo6381j();

    /* renamed from: k */
    int mo6380k();

    /* renamed from: l */
    long mo6379l();

    /* renamed from: m */
    int mo6378m();

    /* renamed from: n */
    int mo6377n();

    /* renamed from: o */
    TrackGroupArray mo6376o();

    /* renamed from: p */
    Timeline mo6375p();

    /* renamed from: q */
    Looper mo6374q();

    /* renamed from: r */
    boolean mo6373r();

    /* renamed from: s */
    long mo6372s();

    void setRepeatMode(int i);

    /* renamed from: t */
    TrackSelectionArray mo6371t();

    @Nullable
    /* renamed from: u */
    AbstractC4634d mo6370u();
}
