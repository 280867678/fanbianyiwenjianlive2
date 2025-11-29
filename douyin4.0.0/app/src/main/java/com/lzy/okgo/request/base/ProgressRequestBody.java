package com.lzy.okgo.request.base;

import com.lzy.okgo.model.Progress;
import com.lzy.okgo.p280b.Callback;
import com.lzy.okgo.p286f.HttpUtils;
import com.lzy.okgo.p286f.OkLogger;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.C7593c;
import okio.ForwardingSink;
import okio.Okio;
import okio.Sink;

/* renamed from: com.lzy.okgo.request.base.b */
/* loaded from: classes2.dex */
public class ProgressRequestBody<T> extends RequestBody {

    /* renamed from: a */
    public RequestBody f28393a;

    /* renamed from: b */
    private Callback<T> f28394b;

    /* renamed from: c */
    private AbstractC5028b f28395c;

    /* compiled from: ProgressRequestBody.java */
    /* renamed from: com.lzy.okgo.request.base.b$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5028b {
        /* renamed from: a */
        void mo6041a(Progress progress);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ProgressRequestBody(RequestBody acVar, Callback<T> cVar) {
        this.f28393a = acVar;
        this.f28394b = cVar;
    }

    @Override // okhttp3.RequestBody
    /* renamed from: a */
    public MediaType mo935a() {
        return this.f28393a.mo935a();
    }

    @Override // okhttp3.RequestBody
    /* renamed from: b */
    public long mo930b() {
        try {
            return this.f28393a.mo930b();
        } catch (IOException e) {
            OkLogger.m12547a(e);
            return -1L;
        }
    }

    @Override // okhttp3.RequestBody
    /* renamed from: a */
    public void mo932a(BufferedSink dVar) throws IOException {
        BufferedSink a = Okio.m708a(new C5026a(dVar));
        this.f28393a.mo932a(a);
        a.flush();
    }

    /* compiled from: ProgressRequestBody.java */
    /* renamed from: com.lzy.okgo.request.base.b$a */
    /* loaded from: classes2.dex */
    private final class C5026a extends ForwardingSink {

        /* renamed from: b */
        private Progress f28399b = new Progress();

        C5026a(Sink wVar) {
            super(wVar);
            this.f28399b.totalSize = ProgressRequestBody.this.mo930b();
        }

        @Override // okio.ForwardingSink, okio.Sink
        /* renamed from: a_ */
        public void mo615a_(C7593c cVar, long j) throws IOException {
            super.mo615a_(cVar, j);
            Progress.changeProgress(this.f28399b, j, new Progress.AbstractC5023a() { // from class: com.lzy.okgo.request.base.b.a.1
                @Override // com.lzy.okgo.model.Progress.AbstractC5023a
                /* renamed from: a */
                public void mo12497a(Progress progress) {
                    if (ProgressRequestBody.this.f28395c != null) {
                        ProgressRequestBody.this.f28395c.mo6041a(progress);
                    } else {
                        ProgressRequestBody.this.m12502a(progress);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12502a(final Progress progress) {
        HttpUtils.m12620a(new Runnable() { // from class: com.lzy.okgo.request.base.b.1
            @Override // java.lang.Runnable
            public void run() {
                if (ProgressRequestBody.this.f28394b != null) {
                    ProgressRequestBody.this.f28394b.uploadProgress(progress);
                }
            }
        });
    }

    /* renamed from: a */
    public void m12501a(AbstractC5028b bVar) {
        this.f28395c = bVar;
    }
}
