package com.lzy.okgo.request.base;

import c.f.a.i.d;
import com.lzy.okgo.model.Progress;
import java.io.IOException;
import okhttp3.c0;
import okhttp3.x;
import okio.g;
import okio.o;
import okio.w;

/* compiled from: ProgressRequestBody.java */
/* loaded from: classes2.dex */
public class b<T> extends c0 {

    /* renamed from: a  reason: collision with root package name */
    public c0 f8149a;

    /* renamed from: b  reason: collision with root package name */
    private c.f.a.e.c<T> f8150b;

    /* renamed from: c  reason: collision with root package name */
    private c f8151c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProgressRequestBody.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        final /* synthetic */ Progress o0;

        a(Progress progress) {
            this.o0 = progress;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f8150b != null) {
                b.this.f8150b.uploadProgress(this.o0);
            }
        }
    }

    /* compiled from: ProgressRequestBody.java */
    /* renamed from: com.lzy.okgo.request.base.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    private final class C0278b extends g {
        private Progress p0 = new Progress();

        /* compiled from: ProgressRequestBody.java */
        /* renamed from: com.lzy.okgo.request.base.b$b$a */
        /* loaded from: classes2.dex */
        class a implements Progress.a {
            a() {
            }

            @Override // com.lzy.okgo.model.Progress.a
            public void a(Progress progress) {
                if (b.this.f8151c != null) {
                    b.this.f8151c.uploadProgress(progress);
                } else {
                    b.this.a(progress);
                }
            }
        }

        C0278b(w wVar) {
            super(wVar);
            this.p0.totalSize = b.this.a();
        }

        @Override // okio.g, okio.w
        public void b(okio.c cVar, long j) throws IOException {
            super.b(cVar, j);
            Progress.changeProgress(this.p0, j, new a());
        }
    }

    /* compiled from: ProgressRequestBody.java */
    /* loaded from: classes2.dex */
    public interface c {
        void uploadProgress(Progress progress);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(c0 c0Var, c.f.a.e.c<T> cVar) {
        this.f8149a = c0Var;
        this.f8150b = cVar;
    }

    @Override // okhttp3.c0
    public x b() {
        return this.f8149a.b();
    }

    @Override // okhttp3.c0
    public long a() {
        try {
            return this.f8149a.a();
        } catch (IOException e) {
            d.a(e);
            return -1L;
        }
    }

    @Override // okhttp3.c0
    public void a(okio.d dVar) throws IOException {
        okio.d a2 = o.a(new C0278b(dVar));
        this.f8149a.a(a2);
        a2.flush();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Progress progress) {
        c.f.a.i.b.a(new a(progress));
    }

    public void a(c cVar) {
        this.f8151c = cVar;
    }
}
