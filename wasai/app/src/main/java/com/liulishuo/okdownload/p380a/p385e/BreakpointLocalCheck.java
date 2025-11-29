package com.liulishuo.okdownload.p380a.p385e;

import android.net.Uri;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.p380a.C3609c;
import com.liulishuo.okdownload.p380a.p381a.BreakpointInfo;
import com.liulishuo.okdownload.p380a.p382b.ResumeFailedCause;
import java.io.File;

/* renamed from: com.liulishuo.okdownload.a.e.a */
/* loaded from: classes.dex */
public class BreakpointLocalCheck {

    /* renamed from: a */
    boolean f16798a;

    /* renamed from: b */
    boolean f16799b;

    /* renamed from: c */
    boolean f16800c;

    /* renamed from: d */
    private boolean f16801d;

    /* renamed from: e */
    private final DownloadTask f16802e;

    /* renamed from: f */
    private final BreakpointInfo f16803f;

    /* renamed from: g */
    private final long f16804g;

    public BreakpointLocalCheck(DownloadTask cVar, BreakpointInfo bVar, long j) {
        this.f16802e = cVar;
        this.f16803f = bVar;
        this.f16804g = j;
    }

    /* renamed from: a */
    public boolean m7215a() {
        return this.f16801d;
    }

    /* renamed from: b */
    public ResumeFailedCause m7214b() {
        if (!this.f16799b) {
            return ResumeFailedCause.INFO_DIRTY;
        }
        if (!this.f16798a) {
            return ResumeFailedCause.FILE_NOT_EXIST;
        }
        if (!this.f16800c) {
            return ResumeFailedCause.OUTPUT_STREAM_NOT_SUPPORT;
        }
        throw new IllegalStateException("No cause find with dirty: " + this.f16801d);
    }

    /* renamed from: c */
    public boolean m7213c() {
        int e = this.f16803f.m7307e();
        if (e <= 0 || this.f16803f.m7310b() || this.f16803f.m7300l() == null) {
            return false;
        }
        if (!this.f16803f.m7300l().equals(this.f16802e.m7052m()) || this.f16803f.m7300l().length() > this.f16803f.m7305g()) {
            return false;
        }
        if (this.f16804g > 0 && this.f16803f.m7305g() != this.f16804g) {
            return false;
        }
        for (int i = 0; i < e; i++) {
            if (this.f16803f.m7316a(i).m7321c() <= 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public boolean m7212d() {
        if (OkDownload.m7017j().m7022e().mo7108a()) {
            return true;
        }
        return this.f16803f.m7307e() == 1 && !OkDownload.m7017j().m7021f().m7076b(this.f16802e);
    }

    /* renamed from: e */
    public boolean m7211e() {
        Uri h = this.f16802e.m7054h();
        if (C3609c.m7274a(h)) {
            return C3609c.m7256c(h) > 0;
        }
        File m = this.f16802e.m7052m();
        return m != null && m.exists();
    }

    /* renamed from: f */
    public void m7210f() {
        this.f16798a = m7211e();
        this.f16799b = m7213c();
        this.f16800c = m7212d();
        this.f16801d = !this.f16799b || !this.f16798a || !this.f16800c;
    }

    public String toString() {
        return "fileExist[" + this.f16798a + "] infoRight[" + this.f16799b + "] outputStreamSupport[" + this.f16800c + "] " + super.toString();
    }
}
