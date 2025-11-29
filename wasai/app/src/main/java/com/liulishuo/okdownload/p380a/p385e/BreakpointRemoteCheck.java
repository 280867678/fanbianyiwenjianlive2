package com.liulishuo.okdownload.p380a.p385e;

import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.p380a.p381a.BreakpointInfo;
import com.liulishuo.okdownload.p380a.p382b.ResumeFailedCause;
import com.liulishuo.okdownload.p380a.p386f.FileBusyAfterRunException;
import com.liulishuo.okdownload.p380a.p386f.ServerCanceledException;
import java.io.IOException;

/* renamed from: com.liulishuo.okdownload.a.e.b */
/* loaded from: classes.dex */
public class BreakpointRemoteCheck {

    /* renamed from: a */
    ResumeFailedCause f16805a;

    /* renamed from: b */
    private boolean f16806b;

    /* renamed from: c */
    private boolean f16807c;

    /* renamed from: d */
    private long f16808d;

    /* renamed from: e */
    private final DownloadTask f16809e;

    /* renamed from: f */
    private final BreakpointInfo f16810f;

    /* renamed from: a */
    boolean m7208a(int i, long j, boolean z) {
        return i == 416 && j >= 0 && z;
    }

    public BreakpointRemoteCheck(DownloadTask cVar, BreakpointInfo bVar) {
        this.f16809e = cVar;
        this.f16810f = bVar;
    }

    public String toString() {
        return "acceptRange[" + this.f16806b + "] resumable[" + this.f16807c + "] failedCause[" + this.f16805a + "] instanceLength[" + this.f16808d + "] " + super.toString();
    }

    /* renamed from: a */
    public ResumeFailedCause m7209a() {
        ResumeFailedCause bVar = this.f16805a;
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalStateException("No cause find with resumable: " + this.f16807c);
    }

    /* renamed from: b */
    public boolean m7207b() {
        return this.f16807c;
    }

    /* renamed from: c */
    public boolean m7206c() {
        return this.f16806b;
    }

    /* renamed from: d */
    public long m7205d() {
        return this.f16808d;
    }

    /* renamed from: e */
    public void m7204e() throws IOException {
        DownloadStrategy g = OkDownload.m7017j().m7020g();
        ConnectTrial f = m7203f();
        f.m7202a();
        boolean c = f.m7195c();
        boolean d = f.m7192d();
        long b = f.m7198b();
        String e = f.m7190e();
        String f2 = f.m7189f();
        int g2 = f.m7188g();
        g.m7120a(f2, this.f16809e, this.f16810f);
        this.f16810f.m7311a(d);
        this.f16810f.m7312a(e);
        if (!OkDownload.m7017j().m7027a().m7221b(this.f16809e)) {
            boolean z = true;
            ResumeFailedCause a = g.m7127a(g2, this.f16810f.m7306f() != 0, this.f16810f, e);
            this.f16807c = a == null;
            this.f16805a = a;
            this.f16808d = b;
            this.f16806b = c;
            if (!m7208a(g2, b, this.f16807c)) {
                if (this.f16810f.m7306f() == 0) {
                    z = false;
                }
                if (g.m7128a(g2, z)) {
                    throw new ServerCanceledException(g2, this.f16810f.m7306f());
                }
                return;
            }
            return;
        }
        throw FileBusyAfterRunException.f16864a;
    }

    /* renamed from: f */
    ConnectTrial m7203f() {
        return new ConnectTrial(this.f16809e, this.f16810f);
    }
}
