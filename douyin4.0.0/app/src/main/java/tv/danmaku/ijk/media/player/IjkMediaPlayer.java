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
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.annotations.AccessedByNative;
import tv.danmaku.ijk.media.player.annotations.CalledByNative;
import tv.danmaku.ijk.media.player.p359a.IAndroidIO;
import tv.danmaku.ijk.media.player.p359a.IMediaDataSource;
import tv.danmaku.ijk.media.player.p359a.IjkTrackInfo;
import tv.danmaku.ijk.media.player.p360b.DebugLog;

/* loaded from: classes2.dex */
public final class IjkMediaPlayer extends AbstractMediaPlayer {

    /* renamed from: a */
    protected static final int f37704a = 10001;

    /* renamed from: aA */
    public static final int f37705aA = 20300;

    /* renamed from: aB */
    public static final int f37706aB = 20211;

    /* renamed from: aC */
    private static final String f37707aC = "tv.danmaku.ijk.media.player.IjkMediaPlayer";

    /* renamed from: aD */
    private static final int f37708aD = 0;

    /* renamed from: aE */
    private static final int f37709aE = 1;

    /* renamed from: aF */
    private static final int f37710aF = 2;

    /* renamed from: aG */
    private static final int f37711aG = 3;

    /* renamed from: aH */
    private static final int f37712aH = 4;

    /* renamed from: aI */
    private static final int f37713aI = 5;

    /* renamed from: aJ */
    private static final int f37714aJ = 99;

    /* renamed from: aK */
    private static final int f37715aK = 100;

    /* renamed from: aL */
    private static final int f37716aL = 200;

    /* renamed from: ab */
    public static final int f37717ab = 20011;

    /* renamed from: ac */
    public static final int f37718ac = 20003;

    /* renamed from: ad */
    public static final int f37719ad = 20004;

    /* renamed from: ae */
    public static final int f37720ae = 0;

    /* renamed from: af */
    public static final int f37721af = 1;

    /* renamed from: ag */
    public static final int f37722ag = 2;

    /* renamed from: ah */
    public static final int f37723ah = 3;

    /* renamed from: ai */
    public static final int f37724ai = 20005;

    /* renamed from: aj */
    public static final int f37725aj = 20006;

    /* renamed from: ak */
    public static final int f37726ak = 20007;

    /* renamed from: al */
    public static final int f37727al = 20008;

    /* renamed from: am */
    public static final int f37728am = 20009;

    /* renamed from: an */
    public static final int f37729an = 20010;

    /* renamed from: ao */
    public static final int f37730ao = 20201;

    /* renamed from: ap */
    public static final int f37731ap = 20202;

    /* renamed from: aq */
    public static final int f37732aq = 20203;

    /* renamed from: ar */
    public static final int f37733ar = 20204;

    /* renamed from: as */
    public static final int f37734as = 20205;

    /* renamed from: at */
    public static final int f37735at = 20206;

    /* renamed from: au */
    public static final int f37736au = 20207;

    /* renamed from: av */
    public static final int f37737av = 20208;

    /* renamed from: aw */
    public static final int f37738aw = 20209;

    /* renamed from: ax */
    public static final int f37739ax = 20210;

    /* renamed from: ay */
    public static final int f37740ay = 20100;

    /* renamed from: az */
    public static final int f37741az = 20200;

    /* renamed from: b */
    public static final int f37742b = 0;

    /* renamed from: bb */
    private static final IjkLibLoader f37743bb = new IjkLibLoader() { // from class: tv.danmaku.ijk.media.player.IjkMediaPlayer.1
        @Override // tv.danmaku.ijk.media.player.IjkLibLoader
        /* renamed from: a */
        public void mo181a(String str) throws UnsatisfiedLinkError, SecurityException {
            System.loadLibrary(str);
        }
    };

    /* renamed from: bc */
    private static volatile boolean f37744bc = false;

    /* renamed from: bd */
    private static volatile boolean f37745bd = false;

    /* renamed from: c */
    public static final int f37746c = 1;

    /* renamed from: d */
    public static final int f37747d = 2;

    /* renamed from: e */
    public static final int f37748e = 3;

    /* renamed from: f */
    public static final int f37749f = 4;

    /* renamed from: g */
    public static final int f37750g = 5;

    /* renamed from: h */
    public static final int f37751h = 6;

    /* renamed from: i */
    public static final int f37752i = 7;

    /* renamed from: j */
    public static final int f37753j = 8;

    /* renamed from: k */
    public static final int f37754k = 1;

    /* renamed from: l */
    public static final int f37755l = 2;

    /* renamed from: m */
    public static final int f37756m = 3;

    /* renamed from: n */
    public static final int f37757n = 4;

    /* renamed from: o */
    public static final int f37758o = 842094169;

    /* renamed from: p */
    public static final int f37759p = 909203026;

    /* renamed from: q */
    public static final int f37760q = 842225234;

    /* renamed from: r */
    public static final int f37761r = 10001;

    /* renamed from: s */
    public static final int f37762s = 10002;

    /* renamed from: t */
    public static final int f37763t = 10003;

    /* renamed from: u */
    public static final int f37764u = 10007;

    /* renamed from: v */
    public static final int f37765v = 20001;

    /* renamed from: w */
    public static final int f37766w = 20002;
    @AccessedByNative

    /* renamed from: aM */
    private long f37767aM;
    @AccessedByNative

    /* renamed from: aN */
    private long f37768aN;
    @AccessedByNative

    /* renamed from: aO */
    private long f37769aO;
    @AccessedByNative

    /* renamed from: aP */
    private int f37770aP;
    @AccessedByNative

    /* renamed from: aQ */
    private int f37771aQ;

    /* renamed from: aR */
    private SurfaceHolder f37772aR;

    /* renamed from: aS */
    private HandlerC7646b f37773aS;

    /* renamed from: aT */
    private PowerManager.WakeLock f37774aT;

    /* renamed from: aU */
    private boolean f37775aU;

    /* renamed from: aV */
    private boolean f37776aV;

    /* renamed from: aW */
    private int f37777aW;

    /* renamed from: aX */
    private int f37778aX;

    /* renamed from: aY */
    private int f37779aY;

    /* renamed from: aZ */
    private int f37780aZ;

    /* renamed from: ba */
    private String f37781ba;

    /* renamed from: be */
    private AbstractC7647c f37782be;

    /* renamed from: bf */
    private AbstractC7649e f37783bf;

    /* renamed from: bg */
    private AbstractC7648d f37784bg;

    /* renamed from: tv.danmaku.ijk.media.player.IjkMediaPlayer$c */
    /* loaded from: classes2.dex */
    public interface AbstractC7647c {
        /* renamed from: a */
        String m234a(int i);
    }

    /* renamed from: tv.danmaku.ijk.media.player.IjkMediaPlayer$d */
    /* loaded from: classes2.dex */
    public interface AbstractC7648d {
        /* renamed from: a */
        String mo233a(IMediaPlayer dVar, String str, int i, int i2);
    }

    /* renamed from: tv.danmaku.ijk.media.player.IjkMediaPlayer$e */
    /* loaded from: classes2.dex */
    public interface AbstractC7649e {

        /* renamed from: b */
        public static final int f37787b = 131073;

        /* renamed from: c */
        public static final int f37788c = 131074;

        /* renamed from: d */
        public static final int f37789d = 131075;

        /* renamed from: e */
        public static final int f37790e = 131077;

        /* renamed from: f */
        public static final int f37791f = 131079;

        /* renamed from: g */
        public static final int f37792g = 1;

        /* renamed from: h */
        public static final int f37793h = 2;

        /* renamed from: i */
        public static final int f37794i = 3;

        /* renamed from: j */
        public static final int f37795j = 4;

        /* renamed from: k */
        public static final String f37796k = "url";

        /* renamed from: l */
        public static final String f37797l = "segment_index";

        /* renamed from: m */
        public static final String f37798m = "retry_counter";

        /* renamed from: n */
        public static final String f37799n = "error";

        /* renamed from: o */
        public static final String f37800o = "family";

        /* renamed from: p */
        public static final String f37801p = "ip";

        /* renamed from: q */
        public static final String f37802q = "port";

        /* renamed from: r */
        public static final String f37803r = "fd";

        /* renamed from: s */
        public static final String f37804s = "offset";

        /* renamed from: t */
        public static final String f37805t = "http_code";

        /* renamed from: u */
        public static final String f37806u = "file_size";

        /* renamed from: a */
        boolean mo232a(int i, Bundle bundle);
    }

    private native String _getAudioCodecInfo();

    private static native String _getColorFormatName(int i);

    private native int _getLoopCount();

    private native Bundle _getMediaMeta();

    private native float _getPropertyFloat(int i, float f);

    private native long _getPropertyLong(int i, long j);

    private native String _getVideoCodecInfo();

    private native void _pause() throws IllegalStateException;

    private native void _release();

    private native void _reset();

    private native void _setAndroidIOCallback(IAndroidIO cVar) throws IllegalArgumentException, SecurityException, IllegalStateException;

    private native void _setDataSource(String str, String[] strArr, String[] strArr2) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException;

    private native void _setDataSource(IMediaDataSource dVar) throws IllegalArgumentException, SecurityException, IllegalStateException;

    private native void _setDataSourceFd(int i) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException;

    private native void _setFrameAtTime(String str, long j, long j2, int i, int i2) throws IllegalArgumentException, IllegalStateException;

    private native void _setLoopCount(int i);

    private native void _setOption(int i, String str, long j);

    private native void _setOption(int i, String str, String str2);

    private native void _setPropertyFloat(int i, float f);

    private native void _setPropertyLong(int i, long j);

    private native void _setStreamSelected(int i, boolean z);

    private native void _setVideoSurface(Surface surface);

    private native void _start() throws IllegalStateException;

    private native void _stop() throws IllegalStateException;

    private native void native_finalize();

    private static native void native_init();

    private native void native_message_loop(Object obj);

    public static native void native_profileBegin(String str);

    public static native void native_profileEnd();

    public static native void native_setLogLevel(int i);

    private native void native_setup(Object obj);

    public native void _prepareAsync() throws IllegalStateException;

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo136c(int i) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: e */
    public void mo131e(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: f */
    public void mo129f(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public native int getAudioSessionId();

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public native long getCurrentPosition();

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public native long getDuration();

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public native boolean isPlaying();

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: o */
    public boolean mo121o() {
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public native void seekTo(long j) throws IllegalStateException;

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public native void setVolume(float f, float f2);

    /* renamed from: a */
    public static void m258a(IjkLibLoader gVar) {
        synchronized (IjkMediaPlayer.class) {
            if (!f37744bc) {
                if (gVar == null) {
                    gVar = f37743bb;
                }
                gVar.mo181a("ijkffmpeg");
                gVar.mo181a("ijksdl");
                gVar.mo181a("ijkplayer");
                f37744bc = true;
            }
        }
    }

    /* renamed from: T */
    private static void m277T() {
        synchronized (IjkMediaPlayer.class) {
            if (!f37745bd) {
                native_init();
                f37745bd = true;
            }
        }
    }

    public IjkMediaPlayer() {
        this(f37743bb);
    }

    public IjkMediaPlayer(IjkLibLoader gVar) {
        this.f37774aT = null;
        m252b(gVar);
    }

    /* renamed from: b */
    private void m252b(IjkLibLoader gVar) {
        m258a(gVar);
        m277T();
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            this.f37773aS = new HandlerC7646b(this, myLooper);
        } else {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                this.f37773aS = new HandlerC7646b(this, mainLooper);
            } else {
                this.f37773aS = null;
            }
        }
        native_setup(new WeakReference(this));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo108a(SurfaceHolder surfaceHolder) {
        this.f37772aR = surfaceHolder;
        _setVideoSurface(surfaceHolder != null ? surfaceHolder.getSurface() : null);
        m276U();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo109a(Surface surface) {
        if (this.f37775aU && surface != null) {
            DebugLog.m191c(f37707aC, "setScreenOnWhilePlaying(true) is ineffective for Surface");
        }
        this.f37772aR = null;
        _setVideoSurface(surface);
        m276U();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo151a(Context context, Uri uri) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        mo150a(context, uri, (Map<String, String>) null);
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
        android.util.Log.d(tv.danmaku.ijk.media.player.IjkMediaPlayer.f37707aC, "Couldn't open file on client side, trying server side");
        m266a(r9.toString(), r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0095, code lost:
        return;
     */
    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    @android.annotation.TargetApi(14)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo150a(android.content.Context r8, android.net.Uri r9, java.util.Map<java.lang.String, java.lang.String> r10) throws java.io.IOException, java.lang.IllegalArgumentException, java.lang.SecurityException, java.lang.IllegalStateException {
        /*
            r7 = this;
            java.lang.String r0 = r9.getScheme()
            java.lang.String r1 = "file"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x0014
            java.lang.String r8 = r9.getPath()
            r7.mo148a(r8)
            return
        L_0x0014:
            java.lang.String r1 = "content"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x003b
            java.lang.String r0 = "settings"
            java.lang.String r1 = r9.getAuthority()
            boolean r0 = r0.equals(r1)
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
            r7.mo149a(r8)     // Catch: all -> 0x0076, IOException -> 0x007d, SecurityException -> 0x0081
            goto L_0x0070
        L_0x0060:
            java.io.FileDescriptor r2 = r0.getFileDescriptor()     // Catch: all -> 0x0076, IOException -> 0x007d, SecurityException -> 0x0081
            long r3 = r0.getStartOffset()     // Catch: all -> 0x0076, IOException -> 0x007d, SecurityException -> 0x0081
            long r5 = r0.getDeclaredLength()     // Catch: all -> 0x0076, IOException -> 0x007d, SecurityException -> 0x0081
            r1 = r7
            r1.m270a(r2, r3, r5)     // Catch: all -> 0x0076, IOException -> 0x007d, SecurityException -> 0x0081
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
            java.lang.String r8 = tv.danmaku.ijk.media.player.IjkMediaPlayer.f37707aC
            java.lang.String r0 = "Couldn't open file on client side, trying server side"
            android.util.Log.d(r8, r0)
            java.lang.String r8 = r9.toString()
            r7.m266a(r8, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tv.danmaku.ijk.media.player.IjkMediaPlayer.mo150a(android.content.Context, android.net.Uri, java.util.Map):void");
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo148a(String str) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.f37781ba = str;
        _setDataSource(str, null, null);
    }

    /* renamed from: a */
    public void m266a(String str, Map<String, String> map) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        if (map != null && !map.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(entry.getKey());
                sb.append(":");
                if (!TextUtils.isEmpty(entry.getValue())) {
                    sb.append(entry.getValue());
                }
                sb.append("\r\n");
                m271a(1, "headers", sb.toString());
                m271a(1, "protocol_whitelist", "async,cache,crypto,file,http,https,ijkhttphook,ijkinject,ijklivehook,ijklongurl,ijksegment,ijktcphook,pipe,rtp,tcp,tls,udp,ijkurlhook,data");
            }
        }
        mo148a(str);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    @TargetApi(13)
    /* renamed from: a */
    public void mo149a(FileDescriptor fileDescriptor) throws IOException, IllegalArgumentException, IllegalStateException {
        if (Build.VERSION.SDK_INT < 12) {
            try {
                Field declaredField = fileDescriptor.getClass().getDeclaredField("descriptor");
                declaredField.setAccessible(true);
                _setDataSourceFd(declaredField.getInt(fileDescriptor));
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (NoSuchFieldException e2) {
                throw new RuntimeException(e2);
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

    /* renamed from: a */
    private void m270a(FileDescriptor fileDescriptor, long j, long j2) throws IOException, IllegalArgumentException, IllegalStateException {
        mo149a(fileDescriptor);
    }

    @Override // tv.danmaku.ijk.media.player.AbstractMediaPlayer, tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo147a(IMediaDataSource dVar) throws IllegalArgumentException, SecurityException, IllegalStateException {
        _setDataSource(dVar);
    }

    /* renamed from: a */
    public void m259a(IAndroidIO cVar) throws IllegalArgumentException, SecurityException, IllegalStateException {
        _setAndroidIOCallback(cVar);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: b */
    public String mo138b() {
        return this.f37781ba;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo137c() throws IllegalStateException {
        _prepareAsync();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: d */
    public void mo134d() throws IllegalStateException {
        m257a(true);
        _start();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: e */
    public void mo132e() throws IllegalStateException {
        m257a(false);
        _stop();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: f */
    public void mo130f() throws IllegalStateException {
        m257a(false);
        _pause();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    @SuppressLint({"Wakelock"})
    /* renamed from: a */
    public void mo152a(Context context, int i) {
        boolean z;
        PowerManager.WakeLock wakeLock = this.f37774aT;
        if (wakeLock != null) {
            if (wakeLock.isHeld()) {
                z = true;
                this.f37774aT.release();
            } else {
                z = false;
            }
            this.f37774aT = null;
        } else {
            z = false;
        }
        this.f37774aT = ((PowerManager) context.getSystemService("power")).newWakeLock(i | 536870912, IjkMediaPlayer.class.getName());
        this.f37774aT.setReferenceCounted(false);
        if (z) {
            this.f37774aT.acquire();
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo135c(boolean z) {
        if (this.f37775aU != z) {
            if (z && this.f37772aR == null) {
                DebugLog.m191c(f37707aC, "setScreenOnWhilePlaying(true) is ineffective without a SurfaceHolder");
            }
            this.f37775aU = z;
            m276U();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"Wakelock"})
    /* renamed from: a */
    public void m257a(boolean z) {
        PowerManager.WakeLock wakeLock = this.f37774aT;
        if (wakeLock != null) {
            if (z && !wakeLock.isHeld()) {
                this.f37774aT.acquire();
            } else if (!z && this.f37774aT.isHeld()) {
                this.f37774aT.release();
            }
        }
        this.f37776aV = z;
        m276U();
    }

    /* renamed from: U */
    private void m276U() {
        SurfaceHolder surfaceHolder = this.f37772aR;
        if (surfaceHolder != null) {
            surfaceHolder.setKeepScreenOn(this.f37775aU && this.f37776aV);
        }
    }

    /* renamed from: a */
    public IjkTrackInfo[] mo120y() {
        IjkMediaMeta a;
        Bundle Q = m280Q();
        if (Q == null || (a = IjkMediaMeta.m173a(Q)) == null || a.f38016aY == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<IjkMediaMeta.C7672a> it = a.f38016aY.iterator();
        while (it.hasNext()) {
            IjkMediaMeta.C7672a next = it.next();
            IjkTrackInfo hVar = new IjkTrackInfo(next);
            if (next.f38021c.equalsIgnoreCase("video")) {
                hVar.m207a(1);
            } else if (next.f38021c.equalsIgnoreCase("audio")) {
                hVar.m207a(2);
            } else if (next.f38021c.equalsIgnoreCase("timedtext")) {
                hVar.m207a(3);
            }
            arrayList.add(hVar);
        }
        return (IjkTrackInfo[]) arrayList.toArray(new IjkTrackInfo[arrayList.size()]);
    }

    /* renamed from: a */
    public int m273a(int i) {
        switch (i) {
            case 1:
                return (int) _getPropertyLong(f37765v, -1L);
            case 2:
                return (int) _getPropertyLong(f37766w, -1L);
            case 3:
                return (int) _getPropertyLong(f37717ab, -1L);
            default:
                return -1;
        }
    }

    /* renamed from: b */
    public void m255b(int i) {
        _setStreamSelected(i, true);
    }

    /* renamed from: e */
    public void m247e(int i) {
        _setStreamSelected(i, false);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: h */
    public int mo127h() {
        return this.f37777aW;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: i */
    public int mo126i() {
        return this.f37778aX;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: j */
    public int mo125j() {
        return this.f37779aY;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: k */
    public int mo124k() {
        return this.f37780aZ;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: p */
    public void mo105p() {
        m257a(false);
        m276U();
        mo223z();
        _release();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: l */
    public void mo106l() {
        m257a(false);
        _reset();
        this.f37773aS.removeCallbacksAndMessages(null);
        this.f37777aW = 0;
        this.f37778aX = 0;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: d */
    public void mo133d(boolean z) {
        int i = !z ? 1 : 0;
        m272a(4, "loop", i);
        _setLoopCount(i);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: m */
    public boolean mo123m() {
        return _getLoopCount() != 1;
    }

    /* renamed from: a */
    public void m274a(float f) {
        _setPropertyFloat(10003, f);
    }

    /* renamed from: b */
    public float m256b(float f) {
        return _getPropertyFloat(10003, 0.0f);
    }

    /* renamed from: g */
    public int m244g() {
        return (int) _getPropertyLong(f37718ac, 0L);
    }

    /* renamed from: q */
    public float m242q() {
        return _getPropertyFloat(10002, 0.0f);
    }

    /* renamed from: r */
    public float m241r() {
        return _getPropertyFloat(10001, 0.0f);
    }

    /* renamed from: s */
    public long m240s() {
        return _getPropertyLong(f37724ai, 0L);
    }

    /* renamed from: t */
    public long m239t() {
        return _getPropertyLong(f37725aj, 0L);
    }

    /* renamed from: u */
    public long m238u() {
        return _getPropertyLong(f37726ak, 0L);
    }

    /* renamed from: v */
    public long m237v() {
        return _getPropertyLong(f37727al, 0L);
    }

    /* renamed from: w */
    public long m236w() {
        return _getPropertyLong(f37728am, 0L);
    }

    /* renamed from: x */
    public long m235x() {
        return _getPropertyLong(f37729an, 0L);
    }

    /* renamed from: D */
    public long m293D() {
        return _getPropertyLong(f37730ao, 0L);
    }

    /* renamed from: E */
    public long m292E() {
        return _getPropertyLong(f37731ap, 0L);
    }

    /* renamed from: F */
    public long m291F() {
        return _getPropertyLong(f37732aq, 0L);
    }

    /* renamed from: G */
    public long m290G() {
        return _getPropertyLong(f37733ar, 0L);
    }

    /* renamed from: H */
    public long m289H() {
        return _getPropertyLong(f37734as, 0L);
    }

    /* renamed from: I */
    public long m288I() {
        return _getPropertyLong(f37735at, 0L);
    }

    /* renamed from: J */
    public long m287J() {
        return _getPropertyLong(f37736au, 0L);
    }

    /* renamed from: K */
    public long m286K() {
        return _getPropertyLong(f37737av, 0L);
    }

    /* renamed from: L */
    public long m285L() {
        return _getPropertyLong(f37738aw, 0L);
    }

    /* renamed from: M */
    public long m284M() {
        return _getPropertyLong(f37740ay, 0L);
    }

    /* renamed from: N */
    public long m283N() {
        return _getPropertyLong(f37741az, 0L);
    }

    /* renamed from: O */
    public long m282O() {
        return _getPropertyLong(f37705aA, 0L);
    }

    /* renamed from: P */
    public float m281P() {
        return _getPropertyFloat(10007, 0.0f);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: n */
    public MediaInfo mo122n() {
        MediaInfo kVar = new MediaInfo();
        kVar.f38039a = "ijkplayer";
        String _getVideoCodecInfo = _getVideoCodecInfo();
        if (!TextUtils.isEmpty(_getVideoCodecInfo)) {
            String[] split = _getVideoCodecInfo.split(",");
            if (split.length >= 2) {
                kVar.f38040b = split[0];
                kVar.f38041c = split[1];
            } else if (split.length >= 1) {
                kVar.f38040b = split[0];
                kVar.f38041c = "";
            }
        }
        String _getAudioCodecInfo = _getAudioCodecInfo();
        if (!TextUtils.isEmpty(_getAudioCodecInfo)) {
            String[] split2 = _getAudioCodecInfo.split(",");
            if (split2.length >= 2) {
                kVar.f38042d = split2[0];
                kVar.f38043e = split2[1];
            } else if (split2.length >= 1) {
                kVar.f38042d = split2[0];
                kVar.f38043e = "";
            }
        }
        try {
            kVar.f38044f = IjkMediaMeta.m173a(_getMediaMeta());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return kVar;
    }

    /* renamed from: a */
    public void m271a(int i, String str, String str2) {
        _setOption(i, str, str2);
    }

    /* renamed from: a */
    public void m272a(int i, String str, long j) {
        _setOption(i, str, j);
    }

    /* renamed from: Q */
    public Bundle m280Q() {
        return _getMediaMeta();
    }

    /* renamed from: f */
    public static String m245f(int i) {
        return _getColorFormatName(i);
    }

    protected void finalize() throws Throwable {
        super.finalize();
        native_finalize();
    }

    /* renamed from: R */
    public void m279R() {
        _setPropertyLong(f37706aB, 1L);
    }

    /* renamed from: g */
    public void m243g(int i) {
        _setPropertyLong(f37739ax, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tv.danmaku.ijk.media.player.IjkMediaPlayer$b */
    /* loaded from: classes2.dex */
    public static class HandlerC7646b extends Handler {

        /* renamed from: a */
        private final WeakReference<IjkMediaPlayer> f37786a;

        public HandlerC7646b(IjkMediaPlayer ijkMediaPlayer, Looper looper) {
            super(looper);
            this.f37786a = new WeakReference<>(ijkMediaPlayer);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            IjkMediaPlayer ijkMediaPlayer = this.f37786a.get();
            if (ijkMediaPlayer != null) {
                long j = 0;
                if (ijkMediaPlayer.f37767aM != 0) {
                    int i = message.what;
                    if (i == 200) {
                        if (message.arg1 == 3) {
                            DebugLog.m195b(IjkMediaPlayer.f37707aC, "Info: MEDIA_INFO_VIDEO_RENDERING_START\n");
                        }
                        ijkMediaPlayer.m225b(message.arg1, message.arg2);
                        return;
                    } else if (i != 10001) {
                        switch (i) {
                            case 0:
                                return;
                            case 1:
                                ijkMediaPlayer.m231A();
                                return;
                            case 2:
                                ijkMediaPlayer.m257a(false);
                                ijkMediaPlayer.m230B();
                                return;
                            case 3:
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
                                ijkMediaPlayer.m224d((int) j);
                                return;
                            case 4:
                                ijkMediaPlayer.m229C();
                                return;
                            case 5:
                                ijkMediaPlayer.f37777aW = message.arg1;
                                ijkMediaPlayer.f37778aX = message.arg2;
                                ijkMediaPlayer.m227a(ijkMediaPlayer.f37777aW, ijkMediaPlayer.f37778aX, ijkMediaPlayer.f37779aY, ijkMediaPlayer.f37780aZ);
                                return;
                            default:
                                switch (i) {
                                    case 99:
                                        if (message.obj == null) {
                                            ijkMediaPlayer.m226a((IjkTimedText) null);
                                            return;
                                        } else {
                                            ijkMediaPlayer.m226a(new IjkTimedText(new Rect(0, 0, 1, 1), (String) message.obj));
                                            return;
                                        }
                                    case 100:
                                        DebugLog.m199a(IjkMediaPlayer.f37707aC, "Error (" + message.arg1 + "," + message.arg2 + ")");
                                        if (!ijkMediaPlayer.m228a(message.arg1, message.arg2)) {
                                            ijkMediaPlayer.m230B();
                                        }
                                        ijkMediaPlayer.m257a(false);
                                        return;
                                    default:
                                        DebugLog.m199a(IjkMediaPlayer.f37707aC, "Unknown message type " + message.what);
                                        return;
                                }
                        }
                    } else {
                        ijkMediaPlayer.f37779aY = message.arg1;
                        ijkMediaPlayer.f37780aZ = message.arg2;
                        ijkMediaPlayer.m227a(ijkMediaPlayer.f37777aW, ijkMediaPlayer.f37778aX, ijkMediaPlayer.f37779aY, ijkMediaPlayer.f37780aZ);
                        return;
                    }
                }
            }
            DebugLog.m191c(IjkMediaPlayer.f37707aC, "IjkMediaPlayer went away with unhandled events");
        }
    }

    @CalledByNative
    /* renamed from: a */
    private static void m269a(Object obj, int i, int i2, int i3, Object obj2) {
        IjkMediaPlayer ijkMediaPlayer;
        if (obj != null && (ijkMediaPlayer = (IjkMediaPlayer) ((WeakReference) obj).get()) != null) {
            if (i == 200 && i2 == 2) {
                ijkMediaPlayer.mo134d();
            }
            HandlerC7646b bVar = ijkMediaPlayer.f37773aS;
            if (bVar != null) {
                ijkMediaPlayer.f37773aS.sendMessage(bVar.obtainMessage(i, i2, i3, obj2));
            }
        }
    }

    /* renamed from: a */
    public void m265a(AbstractC7647c cVar) {
        this.f37782be = cVar;
    }

    /* renamed from: a */
    public void m263a(AbstractC7649e eVar) {
        this.f37783bf = eVar;
    }

    @CalledByNative
    /* renamed from: a */
    private static boolean m268a(Object obj, int i, Bundle bundle) {
        AbstractC7647c cVar;
        DebugLog.m193b(f37707aC, "onNativeInvoke %d", Integer.valueOf(i));
        if (obj == null || !(obj instanceof WeakReference)) {
            throw new IllegalStateException("<null weakThiz>.onNativeInvoke()");
        }
        IjkMediaPlayer ijkMediaPlayer = (IjkMediaPlayer) ((WeakReference) obj).get();
        if (ijkMediaPlayer != null) {
            AbstractC7649e eVar = ijkMediaPlayer.f37783bf;
            if (eVar != null && eVar.mo232a(i, bundle)) {
                return true;
            }
            if (i != 131079 || (cVar = ijkMediaPlayer.f37782be) == null) {
                return false;
            }
            int i2 = bundle.getInt(AbstractC7649e.f37797l, -1);
            if (i2 >= 0) {
                String a = cVar.m234a(i2);
                if (a != null) {
                    bundle.putString("url", a);
                    return true;
                }
                throw new RuntimeException(new IOException("onNativeInvoke() = <NULL newUrl>"));
            }
            throw new InvalidParameterException("onNativeInvoke(invalid segment index)");
        }
        throw new IllegalStateException("<null weakPlayer>.onNativeInvoke()");
    }

    /* renamed from: a */
    public void m264a(AbstractC7648d dVar) {
        this.f37784bg = dVar;
    }

    @Override // tv.danmaku.ijk.media.player.AbstractMediaPlayer
    /* renamed from: z */
    public void mo223z() {
        super.mo223z();
        this.f37784bg = null;
    }

    @CalledByNative
    /* renamed from: a */
    private static String m267a(Object obj, String str, int i, int i2) {
        IjkMediaPlayer ijkMediaPlayer;
        if (obj == null || !(obj instanceof WeakReference) || (ijkMediaPlayer = (IjkMediaPlayer) ((WeakReference) obj).get()) == null) {
            return null;
        }
        AbstractC7648d dVar = ijkMediaPlayer.f37784bg;
        if (dVar == null) {
            dVar = C7645a.f37785a;
        }
        return dVar.mo233a(ijkMediaPlayer, str, i, i2);
    }

    /* renamed from: tv.danmaku.ijk.media.player.IjkMediaPlayer$a */
    /* loaded from: classes2.dex */
    public static class C7645a implements AbstractC7648d {

        /* renamed from: a */
        public static final C7645a f37785a = new C7645a();

        @Override // tv.danmaku.ijk.media.player.IjkMediaPlayer.AbstractC7648d
        @TargetApi(16)
        /* renamed from: a */
        public String mo233a(IMediaPlayer dVar, String str, int i, int i2) {
            String[] supportedTypes;
            IjkMediaCodecInfo a;
            if (Build.VERSION.SDK_INT < 16 || TextUtils.isEmpty(str)) {
                return null;
            }
            int i3 = 2;
            Log.i(IjkMediaPlayer.f37707aC, String.format(Locale.US, "onSelectCodec: mime=%s, profile=%d, level=%d", str, Integer.valueOf(i), Integer.valueOf(i2)));
            ArrayList arrayList = new ArrayList();
            int codecCount = MediaCodecList.getCodecCount();
            int i4 = 0;
            while (i4 < codecCount) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i4);
                Log.d(IjkMediaPlayer.f37707aC, String.format(Locale.US, "  found codec: %s", codecInfoAt.getName()));
                if (!codecInfoAt.isEncoder() && (supportedTypes = codecInfoAt.getSupportedTypes()) != null) {
                    int length = supportedTypes.length;
                    int i5 = 0;
                    while (i5 < length) {
                        String str2 = supportedTypes[i5];
                        if (!TextUtils.isEmpty(str2)) {
                            Log.d(IjkMediaPlayer.f37707aC, String.format(Locale.US, "    mime: %s", str2));
                            if (str2.equalsIgnoreCase(str) && (a = IjkMediaCodecInfo.m177a(codecInfoAt, str)) != null) {
                                arrayList.add(a);
                                String str3 = IjkMediaPlayer.f37707aC;
                                Locale locale = Locale.US;
                                Object[] objArr = new Object[i3];
                                objArr[0] = codecInfoAt.getName();
                                objArr[1] = Integer.valueOf(a.f37912j);
                                Log.i(str3, String.format(locale, "candidate codec: %s rank=%d", objArr));
                                a.m176a(str);
                            }
                        }
                        i5++;
                        i3 = 2;
                    }
                }
                i4++;
                i3 = 2;
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            IjkMediaCodecInfo hVar = (IjkMediaCodecInfo) arrayList.get(0);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                IjkMediaCodecInfo hVar2 = (IjkMediaCodecInfo) it.next();
                if (hVar2.f37912j > hVar.f37912j) {
                    hVar = hVar2;
                }
            }
            if (hVar.f37912j < 600) {
                Log.w(IjkMediaPlayer.f37707aC, String.format(Locale.US, "unaccetable codec: %s", hVar.f37911i.getName()));
                return null;
            }
            Log.i(IjkMediaPlayer.f37707aC, String.format(Locale.US, "selected codec: %s rank=%d", hVar.f37911i.getName(), Integer.valueOf(hVar.f37912j)));
            return hVar.f37911i.getName();
        }
    }
}
