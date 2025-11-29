package e.n.a.i;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import e.n.a.i.f;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* compiled from: ProgressResponseBody.java */
/* loaded from: classes.dex */
public class f extends ResponseBody {

    /* renamed from: f  reason: collision with root package name */
    public static final Handler f11477f = new Handler(Looper.getMainLooper());

    /* renamed from: b  reason: collision with root package name */
    public String f11478b;

    /* renamed from: c  reason: collision with root package name */
    public b f11479c;

    /* renamed from: d  reason: collision with root package name */
    public ResponseBody f11480d;

    /* renamed from: e  reason: collision with root package name */
    public BufferedSource f11481e;

    /* compiled from: ProgressResponseBody.java */
    /* loaded from: classes.dex */
    public class a extends ForwardingSource {

        /* renamed from: b  reason: collision with root package name */
        public long f11482b;

        /* renamed from: c  reason: collision with root package name */
        public long f11483c;

        public a(Source source) {
            super(source);
        }

        public /* synthetic */ void a() {
            f.this.f11479c.a(f.this.f11478b, this.f11482b, f.this.contentLength());
        }

        @Override // okio.ForwardingSource, okio.Source
        public long read(@NonNull Buffer buffer, long j) throws IOException {
            long read = super.read(buffer, j);
            this.f11482b += read == -1 ? 0L : read;
            if (f.this.f11479c != null) {
                long j2 = this.f11483c;
                long j3 = this.f11482b;
                if (j2 != j3) {
                    this.f11483c = j3;
                    f.f11477f.post(new Runnable() { // from class: e.n.a.i.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            f.a.this.a();
                        }
                    });
                }
            }
            return read;
        }
    }

    /* compiled from: ProgressResponseBody.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(String str, long j, long j2);
    }

    public f(String str, b bVar, ResponseBody responseBody) {
        this.f11478b = str;
        this.f11479c = bVar;
        this.f11480d = responseBody;
    }

    @Override // okhttp3.ResponseBody
    public long contentLength() {
        return this.f11480d.contentLength();
    }

    @Override // okhttp3.ResponseBody
    public MediaType contentType() {
        return this.f11480d.contentType();
    }

    @Override // okhttp3.ResponseBody
    public BufferedSource source() {
        if (this.f11481e == null) {
            this.f11481e = Okio.buffer(a(this.f11480d.source()));
        }
        return this.f11481e;
    }

    public final Source a(Source source) {
        return new a(source);
    }
}
