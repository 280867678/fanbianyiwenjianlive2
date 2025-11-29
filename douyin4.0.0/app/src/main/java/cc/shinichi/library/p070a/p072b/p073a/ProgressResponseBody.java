package cc.shinichi.library.p070a.p072b.p073a;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.AbstractC7607x;
import okio.BufferedSource;
import okio.C7593c;
import okio.ForwardingSource;
import okio.Okio;

/* renamed from: cc.shinichi.library.a.b.a.c */
/* loaded from: classes.dex */
public class ProgressResponseBody extends ResponseBody {

    /* renamed from: a */
    private static final Handler f10121a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    private String f10122b;

    /* renamed from: c */
    private AbstractC1436a f10123c;

    /* renamed from: d */
    private ResponseBody f10124d;

    /* renamed from: e */
    private BufferedSource f10125e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProgressResponseBody.java */
    /* renamed from: cc.shinichi.library.a.b.a.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC1436a {
        /* renamed from: a */
        void mo34234a(String str, long j, long j2);
    }

    public ProgressResponseBody(String str, AbstractC1436a aVar, ResponseBody aeVar) {
        this.f10122b = str;
        this.f10123c = aVar;
        this.f10124d = aeVar;
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: a */
    public MediaType mo1571a() {
        return this.f10124d.mo1571a();
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: b */
    public long mo1570b() {
        return this.f10124d.mo1570b();
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: c */
    public BufferedSource mo1569c() {
        if (this.f10125e == null) {
            this.f10125e = Okio.m707a(m34237a(this.f10124d.mo1569c()));
        }
        return this.f10125e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProgressResponseBody.java */
    /* renamed from: cc.shinichi.library.a.b.a.c$1 */
    /* loaded from: classes.dex */
    public class C14341 extends ForwardingSource {

        /* renamed from: a */
        long f10126a;

        /* renamed from: b */
        long f10127b;

        C14341(AbstractC7607x xVar) {
            super(xVar);
        }

        @Override // okio.ForwardingSource, okio.AbstractC7607x
        /* renamed from: a */
        public long mo613a(@NonNull C7593c cVar, long j) throws IOException {
            long a = super.mo613a(cVar, j);
            this.f10126a += a == -1 ? 0L : a;
            if (ProgressResponseBody.this.f10123c != null) {
                long j2 = this.f10127b;
                long j3 = this.f10126a;
                if (j2 != j3) {
                    this.f10127b = j3;
                    ProgressResponseBody.f10121a.post(new Runnable() { // from class: cc.shinichi.library.a.b.a.c.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ProgressResponseBody.this.f10123c.mo34234a(ProgressResponseBody.this.f10122b, C14341.this.f10126a, ProgressResponseBody.this.mo1570b());
                        }
                    });
                }
            }
            return a;
        }
    }

    /* renamed from: a */
    private AbstractC7607x m34237a(AbstractC7607x xVar) {
        return new C14341(xVar);
    }
}
