package com.qiniu.qplayer.mediaEngine;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.p416ut.device.AidConstants;
import com.pili.pldroid.player.AVOptions;
import com.pili.pldroid.player.PLMediaPlayer;
import com.pili.pldroid.player.PLOnAudioFrameListener;
import com.pili.pldroid.player.PLOnBufferingUpdateListener;
import com.pili.pldroid.player.PLOnCompletionListener;
import com.pili.pldroid.player.PLOnErrorListener;
import com.pili.pldroid.player.PLOnImageCapturedListener;
import com.pili.pldroid.player.PLOnInfoListener;
import com.pili.pldroid.player.PLOnPreparedListener;
import com.pili.pldroid.player.PLOnSeekCompleteListener;
import com.pili.pldroid.player.PLOnVideoFrameListener;
import com.pili.pldroid.player.PLOnVideoSizeChangedListener;
import com.pili.pldroid.player.PlayerState;
import com.pili.pldroid.player.ResponseInfo;
import com.pili.pldroid.player.common.Logger;
import com.pili.pldroid.player.common.Util;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.ImCustomMessage;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class MediaPlayer {

    /* renamed from: K */
    private static ResponseInfo f17388K;

    /* renamed from: J */
    private JSONObject f17398J;

    /* renamed from: M */
    private PLOnPreparedListener f17400M;

    /* renamed from: N */
    private PLOnInfoListener f17401N;

    /* renamed from: O */
    private PLOnCompletionListener f17402O;

    /* renamed from: P */
    private PLOnErrorListener f17403P;

    /* renamed from: Q */
    private PLOnBufferingUpdateListener f17404Q;

    /* renamed from: R */
    private PLOnSeekCompleteListener f17405R;

    /* renamed from: S */
    private PLOnVideoSizeChangedListener f17406S;

    /* renamed from: T */
    private PLOnVideoFrameListener f17407T;

    /* renamed from: U */
    private PLOnAudioFrameListener f17408U;

    /* renamed from: V */
    private PLOnImageCapturedListener f17409V;

    /* renamed from: W */
    private Queue<C3760b> f17410W;

    /* renamed from: X */
    private C3760b f17411X;

    /* renamed from: a */
    private Context f17414a;

    /* renamed from: d */
    private String f17417d;

    /* renamed from: e */
    private C3759a f17418e;

    /* renamed from: f */
    private String f17419f;

    /* renamed from: g */
    private boolean f17420g;

    /* renamed from: x */
    private int f17437x;

    /* renamed from: y */
    private int f17438y;

    /* renamed from: b */
    private long f17415b = 0;

    /* renamed from: c */
    private boolean f17416c = false;

    /* renamed from: h */
    private boolean f17421h = false;

    /* renamed from: i */
    private long f17422i = -1;

    /* renamed from: j */
    private PlayerState f17423j = PlayerState.DESTROYED;

    /* renamed from: k */
    private long f17424k = -1;

    /* renamed from: l */
    private boolean f17425l = false;

    /* renamed from: m */
    private boolean f17426m = false;

    /* renamed from: n */
    private int f17427n = -1;

    /* renamed from: o */
    private int f17428o = -1;

    /* renamed from: p */
    private int f17429p = 0;

    /* renamed from: q */
    private int f17430q = 0;

    /* renamed from: r */
    private int f17431r = 0;

    /* renamed from: s */
    private int f17432s = 0;

    /* renamed from: t */
    private int f17433t = 0;

    /* renamed from: u */
    private int f17434u = 0;

    /* renamed from: v */
    private int f17435v = 0;

    /* renamed from: w */
    private int f17436w = 0;

    /* renamed from: z */
    private BigInteger f17439z = new BigInteger("0");

    /* renamed from: A */
    private boolean f17389A = false;

    /* renamed from: B */
    private boolean f17390B = false;

    /* renamed from: C */
    private boolean f17391C = false;

    /* renamed from: D */
    private boolean f17392D = false;

    /* renamed from: E */
    private boolean f17393E = false;

    /* renamed from: F */
    private boolean f17394F = false;

    /* renamed from: G */
    private boolean f17395G = true;

    /* renamed from: H */
    private boolean f17396H = false;

    /* renamed from: I */
    private String f17397I = null;

    /* renamed from: L */
    private PowerManager.WakeLock f17399L = null;

    /* renamed from: Y */
    private boolean f17412Y = false;

    /* renamed from: Z */
    private BroadcastReceiver f17413Z = new BroadcastReceiver() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.9
        @Override // android.content.BroadcastReceiver
        @TargetApi(11)
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                String stringExtra = intent.getStringExtra("extraInfo");
                if (stringExtra != null && !stringExtra.equals(MediaPlayer.this.f17397I)) {
                    Logger.m6763a("QPlayer", "onNetworkChanged !");
                    MediaPlayer.this.m6707A();
                    MediaPlayer.this.m6671b(NTLMConstants.FLAG_NEGOTIATE_128_BIT_ENCRYPTION, 0);
                }
                MediaPlayer.this.f17397I = stringExtra;
            }
        }
    };

    private native long nativeGetDuration(long j);

    private native int nativeGetParam(long j, int i, int i2, Object obj);

    private native long nativeGetPos(long j);

    private native long nativeInit(Object obj, String str, int i);

    private native int nativeOpen(long j, String str, int i);

    private native int nativePause(long j);

    private native int nativePlay(long j);

    private native int nativeSetParam(long j, int i, int i2, Object obj);

    private native int nativeSetPos(long j, long j2);

    private native int nativeSetView(long j, Object obj);

    private native int nativeStop(long j);

    private native int nativeUninit(long j);

    static {
        System.loadLibrary("QPlayer");
    }

    public MediaPlayer(Context context, AVOptions aVOptions) {
        this.f17420g = false;
        if (aVOptions != null && aVOptions.containsKey(AVOptions.KEY_MEDIACODEC)) {
            int integer = aVOptions.getInteger(AVOptions.KEY_MEDIACODEC);
            if (integer == 2 || integer == 1) {
                this.f17420g = true;
            }
            Logger.m6763a("QPlayer", "setAVOptions Hardware Decode: " + this.f17420g);
        }
        m6696a(context);
        m6692a(aVOptions);
        BroadcastReceiver broadcastReceiver = this.f17413Z;
        if (broadcastReceiver != null) {
            context.registerReceiver(broadcastReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
        this.f17410W = new ArrayDeque();
    }

    /* renamed from: a */
    public void m6704a() {
        if (this.f17423j == PlayerState.DESTROYED) {
            m6666c(PLOnErrorListener.ERROR_CODE_PLAYER_DESTROYED);
            return;
        }
        Logger.m6763a("QPlayer", "release + State: " + this.f17423j);
        synchronized (this) {
            if (!(this.f17414a == null || this.f17413Z == null)) {
                this.f17414a.unregisterReceiver(this.f17413Z);
                this.f17413Z = null;
                this.f17414a = null;
            }
            if (nativeUninit(this.f17415b) == 0) {
                m6680a(this, 30009, 0);
                this.f17423j = PlayerState.DESTROYED;
            }
            if (this.f17418e != null) {
                this.f17418e.m6636a();
                this.f17418e = null;
            }
            this.f17410W.clear();
            this.f17411X = null;
            this.f17412Y = false;
            if (this.f17400M != null) {
                this.f17400M = null;
            }
            if (this.f17401N != null) {
                this.f17401N = null;
            }
            if (this.f17402O != null) {
                this.f17402O = null;
            }
            if (this.f17403P != null) {
                this.f17403P = null;
            }
            if (this.f17404Q != null) {
                this.f17404Q = null;
            }
            if (this.f17406S != null) {
                this.f17406S = null;
            }
            if (this.f17405R != null) {
                this.f17405R = null;
            }
            if (this.f17407T != null) {
                this.f17407T = null;
            }
            if (this.f17408U != null) {
                this.f17408U = null;
            }
            if (this.f17409V != null) {
                this.f17409V = null;
            }
        }
        Logger.m6763a("QPlayer", "release -");
    }

    /* renamed from: a */
    public void m6677a(final String str, final Map<String, String> map) {
        this.f17410W.clear();
        if (this.f17423j == PlayerState.DESTROYED) {
            m6666c(PLOnErrorListener.ERROR_CODE_PLAYER_DESTROYED);
        } else if (m6660d("setDataSource")) {
            this.f17410W.add(new C3760b(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.1
                @Override // java.lang.Runnable
                public void run() {
                    MediaPlayer.this.m6677a(str, map);
                }
            }, "setDataSource"));
            Logger.m6763a("QPlayer", "setDataSource *");
        } else {
            if (map != null) {
                StringBuilder sb = new StringBuilder();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    sb.append(entry.getKey());
                    sb.append(": ");
                    sb.append(entry.getValue());
                    sb.append("\r\n");
                }
                m6698a(285213189, sb.toString());
            }
            this.f17426m = false;
            this.f17419f = str;
            Logger.m6763a("QPlayer", "setDataSource: " + this.f17419f + " State: " + this.f17423j);
        }
    }

    /* renamed from: a */
    public void m6694a(final Surface surface) {
        if (this.f17423j == PlayerState.DESTROYED) {
            m6666c(PLOnErrorListener.ERROR_CODE_PLAYER_DESTROYED);
        } else if (m6660d("setSurface")) {
            this.f17410W.add(new C3760b(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.3
                @Override // java.lang.Runnable
                public void run() {
                    MediaPlayer.this.m6694a(surface);
                }
            }, "setSurface"));
            Logger.m6763a("QPlayer", "setSurface *");
        } else {
            Logger.m6763a("QPlayer", "setSurface + State: " + this.f17423j);
            nativeSetView(this.f17415b, surface);
            Logger.m6763a("QPlayer", "setSurface -");
        }
    }

    /* renamed from: a */
    public void m6693a(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == null) {
            m6694a((Surface) null);
        } else {
            m6694a(surfaceHolder.getSurface());
        }
    }

    /* renamed from: a */
    public void m6695a(Context context, int i) {
        boolean z;
        PowerManager.WakeLock wakeLock = this.f17399L;
        if (wakeLock != null) {
            if (wakeLock.isHeld()) {
                z = true;
                this.f17399L.release();
            } else {
                z = false;
            }
            this.f17399L = null;
        } else {
            z = false;
        }
        this.f17399L = ((PowerManager) context.getSystemService("power")).newWakeLock(i | NTLMConstants.FLAG_NEGOTIATE_128_BIT_ENCRYPTION, PLMediaPlayer.class.getName());
        this.f17399L.setReferenceCounted(false);
        if (z) {
            this.f17399L.acquire();
        }
    }

    /* renamed from: a */
    public void m6676a(boolean z) {
        Logger.m6763a("QPlayer", "setLooping " + z);
        this.f17421h = z;
        m6671b(285213504, z ? 1 : 0);
    }

    /* renamed from: b */
    public void m6673b() {
        if (this.f17419f == null) {
            throw new IllegalStateException("must call setDataSource first !");
        } else if (this.f17423j == PlayerState.DESTROYED) {
            m6666c(PLOnErrorListener.ERROR_CODE_PLAYER_DESTROYED);
        } else if (m6660d("prepareAsync")) {
            this.f17410W.add(new C3760b(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.10
                @Override // java.lang.Runnable
                public void run() {
                    MediaPlayer.this.m6673b();
                }
            }, "prepareAsync"));
            Logger.m6763a("QPlayer", "prepareAsync *");
        } else {
            Logger.m6763a("QPlayer", "prepareAsync State: " + this.f17423j);
            int i = 0;
            this.f17393E = false;
            this.f17394F = false;
            this.f17422i = System.currentTimeMillis();
            this.f17423j = PlayerState.PREPARING;
            long j = this.f17415b;
            String str = this.f17419f;
            if (this.f17416c) {
                i = NTLMConstants.FLAG_UNIDENTIFIED_8;
            }
            int nativeOpen = nativeOpen(j, str, i);
            f17388K = new ResponseInfo();
            f17388K.m6793a(this.f17419f);
            if (this.f17419f.lastIndexOf(63) != -1) {
                String str2 = this.f17419f;
                f17388K.m6789b(str2.substring(str2.lastIndexOf(63) + 1));
            }
            if (nativeOpen != 0) {
                Logger.m6761c("QPlayer", "Invalid surfaceHolder");
                m6666c(-1);
                return;
            }
            Logger.m6763a("QPlayer", "nativeOpen: " + nativeOpen);
            if (this.f17389A || this.f17391C) {
                m6671b(285213488, this.f17391C ? 1 : 0);
            }
            if (this.f17390B || this.f17392D) {
                m6671b(285213489, this.f17392D ? 1 : 0);
            }
        }
    }

    /* renamed from: c */
    public void m6667c() {
        if (this.f17423j == PlayerState.DESTROYED) {
            m6666c(PLOnErrorListener.ERROR_CODE_PLAYER_DESTROYED);
        } else if (m6660d("start")) {
            this.f17410W.add(new C3760b(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.11
                @Override // java.lang.Runnable
                public void run() {
                    MediaPlayer.this.m6667c();
                }
            }, "start"));
            Logger.m6763a("QPlayer", "start *");
        } else {
            Logger.m6763a("QPlayer", "start + State: " + this.f17423j);
            this.f17423j = PlayerState.PLAYING;
            if (this.f17425l && this.f17426m) {
                m6671b(285212709, 0);
                this.f17426m = false;
            }
            nativePlay(this.f17415b);
            Logger.m6763a("QPlayer", "start -");
        }
    }

    /* renamed from: d */
    public void m6662d() {
        if (this.f17423j == PlayerState.DESTROYED) {
            m6666c(PLOnErrorListener.ERROR_CODE_PLAYER_DESTROYED);
        } else if (m6660d("pause")) {
            this.f17410W.add(new C3760b(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.13
                @Override // java.lang.Runnable
                public void run() {
                    MediaPlayer.this.m6662d();
                }
            }, "pause"));
            Logger.m6763a("QPlayer", "pause *");
        } else {
            Logger.m6763a("QPlayer", "pause + State: " + this.f17423j);
            if (nativePause(this.f17415b) == 0) {
                this.f17423j = PlayerState.PAUSED;
                m6680a(this, 30008, 0);
            }
            if (this.f17425l) {
                this.f17426m = true;
            }
            Logger.m6763a("QPlayer", "pause -");
        }
    }

    /* renamed from: e */
    public void m6658e() {
        if (this.f17423j == PlayerState.DESTROYED) {
            m6666c(PLOnErrorListener.ERROR_CODE_PLAYER_DESTROYED);
        } else if (m6660d("stop")) {
            this.f17410W.add(new C3760b(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.14
                @Override // java.lang.Runnable
                public void run() {
                    MediaPlayer.this.m6658e();
                }
            }, "stop"));
            Logger.m6763a("QPlayer", "stop *");
        } else {
            Logger.m6763a("QPlayer", "stop + State: " + this.f17423j);
            this.f17423j = PlayerState.COMPLETED;
            this.f17395G = true;
            nativeStop(this.f17415b);
            Logger.m6763a("QPlayer", "stop -");
        }
    }

    /* renamed from: f */
    public boolean m6657f() {
        return this.f17423j == PlayerState.PLAYING || this.f17423j == PlayerState.PLAYING_CACHE;
    }

    /* renamed from: g */
    public PlayerState m6656g() {
        return this.f17423j;
    }

    /* renamed from: a */
    public void m6702a(final int i) {
        if (this.f17423j == PlayerState.DESTROYED) {
            m6666c(PLOnErrorListener.ERROR_CODE_PLAYER_DESTROYED);
        } else if (!this.f17395G) {
            m6680a(this, PLOnInfoListener.MEDIA_INFO_IS_SEEKING, 0);
        } else if (this.f17423j == PlayerState.PREPARING) {
            this.f17410W.add(new C3760b(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.15
                @Override // java.lang.Runnable
                public void run() {
                    MediaPlayer.this.m6702a(i);
                }
            }, "seekTo"));
            Logger.m6763a("QPlayer", "seekTo *");
        } else {
            Logger.m6763a("QPlayer", "seekTo " + i);
            this.f17422i = System.currentTimeMillis();
            this.f17395G = false;
            nativeSetPos(this.f17415b, (long) i);
            Logger.m6763a("QPlayer", "seekTo -");
        }
    }

    /* renamed from: h */
    public long m6655h() {
        return nativeGetPos(this.f17415b);
    }

    /* renamed from: i */
    public long m6654i() {
        return nativeGetDuration(this.f17415b);
    }

    /* renamed from: j */
    public int m6653j() {
        return this.f17431r;
    }

    /* renamed from: k */
    public int m6652k() {
        return this.f17432s;
    }

    /* renamed from: l */
    public int m6651l() {
        return this.f17437x;
    }

    /* renamed from: m */
    public int m6650m() {
        return this.f17438y;
    }

    /* renamed from: n */
    public int m6649n() {
        return this.f17433t;
    }

    /* renamed from: o */
    public int m6648o() {
        return this.f17434u;
    }

    /* renamed from: p */
    public int m6647p() {
        return this.f17435v;
    }

    /* renamed from: q */
    public int m6646q() {
        return this.f17436w;
    }

    /* renamed from: r */
    public String m6645r() {
        return this.f17419f;
    }

    /* renamed from: s */
    public boolean m6644s() {
        return this.f17421h;
    }

    /* renamed from: t */
    public long m6643t() {
        if (this.f17423j == PlayerState.DESTROYED) {
            m6666c(PLOnErrorListener.ERROR_CODE_PLAYER_DESTROYED);
            return -1L;
        } else if (!m6660d("getRtmpAudioTimestamp")) {
            return m6701a(285212787, 0);
        } else {
            this.f17410W.add(new C3760b(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.16
                @Override // java.lang.Runnable
                public void run() {
                    MediaPlayer.this.m6643t();
                }
            }, "getRtmpAudioTimestamp"));
            Logger.m6763a("QPlayer", "getRtmpAudioTimestamp *");
            return -1L;
        }
    }

    /* renamed from: u */
    public long m6642u() {
        if (this.f17423j == PlayerState.DESTROYED) {
            m6666c(PLOnErrorListener.ERROR_CODE_PLAYER_DESTROYED);
            return -1L;
        } else if (!m6660d("getRtmpVideoTimestamp")) {
            return m6701a(285212788, 0);
        } else {
            this.f17410W.add(new C3760b(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.17
                @Override // java.lang.Runnable
                public void run() {
                    MediaPlayer.this.m6642u();
                }
            }, "getRtmpVideoTimestamp"));
            Logger.m6763a("QPlayer", "getRtmpVideoTimestamp *");
            return -1L;
        }
    }

    /* renamed from: b */
    public boolean m6672b(final int i) {
        if (this.f17415b == 0 || this.f17425l) {
            return false;
        }
        if (m6660d("setPlaySpeed")) {
            this.f17410W.add(new C3760b(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.12
                @Override // java.lang.Runnable
                public void run() {
                    MediaPlayer.this.m6672b(i);
                }
            }, "setPlaySpeed"));
            Logger.m6763a("QPlayer", "setPlaySpeed *");
            return false;
        }
        m6671b(285212674, i);
        Logger.m6763a("QPlayer", "setPlaySpeed: " + Integer.toHexString(i));
        return true;
    }

    /* renamed from: a */
    public void m6703a(final float f) {
        if (this.f17423j == PlayerState.DESTROYED) {
            m6666c(PLOnErrorListener.ERROR_CODE_PLAYER_DESTROYED);
        } else if (m6660d("setVolume")) {
            this.f17410W.add(new C3760b(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.18
                @Override // java.lang.Runnable
                public void run() {
                    MediaPlayer.this.m6703a(f);
                }
            }, "setVolume"));
            Logger.m6763a("QPlayer", "setVolume *");
        } else if (f >= 0.0f) {
            this.f17427n = (int) (f * 100.0f);
            m6671b(257, this.f17427n);
        } else {
            Logger.m6761c("QPlayer", "Invalid volume value");
        }
    }

    /* renamed from: a */
    public void m6678a(final String str) {
        if (this.f17423j == PlayerState.DESTROYED) {
            m6666c(PLOnErrorListener.ERROR_CODE_PLAYER_DESTROYED);
        } else if (m6660d("addCache")) {
            this.f17410W.add(new C3760b(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.19
                @Override // java.lang.Runnable
                public void run() {
                    MediaPlayer.this.m6678a(str);
                }
            }, "addCache"));
            Logger.m6763a("QPlayer", "addCache *");
        } else {
            m6698a(285213264, str);
            Logger.m6763a("QPlayer", "add Cache: " + str);
        }
    }

    /* renamed from: b */
    public void m6670b(final String str) {
        if (this.f17423j == PlayerState.DESTROYED) {
            m6666c(PLOnErrorListener.ERROR_CODE_PLAYER_DESTROYED);
        } else if (m6660d("delCache")) {
            this.f17410W.add(new C3760b(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.20
                @Override // java.lang.Runnable
                public void run() {
                    MediaPlayer.this.m6670b(str);
                }
            }, "delCache"));
            Logger.m6763a("QPlayer", "delCache *");
        } else {
            m6698a(285213265, str);
            Logger.m6763a("QPlayer", "del Cache: " + str);
        }
    }

    /* renamed from: c */
    public void m6664c(final String str) {
        if (this.f17423j == PlayerState.DESTROYED) {
            m6666c(PLOnErrorListener.ERROR_CODE_PLAYER_DESTROYED);
        } else if (m6660d("addIOCache")) {
            this.f17410W.add(new C3760b(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.21
                @Override // java.lang.Runnable
                public void run() {
                    MediaPlayer.this.m6664c(str);
                }
            }, "addIOCache"));
            Logger.m6763a("QPlayer", "addIOCache *");
        } else {
            m6698a(285213269, str);
            Logger.m6763a("QPlayer", "add IOCache: " + str);
        }
    }

    /* renamed from: a */
    public void m6679a(final Long l) {
        if (this.f17423j == PlayerState.DESTROYED) {
            m6666c(PLOnErrorListener.ERROR_CODE_PLAYER_DESTROYED);
        } else if (m6660d("setIOCacheSize")) {
            this.f17410W.add(new C3760b(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.22
                @Override // java.lang.Runnable
                public void run() {
                    MediaPlayer.this.m6679a(l);
                }
            }, "setIOCacheSize"));
            Logger.m6763a("QPlayer", "setIOCacheSize *");
        } else if (l.longValue() >= 0) {
            m6699a(285213271, l.longValue());
            Logger.m6763a("QPlayer", "set IOCache size: " + l);
        } else {
            Logger.m6761c("QPlayer", "Invalid size value");
        }
    }

    /* renamed from: b */
    public void m6669b(final boolean z) {
        if (m6660d("setVideoEnabled")) {
            this.f17410W.add(new C3760b(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.23
                @Override // java.lang.Runnable
                public void run() {
                    MediaPlayer.this.m6669b(z);
                }
            }, "setVideoEnabled"));
            Logger.m6763a("QPlayer", "setVideoEnabled *");
            return;
        }
        m6671b(285212675, !z ? 1 : 0);
    }

    /* renamed from: v */
    public HashMap<String, String> m6641v() {
        if (this.f17398J == null) {
            Logger.m6761c("QPlayer", "Null metadata");
            return null;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        Iterator<String> keys = this.f17398J.keys();
        while (keys.hasNext()) {
            try {
                String next = keys.next();
                hashMap.put(next, this.f17398J.getString(next));
            } catch (JSONException unused) {
                Logger.m6761c("QPlayer", "Error when parsing metadata");
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public void m6697a(long j) {
        Logger.m6763a("QPlayer", "captureImage +");
        m6699a(285213456, j);
    }

    /* renamed from: a */
    public void m6700a(int i, int i2, int i3, int i4) {
        Logger.m6763a("QPlayer", "setVideoArea +");
        nativeSetParam(this.f17415b, 285212689, 0, new int[]{i, i2, i3, i4});
        Logger.m6763a("QPlayer", "setVideoArea -");
    }

    /* renamed from: c */
    public void m6663c(boolean z) {
        Logger.m6763a("QPlayer", "setBufferingEnabled +");
        m6671b(285212721, !z ? 1 : 0);
        Logger.m6763a("QPlayer", "setBufferingEnabled -");
    }

    /* renamed from: w */
    public BigInteger m6640w() {
        return this.f17439z;
    }

    /* renamed from: a */
    public void m6692a(AVOptions aVOptions) {
        String[] stringArray;
        if (aVOptions == null) {
            Logger.m6763a("QPlayer", "Null AVOptions param");
            return;
        }
        if (aVOptions.containsKey(AVOptions.KEY_LOG_LEVEL)) {
            int integer = aVOptions.getInteger(AVOptions.KEY_LOG_LEVEL, 2);
            Logger.m6764a(integer);
            Logger.m6763a("QPlayer", "log level: " + integer);
            if (integer == -1) {
                m6671b(285213472, 5);
            } else {
                m6671b(285213472, Logger.f17305a - integer);
            }
        }
        if (aVOptions.containsKey(AVOptions.KEY_DNS_SERVER)) {
            m6698a(285213192, aVOptions.getString(AVOptions.KEY_DNS_SERVER));
            Logger.m6763a("QPlayer", "setAVOptions dns server: " + aVOptions.getString(AVOptions.KEY_DNS_SERVER));
        }
        boolean z = false;
        if (aVOptions.containsKey(AVOptions.KEY_DOMAIN_LIST) && (stringArray = aVOptions.getStringArray(AVOptions.KEY_DOMAIN_LIST)) != null && stringArray.length > 0) {
            for (String str : stringArray) {
                m6698a(285213193, str);
            }
        }
        if (aVOptions.containsKey(AVOptions.KEY_OPEN_RETRY_TIMES)) {
            this.f17429p = aVOptions.getInteger(AVOptions.KEY_OPEN_RETRY_TIMES);
            this.f17430q = aVOptions.getInteger(AVOptions.KEY_OPEN_RETRY_TIMES);
            Logger.m6763a("QPlayer", "setAVOptions open retry times: " + this.f17430q);
        }
        if (aVOptions.containsKey(AVOptions.KEY_SEEK_MODE)) {
            this.f17428o = aVOptions.getInteger(AVOptions.KEY_SEEK_MODE);
            Logger.m6763a("QPlayer", "setAVOptions seek mode " + this.f17428o);
        }
        if (aVOptions.containsKey(AVOptions.KEY_LIVE_STREAMING)) {
            this.f17425l = aVOptions.getInteger(AVOptions.KEY_LIVE_STREAMING, 0) == 1;
        }
        if (aVOptions.containsKey(AVOptions.KEY_PREPARE_TIMEOUT)) {
            int integer2 = aVOptions.getInteger(AVOptions.KEY_PREPARE_TIMEOUT);
            m6671b(285213184, integer2);
            Logger.m6763a("QPlayer", "setAVOptions KEY_PREPARE_TIMEOUT: " + integer2);
        }
        if (aVOptions.containsKey(AVOptions.KEY_CACHE_BUFFER_DURATION)) {
            int integer3 = aVOptions.getInteger(AVOptions.KEY_CACHE_BUFFER_DURATION, 500);
            m6671b(285213202, integer3);
            Logger.m6763a("QPlayer", "setAVOptions KEY_CACHE_BUFFER_DURATION: " + integer3);
        }
        if (aVOptions.containsKey(AVOptions.KEY_MAX_CACHE_BUFFER_DURATION)) {
            int integer4 = aVOptions.getInteger(AVOptions.KEY_MAX_CACHE_BUFFER_DURATION, 2000);
            m6671b(285213201, integer4);
            Logger.m6763a("QPlayer", "setAVOptions KEY_MAX_CACHE_BUFFER_DURATION: " + integer4);
        }
        if (aVOptions.containsKey(AVOptions.KEY_DRM_KEY)) {
            nativeSetParam(this.f17415b, 285213441, 0, aVOptions.getByteArray(AVOptions.KEY_DRM_KEY));
            Logger.m6763a("QPlayer", "setAVOptions KEY_DRM_KEY");
        }
        if (aVOptions.containsKey(AVOptions.KEY_COMP_DRM_KEY)) {
            m6698a(285213443, aVOptions.getString(AVOptions.KEY_COMP_DRM_KEY));
            Logger.m6763a("QPlayer", "setAVOptions COMP_DRM_KEY");
        }
        if (aVOptions.containsKey(AVOptions.KEY_CACHE_DIR)) {
            String string = aVOptions.getString(AVOptions.KEY_CACHE_DIR);
            if (aVOptions.containsKey(AVOptions.KEY_CACHE_EXT)) {
                String string2 = aVOptions.getString(AVOptions.KEY_CACHE_EXT);
                m6698a(285212770, string2);
                Logger.m6763a("QPlayer", "setAVOptions cache ext: " + string2);
            }
            m6671b(285212768, 6);
            m6698a(285212769, string);
            Logger.m6763a("QPlayer", "setAVOptions cache dir: " + string);
        }
        if (aVOptions.containsKey(AVOptions.KEY_PREFER_FORMAT)) {
            int integer5 = aVOptions.getInteger(AVOptions.KEY_PREFER_FORMAT);
            m6671b(285212752, integer5);
            Logger.m6763a("QPlayer", "setAVOptions prefer format: " + integer5);
        }
        if (aVOptions.containsKey(AVOptions.KEY_FAST_OPEN)) {
            this.f17416c = true;
        }
        if (aVOptions.containsKey(AVOptions.KEY_START_POSITION)) {
            int integer6 = aVOptions.getInteger(AVOptions.KEY_START_POSITION);
            m6671b(285212706, integer6);
            Logger.m6763a("QPlayer", "setAVOptions start pos: " + integer6);
        }
        if (aVOptions.containsKey(AVOptions.KEY_MP4_PRELOAD)) {
            int integer7 = aVOptions.getInteger(AVOptions.KEY_MP4_PRELOAD);
            m6671b(833, integer7);
            Logger.m6763a("QPlayer", "setAVOptions mp4 preload: " + integer7);
        }
        if (aVOptions.containsKey(AVOptions.KEY_SDK_ID)) {
            String string3 = aVOptions.getString(AVOptions.KEY_SDK_ID);
            SharedPreferences.Editor edit = this.f17414a.getSharedPreferences("qos", 0).edit();
            edit.putString("deviceId", string3);
            edit.commit();
            Logger.m6763a("QPlayer", "setAVOptions sdk id: " + string3);
        }
        this.f17389A = aVOptions.getInteger(AVOptions.KEY_VIDEO_DATA_CALLBACK, 0) == 1;
        this.f17390B = aVOptions.getInteger(AVOptions.KEY_AUDIO_DATA_CALLBACK, 0) == 1;
        this.f17391C = aVOptions.getInteger(AVOptions.KEY_VIDEO_RENDER_EXTERNAL, 0) == 1;
        if (aVOptions.getInteger(AVOptions.KEY_AUDIO_RENDER_EXTERNAL, 0) == 1) {
            z = true;
        }
        this.f17392D = z;
        Logger.m6763a("QPlayer", "setAVOptions [v_callback, a_callback, v_render, a_render]: " + this.f17389A + ", " + this.f17390B + ", " + this.f17391C + ", " + this.f17392D);
    }

    /* renamed from: a */
    public void m6685a(PLOnPreparedListener pLOnPreparedListener) {
        this.f17400M = pLOnPreparedListener;
    }

    /* renamed from: a */
    public void m6686a(PLOnInfoListener pLOnInfoListener) {
        this.f17401N = pLOnInfoListener;
    }

    /* renamed from: a */
    public void m6689a(PLOnCompletionListener pLOnCompletionListener) {
        this.f17402O = pLOnCompletionListener;
    }

    /* renamed from: a */
    public void m6688a(PLOnErrorListener pLOnErrorListener) {
        this.f17403P = pLOnErrorListener;
    }

    /* renamed from: a */
    public void m6690a(PLOnBufferingUpdateListener pLOnBufferingUpdateListener) {
        this.f17404Q = pLOnBufferingUpdateListener;
    }

    /* renamed from: a */
    public void m6682a(PLOnVideoSizeChangedListener pLOnVideoSizeChangedListener) {
        this.f17406S = pLOnVideoSizeChangedListener;
    }

    /* renamed from: a */
    public void m6684a(PLOnSeekCompleteListener pLOnSeekCompleteListener) {
        this.f17405R = pLOnSeekCompleteListener;
    }

    /* renamed from: a */
    public void m6683a(PLOnVideoFrameListener pLOnVideoFrameListener) {
        this.f17407T = pLOnVideoFrameListener;
    }

    /* renamed from: a */
    public void m6691a(PLOnAudioFrameListener pLOnAudioFrameListener) {
        this.f17408U = pLOnAudioFrameListener;
    }

    /* renamed from: a */
    public void m6687a(PLOnImageCapturedListener pLOnImageCapturedListener) {
        this.f17409V = pLOnImageCapturedListener;
    }

    /* renamed from: a */
    private void m6696a(Context context) {
        Logger.m6763a("QPlayer", "init: 2.1.9, QPlayer-v1.1.0.79, 16842831");
        this.f17414a = context.getApplicationContext();
        this.f17417d = context.getFilesDir().getAbsolutePath();
        String str = this.f17417d;
        this.f17417d = str.substring(0, str.lastIndexOf(47));
        this.f17417d += "/lib/";
        this.f17415b = nativeInit(new WeakReference(this), this.f17417d, this.f17420g ? NTLMConstants.FLAG_UNIDENTIFIED_7 : 0);
        this.f17418e = new C3759a(this.f17414a, this);
        this.f17397I = m6638y();
        m6637z();
        this.f17423j = PlayerState.IDLE;
        if (16842831 != m6701a(272, 0)) {
            m6666c(PLOnErrorListener.ERROR_CODE_PLAYER_VERSION_NOT_MATCH);
            return;
        }
        Logger.m6763a("QPlayer", "init done: " + this.f17415b);
    }

    /* renamed from: a */
    private int m6701a(int i, int i2) {
        return nativeGetParam(this.f17415b, i, i2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m6671b(int i, int i2) {
        nativeSetParam(this.f17415b, i, i2, null);
    }

    /* renamed from: a */
    private void m6699a(int i, long j) {
        nativeSetParam(this.f17415b, i, 0, Long.valueOf(j));
    }

    /* renamed from: a */
    private void m6698a(int i, String str) {
        nativeSetParam(this.f17415b, i, 0, str);
    }

    private static void videoDataFromNative(Object obj, byte[] bArr, int i, long j, int i2) {
        MediaPlayer mediaPlayer = (MediaPlayer) ((WeakReference) obj).get();
        if (mediaPlayer != null) {
            if (i2 == 16) {
                mediaPlayer.m6675a(bArr);
                Logger.m6763a("QPlayer", "captureImage -");
                return;
            }
            mediaPlayer.m6674a(bArr, i, mediaPlayer.m6653j(), mediaPlayer.m6652k(), i2, j);
        }
    }

    private static void audioDataFromNative(Object obj, byte[] bArr, int i, long j) {
        MediaPlayer mediaPlayer = (MediaPlayer) ((WeakReference) obj).get();
        if (mediaPlayer != null) {
            if (mediaPlayer.f17418e.m6633b() != null) {
                mediaPlayer.f17418e.m6634a(bArr, i);
            }
            mediaPlayer.m6668b(bArr, i, mediaPlayer.m6651l(), mediaPlayer.m6650m(), 16, j);
        }
    }

    private static void postEventFromNative(Object obj, int i, int i2, int i3, Object obj2) {
        MediaPlayer mediaPlayer = (MediaPlayer) ((WeakReference) obj).get();
        Logger.m6763a("QPlayer", "postEventFromNative: " + Integer.toHexString(i) + ", " + i2 + ", " + i3);
        if (f17388K == null) {
            f17388K = new ResponseInfo();
        }
        if (mediaPlayer != null) {
            switch (i) {
                case 285212673:
                    f17388K.m6776g(i2);
                    return;
                case 285212674:
                case 285212752:
                case 285212753:
                case 285278210:
                case 285278215:
                case 285278216:
                    if (mediaPlayer.f17423j != PlayerState.PREPARING) {
                        mediaPlayer.f17423j = PlayerState.RECONNECTING;
                    }
                    mediaPlayer.m6666c(-3);
                    return;
                case 285212675:
                    f17388K.m6770k(i2);
                    ResponseInfo aVar = f17388K;
                    aVar.m6787c(aVar.m6779f() - f17388K.m6792b());
                    mediaPlayer.m6680a(mediaPlayer, 200, i2);
                    return;
                case 285212676:
                    f17388K.m6772i(i2);
                    return;
                case 285212677:
                    f17388K.m6771j(i2);
                    if (obj2 != null) {
                        f17388K.m6785c(obj2.toString());
                    }
                    ResponseInfo aVar2 = f17388K;
                    aVar2.m6791b(aVar2.m6781e() - f17388K.m6784d());
                    return;
                case 285212678:
                    f17388K.m6771j(i2);
                    if (obj2 != null) {
                        f17388K.m6785c(obj2.toString());
                    }
                    ResponseInfo aVar3 = f17388K;
                    aVar3.m6791b(aVar3.m6781e() - f17388K.m6784d());
                    return;
                case 285212688:
                    f17388K.m6774h(i2);
                    ResponseInfo aVar4 = f17388K;
                    aVar4.m6795a(aVar4.m6788c() - f17388K.m6792b());
                    return;
                case 285212707:
                    f17388K.m6778f(i2);
                    return;
                case 285212754:
                case 285278211:
                case 285278217:
                    mediaPlayer.m6680a(mediaPlayer, 200, i2);
                    return;
                case 285212768:
                    if (mediaPlayer.f17423j != PlayerState.DESTROYED) {
                        mediaPlayer.m6661d(100);
                        return;
                    }
                    return;
                case 285212769:
                    ResponseInfo aVar5 = f17388K;
                    aVar5.m6786c((aVar5.m6796a() * i2) / 100);
                    if (mediaPlayer.f17423j != PlayerState.DESTROYED) {
                        mediaPlayer.m6661d(i2);
                        return;
                    }
                    return;
                case 285212770:
                    f17388K.m6794a(i2);
                    return;
                case 285212771:
                    mediaPlayer.f17439z = new BigInteger(Integer.toBinaryString(i3) + Integer.toBinaryString(i2), 2);
                    return;
                case 285212772:
                    if (obj2 != null) {
                        f17388K.m6782d(obj2.toString());
                        return;
                    }
                    return;
                case 285212773:
                    f17388K.m6790b(i2);
                    return;
                case 285278214:
                    try {
                        mediaPlayer.f17398J = new JSONObject((String) obj2);
                        Logger.m6763a("QPlayer", "length = " + mediaPlayer.f17398J.length());
                        mediaPlayer.m6680a(mediaPlayer, PLOnInfoListener.MEDIA_INFO_METADATA, 0);
                        return;
                    } catch (JSONException unused) {
                        Logger.m6761c("QPlayer", "JsonException when parsing metadata");
                        return;
                    }
                case 285343745:
                    f17388K.m6769l(i2);
                    ResponseInfo aVar6 = f17388K;
                    aVar6.m6783d(aVar6.m6777g() - f17388K.m6779f());
                    return;
                case 285343746:
                    if (i2 == 2) {
                        mediaPlayer.m6680a(mediaPlayer, 701, 0);
                        return;
                    }
                    return;
                case 285343747:
                    f17388K.m6768m(i2);
                    return;
                case 285343749:
                    f17388K.m6767n(i2);
                    ResponseInfo aVar7 = f17388K;
                    aVar7.m6780e(aVar7.m6773i() - f17388K.m6775h());
                    return;
                case 335544321:
                    mediaPlayer.f17423j = PlayerState.ERROR;
                    mediaPlayer.m6666c(PLOnErrorListener.ERROR_CODE_HW_DECODE_FAILURE);
                    return;
                case 353370113:
                    if (!mediaPlayer.f17394F) {
                        mediaPlayer.f17394F = true;
                        mediaPlayer.m6680a(mediaPlayer, 10002, (int) (System.currentTimeMillis() - mediaPlayer.f17422i));
                    }
                    mediaPlayer.m6680a(mediaPlayer, 702, 0);
                    return;
                case 353370115:
                    if (i2 > 0 && i3 > 0) {
                        mediaPlayer.f17437x = i2;
                        mediaPlayer.f17438y = i3;
                        if (mediaPlayer.f17418e.m6635a(i2, i3) != 0 || mediaPlayer.f17418e.m6633b().getState() == 0) {
                            mediaPlayer.m6666c(PLOnErrorListener.ERROR_CODE_PLAYER_CREATE_AUDIO_FAILED);
                            return;
                        }
                        return;
                    }
                    return;
                case 353370116:
                    mediaPlayer.m6680a(mediaPlayer, 10005, i2);
                    if (mediaPlayer.f17423j == PlayerState.RECONNECTING) {
                        mediaPlayer.f17423j = PlayerState.PLAYING_CACHE;
                        return;
                    } else {
                        mediaPlayer.f17423j = PlayerState.PLAYING;
                        return;
                    }
                case 354418689:
                    if (!mediaPlayer.f17393E) {
                        mediaPlayer.f17393E = true;
                        mediaPlayer.m6680a(mediaPlayer, 3, (int) (System.currentTimeMillis() - mediaPlayer.f17422i));
                    }
                    mediaPlayer.m6680a(mediaPlayer, 702, 0);
                    return;
                case 354418691:
                    if (i2 > 0 && i3 > 0) {
                        mediaPlayer.f17431r = i2;
                        mediaPlayer.f17432s = i3;
                        mediaPlayer.m6665c(i2, i3);
                        return;
                    }
                    return;
                case 354418692:
                    mediaPlayer.m6680a(mediaPlayer, 10004, i2);
                    if (mediaPlayer.f17423j == PlayerState.RECONNECTING) {
                        mediaPlayer.f17423j = PlayerState.PLAYING_CACHE;
                        return;
                    } else {
                        mediaPlayer.f17423j = PlayerState.PLAYING;
                        return;
                    }
                case 354418693:
                    mediaPlayer.m6680a(mediaPlayer, 10001, i2);
                    return;
                case 369098753:
                    mediaPlayer.m6706B();
                    return;
                case 369098754:
                    if (mediaPlayer.f17430q <= 0 || i2 != -2147483632) {
                        mediaPlayer.f17396H = false;
                        mediaPlayer.f17423j = PlayerState.ERROR;
                    }
                    if (i2 == -2147483632) {
                        mediaPlayer.f17396H = true;
                    }
                    mediaPlayer.m6666c(-2);
                    return;
                case 369098757:
                    mediaPlayer.m6705C();
                    return;
                case 369098758:
                    mediaPlayer.f17423j = PlayerState.ERROR;
                    mediaPlayer.m6666c(-4);
                    return;
                case 369098759:
                    switch (i2) {
                        case 0:
                            mediaPlayer.f17423j = PlayerState.COMPLETED;
                            mediaPlayer.m6681a(mediaPlayer);
                            return;
                        case 1:
                            mediaPlayer.m6680a(mediaPlayer, PLOnInfoListener.MEDIA_INFO_CACHED_COMPLETE, 0);
                            return;
                        default:
                            return;
                    }
                case 369098769:
                    mediaPlayer.m6680a(mediaPlayer, PLOnInfoListener.MEDIA_INFO_LOOP_DONE, i2);
                    return;
                case 369098785:
                    mediaPlayer.m6680a(mediaPlayer, PLOnInfoListener.MEDIA_INFO_CACHE_DOWN, 0);
                    return;
                case 369098786:
                    if (mediaPlayer.f17423j != PlayerState.DESTROYED) {
                        mediaPlayer.m6666c(-5);
                        return;
                    }
                    return;
                case 402653187:
                    mediaPlayer.m6680a(mediaPlayer, 10003, i2);
                    return;
                case 402653188:
                    mediaPlayer.f17435v = i2;
                    mediaPlayer.m6680a(mediaPlayer, 20002, i2);
                    return;
                case 402653189:
                    mediaPlayer.f17436w = i2;
                    mediaPlayer.m6680a(mediaPlayer, 20004, i2);
                    return;
                case 402653190:
                    mediaPlayer.f17433t = i2;
                    mediaPlayer.m6680a(mediaPlayer, 20001, i2);
                    return;
                case 402653191:
                    mediaPlayer.f17434u = i2;
                    mediaPlayer.m6680a(mediaPlayer, 20003, i2);
                    return;
                case 402653206:
                    mediaPlayer.f17423j = PlayerState.BUFFERING;
                    mediaPlayer.f17424k = System.currentTimeMillis();
                    mediaPlayer.m6680a(mediaPlayer, 701, i2);
                    return;
                case 402653207:
                    mediaPlayer.f17423j = PlayerState.PLAYING;
                    mediaPlayer.m6680a(mediaPlayer, 702, (int) (System.currentTimeMillis() - mediaPlayer.f17424k));
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: x */
    public String m6639x() {
        return f17388K.toString();
    }

    /* renamed from: y */
    private String m6638y() {
        String netType = Util.netType(this.f17414a);
        if (netType.equals("Unknown") || netType.equals("None") || netType.isEmpty()) {
            return null;
        }
        if (Util.netType(this.f17414a).equals("WIFI")) {
            return Util.getWifiInfo(this.f17414a)[0];
        }
        return Util.getPhoneInfo(this.f17414a)[0];
    }

    /* renamed from: z */
    private void m6637z() {
        String replaceNull = Util.replaceNull(Util.getDeviceId(this.f17414a));
        String replaceNull2 = Util.replaceNull(Util.appName(this.f17414a));
        String replaceNull3 = Util.replaceNull(Util.appVersion(this.f17414a));
        m6698a(553648131, replaceNull);
        m6698a(553648132, "2.1.9");
        m6698a(553648130, replaceNull2);
        m6698a(553648129, replaceNull3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public void m6707A() {
        String str;
        int i;
        String[] phoneInfo;
        String netType = Util.netType(this.f17414a);
        boolean equals = netType.equals("WIFI");
        boolean equals2 = netType.equals("None");
        String str2 = null;
        int i2 = 0;
        if (equals) {
            String[] wifiInfo = Util.getWifiInfo(this.f17414a);
            if (wifiInfo == null || wifiInfo.length < 2) {
                str2 = null;
                i2 = 0;
            } else {
                str2 = wifiInfo[0];
                i2 = Util.isNumber(wifiInfo[1]) ? Integer.parseInt(wifiInfo[1]) : 0;
            }
            i = 0;
            str = null;
        } else if (equals2 || (phoneInfo = Util.getPhoneInfo(this.f17414a)) == null || phoneInfo.length < 2) {
            str = null;
            i = 0;
        } else {
            str = phoneInfo[0];
            i = Util.isNumber(phoneInfo[1]) ? Integer.parseInt(phoneInfo[1]) : 0;
        }
        m6698a(536870913, Util.replaceNull(netType));
        m6698a(536870914, Util.replaceNull(str));
        m6698a(536870915, Util.replaceNull(str2));
        m6671b(536870916, i2);
        m6671b(536870917, i);
        Logger.m6763a("QPlayer", "network info: " + netType + ", " + str + ", " + str2 + ", " + i2 + ", " + i);
    }

    /* renamed from: d */
    private boolean m6660d(String str) {
        C3760b bVar = this.f17411X;
        if (bVar == null || !bVar.f17488c.equals(str) || this.f17411X.f17489d) {
            return this.f17423j == PlayerState.PREPARING || this.f17412Y;
        }
        this.f17411X.f17489d = true;
        return false;
    }

    /* renamed from: d */
    private void m6659d(boolean z) {
        int i;
        if (!z || !this.f17396H || (i = this.f17430q) <= 0) {
            while (!this.f17410W.isEmpty()) {
                this.f17412Y = true;
                this.f17411X = this.f17410W.poll();
                this.f17411X.f17487b.run();
                if (this.f17411X.f17488c.equals("prepareAsync")) {
                    return;
                }
            }
            this.f17412Y = false;
            return;
        }
        this.f17430q = i - 1;
        Logger.m6763a("QPlayer", "reconnect on open failed, " + this.f17430q + " times left");
        m6673b();
    }

    /* renamed from: B */
    private void m6706B() {
        this.f17423j = PlayerState.PREPARED;
        this.f17396H = false;
        this.f17430q = this.f17429p;
        m6707A();
        final int currentTimeMillis = (int) (System.currentTimeMillis() - this.f17422i);
        Logger.m6763a("QPlayer", "onPrepared: " + currentTimeMillis + " ms");
        int i = this.f17427n;
        if (i >= 0) {
            m6671b(257, i);
        }
        int i2 = this.f17428o;
        if (i2 != -1) {
            m6671b(285212705, i2);
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.24
            @Override // java.lang.Runnable
            public void run() {
                if (MediaPlayer.this.f17400M != null) {
                    MediaPlayer.this.f17400M.onPrepared(currentTimeMillis);
                }
            }
        });
        m6659d(false);
    }

    /* renamed from: a */
    private void m6680a(MediaPlayer mediaPlayer, final int i, final int i2) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (this) {
                    if (!(MediaPlayer.this.f17401N == null || MediaPlayer.this.f17423j == PlayerState.DESTROYED)) {
                        Logger.m6763a("QPlayer", "onInfo: " + i + ", " + i2);
                        MediaPlayer.this.f17401N.onInfo(i, i2);
                    }
                }
            }
        });
    }

    /* renamed from: a */
    private void m6681a(MediaPlayer mediaPlayer) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.4
            @Override // java.lang.Runnable
            public void run() {
                if (MediaPlayer.this.f17402O != null && MediaPlayer.this.f17423j != PlayerState.DESTROYED) {
                    MediaPlayer.this.f17402O.onCompletion();
                }
            }
        });
    }

    /* renamed from: c */
    private void m6666c(final int i) {
        Logger.m6761c("QPlayer", "onError: " + i);
        if (i == -2003) {
            nativeUninit(this.f17415b);
            this.f17415b = nativeInit(new WeakReference(this), this.f17417d, 0);
            m6673b();
        } else if (i == -4) {
            this.f17395G = true;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.5
            @Override // java.lang.Runnable
            public void run() {
                if (MediaPlayer.this.f17403P != null && MediaPlayer.this.f17423j != PlayerState.DESTROYED) {
                    MediaPlayer.this.f17403P.onError(i);
                }
            }
        });
    }

    /* renamed from: d */
    private void m6661d(final int i) {
        Logger.m6763a("QPlayer", "onBufferingUpdate: " + i);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.6
            @Override // java.lang.Runnable
            public void run() {
                if (MediaPlayer.this.f17404Q != null && MediaPlayer.this.f17423j != PlayerState.DESTROYED) {
                    MediaPlayer.this.f17404Q.onBufferingUpdate(i);
                }
            }
        });
    }

    /* renamed from: c */
    private void m6665c(final int i, final int i2) {
        Logger.m6763a("QPlayer", "onVideoSizeChanged");
        m6671b(256, 0);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.7
            @Override // java.lang.Runnable
            public void run() {
                if (MediaPlayer.this.f17406S != null) {
                    MediaPlayer.this.f17406S.onVideoSizeChanged(i, i2);
                }
            }
        });
    }

    /* renamed from: C */
    private void m6705C() {
        Logger.m6763a("QPlayer", "onSeekComplete");
        this.f17395G = true;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.qiniu.qplayer.mediaEngine.MediaPlayer.8
            @Override // java.lang.Runnable
            public void run() {
                if (MediaPlayer.this.f17405R != null) {
                    MediaPlayer.this.f17405R.onSeekComplete();
                }
            }
        });
    }

    /* renamed from: a */
    private void m6674a(byte[] bArr, int i, int i2, int i3, int i4, long j) {
        int i5 = i4 != 0 ? i4 != 32 ? -1 : 2 : 0;
        PLOnVideoFrameListener pLOnVideoFrameListener = this.f17407T;
        if (pLOnVideoFrameListener != null) {
            pLOnVideoFrameListener.onVideoFrameAvailable(bArr, i, i2, i3, i5, j);
        }
    }

    /* renamed from: b */
    private void m6668b(byte[] bArr, int i, int i2, int i3, int i4, long j) {
        PLOnAudioFrameListener pLOnAudioFrameListener = this.f17408U;
        if (pLOnAudioFrameListener != null) {
            pLOnAudioFrameListener.onAudioFrameAvailable(bArr, i, i2, i3, i4, j);
        }
    }

    /* renamed from: a */
    private void m6675a(byte[] bArr) {
        PLOnImageCapturedListener pLOnImageCapturedListener = this.f17409V;
        if (pLOnImageCapturedListener != null) {
            pLOnImageCapturedListener.onImageCaptured(bArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.qiniu.qplayer.mediaEngine.MediaPlayer$b */
    /* loaded from: classes.dex */
    public class C3760b {

        /* renamed from: b */
        private Runnable f17487b;

        /* renamed from: c */
        private String f17488c;

        /* renamed from: d */
        private boolean f17489d = false;

        C3760b(Runnable runnable, String str) {
            this.f17487b = runnable;
            this.f17488c = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.qiniu.qplayer.mediaEngine.MediaPlayer$a */
    /* loaded from: classes.dex */
    public class C3759a {

        /* renamed from: b */
        private MediaPlayer f17483b;

        /* renamed from: c */
        private AudioTrack f17484c = null;

        /* renamed from: d */
        private int f17485d;

        C3759a(Context context, MediaPlayer mediaPlayer) {
            this.f17485d = 0;
            this.f17483b = mediaPlayer;
            AudioManager audioManager = (AudioManager) context.getSystemService(ImCustomMessage.Call_Type_Audio);
            if (audioManager != null && audioManager.isBluetoothA2dpOn()) {
                this.f17485d = 250;
            }
        }

        /* renamed from: a */
        int m6635a(int i, int i2) {
            if (this.f17484c != null) {
                m6636a();
            }
            int i3 = i2 == 1 ? 2 : 3;
            int minBufferSize = AudioTrack.getMinBufferSize(i, i3, 2);
            if (minBufferSize == -2 || minBufferSize == -1) {
                return -1;
            }
            int i4 = minBufferSize * 2;
            if (i4 < 8192) {
                i4 = 8192;
            }
            this.f17484c = new AudioTrack(3, i, i3, 2, i4, 1);
            this.f17483b.m6671b(285212704, Integer.MIN_VALUE | ((i4 * AidConstants.EVENT_REQUEST_STARTED) / ((i * i2) * 2)));
            AudioTrack audioTrack = this.f17484c;
            if (audioTrack == null || audioTrack.getState() != 1) {
                return 0;
            }
            this.f17484c.play();
            return 0;
        }

        /* renamed from: a */
        void m6634a(byte[] bArr, long j) {
            AudioTrack audioTrack = this.f17484c;
            if (audioTrack != null && j > 0) {
                audioTrack.write(bArr, 0, (int) j);
            }
        }

        /* renamed from: a */
        void m6636a() {
            AudioTrack audioTrack = this.f17484c;
            if (audioTrack != null && audioTrack.getState() == 1) {
                this.f17484c.stop();
                this.f17484c.release();
                this.f17484c = null;
            }
        }

        /* renamed from: b */
        AudioTrack m6633b() {
            return this.f17484c;
        }
    }
}
