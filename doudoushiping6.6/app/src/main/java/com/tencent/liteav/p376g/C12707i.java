package com.tencent.liteav.p376g;

import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p374e.C12611ac;
import java.io.IOException;

/* renamed from: com.tencent.liteav.g.i */
/* loaded from: classes5.dex */
public class C12707i {

    /* renamed from: a */
    public String f44077a;

    /* renamed from: b */
    public C12709k f44078b;

    /* renamed from: c */
    private C12703e f44079c;

    /* renamed from: d */
    private C12611ac f44080d;

    /* renamed from: e */
    private C12704f f44081e;

    /* renamed from: f */
    private boolean f44082f;

    /* renamed from: g */
    private boolean f44083g;

    /* renamed from: h */
    private boolean f44084h;

    /* renamed from: i */
    private boolean f44085i;

    /* renamed from: j */
    private MediaFormat f44086j;

    /* renamed from: k */
    private MediaFormat f44087k;

    /* renamed from: a */
    public void m28703a(String str) {
        this.f44077a = str;
    }

    /* renamed from: a */
    public void m28705a() {
        C12703e eVar = this.f44079c;
        if (eVar != null) {
            eVar.m28727o();
        }
    }

    /* renamed from: b */
    public int m28702b() {
        TXCLog.m29915i("VideoExtractConfig", "createMediaExtractor videoSourcePath:" + this.f44077a);
        this.f44079c = new C12703e();
        try {
            return this.f44079c.m28746a(this.f44077a);
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: c */
    public void m28700c() {
        TXCLog.m29915i("VideoExtractConfig", "resetVideoMediaExtractor videoSourcePath:" + this.f44077a);
        this.f44079c.m28748a(0L);
    }

    /* renamed from: d */
    public void m28699d() {
        TXCLog.m29915i("VideoExtractConfig", "resetAudioMediaExtractor videoSourcePath:" + this.f44077a);
        this.f44079c.m28741c(0L);
    }

    /* renamed from: e */
    public MediaFormat m28698e() {
        MediaFormat mediaFormat = this.f44086j;
        return mediaFormat == null ? this.f44079c.m28730l() : mediaFormat;
    }

    /* renamed from: f */
    public MediaFormat m28697f() {
        MediaFormat mediaFormat = this.f44087k;
        return mediaFormat == null ? this.f44079c.m28729m() : mediaFormat;
    }

    /* renamed from: g */
    public int m28696g() {
        return this.f44079c.m28735g();
    }

    /* renamed from: h */
    public long m28695h() {
        MediaFormat e;
        if (Build.VERSION.SDK_INT < 16 || (e = m28698e()) == null) {
            return 0L;
        }
        return e.getLong("durationUs");
    }

    /* renamed from: i */
    public long m28694i() {
        MediaFormat f;
        if (Build.VERSION.SDK_INT < 16 || (f = m28697f()) == null) {
            return 0L;
        }
        return f.getLong("durationUs");
    }

    /* renamed from: j */
    public long m28693j() {
        if (m28697f() == null) {
            TXCLog.m29915i("VideoExtractConfig", "getAudioFormat is null");
            return m28695h();
        } else if (m28698e() != null) {
            long h = m28695h();
            long i = m28694i();
            TXCLog.m29915i("VideoExtractConfig", "getDuration vd:" + h + ",ad:" + i);
            return h > i ? h : i;
        } else {
            TXCLog.m29915i("VideoExtractConfig", "getVideoFormat is null");
            return 0L;
        }
    }

    /* renamed from: k */
    public void m28692k() {
        TXCLog.m29915i("VideoExtractConfig", "createVideoDecoder videoSourcePath1111:" + this.f44077a);
        if (this.f44078b.f44093c == null) {
            TXCLog.m29916e("VideoExtractConfig", "createVideoDecoder videoGLTextureInfo.surface is null");
            return;
        }
        this.f44080d = new C12611ac();
        this.f44086j = this.f44079c.m28730l();
        this.f44080d.mo27470a(this.f44086j);
        this.f44080d.mo27469a(this.f44079c.m28730l(), this.f44078b.f44093c);
        this.f44080d.mo27471a();
        this.f44082f = false;
        this.f44084h = false;
    }

    /* renamed from: l */
    public void m28691l() {
        TXCLog.m29915i("VideoExtractConfig", "destroyVideoDecoder videoSourcePath:" + this.f44077a);
        C12611ac acVar = this.f44080d;
        if (acVar != null) {
            acVar.mo27465b();
            this.f44080d = null;
        }
    }

    /* renamed from: m */
    public void m28690m() {
        TXCLog.m29915i("VideoExtractConfig", "createAudioDecoder videoSourcePath:" + this.f44077a);
        this.f44081e = new C12704f();
        this.f44087k = this.f44079c.m28729m();
        this.f44081e.mo27470a(this.f44087k);
        this.f44081e.mo27469a(this.f44087k, (Surface) null);
        this.f44081e.mo27471a();
        if (this.f44087k == null) {
            this.f44083g = true;
            this.f44085i = true;
            return;
        }
        this.f44083g = false;
        this.f44085i = false;
    }

    /* renamed from: n */
    public void m28689n() {
        TXCLog.m29915i("VideoExtractConfig", "destroyAudioDecoder videoSourcePath:" + this.f44077a);
        C12704f fVar = this.f44081e;
        if (fVar != null) {
            fVar.mo27465b();
            this.f44081e = null;
        }
    }

    /* renamed from: o */
    public boolean m28688o() {
        return this.f44084h;
    }

    /* renamed from: p */
    public boolean m28687p() {
        return this.f44085i;
    }

    /* renamed from: q */
    public void m28686q() {
        if (this.f44082f) {
            TXCLog.m29915i("VideoExtractConfig", "readVideoFrame source:" + this.f44077a + " readEOF!");
            return;
        }
        C12586e c = this.f44080d.mo27463c();
        if (c != null) {
            C12586e a = this.f44079c.m28747a(c);
            if (this.f44079c.m28740c(a)) {
                this.f44082f = true;
                TXCLog.m29915i("VideoExtractConfig", "readVideoFrame source:" + this.f44077a + " readEOF!");
            }
            this.f44080d.mo27468a(a);
        }
    }

    /* renamed from: r */
    public void m28685r() {
        if (this.f44083g) {
            TXCLog.m29915i("VideoExtractConfig", "readAudioFrame source:" + this.f44077a + " readEOF!");
            return;
        }
        C12586e c = this.f44081e.mo27463c();
        if (c != null) {
            C12586e b = this.f44079c.m28743b(c);
            if (this.f44079c.m28738d(b)) {
                this.f44083g = true;
                TXCLog.m29915i("VideoExtractConfig", "readAudioFrame source:" + this.f44077a + " readEOF!");
            }
            this.f44081e.mo27468a(b);
        }
    }

    /* renamed from: s */
    public C12586e m28684s() {
        C12586e d = this.f44080d.mo27462d();
        if (d == null || d.m29312o() == null) {
            return null;
        }
        m28704a(d);
        if (d.m29311p()) {
            TXCLog.m29915i("VideoExtractConfig", "getDecodeVideoFrame frame.isEndFrame");
            this.f44084h = true;
        }
        return d;
    }

    /* renamed from: t */
    public C12586e m28683t() {
        C12586e d = this.f44081e.mo27462d();
        if (d == null || d.m29312o() == null) {
            return null;
        }
        m28701b(d);
        if (d.m29311p()) {
            TXCLog.m29915i("VideoExtractConfig", "getDecodeAudioFrame frame.isEndFrame");
            this.f44085i = true;
        }
        return d;
    }

    /* renamed from: a */
    private void m28704a(C12586e eVar) {
        eVar.m29320j(this.f44079c.m28745b());
        eVar.m29318k(this.f44079c.m28742c());
        eVar.m29330e(this.f44079c.m28736f());
        eVar.m29328f(this.f44079c.m28737e());
    }

    /* renamed from: b */
    private void m28701b(C12586e eVar) {
        eVar.m29326g(this.f44079c.m28734h());
        eVar.m29324h(this.f44079c.m28733i());
    }
}
