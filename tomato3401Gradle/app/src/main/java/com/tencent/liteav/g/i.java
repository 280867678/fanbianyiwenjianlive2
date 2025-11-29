package com.tencent.liteav.g;

import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.e;
import com.tencent.liteav.e.ac;
import java.io.IOException;

/* compiled from: VideoExtractConfig.java */
/* loaded from: classes3.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public String f1130a;

    /* renamed from: b  reason: collision with root package name */
    public k f1131b;
    private e c;
    private ac d;
    private f e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private MediaFormat j;
    private MediaFormat k;

    public void a(String str) {
        this.f1130a = str;
    }

    public void a() {
        e eVar = this.c;
        if (eVar != null) {
            eVar.o();
        }
    }

    public int b() {
        TXCLog.i("VideoExtractConfig", "createMediaExtractor videoSourcePath:" + this.f1130a);
        this.c = new e();
        try {
            return this.c.a(this.f1130a);
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void c() {
        TXCLog.i("VideoExtractConfig", "resetVideoMediaExtractor videoSourcePath:" + this.f1130a);
        this.c.a(0L);
    }

    public void d() {
        TXCLog.i("VideoExtractConfig", "resetAudioMediaExtractor videoSourcePath:" + this.f1130a);
        this.c.c(0L);
    }

    public MediaFormat e() {
        MediaFormat mediaFormat = this.j;
        return mediaFormat == null ? this.c.l() : mediaFormat;
    }

    public MediaFormat f() {
        MediaFormat mediaFormat = this.k;
        return mediaFormat == null ? this.c.m() : mediaFormat;
    }

    public int g() {
        return this.c.g();
    }

    public long h() {
        MediaFormat e;
        if (Build.VERSION.SDK_INT < 16 || (e = e()) == null) {
            return 0L;
        }
        return e.getLong("durationUs");
    }

    public long i() {
        MediaFormat f;
        if (Build.VERSION.SDK_INT < 16 || (f = f()) == null) {
            return 0L;
        }
        return f.getLong("durationUs");
    }

    public long j() {
        if (f() == null) {
            TXCLog.i("VideoExtractConfig", "getAudioFormat is null");
            return h();
        } else if (e() != null) {
            long h = h();
            long i = i();
            TXCLog.i("VideoExtractConfig", "getDuration vd:" + h + ",ad:" + i);
            return h > i ? h : i;
        } else {
            TXCLog.i("VideoExtractConfig", "getVideoFormat is null");
            return 0L;
        }
    }

    public void k() {
        TXCLog.i("VideoExtractConfig", "createVideoDecoder videoSourcePath1111:" + this.f1130a);
        if (this.f1131b.c == null) {
            TXCLog.e("VideoExtractConfig", "createVideoDecoder videoGLTextureInfo.surface is null");
            return;
        }
        this.d = new ac();
        this.j = this.c.l();
        this.d.a(this.j);
        this.d.a(this.c.l(), this.f1131b.c);
        this.d.a();
        this.f = false;
        this.h = false;
    }

    public void l() {
        TXCLog.i("VideoExtractConfig", "destroyVideoDecoder videoSourcePath:" + this.f1130a);
        ac acVar = this.d;
        if (acVar != null) {
            acVar.b();
            this.d = null;
        }
    }

    public void m() {
        TXCLog.i("VideoExtractConfig", "createAudioDecoder videoSourcePath:" + this.f1130a);
        this.e = new f();
        this.k = this.c.m();
        this.e.a(this.k);
        this.e.a(this.k, (Surface) null);
        this.e.a();
        if (this.k == null) {
            this.g = true;
            this.i = true;
            return;
        }
        this.g = false;
        this.i = false;
    }

    public void n() {
        TXCLog.i("VideoExtractConfig", "destroyAudioDecoder videoSourcePath:" + this.f1130a);
        f fVar = this.e;
        if (fVar != null) {
            fVar.b();
            this.e = null;
        }
    }

    public boolean o() {
        return this.h;
    }

    public boolean p() {
        return this.i;
    }

    public void q() {
        if (this.f) {
            TXCLog.i("VideoExtractConfig", "readVideoFrame source:" + this.f1130a + " readEOF!");
            return;
        }
        e c = this.d.c();
        if (c != null) {
            e a2 = this.c.a(c);
            if (this.c.c(a2)) {
                this.f = true;
                TXCLog.i("VideoExtractConfig", "readVideoFrame source:" + this.f1130a + " readEOF!");
            }
            this.d.a(a2);
        }
    }

    public void r() {
        if (this.g) {
            TXCLog.i("VideoExtractConfig", "readAudioFrame source:" + this.f1130a + " readEOF!");
            return;
        }
        e c = this.e.c();
        if (c != null) {
            e b2 = this.c.b(c);
            if (this.c.d(b2)) {
                this.g = true;
                TXCLog.i("VideoExtractConfig", "readAudioFrame source:" + this.f1130a + " readEOF!");
            }
            this.e.a(b2);
        }
    }

    public e s() {
        e d = this.d.d();
        if (d == null || d.o() == null) {
            return null;
        }
        a(d);
        if (d.p()) {
            TXCLog.i("VideoExtractConfig", "getDecodeVideoFrame frame.isEndFrame");
            this.h = true;
        }
        return d;
    }

    public e t() {
        e d = this.e.d();
        if (d == null || d.o() == null) {
            return null;
        }
        b(d);
        if (d.p()) {
            TXCLog.i("VideoExtractConfig", "getDecodeAudioFrame frame.isEndFrame");
            this.i = true;
        }
        return d;
    }

    private void a(e eVar) {
        eVar.j(this.c.b());
        eVar.k(this.c.c());
        eVar.e(this.c.f());
        eVar.f(this.c.e());
    }

    private void b(e eVar) {
        eVar.g(this.c.h());
        eVar.h(this.c.i());
    }
}
