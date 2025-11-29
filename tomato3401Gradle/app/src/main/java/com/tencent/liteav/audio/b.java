package com.tencent.liteav.audio;

import android.content.Context;
import com.tencent.liteav.audio.impl.Record.TXCAudioSysRecordController;
import com.tencent.liteav.audio.impl.Record.c;
import com.tencent.liteav.audio.impl.Record.f;
import com.tencent.liteav.audio.impl.Record.g;
import com.tencent.liteav.audio.impl.TXCTraeJNI;
import com.tencent.liteav.audio.impl.e;
import com.tencent.liteav.basic.a.a;
import com.tencent.liteav.basic.log.TXCLog;
import com.tomatolive.library.utils.ConstantUtils;
import java.lang.ref.WeakReference;

/* compiled from: TXCAudioRecorder.java */
/* loaded from: classes3.dex */
public class b implements e {
    private WeakReference<d> i;
    private Context r;
    private static final String h = "AudioCenter:" + b.class.getSimpleName();

    /* renamed from: a  reason: collision with root package name */
    public static final int f704a = a.e;

    /* renamed from: b  reason: collision with root package name */
    public static final int f705b = a.f;
    public static final int c = a.h;
    public static final int d = TXEAudioDef.TXE_REVERB_TYPE_0;
    public static final int e = TXEAudioDef.TXE_AEC_NONE;
    public static final int f = TXEAudioDef.TXE_AUDIO_TYPE_AAC;
    static b g = new b();
    private int j = f704a;
    private int k = f705b;
    private int l = a.h;
    private int m = d;
    private boolean n = false;
    private int o = e;
    private boolean p = false;
    private boolean q = false;
    private float s = 1.0f;
    private int t = -1;
    private int u = -1;
    private c v = null;

    public void b(boolean z) {
    }

    private b() {
    }

    public static b a() {
        return g;
    }

    public int a(Context context) {
        if (context == null) {
            TXCLog.e(h, "invalid param, start record failed!");
            return TXEAudioDef.TXE_AUDIO_COMMON_ERR_INVALID_PARAMS;
        }
        this.r = context.getApplicationContext();
        com.tencent.liteav.audio.impl.a.a().a(this.r);
        com.tencent.liteav.audio.impl.c.a().a(this.r);
        com.tencent.liteav.audio.impl.c.a().a(this);
        if (com.tencent.liteav.audio.impl.b.b(this.o) != TXEAudioDef.TXE_AUDIO_RECORD_ERR_OK) {
            String str = h;
            TXCLog.w(str, "start recorder failed, with aec type " + this.o + ", invalid aec player has started!");
        }
        c cVar = this.v;
        if (cVar == null || !cVar.isRecording()) {
            if (this.v == null) {
                if (this.o == TXEAudioDef.TXE_AEC_TRAE) {
                    this.v = new g();
                } else {
                    this.v = new TXCAudioSysRecordController();
                }
            }
            if (this.v != null) {
                g();
                return this.v.startRecord(this.r);
            }
            TXCLog.e(h, "start Record failed! controller is null!");
            return TXEAudioDef.TXE_AUDIO_COMMON_ERR_INVALID_PARAMS;
        }
        TXCLog.e(h, "record has started, can not start again!");
        return TXEAudioDef.TXE_AUDIO_RECORD_ERR_REPEAT_OPTION;
    }

    public int b() {
        int i = TXEAudioDef.TXE_AUDIO_RECORD_ERR_OK;
        c cVar = this.v;
        if (cVar != null) {
            i = cVar.stopRecord();
            this.v = null;
        }
        this.i = null;
        this.j = f704a;
        this.k = f705b;
        this.l = a.h;
        this.m = d;
        this.n = false;
        this.o = e;
        this.p = false;
        this.q = false;
        this.r = null;
        this.s = 1.0f;
        this.t = -1;
        this.u = -1;
        g();
        com.tencent.liteav.audio.impl.c.a().b(this);
        return i;
    }

    public boolean c() {
        c cVar = this.v;
        if (cVar != null) {
            return cVar.isRecording();
        }
        return false;
    }

    public void a(boolean z) {
        this.q = z;
        c cVar = this.v;
        if (cVar != null) {
            cVar.setIsCustomRecord(z);
        }
    }

    public void a(d dVar) {
        this.i = new WeakReference<>(dVar);
        c cVar = this.v;
        if (cVar != null) {
            cVar.setListener(dVar);
        }
    }

    public int d() {
        return this.k;
    }

    public int e() {
        return this.j;
    }

    public void a(int i) {
        String str = h;
        TXCLog.i(str, "setSampleRate: " + i);
        this.j = i;
        c cVar = this.v;
        if (cVar != null) {
            cVar.setSamplerate(i);
        }
    }

    public void c(int i) {
        String str = h;
        TXCLog.i(str, "setChannels: " + i);
        this.k = i;
        c cVar = this.v;
        if (cVar != null) {
            cVar.setChannels(i);
        }
    }

    public void d(int i) {
        String str = h;
        TXCLog.i(str, "setReverbType: " + i);
        this.m = i;
        c cVar = this.v;
        if (cVar != null) {
            cVar.setReverbType(i);
        }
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
            if (this.o != i) {
                c cVar = this.v;
                if (cVar != null && cVar.isRecording()) {
                    this.v.stopRecord();
                    this.v = null;
                    this.o = i;
                    a(this.r);
                }
                this.o = i;
            }
            c cVar2 = this.v;
            if (cVar2 != null) {
                cVar2.setAECType(i);
                return;
            }
            return;
        }
        TXCLog.e(h, "set aec type failed, check trae library failed!!");
    }

    public void c(boolean z) {
        String str = h;
        TXCLog.i(str, "setMute: " + z);
        this.n = z;
        c cVar = this.v;
        if (cVar != null) {
            cVar.setMute(z);
        }
    }

    public void a(float f2) {
        String str = h;
        TXCLog.i(str, "setVolume: " + f2);
        this.s = f2;
        c cVar = this.v;
        if (cVar != null) {
            cVar.setVolume(f2);
        }
    }

    public void a(int i, int i2) {
        String str = h;
        TXCLog.i(str, "setChangerType: " + i + ConstantUtils.PLACEHOLDER_STR_ONE + i2);
        this.t = i;
        this.u = i2;
        c cVar = this.v;
        if (cVar != null) {
            cVar.setChangerType(i, i2);
        }
    }

    public void a(byte[] bArr) {
        c cVar = this.v;
        if (cVar != null) {
            cVar.sendCustomPCMData(bArr);
        }
    }

    public int f() {
        if (f.a().c()) {
            int i = this.o;
            if (i != TXEAudioDef.TXE_AEC_TRAE) {
                return i;
            }
            String str = h;
            TXCLog.e(str, "audio mic has start, but aec type is trae!!" + this.o);
            return TXEAudioDef.TXE_AEC_NONE;
        } else if (!TXCTraeJNI.nativeTraeIsRecording()) {
            return TXEAudioDef.TXE_AEC_NONE;
        } else {
            int i2 = this.o;
            if (i2 == TXEAudioDef.TXE_AEC_TRAE) {
                return i2;
            }
            String str2 = h;
            TXCLog.e(str2, "trae engine has start, but aec type is not trae!!" + this.o);
            return TXEAudioDef.TXE_AEC_TRAE;
        }
    }

    private void g() {
        WeakReference<d> weakReference = this.i;
        if (weakReference != null) {
            a(weakReference.get());
        }
        a(this.q);
        a(this.j);
        c(this.k);
        d(this.m);
        a(this.o, this.r);
        b(this.p);
        c(this.n);
        a(this.s);
        a(this.t, this.u);
    }

    @Override // com.tencent.liteav.audio.impl.e
    public void b(int i) {
        c cVar;
        if (i == 0) {
            c cVar2 = this.v;
            if (cVar2 != null) {
                cVar2.setMute(this.n);
            }
        } else if (i == 1) {
            c cVar3 = this.v;
            if (cVar3 != null) {
                cVar3.setMute(true);
            }
        } else if (i == 2 && (cVar = this.v) != null) {
            cVar.setMute(true);
        }
    }
}
