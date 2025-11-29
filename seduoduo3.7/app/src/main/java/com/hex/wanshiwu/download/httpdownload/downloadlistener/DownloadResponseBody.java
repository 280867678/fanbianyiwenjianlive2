package com.hex.wanshiwu.download.httpdownload.downloadlistener;

import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* loaded from: classes2.dex */
public class DownloadResponseBody extends ResponseBody {

    /* renamed from: b */
    public ResponseBody f28602b;

    /* renamed from: c */
    public DownloadProgressListener f28603c;

    /* renamed from: d */
    public BufferedSource f28604d;

    public DownloadResponseBody(ResponseBody responseBody, DownloadProgressListener downloadProgressListener) {
        this.f28602b = responseBody;
        this.f28603c = downloadProgressListener;
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: e */
    public long mo224e() {
        return this.f28602b.mo224e();
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: f */
    public MediaType mo223f() {
        return this.f28602b.mo223f();
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: g */
    public BufferedSource mo222g() {
        if (this.f28604d == null) {
            this.f28604d = Okio.m2498a(m14907b(this.f28602b.mo222g()));
        }
        return this.f28604d;
    }

    /* renamed from: b */
    public final Source m14907b(Source source) {
        return new ForwardingSource(source) { // from class: com.hex.wanshiwu.download.httpdownload.downloadlistener.DownloadResponseBody.1

            /* renamed from: b */
            public long f28605b = 0;

            @Override // okio.ForwardingSource, okio.Source
            /* renamed from: c */
            public long mo225c(@NonNull Buffer buffer, long j) throws IOException {
                long c = super.mo225c(buffer, j);
                int i = (c > (-1L) ? 1 : (c == (-1L) ? 0 : -1));
                this.f28605b += i != 0 ? c : 0L;
                if (DownloadResponseBody.this.f28603c != null) {
                    DownloadResponseBody.this.f28603c.mo14910a(this.f28605b, DownloadResponseBody.this.f28602b.mo224e(), i == 0);
                }
                return c;
            }
        };
    }
}
