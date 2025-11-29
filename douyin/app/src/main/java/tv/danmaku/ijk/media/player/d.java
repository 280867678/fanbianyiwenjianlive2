package tv.danmaku.ijk.media.player;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Map;

/* compiled from: IMediaPlayer.java */
/* loaded from: classes2.dex */
public interface d {
    public static final int G = 1;
    public static final int H = 2;
    public static final int I = 3;
    public static final int J = 700;
    public static final int K = 701;
    public static final int L = 702;
    public static final int M = 703;
    public static final int N = 800;
    public static final int O = 801;
    public static final int P = 802;
    public static final int Q = 900;
    public static final int R = 901;
    public static final int S = 902;
    public static final int T = 10001;
    public static final int U = 10002;
    public static final int V = 10003;
    public static final int W = 10004;
    public static final int X = 10005;
    public static final int Y = 10006;
    public static final int Z = 10007;
    public static final int a0 = 10008;
    public static final int b0 = 10009;
    public static final int c0 = 10100;
    public static final int d0 = 1;
    public static final int e0 = 100;
    public static final int f0 = 200;
    public static final int g0 = -1004;
    public static final int h0 = -1007;
    public static final int i0 = -1010;
    public static final int j0 = -110;

    /* compiled from: IMediaPlayer.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(d dVar, int i);
    }

    /* compiled from: IMediaPlayer.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(d dVar);
    }

    /* compiled from: IMediaPlayer.java */
    /* loaded from: classes2.dex */
    public interface c {
        boolean b(d dVar, int i, int i2);
    }

    /* compiled from: IMediaPlayer.java */
    /* renamed from: tv.danmaku.ijk.media.player.d$d  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0402d {
        boolean a(d dVar, int i, int i2);
    }

    /* compiled from: IMediaPlayer.java */
    /* loaded from: classes2.dex */
    public interface e {
        void c(d dVar);
    }

    /* compiled from: IMediaPlayer.java */
    /* loaded from: classes2.dex */
    public interface f {
        void b(d dVar);
    }

    /* compiled from: IMediaPlayer.java */
    /* loaded from: classes2.dex */
    public interface g {
        void a(d dVar, j jVar);
    }

    /* compiled from: IMediaPlayer.java */
    /* loaded from: classes2.dex */
    public interface h {
        void a(d dVar, int i, int i2, int i3, int i4);
    }

    void a();

    void a(int i);

    @Deprecated
    void a(Context context, int i);

    void a(Context context, Uri uri) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException;

    @TargetApi(14)
    void a(Context context, Uri uri, Map<String, String> map) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException;

    void a(Surface surface);

    void a(SurfaceHolder surfaceHolder);

    void a(FileDescriptor fileDescriptor) throws IOException, IllegalArgumentException, IllegalStateException;

    void a(String str) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException;

    void a(a aVar);

    void a(b bVar);

    void a(c cVar);

    void a(AbstractC0402d dVar);

    void a(e eVar);

    void a(f fVar);

    void a(g gVar);

    void a(h hVar);

    void a(tv.danmaku.ijk.media.player.n.d dVar);

    int b();

    String c();

    void c(boolean z);

    int d();

    @Deprecated
    void d(boolean z);

    @Deprecated
    void e(boolean z);

    k f();

    void f(boolean z);

    @Deprecated
    boolean g();

    int getAudioSessionId();

    long getCurrentPosition();

    long getDuration();

    int getVideoSarDen();

    int getVideoSarNum();

    tv.danmaku.ijk.media.player.n.f[] h();

    boolean i();

    boolean isPlaying();

    void j() throws IllegalStateException;

    void pause() throws IllegalStateException;

    void release();

    void seekTo(long j) throws IllegalStateException;

    void setVolume(float f2, float f3);

    void start() throws IllegalStateException;

    void stop() throws IllegalStateException;
}
