package com.liulishuo.okdownload.p380a.p388h;

import com.liulishuo.okdownload.p380a.p383c.DownloadConnection;
import com.liulishuo.okdownload.p380a.p385e.DownloadCache;
import com.liulishuo.okdownload.p380a.p385e.DownloadChain;
import com.liulishuo.okdownload.p380a.p386f.InterruptException;
import com.liulishuo.okdownload.p380a.p386f.RetryException;
import com.liulishuo.okdownload.p380a.p388h.AbstractC3641c;
import java.io.IOException;

/* renamed from: com.liulishuo.okdownload.a.h.d */
/* loaded from: classes.dex */
public class RetryInterceptor implements AbstractC3641c.AbstractC3642a, AbstractC3641c.AbstractC3643b {
    @Override // com.liulishuo.okdownload.p380a.p388h.AbstractC3641c.AbstractC3642a
    /* renamed from: a */
    public DownloadConnection.AbstractC3613a mo7073a(DownloadChain fVar) throws IOException {
        DownloadCache e = fVar.m7142e();
        while (true) {
            try {
                if (!e.m7171j()) {
                    return fVar.m7135l();
                }
                throw InterruptException.f16865a;
            } catch (IOException e2) {
                if (e2 instanceof RetryException) {
                    fVar.m7137j();
                } else {
                    fVar.m7142e().m7176e(e2);
                    fVar.m7141f().m7089d(fVar.m7143d());
                    throw e2;
                }
            }
        }
    }

    @Override // com.liulishuo.okdownload.p380a.p388h.AbstractC3641c.AbstractC3643b
    /* renamed from: b */
    public long mo7072b(DownloadChain fVar) throws IOException {
        try {
            return fVar.m7134m();
        } catch (IOException e) {
            fVar.m7142e().m7176e(e);
            throw e;
        }
    }
}
