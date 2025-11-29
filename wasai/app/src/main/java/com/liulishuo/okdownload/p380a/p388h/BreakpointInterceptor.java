package com.liulishuo.okdownload.p380a.p388h;

import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.p380a.C3609c;
import com.liulishuo.okdownload.p380a.p381a.BlockInfo;
import com.liulishuo.okdownload.p380a.p381a.BreakpointInfo;
import com.liulishuo.okdownload.p380a.p382b.ResumeFailedCause;
import com.liulishuo.okdownload.p380a.p383c.DownloadConnection;
import com.liulishuo.okdownload.p380a.p385e.DownloadChain;
import com.liulishuo.okdownload.p380a.p386f.InterruptException;
import com.liulishuo.okdownload.p380a.p386f.RetryException;
import com.liulishuo.okdownload.p380a.p387g.MultiPointOutputStream;
import com.liulishuo.okdownload.p380a.p388h.AbstractC3641c;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.liulishuo.okdownload.a.h.a */
/* loaded from: classes.dex */
public class BreakpointInterceptor implements AbstractC3641c.AbstractC3642a, AbstractC3641c.AbstractC3643b {

    /* renamed from: a */
    private static final Pattern f16907a = Pattern.compile(".*\\d+ *- *(\\d+) */ *\\d+");

    @Override // com.liulishuo.okdownload.p380a.p388h.AbstractC3641c.AbstractC3642a
    /* renamed from: a */
    public DownloadConnection.AbstractC3613a mo7073a(DownloadChain fVar) throws IOException {
        DownloadConnection.AbstractC3613a l = fVar.m7135l();
        BreakpointInfo c = fVar.m7144c();
        if (!fVar.m7142e().m7171j()) {
            if (c.m7307e() == 1 && !c.m7310b()) {
                long a = m7075a(l);
                long g = c.m7305g();
                if (a > 0 && a != g) {
                    C3609c.m7258b("BreakpointInterceptor", "SingleBlock special check: the response instance-length[" + a + "] isn't equal to the instance length from trial-connection[" + g + "]");
                    boolean z = false;
                    if (c.m7316a(0).m7322b() != 0) {
                        z = true;
                    }
                    BlockInfo aVar = new BlockInfo(0L, a);
                    c.m7308d();
                    c.m7315a(aVar);
                    if (!z) {
                        OkDownload.m7017j().m7025b().m7236a().downloadFromBeginning(fVar.m7146b(), c, ResumeFailedCause.CONTENT_LENGTH_CHANGED);
                    } else {
                        C3609c.m7265a("BreakpointInterceptor", "Discard breakpoint because of on this special case, we have to download from beginning");
                        throw new RetryException("Discard breakpoint because of on this special case, we have to download from beginning");
                    }
                }
            }
            try {
                if (fVar.m7131p().mo7296a(c)) {
                    return l;
                }
                throw new IOException("Update store failed!");
            } catch (Exception e) {
                throw new IOException("Update store failed!", e);
            }
        } else {
            throw InterruptException.f16865a;
        }
    }

    @Override // com.liulishuo.okdownload.p380a.p388h.AbstractC3641c.AbstractC3643b
    /* renamed from: b */
    public long mo7072b(DownloadChain fVar) throws IOException {
        long a = fVar.m7149a();
        int d = fVar.m7143d();
        boolean z = a != -1;
        long j = 0;
        MultiPointOutputStream f = fVar.m7141f();
        while (true) {
            try {
                long n = fVar.m7133n();
                if (n == -1) {
                    break;
                }
                j += n;
            } finally {
                fVar.m7139h();
                if (!fVar.m7142e().m7179d()) {
                    f.m7102a(d);
                }
            }
        }
        if (z) {
            f.m7093b(d);
            if (j != a) {
                throw new IOException("Fetch-length isn't equal to the response content-length, " + j + "!= " + a);
            }
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    long m7075a(com.liulishuo.okdownload.p380a.p383c.DownloadConnection.AbstractC3613a r7) {
        /*
            r6 = this;
            java.lang.String r0 = "Content-Range"
            java.lang.String r0 = r7.mo7248b(r0)
            boolean r1 = com.liulishuo.okdownload.p380a.C3609c.m7267a(r0)
            r2 = 0
            if (r1 != 0) goto L_0x001a
            long r0 = m7074a(r0)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x001a
            r4 = 1
            long r0 = r0 + r4
            goto L_0x001c
        L_0x001a:
            r0 = -1
        L_0x001c:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x0030
            java.lang.String r2 = "Content-Length"
            java.lang.String r7 = r7.mo7248b(r2)
            boolean r2 = com.liulishuo.okdownload.p380a.C3609c.m7267a(r7)
            if (r2 != 0) goto L_0x0030
            long r0 = java.lang.Long.parseLong(r7)
        L_0x0030:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.okdownload.p380a.p388h.BreakpointInterceptor.m7075a(com.liulishuo.okdownload.a.c.a$a):long");
    }

    /* renamed from: a */
    static long m7074a(String str) {
        Matcher matcher = f16907a.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }
}
