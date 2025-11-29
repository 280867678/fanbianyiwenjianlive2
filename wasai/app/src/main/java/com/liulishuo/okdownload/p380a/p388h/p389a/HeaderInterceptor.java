package com.liulishuo.okdownload.p380a.p388h.p389a;

import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.p380a.C3609c;
import com.liulishuo.okdownload.p380a.p381a.BlockInfo;
import com.liulishuo.okdownload.p380a.p381a.BreakpointInfo;
import com.liulishuo.okdownload.p380a.p383c.DownloadConnection;
import com.liulishuo.okdownload.p380a.p385e.DownloadChain;
import com.liulishuo.okdownload.p380a.p386f.InterruptException;
import com.liulishuo.okdownload.p380a.p388h.AbstractC3641c;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.liulishuo.okdownload.a.h.a.b */
/* loaded from: classes.dex */
public class HeaderInterceptor implements AbstractC3641c.AbstractC3642a {
    @Override // com.liulishuo.okdownload.p380a.p388h.AbstractC3641c.AbstractC3642a
    /* renamed from: a */
    public DownloadConnection.AbstractC3613a mo7073a(DownloadChain fVar) throws IOException {
        BlockInfo a;
        long j;
        BreakpointInfo c = fVar.m7144c();
        DownloadConnection g = fVar.m7140g();
        DownloadTask b = fVar.m7146b();
        Map<String, List<String>> b2 = b.m7060b();
        if (b2 != null) {
            C3609c.m7262a(b2, g);
        }
        if (b2 == null || !b2.containsKey(HttpConstants.Header.USER_AGENT)) {
            C3609c.m7270a(g);
        }
        int d = fVar.m7143d();
        if (c.m7316a(d) != null) {
            g.a("Range", ("bytes=" + a.m7322b() + "-") + a.m7320d());
            C3609c.m7258b("HeaderInterceptor", "AssembleHeaderRange (" + b.mo7037c() + ") block(" + d + ") downloadFrom(" + a.m7322b() + ") currentOffset(" + a.m7324a() + ")");
            String h = c.m7304h();
            if (!C3609c.m7267a((CharSequence) h)) {
                g.a(COSRequestHeaderKey.IF_MATCH, h);
            }
            if (!fVar.m7142e().m7171j()) {
                OkDownload.m7017j().m7025b().m7236a().connectStart(b, d, g.mo7246c());
                DownloadConnection.AbstractC3613a l = fVar.m7135l();
                if (!fVar.m7142e().m7171j()) {
                    Map<String, List<String>> f = l.mo7243f();
                    if (f == null) {
                        f = new HashMap<>();
                    }
                    OkDownload.m7017j().m7025b().m7236a().connectEnd(b, d, l.mo7245d(), f);
                    OkDownload.m7017j().m7020g().m7126a(l, d, c).m7114a();
                    String b3 = l.mo7248b(HttpConstants.Header.CONTENT_LENGTH);
                    if (b3 == null || b3.length() == 0) {
                        j = C3609c.m7254d(l.mo7248b(HttpConstants.Header.CONTENT_RANGE));
                    } else {
                        j = C3609c.m7259b(b3);
                    }
                    fVar.m7147a(j);
                    return l;
                }
                throw InterruptException.f16865a;
            }
            throw InterruptException.f16865a;
        }
        throw new IOException("No block-info found on " + d);
    }
}
