package com.liulishuo.okdownload.p380a.p388h;

import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.p380a.p384d.CallbackDispatcher;
import com.liulishuo.okdownload.p380a.p385e.DownloadChain;
import com.liulishuo.okdownload.p380a.p386f.InterruptException;
import com.liulishuo.okdownload.p380a.p387g.MultiPointOutputStream;
import com.liulishuo.okdownload.p380a.p388h.AbstractC3641c;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.liulishuo.okdownload.a.h.b */
/* loaded from: classes.dex */
public class FetchDataInterceptor implements AbstractC3641c.AbstractC3643b {

    /* renamed from: a */
    private final InputStream f16908a;

    /* renamed from: b */
    private final byte[] f16909b;

    /* renamed from: c */
    private final MultiPointOutputStream f16910c;

    /* renamed from: d */
    private final int f16911d;

    /* renamed from: e */
    private final DownloadTask f16912e;

    /* renamed from: f */
    private final CallbackDispatcher f16913f = OkDownload.m7017j().m7025b();

    public FetchDataInterceptor(int i, InputStream inputStream, MultiPointOutputStream dVar, DownloadTask cVar) {
        this.f16911d = i;
        this.f16908a = inputStream;
        this.f16909b = new byte[cVar.m7051n()];
        this.f16910c = dVar;
        this.f16912e = cVar;
    }

    @Override // com.liulishuo.okdownload.p380a.p388h.AbstractC3641c.AbstractC3643b
    /* renamed from: b */
    public long mo7072b(DownloadChain fVar) throws IOException {
        if (!fVar.m7142e().m7171j()) {
            OkDownload.m7017j().m7020g().m7117b(fVar.m7146b());
            int read = this.f16908a.read(this.f16909b);
            if (read == -1) {
                return read;
            }
            this.f16910c.m7101a(this.f16911d, this.f16909b, read);
            long j = read;
            fVar.m7145b(j);
            if (this.f16913f.m7235a(this.f16912e)) {
                fVar.m7139h();
            }
            return j;
        }
        throw InterruptException.f16865a;
    }
}
