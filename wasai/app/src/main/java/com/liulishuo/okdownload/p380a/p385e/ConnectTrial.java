package com.liulishuo.okdownload.p380a.p385e;

import com.liulishuo.okdownload.DownloadListener;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.p380a.C3609c;
import com.liulishuo.okdownload.p380a.p381a.BreakpointInfo;
import com.liulishuo.okdownload.p380a.p383c.DownloadConnection;
import com.liulishuo.okdownload.p380a.p386f.DownloadSecurityException;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.liulishuo.okdownload.a.e.c */
/* loaded from: classes.dex */
public class ConnectTrial {

    /* renamed from: h */
    private static final Pattern f16811h = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"([^\"]*)\"");

    /* renamed from: i */
    private static final Pattern f16812i = Pattern.compile("attachment;\\s*filename\\s*=\\s*(.*)");

    /* renamed from: a */
    private final DownloadTask f16813a;

    /* renamed from: b */
    private final BreakpointInfo f16814b;

    /* renamed from: c */
    private boolean f16815c;

    /* renamed from: d */
    private long f16816d;

    /* renamed from: e */
    private String f16817e;

    /* renamed from: f */
    private String f16818f;

    /* renamed from: g */
    private int f16819g;

    public ConnectTrial(DownloadTask cVar, BreakpointInfo bVar) {
        this.f16813a = cVar;
        this.f16814b = bVar;
    }

    /* renamed from: a */
    public void m7202a() throws IOException {
        OkDownload.m7017j().m7020g().m7117b(this.f16813a);
        OkDownload.m7017j().m7020g().m7118b();
        DownloadConnection a = OkDownload.m7017j().m7023d().mo7237a(this.f16813a.mo7035i());
        try {
            if (!C3609c.m7267a((CharSequence) this.f16814b.m7304h())) {
                a.a(COSRequestHeaderKey.IF_MATCH, this.f16814b.m7304h());
            }
            a.a("Range", "bytes=0-0");
            Map<String, List<String>> b = this.f16813a.m7060b();
            if (b != null) {
                C3609c.m7262a(b, a);
            }
            DownloadListener a2 = OkDownload.m7017j().m7025b().m7236a();
            a2.connectTrialStart(this.f16813a, a.mo7246c());
            DownloadConnection.AbstractC3613a a3 = a.mo7253a();
            this.f16813a.m7061a(a3.mo7242g());
            C3609c.m7258b("ConnectTrial", "task[" + this.f16813a.mo7037c() + "] redirect location: " + this.f16813a.m7053j());
            this.f16819g = a3.mo7245d();
            this.f16815c = m7200a(a3);
            this.f16816d = m7191d(a3);
            this.f16817e = m7194c(a3);
            this.f16818f = m7197b(a3);
            Map<String, List<String>> f = a3.mo7243f();
            if (f == null) {
                f = new HashMap<>();
            }
            a2.connectTrialEnd(this.f16813a, this.f16819g, f);
            if (m7201a(this.f16816d, a3)) {
                m7187h();
            }
        } finally {
            a.mo7249b();
        }
    }

    /* renamed from: b */
    public long m7198b() {
        return this.f16816d;
    }

    /* renamed from: c */
    public boolean m7195c() {
        return this.f16815c;
    }

    /* renamed from: d */
    public boolean m7192d() {
        return this.f16816d == -1;
    }

    /* renamed from: e */
    public String m7190e() {
        return this.f16817e;
    }

    /* renamed from: f */
    public String m7189f() {
        return this.f16818f;
    }

    /* renamed from: g */
    public int m7188g() {
        return this.f16819g;
    }

    /* renamed from: a */
    private static boolean m7200a(DownloadConnection.AbstractC3613a aVar) throws IOException {
        if (aVar.mo7245d() == 206) {
            return true;
        }
        return "bytes".equals(aVar.mo7248b("Accept-Ranges"));
    }

    /* renamed from: b */
    private static String m7197b(DownloadConnection.AbstractC3613a aVar) throws IOException {
        return m7199a(aVar.mo7248b(COSRequestHeaderKey.CONTENT_DISPOSITION));
    }

    /* renamed from: a */
    private static String m7199a(String str) throws IOException {
        String str2;
        if (str == null) {
            return null;
        }
        try {
            Matcher matcher = f16811h.matcher(str);
            if (matcher.find()) {
                str2 = matcher.group(1);
            } else {
                Matcher matcher2 = f16812i.matcher(str);
                if (matcher2.find()) {
                    str2 = matcher2.group(1);
                } else {
                    str2 = null;
                }
            }
            if (str2 != null && str2.contains("../")) {
                throw new DownloadSecurityException("The filename [" + str2 + "] from the response is not allowable, because it contains '../', which can raise the directory traversal vulnerability");
            }
            return str2;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static String m7194c(DownloadConnection.AbstractC3613a aVar) {
        return aVar.mo7248b("Etag");
    }

    /* renamed from: d */
    private static long m7191d(DownloadConnection.AbstractC3613a aVar) {
        long c = m7193c(aVar.mo7248b(HttpConstants.Header.CONTENT_RANGE));
        if (c != -1) {
            return c;
        }
        if (!m7196b(aVar.mo7248b(HttpConstants.Header.TRANSFER_ENCODING))) {
            C3609c.m7265a("ConnectTrial", "Transfer-Encoding isn't chunked but there is no valid instance length found either!");
        }
        return -1L;
    }

    /* renamed from: a */
    boolean m7201a(long j, DownloadConnection.AbstractC3613a aVar) {
        String b;
        if (j != -1) {
            return false;
        }
        String b2 = aVar.mo7248b(HttpConstants.Header.CONTENT_RANGE);
        return (b2 == null || b2.length() <= 0) && !m7196b(aVar.mo7248b(HttpConstants.Header.TRANSFER_ENCODING)) && (b = aVar.mo7248b(HttpConstants.Header.CONTENT_LENGTH)) != null && b.length() > 0;
    }

    /* renamed from: h */
    void m7187h() throws IOException {
        DownloadConnection a = OkDownload.m7017j().m7023d().mo7237a(this.f16813a.mo7035i());
        DownloadListener a2 = OkDownload.m7017j().m7025b().m7236a();
        try {
            a.mo7251a("HEAD");
            Map<String, List<String>> b = this.f16813a.m7060b();
            if (b != null) {
                C3609c.m7262a(b, a);
            }
            a2.connectTrialStart(this.f16813a, a.mo7246c());
            DownloadConnection.AbstractC3613a a3 = a.mo7253a();
            a2.connectTrialEnd(this.f16813a, a3.mo7245d(), a3.mo7243f());
            this.f16816d = C3609c.m7259b(a3.mo7248b(HttpConstants.Header.CONTENT_LENGTH));
        } finally {
            a.mo7249b();
        }
    }

    /* renamed from: b */
    private static boolean m7196b(String str) {
        return str != null && str.equals("chunked");
    }

    /* renamed from: c */
    private static long m7193c(String str) {
        if (str == null) {
            return -1L;
        }
        String[] split = str.split("/");
        if (split.length >= 2) {
            try {
                return Long.parseLong(split[1]);
            } catch (NumberFormatException unused) {
                C3609c.m7265a("ConnectTrial", "parse instance length failed with " + str);
            }
        }
        return -1L;
    }
}
