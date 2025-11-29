package com.google.android.exoplayer2;

import android.support.annotation.Nullable;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.j;
import com.google.android.exoplayer2.trackselection.f;
import com.google.android.exoplayer2.video.e;

/* compiled from: Player.java */
/* loaded from: classes.dex */
public interface u {

    /* compiled from: Player.java */
    /* loaded from: classes.dex */
    public static abstract class a implements b {
        @Override // com.google.android.exoplayer2.u.b
        public void a() {
        }

        @Deprecated
        public void a(c0 c0Var, @Nullable Object obj) {
        }

        @Override // com.google.android.exoplayer2.u.b
        public void a(c0 c0Var, @Nullable Object obj, int i) {
            a(c0Var, obj);
        }

        @Override // com.google.android.exoplayer2.u.b
        public void a(boolean z) {
        }

        @Override // com.google.android.exoplayer2.u.b
        public void onLoadingChanged(boolean z) {
        }

        @Override // com.google.android.exoplayer2.u.b
        public void onPlaybackParametersChanged(s sVar) {
        }

        @Override // com.google.android.exoplayer2.u.b
        public void onPlayerError(ExoPlaybackException exoPlaybackException) {
        }

        @Override // com.google.android.exoplayer2.u.b
        public void onRepeatModeChanged(int i) {
        }

        @Override // com.google.android.exoplayer2.u.b
        public void onTracksChanged(TrackGroupArray trackGroupArray, f fVar) {
        }
    }

    /* compiled from: Player.java */
    /* loaded from: classes.dex */
    public interface b {
        void a();

        void a(int i);

        void a(c0 c0Var, @Nullable Object obj, int i);

        void a(boolean z);

        void onLoadingChanged(boolean z);

        void onPlaybackParametersChanged(s sVar);

        void onPlayerError(ExoPlaybackException exoPlaybackException);

        void onPlayerStateChanged(boolean z, int i);

        void onRepeatModeChanged(int i);

        void onTracksChanged(TrackGroupArray trackGroupArray, f fVar);
    }

    /* compiled from: Player.java */
    /* loaded from: classes.dex */
    public interface c {
        void a(j jVar);

        void b(j jVar);
    }

    /* compiled from: Player.java */
    /* loaded from: classes.dex */
    public interface d {
        void a(SurfaceView surfaceView);

        void a(TextureView textureView);

        void a(e eVar);

        void b(SurfaceView surfaceView);

        void b(TextureView textureView);

        void b(e eVar);
    }

    int a(int i);

    void a(int i, long j);

    void a(@Nullable s sVar);

    void a(b bVar);

    void a(boolean z);

    s b();

    void b(b bVar);

    void b(boolean z);

    boolean c();

    boolean d();

    @Nullable
    ExoPlaybackException e();

    int f();

    int g();

    int getBufferedPercentage();

    long getCurrentPosition();

    long getDuration();

    int getPlaybackState();

    int getRepeatMode();

    @Nullable
    d h();

    long i();

    int j();

    long k();

    int l();

    int m();

    TrackGroupArray n();

    c0 o();

    boolean p();

    f q();

    @Nullable
    c r();

    void release();

    void seekTo(long j);

    void setRepeatMode(int i);
}
