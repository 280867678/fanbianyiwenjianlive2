package com.tencent.liteav.p372c;

import android.media.MediaFormat;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.C6828n;
import com.one.cucumber.utils.C10678bc;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p373d.C12583b;
import com.tencent.liteav.p373d.C12588g;
import com.tencent.ugc.TXRecordCommon;
import java.io.File;
import java.io.IOException;

/* renamed from: com.tencent.liteav.c.i */
/* loaded from: classes5.dex */
public class C12573i {

    /* renamed from: t */
    private static C12573i f43350t;

    /* renamed from: c */
    public int f43353c;

    /* renamed from: h */
    public C12588g f43358h;

    /* renamed from: i */
    public String f43359i;

    /* renamed from: j */
    public int f43360j;

    /* renamed from: k */
    public long f43361k;

    /* renamed from: l */
    public long f43362l;

    /* renamed from: m */
    public boolean f43363m;

    /* renamed from: o */
    public String f43365o;

    /* renamed from: p */
    public int f43366p;

    /* renamed from: q */
    public int f43367q;

    /* renamed from: r */
    public boolean f43368r;

    /* renamed from: s */
    public int f43369s;

    /* renamed from: u */
    private MediaFormat f43370u;

    /* renamed from: v */
    private MediaFormat f43371v;

    /* renamed from: x */
    private MediaFormat f43373x;

    /* renamed from: w */
    private int f43372w = 0;

    /* renamed from: f */
    public int f43356f = 5000;

    /* renamed from: g */
    public int f43357g = 20;

    /* renamed from: e */
    public int f43355e = 3;

    /* renamed from: a */
    public int f43351a = TXRecordCommon.AUDIO_SAMPLERATE_48000;

    /* renamed from: b */
    public int f43352b = 1;

    /* renamed from: d */
    public int f43354d = 98304;

    /* renamed from: n */
    public boolean f43364n = true;

    /* renamed from: a */
    public static C12573i m29459a() {
        if (f43350t == null) {
            f43350t = new C12573i();
        }
        return f43350t;
    }

    /* renamed from: b */
    public boolean m29455b() {
        return TextUtils.isEmpty(this.f43359i);
    }

    /* renamed from: c */
    public boolean m29452c() {
        return new File(this.f43359i).exists();
    }

    /* renamed from: d */
    public boolean m29449d() {
        return TextUtils.isEmpty(this.f43365o);
    }

    /* renamed from: e */
    public boolean m29447e() {
        return this.f43368r && this.f43363m;
    }

    /* renamed from: f */
    public void m29445f() {
        if (!m29449d()) {
            File file = new File(this.f43365o);
            if (file.exists()) {
                file.delete();
            }
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: g */
    public void m29443g() {
        if (!m29455b()) {
            File file = new File(this.f43359i);
            if (file.exists()) {
                file.delete();
            }
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: h */
    public int m29441h() {
        int i = this.f43367q;
        return i == 0 ? this.f43354d : i;
    }

    /* renamed from: i */
    public int m29439i() {
        if (!this.f43363m) {
            int i = this.f43366p;
            if (i != 0) {
                this.f43356f = i;
            } else {
                int i2 = this.f43360j;
                if (i2 == 0 || i2 == 1) {
                    this.f43356f = 2400;
                } else if (i2 == 2) {
                    this.f43356f = 6500;
                } else if (i2 == 3) {
                    this.f43356f = 9600;
                }
            }
        } else if (this.f43358h.f43455a >= 1280 || this.f43358h.f43456b >= 1280) {
            this.f43356f = 15000;
        } else {
            this.f43356f = 24000;
        }
        return this.f43356f;
    }

    /* renamed from: j */
    public int m29437j() {
        try {
            if (this.f43373x != null && Build.VERSION.SDK_INT >= 16) {
                this.f43357g = this.f43373x.getInteger("frame-rate");
            }
        } catch (NullPointerException unused) {
            this.f43357g = 20;
        }
        return this.f43357g;
    }

    /* renamed from: k */
    public int m29436k() {
        try {
            if (this.f43373x != null && Build.VERSION.SDK_INT >= 16) {
                this.f43355e = this.f43373x.getInteger("i-frame-interval");
            }
        } catch (NullPointerException unused) {
            this.f43355e = 3;
        }
        return this.f43355e;
    }

    /* renamed from: a */
    public C12588g m29456a(C12588g gVar) {
        if (gVar.f43455a == 0 || gVar.f43456b == 0) {
            return gVar;
        }
        if (C12575k.m29418a().m29413d() == 2) {
            int i = this.f43360j;
            if (i == 0) {
                gVar = m29438i(gVar);
            } else if (i == 1) {
                gVar = m29440h(gVar);
            } else if (i == 2) {
                gVar = m29442g(gVar);
            } else if (i == 3) {
                gVar = m29444f(gVar);
            }
        } else {
            int i2 = this.f43360j;
            if (i2 == 0) {
                gVar = m29453b(gVar);
            } else if (i2 == 1) {
                gVar = m29450c(gVar);
            } else if (i2 == 2) {
                gVar = m29448d(gVar);
            } else if (i2 == 3) {
                gVar = m29446e(gVar);
            }
        }
        C12588g gVar2 = new C12588g();
        gVar2.f43457c = gVar.f43457c;
        int e = C12574j.m29429a().m29421e();
        if (e == 90 || e == 270) {
            gVar2.f43455a = ((gVar.f43456b + 15) / 16) * 16;
            gVar2.f43456b = ((gVar.f43455a + 15) / 16) * 16;
        } else {
            gVar2.f43455a = ((gVar.f43455a + 15) / 16) * 16;
            gVar2.f43456b = ((gVar.f43456b + 15) / 16) * 16;
        }
        return gVar2;
    }

    /* renamed from: f */
    private C12588g m29444f(C12588g gVar) {
        int i;
        int i2;
        C12588g gVar2 = new C12588g();
        if (gVar.f43455a / gVar.f43456b >= 0.5625f) {
            i2 = 720;
            i = (int) ((gVar.f43456b * 720.0f) / gVar.f43455a);
        } else {
            i2 = (int) ((gVar.f43455a * 1280.0f) / gVar.f43456b);
            i = C10678bc.f36266a;
        }
        gVar2.f43455a = ((i2 + 15) / 16) * 16;
        gVar2.f43456b = ((i + 15) / 16) * 16;
        return gVar2;
    }

    /* renamed from: g */
    private C12588g m29442g(C12588g gVar) {
        int i;
        int i2;
        C12588g gVar2 = new C12588g();
        if (gVar.f43455a / gVar.f43456b >= 0.5625f) {
            i2 = 540;
            i = (int) ((gVar.f43456b * 540.0f) / gVar.f43455a);
        } else {
            i2 = (int) ((gVar.f43455a * 960.0f) / gVar.f43456b);
            i = 960;
        }
        gVar2.f43455a = ((i2 + 15) / 16) * 16;
        gVar2.f43456b = ((i + 15) / 16) * 16;
        return gVar2;
    }

    /* renamed from: h */
    private C12588g m29440h(C12588g gVar) {
        int i;
        int i2;
        C12588g gVar2 = new C12588g();
        if (gVar.f43455a / gVar.f43456b >= 0.5625f) {
            i2 = 360;
            i = (int) ((gVar.f43456b * 360.0f) / gVar.f43455a);
        } else {
            i2 = (int) ((gVar.f43455a * 640.0f) / gVar.f43456b);
            i = 640;
        }
        gVar2.f43455a = ((i2 + 15) / 16) * 16;
        gVar2.f43456b = ((i + 15) / 16) * 16;
        return gVar2;
    }

    /* renamed from: i */
    private C12588g m29438i(C12588g gVar) {
        int i;
        int i2;
        C12588g gVar2 = new C12588g();
        if (gVar.f43455a / gVar.f43456b >= 0.5625f) {
            i2 = 720;
            i = (int) ((gVar.f43456b * 720.0f) / gVar.f43455a);
        } else {
            i2 = (int) ((gVar.f43455a * 1280.0f) / gVar.f43456b);
            i = C10678bc.f36266a;
        }
        gVar2.f43455a = ((i2 + 15) / 16) * 16;
        gVar2.f43456b = ((i + 15) / 16) * 16;
        return gVar2;
    }

    /* renamed from: b */
    protected C12588g m29453b(C12588g gVar) {
        C12588g gVar2 = new C12588g();
        int i = 360;
        if ((gVar.f43455a <= 640 && gVar.f43456b <= 360) || (gVar.f43455a <= 360 && gVar.f43456b <= 640)) {
            return m29458a(gVar.f43457c, gVar);
        }
        float f = (gVar.f43455a * 1.0f) / gVar.f43456b;
        if (gVar.f43455a >= gVar.f43456b) {
            i = (int) (360.0f * f);
            if (i >= 640) {
                i = 640;
            }
        } else {
            int i2 = (int) (640.0f * f);
            if (i2 < 360) {
                i = i2;
            }
        }
        gVar2.f43455a = ((i + 1) >> 1) << 1;
        gVar2.f43456b = ((((int) (i / f)) + 1) >> 1) << 1;
        return m29458a(gVar.f43457c, gVar2);
    }

    /* renamed from: c */
    protected C12588g m29450c(C12588g gVar) {
        C12588g gVar2 = new C12588g();
        int i = 480;
        if ((gVar.f43455a <= 640 && gVar.f43456b <= 480) || (gVar.f43455a <= 480 && gVar.f43456b <= 640)) {
            return m29458a(gVar.f43457c, gVar);
        }
        float f = (gVar.f43455a * 1.0f) / gVar.f43456b;
        if (gVar.f43455a >= gVar.f43456b) {
            i = (int) (480.0f * f);
            if (i >= 640) {
                i = 640;
            }
        } else {
            int i2 = (int) (640.0f * f);
            if (i2 < 480) {
                i = i2;
            }
        }
        gVar2.f43455a = ((i + 1) >> 1) << 1;
        gVar2.f43456b = ((((int) (i / f)) + 1) >> 1) << 1;
        return m29458a(gVar.f43457c, gVar2);
    }

    /* renamed from: d */
    protected C12588g m29448d(C12588g gVar) {
        C12588g gVar2 = new C12588g();
        int i = 544;
        if ((gVar.f43455a <= 960 && gVar.f43456b <= 544) || (gVar.f43455a <= 544 && gVar.f43456b <= 960)) {
            return m29458a(gVar.f43457c, gVar);
        }
        float f = (gVar.f43455a * 1.0f) / gVar.f43456b;
        if (gVar.f43455a >= gVar.f43456b) {
            i = (int) (544.0f * f);
            if (i >= 960) {
                i = 960;
            }
        } else {
            int i2 = (int) (960.0f * f);
            if (i2 < 544) {
                i = i2;
            }
        }
        gVar2.f43455a = ((i + 1) >> 1) << 1;
        gVar2.f43456b = ((((int) (i / f)) + 1) >> 1) << 1;
        return m29458a(gVar.f43457c, gVar2);
    }

    /* renamed from: e */
    protected C12588g m29446e(C12588g gVar) {
        C12588g gVar2 = new C12588g();
        int i = 720;
        if ((gVar.f43455a <= 1280 && gVar.f43456b <= 720) || (gVar.f43455a <= 720 && gVar.f43456b <= 1280)) {
            return m29458a(gVar.f43457c, gVar);
        }
        float f = (gVar.f43455a * 1.0f) / gVar.f43456b;
        if (gVar.f43455a >= gVar.f43456b) {
            i = (int) (720.0f * f);
            if (i >= 1280) {
                i = C10678bc.f36266a;
            }
        } else {
            int i2 = (int) (1280.0f * f);
            if (i2 < 720) {
                i = i2;
            }
        }
        gVar2.f43455a = ((i + 1) >> 1) << 1;
        gVar2.f43456b = ((((int) (i / f)) + 1) >> 1) << 1;
        return m29458a(gVar.f43457c, gVar2);
    }

    /* renamed from: a */
    private C12588g m29458a(int i, C12588g gVar) {
        if (i == 90 || i == 270) {
            int i2 = gVar.f43455a;
            gVar.f43455a = gVar.f43456b;
            gVar.f43456b = i2;
        }
        return gVar;
    }

    /* renamed from: a */
    public void m29457a(MediaFormat mediaFormat) {
        this.f43370u = mediaFormat;
    }

    /* renamed from: b */
    public void m29454b(MediaFormat mediaFormat) {
        this.f43373x = mediaFormat;
    }

    /* renamed from: c */
    public void m29451c(MediaFormat mediaFormat) {
        this.f43371v = mediaFormat;
    }

    /* renamed from: l */
    public boolean m29435l() {
        return (this.f43370u == null && this.f43371v == null) ? false : true;
    }

    /* renamed from: m */
    public boolean m29434m() {
        return this.f43370u == null && this.f43371v != null;
    }

    /* renamed from: n */
    public MediaFormat m29433n() {
        C12583b bVar = new C12583b();
        MediaFormat mediaFormat = null;
        if (this.f43371v == null) {
            if (this.f43370u == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 16) {
                bVar.f43443b = this.f43370u.getInteger("sample-rate");
                bVar.f43442a = this.f43370u.getInteger("channel-count");
                if (this.f43370u.containsKey("bitrate")) {
                    bVar.f43444c = this.f43370u.getInteger("bitrate");
                }
            }
        } else if (Build.VERSION.SDK_INT >= 16) {
            MediaFormat mediaFormat2 = this.f43370u;
            if (mediaFormat2 == null) {
                int integer = this.f43371v.getInteger("sample-rate");
                int integer2 = this.f43371v.getInteger("channel-count");
                bVar.f43443b = integer;
                bVar.f43442a = integer2;
                if (this.f43371v.containsKey("bitrate")) {
                    bVar.f43444c = this.f43371v.getInteger("bitrate");
                }
            } else {
                mediaFormat2.getInteger("sample-rate");
                bVar.f43443b = this.f43371v.getInteger("sample-rate");
                int integer3 = this.f43370u.getInteger("channel-count");
                int integer4 = this.f43371v.getInteger("channel-count");
                if (integer3 < integer4) {
                    integer3 = integer4;
                }
                bVar.f43442a = integer3;
                if (this.f43370u.containsKey("bitrate")) {
                    bVar.f43444c = this.f43370u.getInteger("bitrate");
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 16) {
            mediaFormat = MediaFormat.createAudioFormat(C6828n.f22589r, bVar.f43443b, bVar.f43442a);
            if (bVar.f43444c != 0) {
                mediaFormat.setInteger("bitrate", bVar.f43444c);
            }
        }
        if (this.f43370u != null && Build.VERSION.SDK_INT >= 16 && this.f43370u.containsKey("max-input-size")) {
            this.f43353c = this.f43370u.getInteger("max-input-size");
        }
        this.f43351a = bVar.f43443b;
        this.f43352b = bVar.f43442a;
        if (bVar.f43444c != 0) {
            this.f43354d = bVar.f43444c;
        }
        return mediaFormat;
    }

    /* renamed from: o */
    public void m29432o() {
        if (!TextUtils.isEmpty(this.f43365o)) {
            File file = new File(this.f43365o);
            if (file.exists()) {
                boolean delete = file.delete();
                TXCLog.m29915i("VideoOutputConfig", "clear delete process path:" + delete);
            }
        }
        this.f43361k = 0L;
        this.f43365o = null;
        this.f43359i = null;
        this.f43371v = null;
        this.f43370u = null;
        this.f43366p = 0;
        this.f43367q = 0;
        this.f43364n = true;
    }

    /* renamed from: p */
    public int m29431p() {
        if (TextUtils.isEmpty(this.f43359i)) {
            return 0;
        }
        return (int) (new File(this.f43359i).length() / 1024);
    }

    /* renamed from: q */
    public int m29430q() {
        return Math.round((float) ((this.f43361k / 1000) / 1000));
    }
}
