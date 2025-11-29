package tv.danmaku.ijk.media.player;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Map;
import tv.danmaku.ijk.media.player.p332a.IMediaDataSource;
import tv.danmaku.ijk.media.player.p332a.ITrackInfo;

/* renamed from: tv.danmaku.ijk.media.player.d */
/* loaded from: classes2.dex */
public interface IMediaPlayer {

    /* renamed from: A */
    public static final int f34353A = 700;

    /* renamed from: B */
    public static final int f34354B = 701;

    /* renamed from: C */
    public static final int f34355C = 702;

    /* renamed from: D */
    public static final int f34356D = 703;

    /* renamed from: E */
    public static final int f34357E = 800;

    /* renamed from: F */
    public static final int f34358F = 801;

    /* renamed from: G */
    public static final int f34359G = 802;

    /* renamed from: H */
    public static final int f34360H = 900;

    /* renamed from: I */
    public static final int f34361I = 901;

    /* renamed from: J */
    public static final int f34362J = 902;

    /* renamed from: K */
    public static final int f34363K = 10001;

    /* renamed from: L */
    public static final int f34364L = 10002;

    /* renamed from: M */
    public static final int f34365M = 10003;

    /* renamed from: N */
    public static final int f34366N = 10004;

    /* renamed from: O */
    public static final int f34367O = 10005;

    /* renamed from: P */
    public static final int f34368P = 10006;

    /* renamed from: Q */
    public static final int f34369Q = 10007;

    /* renamed from: R */
    public static final int f34370R = 10008;

    /* renamed from: S */
    public static final int f34371S = 10009;

    /* renamed from: T */
    public static final int f34372T = 10100;

    /* renamed from: U */
    public static final int f34373U = 1;

    /* renamed from: V */
    public static final int f34374V = 100;

    /* renamed from: W */
    public static final int f34375W = 200;

    /* renamed from: X */
    public static final int f34376X = -1004;

    /* renamed from: Y */
    public static final int f34377Y = -1007;

    /* renamed from: Z */
    public static final int f34378Z = -1010;

    /* renamed from: aa */
    public static final int f34379aa = -110;

    /* renamed from: x */
    public static final int f34380x = 1;

    /* renamed from: y */
    public static final int f34381y = 2;

    /* renamed from: z */
    public static final int f34382z = 3;

    /* compiled from: IMediaPlayer.java */
    /* renamed from: tv.danmaku.ijk.media.player.d$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6596a {
        /* renamed from: a */
        void mo117a(IMediaPlayer dVar, int i);
    }

    /* compiled from: IMediaPlayer.java */
    /* renamed from: tv.danmaku.ijk.media.player.d$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6597b {
        /* renamed from: b */
        void mo118b(IMediaPlayer dVar);
    }

    /* compiled from: IMediaPlayer.java */
    /* renamed from: tv.danmaku.ijk.media.player.d$c */
    /* loaded from: classes2.dex */
    public interface AbstractC6598c {
        /* renamed from: a */
        boolean mo114a(IMediaPlayer dVar, int i, int i2);
    }

    /* compiled from: IMediaPlayer.java */
    /* renamed from: tv.danmaku.ijk.media.player.d$d */
    /* loaded from: classes2.dex */
    public interface AbstractC6599d {
        /* renamed from: b */
        boolean mo113b(IMediaPlayer dVar, int i, int i2);
    }

    /* compiled from: IMediaPlayer.java */
    /* renamed from: tv.danmaku.ijk.media.player.d$e */
    /* loaded from: classes2.dex */
    public interface AbstractC6600e {
        /* renamed from: a */
        void mo119a(IMediaPlayer dVar);
    }

    /* compiled from: IMediaPlayer.java */
    /* renamed from: tv.danmaku.ijk.media.player.d$f */
    /* loaded from: classes2.dex */
    public interface AbstractC6601f {
        /* renamed from: c */
        void mo116c(IMediaPlayer dVar);
    }

    /* compiled from: IMediaPlayer.java */
    /* renamed from: tv.danmaku.ijk.media.player.d$g */
    /* loaded from: classes2.dex */
    public interface AbstractC6602g {
        /* renamed from: a */
        void mo112a(IMediaPlayer dVar, IjkTimedText jVar);
    }

    /* compiled from: IMediaPlayer.java */
    /* renamed from: tv.danmaku.ijk.media.player.d$h */
    /* loaded from: classes2.dex */
    public interface AbstractC6603h {
        /* renamed from: a */
        void mo115a(IMediaPlayer dVar, int i, int i2, int i3, int i4);
    }

    @Deprecated
    /* renamed from: a */
    void mo152a(Context context, int i);

    /* renamed from: a */
    void mo151a(Context context, Uri uri) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException;

    @TargetApi(14)
    /* renamed from: a */
    void mo150a(Context context, Uri uri, Map<String, String> map) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException;

    /* renamed from: a */
    void mo109a(Surface surface);

    /* renamed from: a */
    void mo108a(SurfaceHolder surfaceHolder);

    /* renamed from: a */
    void mo149a(FileDescriptor fileDescriptor) throws IOException, IllegalArgumentException, IllegalStateException;

    /* renamed from: a */
    void mo148a(String str) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException;

    /* renamed from: a */
    void mo147a(IMediaDataSource dVar);

    /* renamed from: a */
    void mo146a(AbstractC6596a aVar);

    /* renamed from: a */
    void mo145a(AbstractC6597b bVar);

    /* renamed from: a */
    void mo144a(AbstractC6598c cVar);

    /* renamed from: a */
    void mo143a(AbstractC6599d dVar);

    /* renamed from: a */
    void mo142a(AbstractC6600e eVar);

    /* renamed from: a */
    void mo141a(AbstractC6601f fVar);

    /* renamed from: a */
    void mo140a(AbstractC6602g gVar);

    /* renamed from: a */
    void mo139a(AbstractC6603h hVar);

    /* renamed from: b */
    String mo138b();

    /* renamed from: c */
    void mo137c() throws IllegalStateException;

    /* renamed from: c */
    void mo136c(int i);

    /* renamed from: c */
    void mo135c(boolean z);

    /* renamed from: d */
    void mo134d() throws IllegalStateException;

    /* renamed from: d */
    void mo133d(boolean z);

    /* renamed from: e */
    void mo132e() throws IllegalStateException;

    @Deprecated
    /* renamed from: e */
    void mo131e(boolean z);

    /* renamed from: f */
    void mo130f() throws IllegalStateException;

    @Deprecated
    /* renamed from: f */
    void mo129f(boolean z);

    int getAudioSessionId();

    long getCurrentPosition();

    long getDuration();

    /* renamed from: h */
    int mo127h();

    /* renamed from: i */
    int mo126i();

    boolean isPlaying();

    /* renamed from: j */
    int mo125j();

    /* renamed from: k */
    int mo124k();

    /* renamed from: l */
    void mo106l();

    /* renamed from: m */
    boolean mo123m();

    /* renamed from: n */
    MediaInfo mo122n();

    @Deprecated
    /* renamed from: o */
    boolean mo121o();

    /* renamed from: p */
    void mo105p();

    void seekTo(long j) throws IllegalStateException;

    void setVolume(float f, float f2);

    /* renamed from: y */
    ITrackInfo[] mo120y();
}
