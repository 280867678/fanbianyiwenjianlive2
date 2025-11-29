package com.tencent.liteav.p374e;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p376g.C12703e;
import com.tencent.liteav.p376g.C12704f;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;

@TargetApi(16)
/* renamed from: com.tencent.liteav.e.c */
/* loaded from: classes5.dex */
public class C12624c {

    /* renamed from: a */
    protected C12703e f43573a;

    /* renamed from: b */
    protected C12611ac f43574b;

    /* renamed from: c */
    protected C12704f f43575c;

    /* renamed from: d */
    protected Surface f43576d;

    /* renamed from: e */
    protected AbstractC12643h f43577e;

    /* renamed from: f */
    protected AbstractC12646k f43578f;

    /* renamed from: g */
    protected AtomicLong f43579g;

    /* renamed from: h */
    protected AtomicLong f43580h;

    /* renamed from: i */
    protected int f43581i;

    /* renamed from: j */
    protected String f43582j;

    /* renamed from: k */
    private final String f43583k = "BasicVideoDecDemux";

    /* renamed from: l */
    private int f43584l;

    /* renamed from: a */
    public int m29173a(String str) throws IOException {
        this.f43582j = str;
        this.f43573a = new C12703e();
        int a = this.f43573a.m28746a(str);
        if (a != -1002 && a != 0) {
            return a;
        }
        this.f43584l = 0;
        return a;
    }

    /* renamed from: a */
    public void m29174a(AbstractC12646k kVar) {
        this.f43578f = kVar;
    }

    /* renamed from: a */
    public void m29175a(AbstractC12643h hVar) {
        this.f43577e = hVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m29179a() {
        TXCLog.m29915i("BasicVideoDecDemux", "configureVideo");
        this.f43574b = new C12611ac();
        this.f43574b.mo27470a(this.f43573a.m28730l());
        this.f43574b.mo27469a(this.f43573a.m28730l(), this.f43576d);
        this.f43574b.mo27471a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m29172b() {
        TXCLog.m29915i("BasicVideoDecDemux", "configureAudio");
        this.f43575c = new C12704f();
        MediaFormat m = this.f43573a.m28729m();
        this.f43575c.mo27470a(m);
        this.f43575c.mo27469a(m, (Surface) null);
        this.f43575c.mo27471a();
    }

    /* renamed from: a */
    public synchronized void m29177a(Surface surface) {
        this.f43576d = surface;
    }

    /* renamed from: c */
    public long m29171c() {
        return this.f43573a.m28749a();
    }

    /* renamed from: d */
    public int m29170d() {
        return this.f43573a.m28745b();
    }

    /* renamed from: e */
    public int m29169e() {
        return this.f43573a.m28742c();
    }

    /* renamed from: f */
    public MediaFormat m29168f() {
        return this.f43573a.m28729m();
    }

    /* renamed from: g */
    public MediaFormat m29167g() {
        return this.f43573a.m28730l();
    }

    /* renamed from: h */
    public boolean m29166h() {
        C12703e eVar = this.f43573a;
        return (eVar == null || eVar.m28729m() == null) ? false : true;
    }

    /* renamed from: i */
    public boolean m29165i() {
        return this.f43573a.m28730l() != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public long m29176a(C12586e eVar) {
        TXCLog.m29916e("BasicVideoDecDemux", "seekFinalVideo, read is end frame, try to find final video frame(not end frame)");
        long j = (1000 / m29164j()) * 1000;
        long j2 = this.f43573a.m28732j();
        if (j2 <= 0) {
            j2 = this.f43580h.get();
        }
        for (int i = 1; i <= 3; i++) {
            long j3 = j2 - (i * j);
            if (j3 < 0) {
                j3 = j2;
            }
            this.f43573a.m28748a(j3);
            this.f43573a.m28747a(eVar);
            TXCLog.m29915i("BasicVideoDecDemux", "seekReversePTS, seek End PTS = " + j3 + ", flags = " + eVar.m29329f() + ", seekEndCount = " + i);
            if (!eVar.m29311p()) {
                return eVar.m29331e();
            }
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m29178a(long j, long j2, C12586e eVar) {
        if (j <= this.f43579g.get()) {
            TXCLog.m29915i("BasicVideoDecDemux", "seekReversePTS, lastReadPTS <= mStartTime");
            this.f43573a.m28748a(j);
            this.f43581i++;
            if (this.f43581i < 2) {
                return false;
            }
            this.f43574b.m29211b(eVar);
            return true;
        }
        long j3 = 1000;
        long j4 = j - 1000;
        this.f43573a.m28748a(j4);
        long p = this.f43573a.m28726p();
        if (p < j) {
            TXCLog.m29915i("BasicVideoDecDemux", "seekReversePTS, seekPTS = " + j4 + ", find previous pts = " + p);
            return false;
        }
        int i = 1;
        while (true) {
            long j5 = j - ((i * j2) + j3);
            if (j5 < 0) {
                j5 = 0;
            }
            this.f43573a.m28748a(j5);
            long p2 = this.f43573a.m28726p();
            TXCLog.m29915i("BasicVideoDecDemux", "seekReversePTS, may be SEEK_TO_PREVIOUS_SYNC same to NEXT_SYNC, seekPTS = " + j5 + ", find previous pts = " + p2 + ", count = " + i);
            if (p2 < j) {
                return false;
            }
            i++;
            if (i > 10) {
                this.f43574b.m29211b(eVar);
                return true;
            }
            j3 = 1000;
        }
    }

    /* renamed from: j */
    public int m29164j() {
        int i = this.f43584l;
        if (i != 0) {
            return i;
        }
        MediaFormat l = this.f43573a.m28730l();
        if (l != null) {
            try {
                this.f43584l = l.getInteger("frame-rate");
            } catch (NullPointerException unused) {
                this.f43584l = 20;
            }
        }
        return this.f43584l;
    }

    /* renamed from: k */
    public void mo29019k() {
        C12703e eVar = this.f43573a;
        if (eVar != null) {
            eVar.m28727o();
        }
    }
}
