package com.zhy.p455a.p456a.p460d;

import java.io.IOException;
import p054c.MediaType;
import p054c.RequestBody;
import p462d.Buffer;
import p462d.BufferedSink;
import p462d.ForwardingSink;
import p462d.Okio;
import p462d.Sink;

/* renamed from: com.zhy.a.a.d.a */
/* loaded from: classes2.dex */
public class CountingRequestBody extends RequestBody {

    /* renamed from: a */
    protected RequestBody f26168a;

    /* renamed from: b */
    protected AbstractC6813b f26169b;

    /* renamed from: c */
    protected C6812a f26170c;

    /* compiled from: CountingRequestBody.java */
    /* renamed from: com.zhy.a.a.d.a$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6813b {
        /* renamed from: a */
        void mo356a(long j, long j2);
    }

    public CountingRequestBody(RequestBody abVar, AbstractC6813b bVar) {
        this.f26168a = abVar;
        this.f26169b = bVar;
    }

    @Override // p054c.RequestBody
    public MediaType contentType() {
        return this.f26168a.contentType();
    }

    @Override // p054c.RequestBody
    public long contentLength() {
        try {
            return this.f26168a.contentLength();
        } catch (IOException e) {
            e.printStackTrace();
            return -1L;
        }
    }

    @Override // p054c.RequestBody
    public void writeTo(BufferedSink dVar) throws IOException {
        this.f26170c = new C6812a(dVar);
        BufferedSink a = Okio.m260a(this.f26170c);
        this.f26168a.writeTo(a);
        a.flush();
    }

    /* compiled from: CountingRequestBody.java */
    /* renamed from: com.zhy.a.a.d.a$a */
    /* loaded from: classes2.dex */
    protected final class C6812a extends ForwardingSink {

        /* renamed from: b */
        private long f26172b = 0;

        public C6812a(Sink rVar) {
            super(rVar);
        }

        @Override // p462d.ForwardingSink, p462d.Sink
        public void write(Buffer cVar, long j) throws IOException {
            super.write(cVar, j);
            this.f26172b += j;
            CountingRequestBody.this.f26169b.mo356a(this.f26172b, CountingRequestBody.this.contentLength());
        }
    }
}
