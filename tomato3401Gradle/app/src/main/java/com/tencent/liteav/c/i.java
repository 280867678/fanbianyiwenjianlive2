package com.tencent.liteav.c;

import android.media.MediaFormat;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.b;
import com.tencent.liteav.d.g;
import com.tencent.ugc.TXRecordCommon;
import java.io.File;
import java.io.IOException;

/* compiled from: VideoOutputConfig.java */
/* loaded from: classes3.dex */
public class i {
    private static i t;
    public int c;
    public g h;
    public String i;
    public int j;
    public long k;
    public long l;
    public boolean m;
    public String o;
    public int p;
    public int q;
    public boolean r;
    public int s;
    private MediaFormat u;
    private MediaFormat v;
    private MediaFormat x;
    private int w = 0;
    public int f = 5000;
    public int g = 20;
    public int e = 3;

    /* renamed from: a  reason: collision with root package name */
    public int f974a = TXRecordCommon.AUDIO_SAMPLERATE_48000;

    /* renamed from: b  reason: collision with root package name */
    public int f975b = 1;
    public int d = 98304;
    public boolean n = true;

    public static i a() {
        if (t == null) {
            t = new i();
        }
        return t;
    }

    public boolean b() {
        return TextUtils.isEmpty(this.i);
    }

    public boolean c() {
        return new File(this.i).exists();
    }

    public boolean d() {
        return TextUtils.isEmpty(this.o);
    }

    public boolean e() {
        return this.r && this.m;
    }

    public void f() {
        if (!d()) {
            File file = new File(this.o);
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

    public void g() {
        if (!b()) {
            File file = new File(this.i);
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

    public int h() {
        int i = this.q;
        return i == 0 ? this.d : i;
    }

    public int i() {
        if (this.m) {
            g gVar = this.h;
            if (gVar.f1001a >= 1280 || gVar.f1002b >= 1280) {
                this.f = 15000;
            } else {
                this.f = 24000;
            }
        } else {
            int i = this.p;
            if (i != 0) {
                this.f = i;
            } else {
                int i2 = this.j;
                if (i2 == 0 || i2 == 1) {
                    this.f = 2400;
                } else if (i2 == 2) {
                    this.f = 6500;
                } else if (i2 == 3) {
                    this.f = 9600;
                }
            }
        }
        return this.f;
    }

    public int j() {
        try {
            if (this.x != null && Build.VERSION.SDK_INT >= 16) {
                this.g = this.x.getInteger("frame-rate");
            }
        } catch (NullPointerException unused) {
            this.g = 20;
        }
        return this.g;
    }

    public int k() {
        try {
            if (this.x != null && Build.VERSION.SDK_INT >= 16) {
                this.e = this.x.getInteger("i-frame-interval");
            }
        } catch (NullPointerException unused) {
            this.e = 3;
        }
        return this.e;
    }

    public g a(g gVar) {
        if (gVar.f1001a == 0 || gVar.f1002b == 0) {
            return gVar;
        }
        if (k.a().d() == 2) {
            int i = this.j;
            if (i == 0) {
                gVar = i(gVar);
            } else if (i == 1) {
                gVar = h(gVar);
            } else if (i == 2) {
                gVar = g(gVar);
            } else if (i == 3) {
                gVar = f(gVar);
            }
        } else {
            int i2 = this.j;
            if (i2 == 0) {
                gVar = b(gVar);
            } else if (i2 == 1) {
                gVar = c(gVar);
            } else if (i2 == 2) {
                gVar = d(gVar);
            } else if (i2 == 3) {
                gVar = e(gVar);
            }
        }
        g gVar2 = new g();
        gVar2.c = gVar.c;
        int e = j.a().e();
        if (e == 90 || e == 270) {
            gVar2.f1001a = ((gVar.f1002b + 15) / 16) * 16;
            gVar2.f1002b = ((gVar.f1001a + 15) / 16) * 16;
        } else {
            gVar2.f1001a = ((gVar.f1001a + 15) / 16) * 16;
            gVar2.f1002b = ((gVar.f1002b + 15) / 16) * 16;
        }
        return gVar2;
    }

    private g f(g gVar) {
        int i;
        int i2;
        g gVar2 = new g();
        int i3 = gVar.f1001a;
        int i4 = gVar.f1002b;
        if (i3 / i4 >= 0.5625f) {
            i2 = 720;
            i = (int) ((i4 * 720.0f) / i3);
        } else {
            i2 = (int) ((i3 * 1280.0f) / i4);
            i = 1280;
        }
        gVar2.f1001a = ((i2 + 15) / 16) * 16;
        gVar2.f1002b = ((i + 15) / 16) * 16;
        return gVar2;
    }

    private g g(g gVar) {
        int i;
        int i2;
        g gVar2 = new g();
        int i3 = gVar.f1001a;
        int i4 = gVar.f1002b;
        if (i3 / i4 >= 0.5625f) {
            i2 = 540;
            i = (int) ((i4 * 540.0f) / i3);
        } else {
            i2 = (int) ((i3 * 960.0f) / i4);
            i = 960;
        }
        gVar2.f1001a = ((i2 + 15) / 16) * 16;
        gVar2.f1002b = ((i + 15) / 16) * 16;
        return gVar2;
    }

    private g h(g gVar) {
        int i;
        int i2;
        g gVar2 = new g();
        int i3 = gVar.f1001a;
        int i4 = gVar.f1002b;
        if (i3 / i4 >= 0.5625f) {
            i2 = 360;
            i = (int) ((i4 * 360.0f) / i3);
        } else {
            i2 = (int) ((i3 * 640.0f) / i4);
            i = 640;
        }
        gVar2.f1001a = ((i2 + 15) / 16) * 16;
        gVar2.f1002b = ((i + 15) / 16) * 16;
        return gVar2;
    }

    private g i(g gVar) {
        int i;
        int i2;
        g gVar2 = new g();
        int i3 = gVar.f1001a;
        int i4 = gVar.f1002b;
        if (i3 / i4 >= 0.5625f) {
            i2 = 720;
            i = (int) ((i4 * 720.0f) / i3);
        } else {
            i2 = (int) ((i3 * 1280.0f) / i4);
            i = 1280;
        }
        gVar2.f1001a = ((i2 + 15) / 16) * 16;
        gVar2.f1002b = ((i + 15) / 16) * 16;
        return gVar2;
    }

    protected g b(g gVar) {
        int i;
        g gVar2 = new g();
        if ((gVar.f1001a <= 640 && gVar.f1002b <= 360) || (gVar.f1001a <= 360 && gVar.f1002b <= 640)) {
            return a(gVar.c, gVar);
        }
        int i2 = gVar.f1001a;
        int i3 = gVar.f1002b;
        float f = (i2 * 1.0f) / i3;
        if (i2 >= i3) {
            i = (int) (360.0f * f);
            if (i >= 640) {
                i = 640;
            }
        } else {
            i = (int) (640.0f * f);
            if (i >= 360) {
                i = 360;
            }
        }
        gVar2.f1001a = ((i + 1) >> 1) << 1;
        gVar2.f1002b = ((((int) (i / f)) + 1) >> 1) << 1;
        return a(gVar.c, gVar2);
    }

    protected g c(g gVar) {
        int i;
        g gVar2 = new g();
        if ((gVar.f1001a <= 640 && gVar.f1002b <= 480) || (gVar.f1001a <= 480 && gVar.f1002b <= 640)) {
            return a(gVar.c, gVar);
        }
        int i2 = gVar.f1001a;
        int i3 = gVar.f1002b;
        float f = (i2 * 1.0f) / i3;
        if (i2 >= i3) {
            i = (int) (480.0f * f);
            if (i >= 640) {
                i = 640;
            }
        } else {
            i = (int) (640.0f * f);
            if (i >= 480) {
                i = 480;
            }
        }
        gVar2.f1001a = ((i + 1) >> 1) << 1;
        gVar2.f1002b = ((((int) (i / f)) + 1) >> 1) << 1;
        return a(gVar.c, gVar2);
    }

    protected g d(g gVar) {
        int i;
        g gVar2 = new g();
        if ((gVar.f1001a <= 960 && gVar.f1002b <= 544) || (gVar.f1001a <= 544 && gVar.f1002b <= 960)) {
            return a(gVar.c, gVar);
        }
        int i2 = gVar.f1001a;
        int i3 = gVar.f1002b;
        float f = (i2 * 1.0f) / i3;
        if (i2 >= i3) {
            i = (int) (544.0f * f);
            if (i >= 960) {
                i = 960;
            }
        } else {
            i = (int) (960.0f * f);
            if (i >= 544) {
                i = 544;
            }
        }
        gVar2.f1001a = ((i + 1) >> 1) << 1;
        gVar2.f1002b = ((((int) (i / f)) + 1) >> 1) << 1;
        return a(gVar.c, gVar2);
    }

    protected g e(g gVar) {
        int i;
        g gVar2 = new g();
        if ((gVar.f1001a <= 1280 && gVar.f1002b <= 720) || (gVar.f1001a <= 720 && gVar.f1002b <= 1280)) {
            return a(gVar.c, gVar);
        }
        int i2 = gVar.f1001a;
        int i3 = gVar.f1002b;
        float f = (i2 * 1.0f) / i3;
        if (i2 >= i3) {
            i = (int) (720.0f * f);
            if (i >= 1280) {
                i = 1280;
            }
        } else {
            i = (int) (1280.0f * f);
            if (i >= 720) {
                i = 720;
            }
        }
        gVar2.f1001a = ((i + 1) >> 1) << 1;
        gVar2.f1002b = ((((int) (i / f)) + 1) >> 1) << 1;
        return a(gVar.c, gVar2);
    }

    private g a(int i, g gVar) {
        if (i == 90 || i == 270) {
            int i2 = gVar.f1001a;
            gVar.f1001a = gVar.f1002b;
            gVar.f1002b = i2;
        }
        return gVar;
    }

    public void a(MediaFormat mediaFormat) {
        this.u = mediaFormat;
    }

    public void b(MediaFormat mediaFormat) {
        this.x = mediaFormat;
    }

    public void c(MediaFormat mediaFormat) {
        this.v = mediaFormat;
    }

    public boolean l() {
        return (this.u == null && this.v == null) ? false : true;
    }

    public boolean m() {
        return this.u == null && this.v != null;
    }

    public MediaFormat n() {
        b bVar = new b();
        MediaFormat mediaFormat = this.v;
        MediaFormat mediaFormat2 = null;
        if (mediaFormat == null) {
            MediaFormat mediaFormat3 = this.u;
            if (mediaFormat3 == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 16) {
                bVar.f994b = mediaFormat3.getInteger("sample-rate");
                bVar.f993a = this.u.getInteger("channel-count");
                if (this.u.containsKey("bitrate")) {
                    bVar.c = this.u.getInteger("bitrate");
                }
            }
        } else if (Build.VERSION.SDK_INT >= 16) {
            MediaFormat mediaFormat4 = this.u;
            if (mediaFormat4 == null) {
                int integer = mediaFormat.getInteger("sample-rate");
                int integer2 = this.v.getInteger("channel-count");
                bVar.f994b = integer;
                bVar.f993a = integer2;
                if (this.v.containsKey("bitrate")) {
                    bVar.c = this.v.getInteger("bitrate");
                }
            } else {
                mediaFormat4.getInteger("sample-rate");
                bVar.f994b = this.v.getInteger("sample-rate");
                int integer3 = this.u.getInteger("channel-count");
                int integer4 = this.v.getInteger("channel-count");
                if (integer3 < integer4) {
                    integer3 = integer4;
                }
                bVar.f993a = integer3;
                if (this.u.containsKey("bitrate")) {
                    bVar.c = this.u.getInteger("bitrate");
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 16) {
            mediaFormat2 = MediaFormat.createAudioFormat("audio/mp4a-latm", bVar.f994b, bVar.f993a);
            int i = bVar.c;
            if (i != 0) {
                mediaFormat2.setInteger("bitrate", i);
            }
        }
        MediaFormat mediaFormat5 = this.u;
        if (mediaFormat5 != null && Build.VERSION.SDK_INT >= 16 && mediaFormat5.containsKey("max-input-size")) {
            this.c = this.u.getInteger("max-input-size");
        }
        this.f974a = bVar.f994b;
        this.f975b = bVar.f993a;
        int i2 = bVar.c;
        if (i2 != 0) {
            this.d = i2;
        }
        return mediaFormat2;
    }

    public void o() {
        if (!TextUtils.isEmpty(this.o)) {
            File file = new File(this.o);
            if (file.exists()) {
                boolean delete = file.delete();
                TXCLog.i("VideoOutputConfig", "clear delete process path:" + delete);
            }
        }
        this.k = 0L;
        this.o = null;
        this.i = null;
        this.v = null;
        this.u = null;
        this.p = 0;
        this.q = 0;
        this.n = true;
    }

    public int p() {
        if (TextUtils.isEmpty(this.i)) {
            return 0;
        }
        return (int) (new File(this.i).length() / 1024);
    }

    public int q() {
        return Math.round((float) ((this.k / 1000) / 1000));
    }
}
