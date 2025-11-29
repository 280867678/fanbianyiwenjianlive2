package com.tencent.liteav.e;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.g.e;
import com.tencent.liteav.g.f;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: BasicVideoDecDemux.java */
@TargetApi(16)
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    protected e f1049a;

    /* renamed from: b  reason: collision with root package name */
    protected ac f1050b;
    protected f c;
    protected Surface d;
    protected h e;
    protected k f;
    protected AtomicLong g;
    protected AtomicLong h;
    protected int i;
    protected String j;
    private final String k = "BasicVideoDecDemux";
    private int l;

    public int a(String str) throws IOException {
        this.j = str;
        this.f1049a = new e();
        int a2 = this.f1049a.a(str);
        if (a2 != -1002 && a2 != 0) {
            return a2;
        }
        this.l = 0;
        return a2;
    }

    public void a(k kVar) {
        this.f = kVar;
    }

    public void a(h hVar) {
        this.e = hVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a() {
        TXCLog.i("BasicVideoDecDemux", "configureVideo");
        this.f1050b = new ac();
        this.f1050b.a(this.f1049a.l());
        this.f1050b.a(this.f1049a.l(), this.d);
        this.f1050b.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b() {
        TXCLog.i("BasicVideoDecDemux", "configureAudio");
        this.c = new f();
        MediaFormat m = this.f1049a.m();
        this.c.a(m);
        this.c.a(m, (Surface) null);
        this.c.a();
    }

    public synchronized void a(Surface surface) {
        this.d = surface;
    }

    public long c() {
        return this.f1049a.a();
    }

    public int d() {
        return this.f1049a.b();
    }

    public int e() {
        return this.f1049a.c();
    }

    public MediaFormat f() {
        return this.f1049a.m();
    }

    public MediaFormat g() {
        return this.f1049a.l();
    }

    public boolean h() {
        e eVar = this.f1049a;
        return (eVar == null || eVar.m() == null) ? false : true;
    }

    public boolean i() {
        return this.f1049a.l() != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long a(com.tencent.liteav.d.e eVar) {
        TXCLog.e("BasicVideoDecDemux", "seekFinalVideo, read is end frame, try to find final video frame(not end frame)");
        long j = (1000 / j()) * 1000;
        long j2 = this.f1049a.j();
        if (j2 <= 0) {
            j2 = this.h.get();
        }
        for (int i = 1; i <= 3; i++) {
            long j3 = j2 - (i * j);
            if (j3 < 0) {
                j3 = j2;
            }
            this.f1049a.a(j3);
            this.f1049a.a(eVar);
            TXCLog.i("BasicVideoDecDemux", "seekReversePTS, seek End PTS = " + j3 + ", flags = " + eVar.f() + ", seekEndCount = " + i);
            if (!eVar.p()) {
                return eVar.e();
            }
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(long j, long j2, com.tencent.liteav.d.e eVar) {
        if (j <= this.g.get()) {
            TXCLog.i("BasicVideoDecDemux", "seekReversePTS, lastReadPTS <= mStartTime");
            this.f1049a.a(j);
            this.i++;
            if (this.i < 2) {
                return false;
            }
            this.f1050b.b(eVar);
            return true;
        }
        long j3 = 1000;
        long j4 = j - 1000;
        this.f1049a.a(j4);
        long p = this.f1049a.p();
        if (p < j) {
            TXCLog.i("BasicVideoDecDemux", "seekReversePTS, seekPTS = " + j4 + ", find previous pts = " + p);
            return false;
        }
        int i = 1;
        while (true) {
            long j5 = j - ((i * j2) + j3);
            if (j5 < 0) {
                j5 = 0;
            }
            this.f1049a.a(j5);
            long p2 = this.f1049a.p();
            TXCLog.i("BasicVideoDecDemux", "seekReversePTS, may be SEEK_TO_PREVIOUS_SYNC same to NEXT_SYNC, seekPTS = " + j5 + ", find previous pts = " + p2 + ", count = " + i);
            if (p2 < j) {
                return false;
            }
            i++;
            if (i > 10) {
                this.f1050b.b(eVar);
                return true;
            }
            j3 = 1000;
        }
    }

    public int j() {
        int i = this.l;
        if (i != 0) {
            return i;
        }
        MediaFormat l = this.f1049a.l();
        if (l != null) {
            try {
                this.l = l.getInteger("frame-rate");
            } catch (NullPointerException unused) {
                this.l = 20;
            }
        }
        return this.l;
    }

    public void k() {
        e eVar = this.f1049a;
        if (eVar != null) {
            eVar.o();
        }
    }
}
