package com.tencent.liteav.audio;

import android.content.Context;
import com.tencent.liteav.audio.impl.Play.TXAudioJitterBufferReportInfo;
import com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController;
import com.tencent.liteav.audio.impl.Play.d;
import com.tencent.liteav.audio.impl.TXCTraeJNI;
import com.tencent.liteav.audio.impl.b;
import com.tencent.liteav.audio.impl.c;
import com.tencent.liteav.audio.impl.e;
import com.tencent.liteav.basic.log.TXCLog;

/* compiled from: TXCAudioPlayer.java */
/* loaded from: classes3.dex */
public class a implements e {
    private c i;
    private Context s;
    private static final String g = "AudioCenter:" + a.class.getSimpleName();

    /* renamed from: a  reason: collision with root package name */
    public static final int f702a = TXEAudioDef.TXE_AEC_NONE;

    /* renamed from: b  reason: collision with root package name */
    public static float f703b = 5.0f;
    public static boolean c = true;
    public static float d = 5.0f;
    public static float e = 1.0f;
    public static boolean f = false;
    private TXCAudioBasePlayController h = null;
    private int j = f702a;
    private float k = f703b;
    private boolean l = c;
    private float m = d;
    private float n = e;
    private boolean o = false;
    private boolean p = false;
    private boolean q = f;
    private int r = 0;

    public synchronized int a(Context context) {
        if (context == null) {
            TXCLog.e(g, "invalid param, start play failed!");
            return TXEAudioDef.TXE_AUDIO_COMMON_ERR_INVALID_PARAMS;
        }
        if (b.c(this.j) != TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK) {
            String str = g;
            TXCLog.w(str, "start player failed, with aec type " + this.j + ", invalid aec recorder has started!");
        }
        if (this.h == null || !this.h.isPlaying()) {
            this.s = context;
            com.tencent.liteav.audio.impl.a.a().a(context);
            c.a().a(this.s);
            c.a().a(this);
            if (this.h == null) {
                if (this.j == TXEAudioDef.TXE_AEC_TRAE) {
                    this.h = new com.tencent.liteav.audio.impl.Play.c(context.getApplicationContext());
                } else {
                    this.h = new com.tencent.liteav.audio.impl.Play.b(context.getApplicationContext());
                }
            }
            if (this.h != null) {
                a(this.j, this.s);
                a(this.i);
                a(this.k);
                a(this.l);
                b(this.m);
                c(this.n);
                c(this.o);
                b(this.p);
                a(this.r);
                d(this.q);
                return this.h.startPlay();
            }
            TXCLog.e(g, "start play failed! controller is null!");
            return TXEAudioDef.TXE_AUDIO_COMMON_ERR_INVALID_PARAMS;
        }
        TXCLog.e(g, "play has started, can not start again!");
        return TXEAudioDef.TXE_AUDIO_PLAY_ERR_REPEAT_OPTION;
    }

    public synchronized int a() {
        int i;
        i = TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
        this.i = null;
        this.k = f703b;
        this.l = c;
        this.m = d;
        this.n = e;
        this.o = false;
        this.p = false;
        this.q = f;
        this.r = 0;
        this.s = null;
        if (this.h != null) {
            i = this.h.stopPlay();
            this.h = null;
        }
        c.a().b(this);
        return i;
    }

    public void a(boolean z, Context context) {
        if (!z) {
            a(TXEAudioDef.TXE_AEC_NONE, context);
        } else if (com.tencent.liteav.basic.f.b.a().g()) {
            a(TXEAudioDef.TXE_AEC_SYSTEM, context);
        } else {
            com.tencent.liteav.audio.impl.a.a(com.tencent.liteav.basic.f.b.a().b());
            a(TXEAudioDef.TXE_AEC_TRAE, context);
        }
    }

    private void a(int i, Context context) {
        if (i != TXEAudioDef.TXE_AEC_TRAE || TXCTraeJNI.nativeCheckTraeEngine(context)) {
            String str = g;
            TXCLog.i(str, "set aec type to " + i + ", cur type " + this.j);
            this.j = i;
            return;
        }
        TXCLog.e(g, "set aec type failed, check trae library failed!!");
    }

    public synchronized int a(com.tencent.liteav.basic.g.a aVar) {
        if (this.h == null) {
            TXCLog.e(g, "play audio failed, controller not created yet!");
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_INVALID_STATE;
        }
        return this.h.playData(aVar);
    }

    public void a(c cVar) {
        this.i = cVar;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.setListener(cVar);
        }
    }

    public void a(float f2) {
        this.k = f2;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.setCacheTime(f2);
        }
    }

    public void a(boolean z) {
        this.l = z;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.enableAutojustCache(z);
        }
    }

    public void b(float f2) {
        this.m = f2;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.setAutoAdjustMaxCache(f2);
        }
    }

    public void c(float f2) {
        this.n = f2;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.setAutoAdjustMinCache(f2);
        }
    }

    public synchronized long b() {
        if (this.h == null) {
            return 0L;
        }
        return this.h.getCacheDuration();
    }

    public synchronized long c() {
        if (this.h == null) {
            return 0L;
        }
        return this.h.getCurPts();
    }

    public synchronized int d() {
        if (this.h == null) {
            return 0;
        }
        return this.h.getRecvJitter();
    }

    public synchronized long e() {
        if (this.h == null) {
            return 0L;
        }
        return this.h.getCurRecvTS();
    }

    public synchronized float f() {
        if (this.h == null) {
            return 0.0f;
        }
        return this.h.getCacheThreshold();
    }

    public void b(boolean z) {
        this.p = z;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.enableHWAcceleration(z);
        }
    }

    public void c(boolean z) {
        this.o = z;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.enableRealTimePlay(z);
        }
    }

    public void d(boolean z) {
        this.q = z;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.setMute(z);
        }
    }

    public static void a(Context context, int i) {
        TXCAudioBasePlayController.setAudioMode(context, i);
    }

    public boolean g() {
        TXCAudioBasePlayController tXCAudioBasePlayController = this.h;
        if (tXCAudioBasePlayController != null) {
            return tXCAudioBasePlayController.isPlaying();
        }
        return false;
    }

    public void a(int i) {
        this.r = i;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.setSmootheMode(this.r);
        }
    }

    public int h() {
        if (d.a().d()) {
            int i = this.j;
            if (i != TXEAudioDef.TXE_AEC_TRAE) {
                return i;
            }
            String str = g;
            TXCLog.e(str, "audio track has start, but aec type is trae!!" + this.j);
            return TXEAudioDef.TXE_AEC_NONE;
        } else if (!TXCTraeJNI.nativeTraeIsPlaying()) {
            return TXEAudioDef.TXE_AEC_NONE;
        } else {
            int i2 = this.j;
            if (i2 == TXEAudioDef.TXE_AEC_TRAE) {
                return i2;
            }
            String str2 = g;
            TXCLog.e(str2, "trae engine has start, but aec type is not trae!!" + this.j);
            return TXEAudioDef.TXE_AEC_TRAE;
        }
    }

    public TXAudioJitterBufferReportInfo i() {
        TXCAudioBasePlayController tXCAudioBasePlayController = this.h;
        if (tXCAudioBasePlayController != null) {
            return tXCAudioBasePlayController.getReportInfo();
        }
        return null;
    }

    @Override // com.tencent.liteav.audio.impl.e
    public void b(int i) {
        TXCAudioBasePlayController tXCAudioBasePlayController;
        if (i == 0) {
            TXCAudioBasePlayController tXCAudioBasePlayController2 = this.h;
            if (tXCAudioBasePlayController2 != null) {
                tXCAudioBasePlayController2.setMute(this.q);
            }
        } else if (i == 1) {
            TXCAudioBasePlayController tXCAudioBasePlayController3 = this.h;
            if (tXCAudioBasePlayController3 != null) {
                tXCAudioBasePlayController3.setMute(true);
            }
        } else if (i == 2 && (tXCAudioBasePlayController = this.h) != null) {
            tXCAudioBasePlayController.setMute(true);
        }
    }
}
