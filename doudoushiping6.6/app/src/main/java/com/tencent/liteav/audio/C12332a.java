package com.tencent.liteav.audio;

import android.content.Context;
import com.tencent.liteav.audio.impl.AbstractC12363e;
import com.tencent.liteav.audio.impl.C12351a;
import com.tencent.liteav.audio.impl.C12357b;
import com.tencent.liteav.audio.impl.C12358c;
import com.tencent.liteav.audio.impl.Play.C12338b;
import com.tencent.liteav.audio.impl.Play.C12339c;
import com.tencent.liteav.audio.impl.Play.C12340d;
import com.tencent.liteav.audio.impl.Play.TXAudioJitterBufferReportInfo;
import com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController;
import com.tencent.liteav.audio.impl.TXCTraeJNI;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p364f.C12451b;
import com.tencent.liteav.basic.p365g.C12454a;

/* renamed from: com.tencent.liteav.audio.a */
/* loaded from: classes5.dex */
public class C12332a implements AbstractC12363e {

    /* renamed from: i */
    private AbstractC12334c f42019i;

    /* renamed from: s */
    private Context f42029s;

    /* renamed from: g */
    private static final String f42017g = "AudioCenter:" + C12332a.class.getSimpleName();

    /* renamed from: a */
    public static final int f42011a = TXEAudioDef.TXE_AEC_NONE;

    /* renamed from: b */
    public static float f42012b = 5.0f;

    /* renamed from: c */
    public static boolean f42013c = true;

    /* renamed from: d */
    public static float f42014d = 5.0f;

    /* renamed from: e */
    public static float f42015e = 1.0f;

    /* renamed from: f */
    public static boolean f42016f = false;

    /* renamed from: h */
    private TXCAudioBasePlayController f42018h = null;

    /* renamed from: j */
    private int f42020j = f42011a;

    /* renamed from: k */
    private float f42021k = f42012b;

    /* renamed from: l */
    private boolean f42022l = f42013c;

    /* renamed from: m */
    private float f42023m = f42014d;

    /* renamed from: n */
    private float f42024n = f42015e;

    /* renamed from: o */
    private boolean f42025o = false;

    /* renamed from: p */
    private boolean f42026p = false;

    /* renamed from: q */
    private boolean f42027q = f42016f;

    /* renamed from: r */
    private int f42028r = 0;

    /* renamed from: a */
    public synchronized int m30477a(Context context) {
        if (context == null) {
            TXCLog.m29916e(f42017g, "invalid param, start play failed!");
            return TXEAudioDef.TXE_AUDIO_COMMON_ERR_INVALID_PARAMS;
        }
        if (C12357b.m30349c(this.f42020j) != TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK) {
            String str = f42017g;
            TXCLog.m29913w(str, "start player failed, with aec type " + this.f42020j + ", invalid aec recorder has started!");
        }
        if (this.f42018h == null || !this.f42018h.isPlaying()) {
            this.f42029s = context;
            C12351a.m30373a().m30370a(context);
            C12358c.m30348a().m30346a(this.f42029s);
            C12358c.m30348a().m30342a(this);
            if (this.f42018h == null) {
                if (this.f42020j == TXEAudioDef.TXE_AEC_TRAE) {
                    this.f42018h = new C12339c(context.getApplicationContext());
                } else {
                    this.f42018h = new C12338b(context.getApplicationContext());
                }
            }
            if (this.f42018h != null) {
                m30478a(this.f42020j, this.f42029s);
                m30475a(this.f42019i);
                m30480a(this.f42021k);
                m30473a(this.f42022l);
                m30470b(this.f42023m);
                m30467c(this.f42024n);
                m30466c(this.f42025o);
                m30469b(this.f42026p);
                m30479a(this.f42028r);
                m30464d(this.f42027q);
                return this.f42018h.startPlay();
            }
            TXCLog.m29916e(f42017g, "start play failed! controller is null!");
            return TXEAudioDef.TXE_AUDIO_COMMON_ERR_INVALID_PARAMS;
        }
        TXCLog.m29916e(f42017g, "play has started, can not start again!");
        return TXEAudioDef.TXE_AUDIO_PLAY_ERR_REPEAT_OPTION;
    }

    /* renamed from: a */
    public synchronized int m30481a() {
        int i;
        i = TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
        this.f42019i = null;
        this.f42021k = f42012b;
        this.f42022l = f42013c;
        this.f42023m = f42014d;
        this.f42024n = f42015e;
        this.f42025o = false;
        this.f42026p = false;
        this.f42027q = f42016f;
        this.f42028r = 0;
        this.f42029s = null;
        if (this.f42018h != null) {
            i = this.f42018h.stopPlay();
            this.f42018h = null;
        }
        C12358c.m30348a().m30340b(this);
        return i;
    }

    /* renamed from: a */
    public void m30472a(boolean z, Context context) {
        if (!z) {
            m30478a(TXEAudioDef.TXE_AEC_NONE, context);
        } else if (C12451b.m29990a().m29962g()) {
            m30478a(TXEAudioDef.TXE_AEC_SYSTEM, context);
        } else {
            C12351a.m30363a(C12451b.m29990a().m29976b());
            m30478a(TXEAudioDef.TXE_AEC_TRAE, context);
        }
    }

    /* renamed from: a */
    private void m30478a(int i, Context context) {
        if (i != TXEAudioDef.TXE_AEC_TRAE || TXCTraeJNI.nativeCheckTraeEngine(context)) {
            String str = f42017g;
            TXCLog.m29915i(str, "set aec type to " + i + ", cur type " + this.f42020j);
            this.f42020j = i;
            return;
        }
        TXCLog.m29916e(f42017g, "set aec type failed, check trae library failed!!");
    }

    /* renamed from: a */
    public synchronized int m30474a(C12454a aVar) {
        if (this.f42018h == null) {
            TXCLog.m29916e(f42017g, "play audio failed, controller not created yet!");
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_INVALID_STATE;
        }
        return this.f42018h.playData(aVar);
    }

    /* renamed from: a */
    public void m30475a(AbstractC12334c cVar) {
        this.f42019i = cVar;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.f42018h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.setListener(cVar);
        }
    }

    /* renamed from: a */
    public void m30480a(float f) {
        this.f42021k = f;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.f42018h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.setCacheTime(f);
        }
    }

    /* renamed from: a */
    public void m30473a(boolean z) {
        this.f42022l = z;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.f42018h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.enableAutojustCache(z);
        }
    }

    /* renamed from: b */
    public void m30470b(float f) {
        this.f42023m = f;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.f42018h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.setAutoAdjustMaxCache(f);
        }
    }

    /* renamed from: c */
    public void m30467c(float f) {
        this.f42024n = f;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.f42018h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.setAutoAdjustMinCache(f);
        }
    }

    /* renamed from: b */
    public synchronized long m30471b() {
        if (this.f42018h == null) {
            return 0L;
        }
        return this.f42018h.getCacheDuration();
    }

    /* renamed from: c */
    public synchronized long m30468c() {
        if (this.f42018h == null) {
            return 0L;
        }
        return this.f42018h.getCurPts();
    }

    /* renamed from: d */
    public synchronized int m30465d() {
        if (this.f42018h == null) {
            return 0;
        }
        return this.f42018h.getRecvJitter();
    }

    /* renamed from: e */
    public synchronized long m30463e() {
        if (this.f42018h == null) {
            return 0L;
        }
        return this.f42018h.getCurRecvTS();
    }

    /* renamed from: f */
    public synchronized float m30462f() {
        if (this.f42018h == null) {
            return 0.0f;
        }
        return this.f42018h.getCacheThreshold();
    }

    /* renamed from: b */
    public void m30469b(boolean z) {
        this.f42026p = z;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.f42018h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.enableHWAcceleration(z);
        }
    }

    /* renamed from: c */
    public void m30466c(boolean z) {
        this.f42025o = z;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.f42018h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.enableRealTimePlay(z);
        }
    }

    /* renamed from: d */
    public void m30464d(boolean z) {
        this.f42027q = z;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.f42018h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.setMute(z);
        }
    }

    /* renamed from: a */
    public static void m30476a(Context context, int i) {
        TXCAudioBasePlayController.setAudioMode(context, i);
    }

    /* renamed from: g */
    public boolean m30461g() {
        TXCAudioBasePlayController tXCAudioBasePlayController = this.f42018h;
        if (tXCAudioBasePlayController != null) {
            return tXCAudioBasePlayController.isPlaying();
        }
        return false;
    }

    /* renamed from: a */
    public void m30479a(int i) {
        this.f42028r = i;
        TXCAudioBasePlayController tXCAudioBasePlayController = this.f42018h;
        if (tXCAudioBasePlayController != null) {
            tXCAudioBasePlayController.setSmootheMode(this.f42028r);
        }
    }

    /* renamed from: h */
    public int m30460h() {
        if (C12340d.m30427a().m30419d()) {
            if (this.f42020j != TXEAudioDef.TXE_AEC_TRAE) {
                return this.f42020j;
            }
            String str = f42017g;
            TXCLog.m29916e(str, "audio track has start, but aec type is trae!!" + this.f42020j);
            return TXEAudioDef.TXE_AEC_NONE;
        } else if (!TXCTraeJNI.nativeTraeIsPlaying()) {
            return TXEAudioDef.TXE_AEC_NONE;
        } else {
            if (this.f42020j == TXEAudioDef.TXE_AEC_TRAE) {
                return this.f42020j;
            }
            String str2 = f42017g;
            TXCLog.m29916e(str2, "trae engine has start, but aec type is not trae!!" + this.f42020j);
            return TXEAudioDef.TXE_AEC_TRAE;
        }
    }

    /* renamed from: i */
    public TXAudioJitterBufferReportInfo m30459i() {
        TXCAudioBasePlayController tXCAudioBasePlayController = this.f42018h;
        if (tXCAudioBasePlayController != null) {
            return tXCAudioBasePlayController.getReportInfo();
        }
        return null;
    }

    @Override // com.tencent.liteav.audio.impl.AbstractC12363e
    /* renamed from: b */
    public void mo30339b(int i) {
        TXCAudioBasePlayController tXCAudioBasePlayController;
        if (i == 0) {
            TXCAudioBasePlayController tXCAudioBasePlayController2 = this.f42018h;
            if (tXCAudioBasePlayController2 != null) {
                tXCAudioBasePlayController2.setMute(this.f42027q);
            }
        } else if (i == 1) {
            TXCAudioBasePlayController tXCAudioBasePlayController3 = this.f42018h;
            if (tXCAudioBasePlayController3 != null) {
                tXCAudioBasePlayController3.setMute(true);
            }
        } else if (i == 2 && (tXCAudioBasePlayController = this.f42018h) != null) {
            tXCAudioBasePlayController.setMute(true);
        }
    }
}
