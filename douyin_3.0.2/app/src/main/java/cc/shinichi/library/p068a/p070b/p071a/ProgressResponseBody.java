package cc.shinichi.library.p068a.p070b.p071a;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.AbstractC6539x;
import okio.BufferedSource;
import okio.C6525c;
import okio.ForwardingSource;
import okio.Okio;

/* renamed from: cc.shinichi.library.a.b.a.c */
/* loaded from: classes.dex */
public class ProgressResponseBody extends ResponseBody {

    /* renamed from: a */
    private static final Handler f8597a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    private String f8598b;

    /* renamed from: c */
    private AbstractC1231a f8599c;

    /* renamed from: d */
    private ResponseBody f8600d;

    /* renamed from: e */
    private BufferedSource f8601e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProgressResponseBody.java */
    /* renamed from: cc.shinichi.library.a.b.a.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC1231a {
        /* renamed from: a */
        void mo30377a(String str, long j, long j2);
    }

    public ProgressResponseBody(String str, AbstractC1231a aVar, ResponseBody aeVar) {
        this.f8598b = str;
        this.f8599c = aVar;
        this.f8600d = aeVar;
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: a */
    public MediaType mo1571a() {
        return this.f8600d.mo1571a();
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: b */
    public long mo1570b() {
        return this.f8600d.mo1570b();
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: c */
    public BufferedSource mo1569c() {
        if (this.f8601e == null) {
            this.f8601e = Okio.m707a(m30380a(this.f8600d.mo1569c()));
        }
        return this.f8601e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProgressResponseBody.java */
    /* renamed from: cc.shinichi.library.a.b.a.c$1 */
    /* loaded from: classes.dex */
    public class C12291 extends ForwardingSource {

        /* renamed from: a */
        long f8602a;

        /* renamed from: b */
        long f8603b;

        C12291(AbstractC6539x xVar) {
            super(xVar);
        }

        @Override // okio.ForwardingSource, okio.AbstractC6539x
        /* renamed from: a */
        public long mo613a(@NonNull C6525c cVar, long j) throws IOException {
            long a = super.mo613a(cVar, j);
            this.f8602a += a == -1 ? 0L : a;
            if (ProgressResponseBody.this.f8599c != null) {
                long j2 = this.f8603b;
                long j3 = this.f8602a;
                if (j2 != j3) {
                    this.f8603b = j3;
                    ProgressResponseBody.f8597a.post(new Runnable() { // from class: cc.shinichi.library.a.b.a.c.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ProgressResponseBody.this.f8599c.mo30377a(ProgressResponseBody.this.f8598b, C12291.this.f8602a, ProgressResponseBody.this.mo1570b());
                        }
                    });
                }
            }
            return a;
        }
    }

    /* renamed from: a */
    private AbstractC6539x m30380a(AbstractC6539x xVar) {
        return new C12291(xVar);
    }
}
