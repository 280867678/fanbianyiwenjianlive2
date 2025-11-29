package tv.danmaku.ijk.media.player;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Rect;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import tv.danmaku.ijk.media.player.annotations.AccessedByNative;
import tv.danmaku.ijk.media.player.annotations.CalledByNative;
import tv.danmaku.ijk.media.player.i;
import tv.danmaku.ijk.media.player.n.h;

/* loaded from: classes2.dex */
public final class IjkMediaPlayer extends tv.danmaku.ijk.media.player.a {
    public static final int A1 = 2;
    public static final int B1 = 3;
    public static final int C1 = 20005;
    public static final int D1 = 20006;
    public static final int E1 = 20007;
    public static final int F1 = 20008;
    public static final int G1 = 20009;
    public static final int H1 = 20010;
    public static final int I1 = 20201;
    public static final int J1 = 20202;
    public static final int K1 = 20203;
    public static final int L1 = 20204;
    public static final int M1 = 20205;
    public static final int N1 = 20206;
    private static final String O0 = "tv.danmaku.ijk.media.player.IjkMediaPlayer";
    public static final int O1 = 20207;
    private static final int P0 = 0;
    public static final int P1 = 20208;
    private static final int Q0 = 1;
    public static final int Q1 = 20209;
    private static final int R0 = 2;
    public static final int R1 = 20210;
    private static final int S0 = 3;
    public static final int S1 = 20100;
    private static final int T0 = 4;
    public static final int T1 = 20200;
    private static final int U0 = 5;
    public static final int U1 = 20300;
    private static final int V0 = 99;
    public static final int V1 = 20211;
    private static final int W0 = 100;
    private static final int X0 = 200;
    protected static final int Y0 = 10001;
    public static final int Z0 = 0;
    public static final int a1 = 1;
    public static final int b1 = 2;
    public static final int c1 = 3;
    public static final int d1 = 4;
    public static final int e1 = 5;
    public static final int f1 = 6;
    public static final int g1 = 7;
    public static final int h1 = 8;
    public static final int i1 = 1;
    public static final int j1 = 2;
    public static final int k1 = 3;
    public static final int l1 = 4;
    public static final int m1 = 842094169;
    public static final int n1 = 909203026;
    public static final int o1 = 842225234;
    public static final int p1 = 10001;
    public static final int q1 = 10002;
    public static final int r1 = 10003;
    public static final int s1 = 10007;
    public static final int t1 = 20001;
    public static final int u1 = 20002;
    public static final int v1 = 20011;
    public static final int w1 = 20003;
    public static final int x1 = 20004;
    public static final int y1 = 0;
    public static final int z1 = 1;
    @AccessedByNative
    private int A0;
    private SurfaceHolder B0;
    private c C0;
    private PowerManager.WakeLock D0;
    private boolean E0;
    private boolean F0;
    private int G0;
    private int H0;
    private int I0;
    private int J0;
    private String K0;
    private d L0;
    private f M0;
    private e N0;
    @AccessedByNative
    private long w0;
    @AccessedByNative
    private long x0;
    @AccessedByNative
    private long y0;
    @AccessedByNative
    private int z0;
    private static final g W1 = new a();
    private static volatile boolean X1 = false;
    private static volatile boolean Y1 = false;

    /* loaded from: classes2.dex */
    static class a implements g {
        a() {
        }

        @Override // tv.danmaku.ijk.media.player.g
        public void a(String str) throws UnsatisfiedLinkError, SecurityException {
            System.loadLibrary(str);
        }
    }

    /* loaded from: classes2.dex */
    public static class b implements e {

        /* renamed from: a  reason: collision with root package name */
        public static final b f10663a = new b();

        @Override // tv.danmaku.ijk.media.player.IjkMediaPlayer.e
        @TargetApi(16)
        public String a(tv.danmaku.ijk.media.player.d dVar, String str, int i, int i2) {
            String[] supportedTypes;
            h a2;
            if (Build.VERSION.SDK_INT < 16 || TextUtils.isEmpty(str)) {
                return null;
            }
            Log.i(IjkMediaPlayer.O0, String.format(Locale.US, "onSelectCodec: mime=%s, profile=%d, level=%d", str, Integer.valueOf(i), Integer.valueOf(i2)));
            ArrayList arrayList = new ArrayList();
            int codecCount = MediaCodecList.getCodecCount();
            for (int i3 = 0; i3 < codecCount; i3++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i3);
                Log.d(IjkMediaPlayer.O0, String.format(Locale.US, "  found codec: %s", codecInfoAt.getName()));
                if (!codecInfoAt.isEncoder() && (supportedTypes = codecInfoAt.getSupportedTypes()) != null) {
                    for (String str2 : supportedTypes) {
                        if (!TextUtils.isEmpty(str2)) {
                            Log.d(IjkMediaPlayer.O0, String.format(Locale.US, "    mime: %s", str2));
                            if (str2.equalsIgnoreCase(str) && (a2 = h.a(codecInfoAt, str)) != null) {
                                arrayList.add(a2);
                                Log.i(IjkMediaPlayer.O0, String.format(Locale.US, "candidate codec: %s rank=%d", codecInfoAt.getName(), Integer.valueOf(a2.f10677b)));
                                a2.a(str);
                            }
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            h hVar = (h) arrayList.get(0);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                h hVar2 = (h) it.next();
                if (hVar2.f10677b > hVar.f10677b) {
                    hVar = hVar2;
                }
            }
            if (hVar.f10677b < 600) {
                Log.w(IjkMediaPlayer.O0, String.format(Locale.US, "unaccetable codec: %s", hVar.f10676a.getName()));
                return null;
            }
            Log.i(IjkMediaPlayer.O0, String.format(Locale.US, "selected codec: %s rank=%d", hVar.f10676a.getName(), Integer.valueOf(hVar.f10677b)));
            return hVar.f10676a.getName();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class c extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<IjkMediaPlayer> f10664a;

        public c(IjkMediaPlayer ijkMediaPlayer, Looper looper) {
            super(looper);
            this.f10664a = new WeakReference<>(ijkMediaPlayer);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            IjkMediaPlayer ijkMediaPlayer = this.f10664a.get();
            if (ijkMediaPlayer != null) {
                long j = 0;
                if (ijkMediaPlayer.w0 != 0) {
                    int i = message.what;
                    if (i == 0) {
                        return;
                    }
                    if (i == 1) {
                        ijkMediaPlayer.l();
                        return;
                    } else if (i == 2) {
                        ijkMediaPlayer.g(false);
                        ijkMediaPlayer.k();
                        return;
                    } else if (i == 3) {
                        long j2 = message.arg1;
                        if (j2 < 0) {
                            j2 = 0;
                        }
                        long duration = ijkMediaPlayer.getDuration();
                        if (duration > 0) {
                            j = (j2 * 100) / duration;
                        }
                        if (j >= 100) {
                            j = 100;
                        }
                        ijkMediaPlayer.c((int) j);
                        return;
                    } else if (i == 4) {
                        ijkMediaPlayer.m();
                        return;
                    } else if (i == 5) {
                        ijkMediaPlayer.G0 = message.arg1;
                        ijkMediaPlayer.H0 = message.arg2;
                        ijkMediaPlayer.a(ijkMediaPlayer.G0, ijkMediaPlayer.H0, ijkMediaPlayer.I0, ijkMediaPlayer.J0);
                        return;
                    } else if (i != 99) {
                        if (i == 100) {
                            tv.danmaku.ijk.media.player.o.a.b(IjkMediaPlayer.O0, "Error (" + message.arg1 + "," + message.arg2 + ")");
                            if (!ijkMediaPlayer.a(message.arg1, message.arg2)) {
                                ijkMediaPlayer.k();
                            }
                            ijkMediaPlayer.g(false);
                            return;
                        } else if (i == 200) {
                            if (message.arg1 == 3) {
                                tv.danmaku.ijk.media.player.o.a.c(IjkMediaPlayer.O0, "Info: MEDIA_INFO_VIDEO_RENDERING_START\n");
                            }
                            ijkMediaPlayer.b(message.arg1, message.arg2);
                            return;
                        } else if (i != 10001) {
                            tv.danmaku.ijk.media.player.o.a.b(IjkMediaPlayer.O0, "Unknown message type " + message.what);
                            return;
                        } else {
                            ijkMediaPlayer.I0 = message.arg1;
                            ijkMediaPlayer.J0 = message.arg2;
                            ijkMediaPlayer.a(ijkMediaPlayer.G0, ijkMediaPlayer.H0, ijkMediaPlayer.I0, ijkMediaPlayer.J0);
                            return;
                        }
                    } else if (message.obj == null) {
                        ijkMediaPlayer.a((j) null);
                        return;
                    } else {
                        ijkMediaPlayer.a(new j(new Rect(0, 0, 1, 1), (String) message.obj));
                        return;
                    }
                }
            }
            tv.danmaku.ijk.media.player.o.a.e(IjkMediaPlayer.O0, "IjkMediaPlayer went away with unhandled events");
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        String a(int i);
    }

    /* loaded from: classes2.dex */
    public interface e {
        String a(tv.danmaku.ijk.media.player.d dVar, String str, int i, int i2);
    }

    /* loaded from: classes2.dex */
    public interface f {

        /* renamed from: a  reason: collision with root package name */
        public static final int f10665a = 131073;

        /* renamed from: b  reason: collision with root package name */
        public static final int f10666b = 131074;

        /* renamed from: c  reason: collision with root package name */
        public static final int f10667c = 131075;

        /* renamed from: d  reason: collision with root package name */
        public static final int f10668d = 131077;
        public static final int e = 131079;
        public static final int f = 1;
        public static final int g = 2;
        public static final int h = 3;
        public static final int i = 4;
        public static final String j = "url";
        public static final String k = "segment_index";
        public static final String l = "retry_counter";
        public static final String m = "error";
        public static final String n = "family";
        public static final String o = "ip";
        public static final String p = "port";
        public static final String q = "fd";
        public static final String r = "offset";
        public static final String s = "http_code";
        public static final String t = "file_size";

        boolean a(int i2, Bundle bundle);
    }

    public IjkMediaPlayer() {
        this(W1);
    }

    private static void N() {
        synchronized (IjkMediaPlayer.class) {
            if (!Y1) {
                native_init();
                Y1 = true;
            }
        }
    }

    private void O() {
        SurfaceHolder surfaceHolder = this.B0;
        if (surfaceHolder != null) {
            surfaceHolder.setKeepScreenOn(this.E0 && this.F0);
        }
    }

    private native String _getAudioCodecInfo();

    private static native String _getColorFormatName(int i);

    private native int _getLoopCount();

    private native Bundle _getMediaMeta();

    private native float _getPropertyFloat(int i, float f2);

    private native long _getPropertyLong(int i, long j);

    private native String _getVideoCodecInfo();

    private native void _pause() throws IllegalStateException;

    private native void _release();

    private native void _reset();

    private native void _setAndroidIOCallback(tv.danmaku.ijk.media.player.n.c cVar) throws IllegalArgumentException, SecurityException, IllegalStateException;

    private native void _setDataSource(String str, String[] strArr, String[] strArr2) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException;

    private native void _setDataSource(tv.danmaku.ijk.media.player.n.d dVar) throws IllegalArgumentException, SecurityException, IllegalStateException;

    private native void _setDataSourceFd(int i) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException;

    private native void _setFrameAtTime(String str, long j, long j2, int i, int i2) throws IllegalArgumentException, IllegalStateException;

    private native void _setLoopCount(int i);

    private native void _setOption(int i, String str, long j);

    private native void _setOption(int i, String str, String str2);

    private native void _setPropertyFloat(int i, float f2);

    private native void _setPropertyLong(int i, long j);

    private native void _setStreamSelected(int i, boolean z);

    private native void _setVideoSurface(Surface surface);

    private native void _start() throws IllegalStateException;

    private native void _stop() throws IllegalStateException;

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"Wakelock"})
    public void g(boolean z) {
        PowerManager.WakeLock wakeLock = this.D0;
        if (wakeLock != null) {
            if (z && !wakeLock.isHeld()) {
                this.D0.acquire();
            } else if (!z && this.D0.isHeld()) {
                this.D0.release();
            }
        }
        this.F0 = z;
        O();
    }

    private native void native_finalize();

    private static native void native_init();

    private native void native_message_loop(Object obj);

    public static native void native_profileBegin(String str);

    public static native void native_profileEnd();

    public static native void native_setLogLevel(int i);

    private native void native_setup(Object obj);

    public long A() {
        return _getPropertyLong(Q1, 0L);
    }

    public Bundle B() {
        return _getMediaMeta();
    }

    public long C() {
        return _getPropertyLong(U1, 0L);
    }

    public long D() {
        return _getPropertyLong(T1, 0L);
    }

    public long E() {
        return _getPropertyLong(L1, 0L);
    }

    public long F() {
        return _getPropertyLong(E1, 0L);
    }

    public long G() {
        return _getPropertyLong(C1, 0L);
    }

    public long H() {
        return _getPropertyLong(G1, 0L);
    }

    public float I() {
        return _getPropertyFloat(10001, 0.0f);
    }

    public int J() {
        return (int) _getPropertyLong(w1, 0L);
    }

    public float K() {
        return _getPropertyFloat(10002, 0.0f);
    }

    public void L() {
        _setPropertyLong(V1, 1L);
    }

    public native void _prepareAsync() throws IllegalStateException;

    @Override // tv.danmaku.ijk.media.player.d
    public void a(int i) {
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void d(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void e(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void f(boolean z) {
        if (this.E0 != z) {
            if (z && this.B0 == null) {
                tv.danmaku.ijk.media.player.o.a.e(O0, "setScreenOnWhilePlaying(true) is ineffective without a SurfaceHolder");
            }
            this.E0 = z;
            O();
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        native_finalize();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public boolean g() {
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public native int getAudioSessionId();

    @Override // tv.danmaku.ijk.media.player.d
    public native long getCurrentPosition();

    @Override // tv.danmaku.ijk.media.player.d
    public native long getDuration();

    @Override // tv.danmaku.ijk.media.player.d
    public int getVideoSarDen() {
        return this.J0;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int getVideoSarNum() {
        return this.I0;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public boolean i() {
        return _getLoopCount() != 1;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public native boolean isPlaying();

    @Override // tv.danmaku.ijk.media.player.d
    public void j() throws IllegalStateException {
        _prepareAsync();
    }

    @Override // tv.danmaku.ijk.media.player.a
    public void n() {
        super.n();
        this.N0 = null;
    }

    public long o() {
        return _getPropertyLong(I1, 0L);
    }

    public long p() {
        return _getPropertyLong(K1, 0L);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void pause() throws IllegalStateException {
        g(false);
        _pause();
    }

    public long q() {
        return _getPropertyLong(J1, 0L);
    }

    public long r() {
        return _getPropertyLong(F1, 0L);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void release() {
        g(false);
        O();
        n();
        _release();
    }

    public long s() {
        return _getPropertyLong(D1, 0L);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public native void seekTo(long j) throws IllegalStateException;

    @Override // tv.danmaku.ijk.media.player.d
    public native void setVolume(float f2, float f3);

    @Override // tv.danmaku.ijk.media.player.d
    public void start() throws IllegalStateException {
        g(true);
        _start();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void stop() throws IllegalStateException {
        g(false);
        _stop();
    }

    public long t() {
        return _getPropertyLong(H1, 0L);
    }

    public long u() {
        return _getPropertyLong(S1, 0L);
    }

    public long v() {
        return _getPropertyLong(P1, 0L);
    }

    public long w() {
        return _getPropertyLong(N1, 0L);
    }

    public long x() {
        return _getPropertyLong(O1, 0L);
    }

    public long y() {
        return _getPropertyLong(M1, 0L);
    }

    public float z() {
        return _getPropertyFloat(10007, 0.0f);
    }

    public IjkMediaPlayer(g gVar) {
        this.D0 = null;
        a(gVar);
    }

    public int e(int i) {
        long _getPropertyLong;
        if (i == 1) {
            _getPropertyLong = _getPropertyLong(t1, -1L);
        } else if (i == 2) {
            _getPropertyLong = _getPropertyLong(u1, -1L);
        } else if (i != 3) {
            return -1;
        } else {
            _getPropertyLong = _getPropertyLong(v1, -1L);
        }
        return (int) _getPropertyLong;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public h[] h() {
        i a2;
        Bundle B = B();
        if (B == null || (a2 = i.a(B)) == null || a2.f == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<i.a> it = a2.f.iterator();
        while (it.hasNext()) {
            i.a next = it.next();
            h hVar = new h(next);
            if (next.f10685c.equalsIgnoreCase("video")) {
                hVar.a(1);
            } else if (next.f10685c.equalsIgnoreCase("audio")) {
                hVar.a(2);
            } else if (next.f10685c.equalsIgnoreCase("timedtext")) {
                hVar.a(3);
            }
            arrayList.add(hVar);
        }
        return (h[]) arrayList.toArray(new h[arrayList.size()]);
    }

    public static void b(g gVar) {
        synchronized (IjkMediaPlayer.class) {
            if (!X1) {
                if (gVar == null) {
                    gVar = W1;
                }
                gVar.a("ijkffmpeg");
                gVar.a("ijksdl");
                gVar.a("ijkplayer");
                X1 = true;
            }
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public String c() {
        return this.K0;
    }

    public void d(int i) {
        _setStreamSelected(i, false);
    }

    private void a(g gVar) {
        b(gVar);
        N();
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            this.C0 = new c(this, myLooper);
        } else {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                this.C0 = new c(this, mainLooper);
            } else {
                this.C0 = null;
            }
        }
        native_setup(new WeakReference(this));
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void c(boolean z) {
        int i = !z ? 1 : 0;
        a(4, "loop", i);
        _setLoopCount(i);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int d() {
        return this.H0;
    }

    public void f(int i) {
        _setStreamSelected(i, true);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public k f() {
        k kVar = new k();
        kVar.f10689a = "ijkplayer";
        String _getVideoCodecInfo = _getVideoCodecInfo();
        if (!TextUtils.isEmpty(_getVideoCodecInfo)) {
            String[] split = _getVideoCodecInfo.split(",");
            if (split.length >= 2) {
                kVar.f10690b = split[0];
                kVar.f10691c = split[1];
            } else if (split.length >= 1) {
                kVar.f10690b = split[0];
                kVar.f10691c = "";
            }
        }
        String _getAudioCodecInfo = _getAudioCodecInfo();
        if (!TextUtils.isEmpty(_getAudioCodecInfo)) {
            String[] split2 = _getAudioCodecInfo.split(",");
            if (split2.length >= 2) {
                kVar.f10692d = split2[0];
                kVar.e = split2[1];
            } else if (split2.length >= 1) {
                kVar.f10692d = split2[0];
                kVar.e = "";
            }
        }
        try {
            kVar.f = i.a(_getMediaMeta());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return kVar;
    }

    public void g(int i) {
        _setPropertyLong(R1, i);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int b() {
        return this.G0;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(SurfaceHolder surfaceHolder) {
        this.B0 = surfaceHolder;
        _setVideoSurface(surfaceHolder != null ? surfaceHolder.getSurface() : null);
        O();
    }

    public void b(float f2) {
        _setPropertyFloat(10003, f2);
    }

    public static String h(int i) {
        return _getColorFormatName(i);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(Surface surface) {
        if (this.E0 && surface != null) {
            tv.danmaku.ijk.media.player.o.a.e(O0, "setScreenOnWhilePlaying(true) is ineffective for Surface");
        }
        this.B0 = null;
        _setVideoSurface(surface);
        O();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(Context context, Uri uri) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        a(context, uri, (Map<String, String>) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007e, code lost:
        if (0 == 0) goto L_0x0087;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0082, code lost:
        if (0 == 0) goto L_0x0087;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0084, code lost:
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0087, code lost:
        android.util.Log.d(tv.danmaku.ijk.media.player.IjkMediaPlayer.O0, "Couldn't open file on client side, trying server side");
        a(r9.toString(), r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0095, code lost:
        return;
     */
    @Override // tv.danmaku.ijk.media.player.d
    @android.annotation.TargetApi(14)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.content.Context r8, android.net.Uri r9, java.util.Map<java.lang.String, java.lang.String> r10) throws java.io.IOException, java.lang.IllegalArgumentException, java.lang.SecurityException, java.lang.IllegalStateException {
        /*
            r7 = this;
            java.lang.String r0 = r9.getScheme()
            java.lang.String r1 = "file"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x0014
            java.lang.String r8 = r9.getPath()
            r7.a(r8)
            return
        L_0x0014:
            java.lang.String r1 = "content"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x003b
            java.lang.String r0 = r9.getAuthority()
            java.lang.String r1 = "settings"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x003b
            int r9 = android.media.RingtoneManager.getDefaultType(r9)
            android.net.Uri r9 = android.media.RingtoneManager.getActualDefaultRingtoneUri(r8, r9)
            if (r9 == 0) goto L_0x0033
            goto L_0x003b
        L_0x0033:
            java.io.FileNotFoundException r8 = new java.io.FileNotFoundException
            java.lang.String r9 = "Failed to resolve default ringtone"
            r8.<init>(r9)
            throw r8
        L_0x003b:
            r0 = 0
            android.content.ContentResolver r8 = r8.getContentResolver()     // Catch: all -> 0x0076, IOException -> 0x007d, SecurityException -> 0x0081
            java.lang.String r1 = "r"
            android.content.res.AssetFileDescriptor r0 = r8.openAssetFileDescriptor(r9, r1)     // Catch: all -> 0x0076, IOException -> 0x007d, SecurityException -> 0x0081
            if (r0 != 0) goto L_0x004e
            if (r0 == 0) goto L_0x004d
            r0.close()
        L_0x004d:
            return
        L_0x004e:
            long r1 = r0.getDeclaredLength()     // Catch: all -> 0x0076, IOException -> 0x007d, SecurityException -> 0x0081
            r3 = 0
            int r8 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r8 >= 0) goto L_0x0060
            java.io.FileDescriptor r8 = r0.getFileDescriptor()     // Catch: all -> 0x0076, IOException -> 0x007d, SecurityException -> 0x0081
            r7.a(r8)     // Catch: all -> 0x0076, IOException -> 0x007d, SecurityException -> 0x0081
            goto L_0x0070
        L_0x0060:
            java.io.FileDescriptor r2 = r0.getFileDescriptor()     // Catch: all -> 0x0076, IOException -> 0x007d, SecurityException -> 0x0081
            long r3 = r0.getStartOffset()     // Catch: all -> 0x0076, IOException -> 0x007d, SecurityException -> 0x0081
            long r5 = r0.getDeclaredLength()     // Catch: all -> 0x0076, IOException -> 0x007d, SecurityException -> 0x0081
            r1 = r7
            r1.a(r2, r3, r5)     // Catch: all -> 0x0076, IOException -> 0x007d, SecurityException -> 0x0081
        L_0x0070:
            if (r0 == 0) goto L_0x0075
            r0.close()
        L_0x0075:
            return
        L_0x0076:
            r8 = move-exception
            if (r0 == 0) goto L_0x007c
            r0.close()
        L_0x007c:
            throw r8
        L_0x007d:
            if (r0 == 0) goto L_0x0087
            goto L_0x0084
        L_0x0081:
            if (r0 == 0) goto L_0x0087
        L_0x0084:
            r0.close()
        L_0x0087:
            java.lang.String r8 = tv.danmaku.ijk.media.player.IjkMediaPlayer.O0
            java.lang.String r0 = "Couldn't open file on client side, trying server side"
            android.util.Log.d(r8, r0)
            java.lang.String r8 = r9.toString()
            r7.a(r8, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tv.danmaku.ijk.media.player.IjkMediaPlayer.a(android.content.Context, android.net.Uri, java.util.Map):void");
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(String str) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.K0 = str;
        _setDataSource(str, null, null);
    }

    public void a(String str, Map<String, String> map) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        if (map != null && !map.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(entry.getKey());
                sb.append(":");
                if (!TextUtils.isEmpty(entry.getValue())) {
                    sb.append(entry.getValue());
                }
                sb.append("\r\n");
                a(1, "headers", sb.toString());
                a(1, "protocol_whitelist", "async,cache,crypto,file,http,https,ijkhttphook,ijkinject,ijklivehook,ijklongurl,ijksegment,ijktcphook,pipe,rtp,tcp,tls,udp,ijkurlhook,data");
            }
        }
        a(str);
    }

    @Override // tv.danmaku.ijk.media.player.d
    @TargetApi(13)
    public void a(FileDescriptor fileDescriptor) throws IOException, IllegalArgumentException, IllegalStateException {
        if (Build.VERSION.SDK_INT < 12) {
            try {
                Field declaredField = fileDescriptor.getClass().getDeclaredField("descriptor");
                declaredField.setAccessible(true);
                _setDataSourceFd(declaredField.getInt(fileDescriptor));
            } catch (IllegalAccessException e2) {
                throw new RuntimeException(e2);
            } catch (NoSuchFieldException e3) {
                throw new RuntimeException(e3);
            }
        } else {
            ParcelFileDescriptor dup = ParcelFileDescriptor.dup(fileDescriptor);
            try {
                _setDataSourceFd(dup.getFd());
            } finally {
                dup.close();
            }
        }
    }

    private void a(FileDescriptor fileDescriptor, long j, long j2) throws IOException, IllegalArgumentException, IllegalStateException {
        a(fileDescriptor);
    }

    @Override // tv.danmaku.ijk.media.player.a, tv.danmaku.ijk.media.player.d
    public void a(tv.danmaku.ijk.media.player.n.d dVar) throws IllegalArgumentException, SecurityException, IllegalStateException {
        _setDataSource(dVar);
    }

    public void a(tv.danmaku.ijk.media.player.n.c cVar) throws IllegalArgumentException, SecurityException, IllegalStateException {
        _setAndroidIOCallback(cVar);
    }

    @Override // tv.danmaku.ijk.media.player.d
    @SuppressLint({"Wakelock"})
    public void a(Context context, int i) {
        boolean z;
        PowerManager.WakeLock wakeLock = this.D0;
        if (wakeLock != null) {
            if (wakeLock.isHeld()) {
                z = true;
                this.D0.release();
            } else {
                z = false;
            }
            this.D0 = null;
        } else {
            z = false;
        }
        this.D0 = ((PowerManager) context.getSystemService("power")).newWakeLock(i | 536870912, IjkMediaPlayer.class.getName());
        this.D0.setReferenceCounted(false);
        if (z) {
            this.D0.acquire();
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a() {
        g(false);
        _reset();
        this.C0.removeCallbacksAndMessages(null);
        this.G0 = 0;
        this.H0 = 0;
    }

    public float a(float f2) {
        return _getPropertyFloat(10003, 0.0f);
    }

    public void a(int i, String str, String str2) {
        _setOption(i, str, str2);
    }

    public void a(int i, String str, long j) {
        _setOption(i, str, j);
    }

    @CalledByNative
    private static void a(Object obj, int i, int i2, int i3, Object obj2) {
        IjkMediaPlayer ijkMediaPlayer;
        if (obj != null && (ijkMediaPlayer = (IjkMediaPlayer) ((WeakReference) obj).get()) != null) {
            if (i == 200 && i2 == 2) {
                ijkMediaPlayer.start();
            }
            c cVar = ijkMediaPlayer.C0;
            if (cVar != null) {
                ijkMediaPlayer.C0.sendMessage(cVar.obtainMessage(i, i2, i3, obj2));
            }
        }
    }

    public void a(d dVar) {
        this.L0 = dVar;
    }

    public void a(f fVar) {
        this.M0 = fVar;
    }

    @CalledByNative
    private static boolean a(Object obj, int i, Bundle bundle) {
        d dVar;
        tv.danmaku.ijk.media.player.o.a.c(O0, "onNativeInvoke %d", Integer.valueOf(i));
        if (obj == null || !(obj instanceof WeakReference)) {
            throw new IllegalStateException("<null weakThiz>.onNativeInvoke()");
        }
        IjkMediaPlayer ijkMediaPlayer = (IjkMediaPlayer) ((WeakReference) obj).get();
        if (ijkMediaPlayer != null) {
            f fVar = ijkMediaPlayer.M0;
            if (fVar != null && fVar.a(i, bundle)) {
                return true;
            }
            if (i != 131079 || (dVar = ijkMediaPlayer.L0) == null) {
                return false;
            }
            int i2 = bundle.getInt(f.k, -1);
            if (i2 >= 0) {
                String a2 = dVar.a(i2);
                if (a2 != null) {
                    bundle.putString("url", a2);
                    return true;
                }
                throw new RuntimeException(new IOException("onNativeInvoke() = <NULL newUrl>"));
            }
            throw new InvalidParameterException("onNativeInvoke(invalid segment index)");
        }
        throw new IllegalStateException("<null weakPlayer>.onNativeInvoke()");
    }

    public void a(e eVar) {
        this.N0 = eVar;
    }

    @CalledByNative
    private static String a(Object obj, String str, int i, int i2) {
        IjkMediaPlayer ijkMediaPlayer;
        if (obj == null || !(obj instanceof WeakReference) || (ijkMediaPlayer = (IjkMediaPlayer) ((WeakReference) obj).get()) == null) {
            return null;
        }
        e eVar = ijkMediaPlayer.N0;
        if (eVar == null) {
            eVar = b.f10663a;
        }
        return eVar.a(ijkMediaPlayer, str, i, i2);
    }
}
