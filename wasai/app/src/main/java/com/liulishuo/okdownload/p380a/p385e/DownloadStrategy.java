package com.liulishuo.okdownload.p380a.p385e;

import android.net.ConnectivityManager;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.p380a.C3609c;
import com.liulishuo.okdownload.p380a.p381a.BlockInfo;
import com.liulishuo.okdownload.p380a.p381a.BreakpointInfo;
import com.liulishuo.okdownload.p380a.p381a.BreakpointStore;
import com.liulishuo.okdownload.p380a.p381a.DownloadStore;
import com.liulishuo.okdownload.p380a.p382b.ResumeFailedCause;
import com.liulishuo.okdownload.p380a.p383c.DownloadConnection;
import com.liulishuo.okdownload.p380a.p386f.NetworkPolicyException;
import com.liulishuo.okdownload.p380a.p386f.ResumeFailedException;
import com.liulishuo.okdownload.p380a.p386f.ServerCanceledException;
import com.tencent.imsdk.BaseConstants;
import java.io.File;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.liulishuo.okdownload.a.e.g */
/* loaded from: classes.dex */
public class DownloadStrategy {

    /* renamed from: b */
    private static final Pattern f16856b = Pattern.compile(".*\\\\|/([^\\\\|/|?]*)\\??");

    /* renamed from: a */
    Boolean f16857a = null;

    /* renamed from: c */
    private ConnectivityManager f16858c = null;

    /* renamed from: a */
    public long m7129a() {
        return 10240L;
    }

    /* renamed from: a */
    public boolean m7128a(int i, boolean z) {
        if (i == 206 || i == 200) {
            return i == 200 && z;
        }
        return true;
    }

    /* renamed from: a */
    public C3633b m7126a(DownloadConnection.AbstractC3613a aVar, int i, BreakpointInfo bVar) {
        return new C3633b(aVar, i, bVar);
    }

    /* renamed from: a */
    public int m7124a(DownloadTask cVar, long j) {
        if (cVar.m7045t() != null) {
            return cVar.m7045t().intValue();
        }
        if (j < BaseConstants.MEGA) {
            return 1;
        }
        if (j < 5242880) {
            return 2;
        }
        if (j < 52428800) {
            return 3;
        }
        return j < 104857600 ? 4 : 5;
    }

    /* renamed from: a */
    public boolean m7123a(DownloadTask cVar, BreakpointInfo bVar, long j) {
        BreakpointStore c;
        BreakpointInfo a;
        if (!cVar.m7067a() || (a = (c = OkDownload.m7017j().m7024c()).mo7294a(cVar, bVar)) == null) {
            return false;
        }
        c.mo7291b(a.m7317a());
        if (a.m7306f() <= OkDownload.m7017j().m7020g().m7129a()) {
            return false;
        }
        if ((a.m7304h() != null && !a.m7304h().equals(bVar.m7304h())) || a.m7305g() != j || a.m7300l() == null || !a.m7300l().exists()) {
            return false;
        }
        bVar.m7314a(a);
        C3609c.m7258b("DownloadStrategy", "Reuse another same info: " + bVar);
        return true;
    }

    /* renamed from: a */
    public boolean m7119a(boolean z) {
        if (!OkDownload.m7017j().m7022e().mo7108a()) {
            return false;
        }
        return z;
    }

    /* renamed from: a */
    public void m7120a(String str, DownloadTask cVar, BreakpointInfo bVar) throws IOException {
        if (C3609c.m7267a((CharSequence) cVar.mo7036d())) {
            String a = m7121a(str, cVar);
            if (C3609c.m7267a((CharSequence) cVar.mo7036d())) {
                synchronized (cVar) {
                    if (C3609c.m7267a((CharSequence) cVar.mo7036d())) {
                        cVar.m7055g().m7115a(a);
                        bVar.m7301k().m7115a(a);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    protected String m7121a(String str, DownloadTask cVar) throws IOException {
        if (!C3609c.m7267a((CharSequence) str)) {
            return str;
        }
        String i = cVar.mo7035i();
        Matcher matcher = f16856b.matcher(i);
        String str2 = null;
        while (matcher.find()) {
            str2 = matcher.group(1);
        }
        if (C3609c.m7267a((CharSequence) str2)) {
            str2 = C3609c.m7266a(i);
        }
        if (str2 != null) {
            return str2;
        }
        throw new IOException("Can't find valid filename.");
    }

    /* renamed from: a */
    public boolean m7125a(DownloadTask cVar) {
        String a = OkDownload.m7017j().m7024c().mo7293a(cVar.mo7035i());
        if (a == null) {
            return false;
        }
        cVar.m7055g().m7115a(a);
        return true;
    }

    /* renamed from: a */
    public void m7122a(DownloadTask cVar, DownloadStore eVar) {
        long j;
        BreakpointInfo e = eVar.mo7285e(cVar.mo7037c());
        if (e == null) {
            e = new BreakpointInfo(cVar.mo7037c(), cVar.mo7035i(), cVar.mo7033l(), cVar.mo7036d());
            if (C3609c.m7274a(cVar.m7054h())) {
                j = C3609c.m7256c(cVar.m7054h());
            } else {
                File m = cVar.m7052m();
                if (m == null) {
                    j = 0;
                    C3609c.m7265a("DownloadStrategy", "file is not ready on valid info for task on complete state " + cVar);
                } else {
                    j = m.length();
                }
            }
            e.m7315a(new BlockInfo(0L, j, j));
        }
        DownloadTask.C3646c.m7030a(cVar, e);
    }

    /* compiled from: DownloadStrategy.java */
    /* renamed from: com.liulishuo.okdownload.a.e.g$a */
    /* loaded from: classes.dex */
    public static class C3632a {

        /* renamed from: a */
        private volatile String f16859a;

        /* renamed from: b */
        private final boolean f16860b = false;

        public C3632a() {
        }

        public C3632a(String str) {
            this.f16859a = str;
        }

        /* renamed from: a */
        void m7115a(String str) {
            this.f16859a = str;
        }

        /* renamed from: a */
        public String m7116a() {
            return this.f16859a;
        }

        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return true;
            }
            if (!(obj instanceof C3632a)) {
                return false;
            }
            if (this.f16859a == null) {
                return ((C3632a) obj).f16859a == null;
            }
            return this.f16859a.equals(((C3632a) obj).f16859a);
        }

        public int hashCode() {
            if (this.f16859a == null) {
                return 0;
            }
            return this.f16859a.hashCode();
        }
    }

    /* compiled from: DownloadStrategy.java */
    /* renamed from: com.liulishuo.okdownload.a.e.g$b */
    /* loaded from: classes.dex */
    public static class C3633b {

        /* renamed from: a */
        private DownloadConnection.AbstractC3613a f16861a;

        /* renamed from: b */
        private BreakpointInfo f16862b;

        /* renamed from: c */
        private int f16863c;

        protected C3633b(DownloadConnection.AbstractC3613a aVar, int i, BreakpointInfo bVar) {
            this.f16861a = aVar;
            this.f16862b = bVar;
            this.f16863c = i;
        }

        /* renamed from: a */
        public void m7114a() throws IOException {
            BlockInfo a = this.f16862b.m7316a(this.f16863c);
            int d = this.f16861a.mo7245d();
            boolean z = true;
            ResumeFailedCause a2 = OkDownload.m7017j().m7020g().m7127a(d, a.m7324a() != 0, this.f16862b, this.f16861a.mo7248b("Etag"));
            if (a2 == null) {
                DownloadStrategy g = OkDownload.m7017j().m7020g();
                if (a.m7324a() == 0) {
                    z = false;
                }
                if (g.m7128a(d, z)) {
                    throw new ServerCanceledException(d, a.m7324a());
                }
                return;
            }
            throw new ResumeFailedException(a2);
        }
    }

    /* renamed from: a */
    public ResumeFailedCause m7127a(int i, boolean z, BreakpointInfo bVar, String str) {
        String h = bVar.m7304h();
        if (i == 412) {
            return ResumeFailedCause.RESPONSE_PRECONDITION_FAILED;
        }
        if (!C3609c.m7267a((CharSequence) h) && !C3609c.m7267a((CharSequence) str) && !str.equals(h)) {
            return ResumeFailedCause.RESPONSE_ETAG_CHANGED;
        }
        if (i == 201 && z) {
            return ResumeFailedCause.RESPONSE_CREATED_RANGE_NOT_FROM_0;
        }
        if (i != 205 || !z) {
            return null;
        }
        return ResumeFailedCause.RESPONSE_RESET_RANGE_NOT_FROM_0;
    }

    /* renamed from: b */
    public void m7118b() throws UnknownHostException {
        if (this.f16857a == null) {
            this.f16857a = Boolean.valueOf(C3609c.m7255c("android.permission.ACCESS_NETWORK_STATE"));
        }
        if (this.f16857a.booleanValue()) {
            if (this.f16858c == null) {
                this.f16858c = (ConnectivityManager) OkDownload.m7017j().m7019h().getSystemService("connectivity");
            }
            if (!C3609c.m7261b(this.f16858c)) {
                throw new UnknownHostException("network is not available!");
            }
        }
    }

    /* renamed from: b */
    public void m7117b(DownloadTask cVar) throws IOException {
        if (this.f16857a == null) {
            this.f16857a = Boolean.valueOf(C3609c.m7255c("android.permission.ACCESS_NETWORK_STATE"));
        }
        if (cVar.m7056f()) {
            if (this.f16857a.booleanValue()) {
                if (this.f16858c == null) {
                    this.f16858c = (ConnectivityManager) OkDownload.m7017j().m7019h().getSystemService("connectivity");
                }
                if (C3609c.m7275a(this.f16858c)) {
                    throw new NetworkPolicyException();
                }
                return;
            }
            throw new IOException("required for access network state but don't have the permission of Manifest.permission.ACCESS_NETWORK_STATE, please declare this permission first on your AndroidManifest, so we can handle the case of downloading required wifi state.");
        }
    }
}
