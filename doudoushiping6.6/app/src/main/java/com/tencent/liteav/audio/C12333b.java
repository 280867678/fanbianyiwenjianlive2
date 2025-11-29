package com.tencent.liteav.audio;

import android.content.Context;
import com.tencent.liteav.audio.impl.AbstractC12363e;
import com.tencent.liteav.audio.impl.C12351a;
import com.tencent.liteav.audio.impl.C12357b;
import com.tencent.liteav.audio.impl.C12358c;
import com.tencent.liteav.audio.impl.Record.AbstractC12345c;
import com.tencent.liteav.audio.impl.Record.C12349g;
import com.tencent.liteav.audio.impl.Record.RunnableC12348f;
import com.tencent.liteav.audio.impl.Record.TXCAudioSysRecordController;
import com.tencent.liteav.audio.impl.TXCTraeJNI;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p359a.C12398a;
import com.tencent.liteav.basic.p364f.C12451b;
import com.tomatolive.library.utils.ConstantUtils;
import java.lang.ref.WeakReference;

/* renamed from: com.tencent.liteav.audio.b */
/* loaded from: classes5.dex */
public class C12333b implements AbstractC12363e {

    /* renamed from: i */
    private WeakReference<AbstractC12335d> f42038i;

    /* renamed from: r */
    private Context f42047r;

    /* renamed from: h */
    private static final String f42037h = "AudioCenter:" + C12333b.class.getSimpleName();

    /* renamed from: a */
    public static final int f42030a = C12398a.f42306e;

    /* renamed from: b */
    public static final int f42031b = C12398a.f42307f;

    /* renamed from: c */
    public static final int f42032c = C12398a.f42309h;

    /* renamed from: d */
    public static final int f42033d = TXEAudioDef.TXE_REVERB_TYPE_0;

    /* renamed from: e */
    public static final int f42034e = TXEAudioDef.TXE_AEC_NONE;

    /* renamed from: f */
    public static final int f42035f = TXEAudioDef.TXE_AUDIO_TYPE_AAC;

    /* renamed from: g */
    static C12333b f42036g = new C12333b();

    /* renamed from: j */
    private int f42039j = f42030a;

    /* renamed from: k */
    private int f42040k = f42031b;

    /* renamed from: l */
    private int f42041l = C12398a.f42309h;

    /* renamed from: m */
    private int f42042m = f42033d;

    /* renamed from: n */
    private boolean f42043n = false;

    /* renamed from: o */
    private int f42044o = f42034e;

    /* renamed from: p */
    private boolean f42045p = false;

    /* renamed from: q */
    private boolean f42046q = false;

    /* renamed from: s */
    private float f42048s = 1.0f;

    /* renamed from: t */
    private int f42049t = -1;

    /* renamed from: u */
    private int f42050u = -1;

    /* renamed from: v */
    private AbstractC12345c f42051v = null;

    /* renamed from: b */
    public void m30447b(boolean z) {
    }

    private C12333b() {
    }

    /* renamed from: a */
    public static C12333b m30458a() {
        return f42036g;
    }

    /* renamed from: a */
    public int m30453a(Context context) {
        if (context == null) {
            TXCLog.m29916e(f42037h, "invalid param, start record failed!");
            return TXEAudioDef.TXE_AUDIO_COMMON_ERR_INVALID_PARAMS;
        }
        this.f42047r = context.getApplicationContext();
        C12351a.m30373a().m30370a(this.f42047r);
        C12358c.m30348a().m30346a(this.f42047r);
        C12358c.m30348a().m30342a(this);
        if (C12357b.m30350b(this.f42044o) != TXEAudioDef.TXE_AUDIO_RECORD_ERR_OK) {
            String str = f42037h;
            TXCLog.m29913w(str, "start recorder failed, with aec type " + this.f42044o + ", invalid aec player has started!");
        }
        AbstractC12345c cVar = this.f42051v;
        if (cVar == null || !cVar.isRecording()) {
            if (this.f42051v == null) {
                if (this.f42044o == TXEAudioDef.TXE_AEC_TRAE) {
                    this.f42051v = new C12349g();
                } else {
                    this.f42051v = new TXCAudioSysRecordController();
                }
            }
            if (this.f42051v != null) {
                m30439g();
                return this.f42051v.startRecord(this.f42047r);
            }
            TXCLog.m29916e(f42037h, "start Record failed! controller is null!");
            return TXEAudioDef.TXE_AUDIO_COMMON_ERR_INVALID_PARAMS;
        }
        TXCLog.m29916e(f42037h, "record has started, can not start again!");
        return TXEAudioDef.TXE_AUDIO_RECORD_ERR_REPEAT_OPTION;
    }

    /* renamed from: b */
    public int m30448b() {
        int i = TXEAudioDef.TXE_AUDIO_RECORD_ERR_OK;
        AbstractC12345c cVar = this.f42051v;
        if (cVar != null) {
            i = cVar.stopRecord();
            this.f42051v = null;
        }
        this.f42038i = null;
        this.f42039j = f42030a;
        this.f42040k = f42031b;
        this.f42041l = C12398a.f42309h;
        this.f42042m = f42033d;
        this.f42043n = false;
        this.f42044o = f42034e;
        this.f42045p = false;
        this.f42046q = false;
        this.f42047r = null;
        this.f42048s = 1.0f;
        this.f42049t = -1;
        this.f42050u = -1;
        m30439g();
        C12358c.m30348a().m30340b(this);
        return i;
    }

    /* renamed from: c */
    public boolean m30446c() {
        AbstractC12345c cVar = this.f42051v;
        if (cVar != null) {
            return cVar.isRecording();
        }
        return false;
    }

    /* renamed from: a */
    public void m30451a(boolean z) {
        this.f42046q = z;
        AbstractC12345c cVar = this.f42051v;
        if (cVar != null) {
            cVar.setIsCustomRecord(z);
        }
    }

    /* renamed from: a */
    public void m30452a(AbstractC12335d dVar) {
        this.f42038i = new WeakReference<>(dVar);
        AbstractC12345c cVar = this.f42051v;
        if (cVar != null) {
            cVar.setListener(dVar);
        }
    }

    /* renamed from: d */
    public int m30443d() {
        return this.f42040k;
    }

    /* renamed from: e */
    public int m30441e() {
        return this.f42039j;
    }

    /* renamed from: a */
    public void m30456a(int i) {
        String str = f42037h;
        TXCLog.m29915i(str, "setSampleRate: " + i);
        this.f42039j = i;
        AbstractC12345c cVar = this.f42051v;
        if (cVar != null) {
            cVar.setSamplerate(i);
        }
    }

    /* renamed from: c */
    public void m30445c(int i) {
        String str = f42037h;
        TXCLog.m29915i(str, "setChannels: " + i);
        this.f42040k = i;
        AbstractC12345c cVar = this.f42051v;
        if (cVar != null) {
            cVar.setChannels(i);
        }
    }

    /* renamed from: d */
    public void m30442d(int i) {
        String str = f42037h;
        TXCLog.m29915i(str, "setReverbType: " + i);
        this.f42042m = i;
        AbstractC12345c cVar = this.f42051v;
        if (cVar != null) {
            cVar.setReverbType(i);
        }
    }

    /* renamed from: a */
    public void m30450a(boolean z, Context context) {
        if (!z) {
            m30454a(TXEAudioDef.TXE_AEC_NONE, context);
        } else if (C12451b.m29990a().m29962g()) {
            m30454a(TXEAudioDef.TXE_AEC_SYSTEM, context);
        } else {
            C12351a.m30363a(C12451b.m29990a().m29976b());
            m30454a(TXEAudioDef.TXE_AEC_TRAE, context);
        }
    }

    /* renamed from: a */
    private void m30454a(int i, Context context) {
        if (i != TXEAudioDef.TXE_AEC_TRAE || TXCTraeJNI.nativeCheckTraeEngine(context)) {
            if (this.f42044o != i) {
                AbstractC12345c cVar = this.f42051v;
                if (cVar != null && cVar.isRecording()) {
                    this.f42051v.stopRecord();
                    this.f42051v = null;
                    this.f42044o = i;
                    m30453a(this.f42047r);
                }
                this.f42044o = i;
            }
            AbstractC12345c cVar2 = this.f42051v;
            if (cVar2 != null) {
                cVar2.setAECType(i);
                return;
            }
            return;
        }
        TXCLog.m29916e(f42037h, "set aec type failed, check trae library failed!!");
    }

    /* renamed from: c */
    public void m30444c(boolean z) {
        String str = f42037h;
        TXCLog.m29915i(str, "setMute: " + z);
        this.f42043n = z;
        AbstractC12345c cVar = this.f42051v;
        if (cVar != null) {
            cVar.setMute(z);
        }
    }

    /* renamed from: a */
    public void m30457a(float f) {
        String str = f42037h;
        TXCLog.m29915i(str, "setVolume: " + f);
        this.f42048s = f;
        AbstractC12345c cVar = this.f42051v;
        if (cVar != null) {
            cVar.setVolume(f);
        }
    }

    /* renamed from: a */
    public void m30455a(int i, int i2) {
        String str = f42037h;
        TXCLog.m29915i(str, "setChangerType: " + i + ConstantUtils.PLACEHOLDER_STR_ONE + i2);
        this.f42049t = i;
        this.f42050u = i2;
        AbstractC12345c cVar = this.f42051v;
        if (cVar != null) {
            cVar.setChangerType(i, i2);
        }
    }

    /* renamed from: a */
    public void m30449a(byte[] bArr) {
        AbstractC12345c cVar = this.f42051v;
        if (cVar != null) {
            cVar.sendCustomPCMData(bArr);
        }
    }

    /* renamed from: f */
    public int m30440f() {
        if (RunnableC12348f.m30384a().m30378c()) {
            if (this.f42044o != TXEAudioDef.TXE_AEC_TRAE) {
                return this.f42044o;
            }
            String str = f42037h;
            TXCLog.m29916e(str, "audio mic has start, but aec type is trae!!" + this.f42044o);
            return TXEAudioDef.TXE_AEC_NONE;
        } else if (!TXCTraeJNI.nativeTraeIsRecording()) {
            return TXEAudioDef.TXE_AEC_NONE;
        } else {
            if (this.f42044o == TXEAudioDef.TXE_AEC_TRAE) {
                return this.f42044o;
            }
            String str2 = f42037h;
            TXCLog.m29916e(str2, "trae engine has start, but aec type is not trae!!" + this.f42044o);
            return TXEAudioDef.TXE_AEC_TRAE;
        }
    }

    /* renamed from: g */
    private void m30439g() {
        WeakReference<AbstractC12335d> weakReference = this.f42038i;
        if (weakReference != null) {
            m30452a(weakReference.get());
        }
        m30451a(this.f42046q);
        m30456a(this.f42039j);
        m30445c(this.f42040k);
        m30442d(this.f42042m);
        m30454a(this.f42044o, this.f42047r);
        m30447b(this.f42045p);
        m30444c(this.f42043n);
        m30457a(this.f42048s);
        m30455a(this.f42049t, this.f42050u);
    }

    @Override // com.tencent.liteav.audio.impl.AbstractC12363e
    /* renamed from: b */
    public void mo30339b(int i) {
        AbstractC12345c cVar;
        if (i == 0) {
            AbstractC12345c cVar2 = this.f42051v;
            if (cVar2 != null) {
                cVar2.setMute(this.f42043n);
            }
        } else if (i == 1) {
            AbstractC12345c cVar3 = this.f42051v;
            if (cVar3 != null) {
                cVar3.setMute(true);
            }
        } else if (i == 2 && (cVar = this.f42051v) != null) {
            cVar.setMute(true);
        }
    }
}
