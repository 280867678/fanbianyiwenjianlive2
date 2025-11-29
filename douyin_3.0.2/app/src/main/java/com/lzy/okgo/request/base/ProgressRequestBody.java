package com.lzy.okgo.request.base;

import com.lzy.okgo.model.Progress;
import com.lzy.okgo.p256b.Callback;
import com.lzy.okgo.p262f.HttpUtils;
import com.lzy.okgo.p262f.OkLogger;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.C6525c;
import okio.ForwardingSink;
import okio.Okio;
import okio.Sink;

/* renamed from: com.lzy.okgo.request.base.b */
/* loaded from: classes2.dex */
public class ProgressRequestBody<T> extends RequestBody {

    /* renamed from: a */
    public RequestBody f26209a;

    /* renamed from: b */
    private Callback<T> f26210b;

    /* renamed from: c */
    private AbstractC4639b f26211c;

    /* compiled from: ProgressRequestBody.java */
    /* renamed from: com.lzy.okgo.request.base.b$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4639b {
        /* renamed from: a */
        void mo6117a(Progress progress);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ProgressRequestBody(RequestBody acVar, Callback<T> cVar) {
        this.f26209a = acVar;
        this.f26210b = cVar;
    }

    @Override // okhttp3.RequestBody
    /* renamed from: a */
    public MediaType mo935a() {
        return this.f26209a.mo935a();
    }

    @Override // okhttp3.RequestBody
    /* renamed from: b */
    public long mo930b() {
        try {
            return this.f26209a.mo930b();
        } catch (IOException e) {
            OkLogger.m10135a(e);
            return -1L;
        }
    }

    @Override // okhttp3.RequestBody
    /* renamed from: a */
    public void mo932a(BufferedSink dVar) throws IOException {
        BufferedSink a = Okio.m708a(new C4637a(dVar));
        this.f26209a.mo932a(a);
        a.flush();
    }

    /* compiled from: ProgressRequestBody.java */
    /* renamed from: com.lzy.okgo.request.base.b$a */
    /* loaded from: classes2.dex */
    private final class C4637a extends ForwardingSink {

        /* renamed from: b */
        private Progress f26215b = new Progress();

        C4637a(Sink wVar) {
            super(wVar);
            this.f26215b.totalSize = ProgressRequestBody.this.mo930b();
        }

        @Override // okio.ForwardingSink, okio.Sink
        /* renamed from: a_ */
        public void mo615a_(C6525c cVar, long j) throws IOException {
            super.mo615a_(cVar, j);
            Progress.changeProgress(this.f26215b, j, new Progress.AbstractC4634a() { // from class: com.lzy.okgo.request.base.b.a.1
                @Override // com.lzy.okgo.model.Progress.AbstractC4634a
                /* renamed from: a */
                public void mo10085a(Progress progress) {
                    if (ProgressRequestBody.this.f26211c != null) {
                        ProgressRequestBody.this.f26211c.mo6117a(progress);
                    } else {
                        ProgressRequestBody.this.m10090a(progress);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10090a(final Progress progress) {
        HttpUtils.m10207a(new Runnable() { // from class: com.lzy.okgo.request.base.b.1
            @Override // java.lang.Runnable
            public void run() {
                if (ProgressRequestBody.this.f26210b != null) {
                    ProgressRequestBody.this.f26210b.uploadProgress(progress);
                }
            }
        });
    }

    /* renamed from: a */
    public void m10089a(AbstractC4639b bVar) {
        this.f26211c = bVar;
    }
}
