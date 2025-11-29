package com.wasai.apk.p439k.p440a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.IOException;
import p054c.MediaType;
import p054c.RequestBody;
import p462d.Buffer;
import p462d.BufferedSink;
import p462d.ForwardingSink;
import p462d.Okio;
import p462d.Sink;

/* renamed from: com.wasai.apk.k.a.a */
/* loaded from: classes2.dex */
public class ProgressRequestBody extends RequestBody {

    /* renamed from: a */
    private RequestBody f23096a;

    /* renamed from: b */
    private AbstractC6055b f23097b;

    /* renamed from: c */
    private HandlerC6054a f23098c;

    /* renamed from: d */
    private BufferedSink f23099d;

    /* compiled from: ProgressRequestBody.java */
    /* renamed from: com.wasai.apk.k.a.a$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6055b {
        /* renamed from: a */
        void mo3730a(long j, long j2);
    }

    /* compiled from: ProgressRequestBody.java */
    /* renamed from: com.wasai.apk.k.a.a$c */
    /* loaded from: classes2.dex */
    public class C6056c {

        /* renamed from: b */
        private long f23105b;

        /* renamed from: c */
        private long f23106c;

        public C6056c(long j, long j2) {
            this.f23105b = 0L;
            this.f23106c = 0L;
            this.f23105b = j;
            this.f23106c = j2;
        }

        /* renamed from: a */
        public long m3781a() {
            return this.f23105b;
        }

        /* renamed from: b */
        public long m3780b() {
            return this.f23106c;
        }
    }

    public ProgressRequestBody(RequestBody abVar, AbstractC6055b bVar) {
        this.f23096a = abVar;
        this.f23097b = bVar;
        if (this.f23098c == null) {
            this.f23098c = new HandlerC6054a();
        }
    }

    /* compiled from: ProgressRequestBody.java */
    /* renamed from: com.wasai.apk.k.a.a$a */
    /* loaded from: classes2.dex */
    class HandlerC6054a extends Handler {
        public HandlerC6054a() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                C6056c cVar = (C6056c) message.obj;
                if (ProgressRequestBody.this.f23097b != null) {
                    ProgressRequestBody.this.f23097b.mo3730a(cVar.m3781a(), cVar.m3780b());
                }
            }
        }
    }

    @Override // p054c.RequestBody
    public MediaType contentType() {
        return this.f23096a.contentType();
    }

    @Override // p054c.RequestBody
    public long contentLength() throws IOException {
        return this.f23096a.contentLength();
    }

    @Override // p054c.RequestBody
    public void writeTo(BufferedSink dVar) throws IOException {
        if (this.f23099d == null) {
            this.f23099d = Okio.m260a(m3783a(dVar));
        }
        this.f23096a.writeTo(this.f23099d);
        this.f23099d.flush();
    }

    /* renamed from: a */
    private Sink m3783a(BufferedSink dVar) {
        return new ForwardingSink(dVar) { // from class: com.wasai.apk.k.a.a.1

            /* renamed from: a */
            long f23100a = 0;

            /* renamed from: b */
            long f23101b = 0;

            @Override // p462d.ForwardingSink, p462d.Sink
            public void write(Buffer cVar, long j) throws IOException {
                super.write(cVar, j);
                if (this.f23101b == 0) {
                    this.f23101b = ProgressRequestBody.this.contentLength();
                }
                this.f23100a += j;
                Message obtain = Message.obtain();
                obtain.what = 1;
                obtain.obj = new C6056c(this.f23100a, this.f23101b);
                ProgressRequestBody.this.f23098c.sendMessage(obtain);
            }
        };
    }
}
