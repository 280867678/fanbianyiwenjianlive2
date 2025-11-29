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
    public static final int f13206h = 1;

    /* renamed from: i */
    public static final int f13207i = 2;

    /* renamed from: j */
    public static final int f13208j = 3;

    /* renamed from: k */
    public static final int f13209k = 4;

    /* renamed from: l */
    public static final int f13210l = 0;

    /* renamed from: m */
    public static final int f13211m = 1;

    /* renamed from: n */
    public static final int f13212n = 2;

    /* renamed from: o */
    public static final int f13213o = 0;

    /* renamed from: p */
    public static final int f13214p = 1;

    /* renamed from: q */
    public static final int f13215q = 2;

    /* renamed from: r */
    public static final int f13216r = 3;

    /* renamed from: s */
    public static final int f13217s = 4;

    /* renamed from: t */
    public static final int f13218t = 0;

    /* renamed from: u */
    public static final int f13219u = 1;

    /* renamed from: v */
    public static final int f13220v = 2;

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
    public interface AbstractC2064b {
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

        /* renamed from: a_ */
        void mo323a_(int i);

        /* renamed from: b */
        void mo322b(int i);

        /* renamed from: b */
        void mo314b(boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.Player$c */
    /* loaded from: classes.dex */
    public interface AbstractC2065c {
        /* renamed from: a */
        void mo23695a(TextOutput hVar);

        /* renamed from: b */
        void mo23680b(TextOutput hVar);
    }

    /* renamed from: com.google.android.exoplayer2.Player$d */
    /* loaded from: classes.dex */
    public interface AbstractC2066d {
        /* renamed from: H */
        int mo23725H();

        /* renamed from: I */
        void mo23724I();

        /* renamed from: a */
        void mo23711a(Surface surface);

        /* renamed from: a */
        void mo23709a(SurfaceHolder surfaceHolder);

        /* renamed from: a */
        void mo23708a(SurfaceView surfaceView);

        /* renamed from: a */
        void mo23707a(TextureView textureView);

        /* renamed from: a */
        void mo23694a(VideoListener eVar);

        /* renamed from: b */
        void mo23691b(Surface surface);

        /* renamed from: b */
        void mo23690b(SurfaceHolder surfaceHolder);

        /* renamed from: b */
        void mo23689b(SurfaceView surfaceView);

        /* renamed from: b */
        void mo23688b(TextureView textureView);

        /* renamed from: b */
        void mo23679b(VideoListener eVar);

        /* renamed from: d */
        void mo23672d(int i);
    }

    /* renamed from: A */
    int mo22756A();

    /* renamed from: B */
    long mo22755B();

    /* renamed from: C */
    int mo22754C();

    /* renamed from: D */
    TrackGroupArray mo22753D();

    /* renamed from: E */
    TrackSelectionArray mo22752E();

    /* renamed from: F */
    Timeline mo22751F();

    @Nullable
    /* renamed from: G */
    Object mo22750G();

    /* renamed from: a */
    void mo22747a(int i);

    /* renamed from: a */
    void mo22746a(int i, long j);

    /* renamed from: a */
    void mo22745a(long j);

    /* renamed from: a */
    void mo22743a(AbstractC2064b bVar);

    /* renamed from: a */
    void mo22737a(@Nullable PlaybackParameters uVar);

    /* renamed from: a */
    void mo22735a(boolean z);

    @Nullable
    /* renamed from: b */
    AbstractC2066d mo22732b();

    /* renamed from: b */
    void mo22731b(int i);

    /* renamed from: b */
    void mo22729b(AbstractC2064b bVar);

    /* renamed from: b */
    void mo22728b(boolean z);

    /* renamed from: c */
    int mo22725c(int i);

    @Nullable
    /* renamed from: c */
    AbstractC2065c mo22726c();

    /* renamed from: c */
    void mo22724c(boolean z);

    /* renamed from: d */
    int mo22723d();

    @Nullable
    /* renamed from: e */
    ExoPlaybackException mo22722e();

    /* renamed from: f */
    boolean mo22721f();

    /* renamed from: g */
    int mo22720g();

    /* renamed from: h */
    boolean mo22719h();

    /* renamed from: i */
    boolean mo22718i();

    /* renamed from: j */
    void mo22717j();

    /* renamed from: k */
    PlaybackParameters mo22716k();

    @Nullable
    /* renamed from: l */
    Object mo22715l();

    /* renamed from: m */
    void mo22714m();

    /* renamed from: n */
    void mo22713n();

    /* renamed from: o */
    int mo22712o();

    /* renamed from: p */
    int mo22711p();

    /* renamed from: q */
    int mo22710q();

    /* renamed from: r */
    int mo22709r();

    /* renamed from: s */
    long mo22708s();

    /* renamed from: t */
    long mo22707t();

    /* renamed from: u */
    long mo22706u();

    /* renamed from: v */
    int mo22705v();

    /* renamed from: w */
    boolean mo22704w();

    /* renamed from: x */
    boolean mo22703x();

    /* renamed from: y */
    boolean mo22702y();

    /* renamed from: z */
    int mo22701z();

    /* renamed from: com.google.android.exoplayer2.Player$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2063a implements AbstractC2064b {
        @Override // com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: a */
        public void mo354a() {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: a */
        public void mo352a(ExoPlaybackException exoPlaybackException) {
        }

        @Deprecated
        /* renamed from: a */
        public void m23764a(Timeline acVar, @Nullable Object obj) {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: a */
        public void mo329a(TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: a */
        public void mo327a(PlaybackParameters uVar) {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: a */
        public void mo325a(boolean z) {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: a */
        public void mo324a(boolean z, int i) {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: a_ */
        public void mo323a_(int i) {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: b */
        public void mo322b(int i) {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: b */
        public void mo314b(boolean z) {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: a */
        public void mo330a(Timeline acVar, @Nullable Object obj, int i) {
            m23764a(acVar, obj);
        }
    }
}
