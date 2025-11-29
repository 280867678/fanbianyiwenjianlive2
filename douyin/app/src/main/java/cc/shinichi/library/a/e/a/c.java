package cc.shinichi.library.a.e.a;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.e0;
import okio.e;
import okio.h;
import okio.o;
import okio.x;

/* compiled from: ProgressResponseBody.java */
/* loaded from: classes.dex */
public class c extends e0 {
    private static final Handler t0 = new Handler(Looper.getMainLooper());
    private String p0;
    private b q0;
    private e0 r0;
    private e s0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProgressResponseBody.java */
    /* loaded from: classes.dex */
    public class a extends h {
        long p0;
        long q0;

        /* compiled from: ProgressResponseBody.java */
        /* renamed from: cc.shinichi.library.a.e.a.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0104a implements Runnable {
            RunnableC0104a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b bVar = c.this.q0;
                String str = c.this.p0;
                a aVar = a.this;
                bVar.a(str, aVar.p0, c.this.T());
            }
        }

        a(x xVar) {
            super(xVar);
        }

        @Override // okio.h, okio.x
        public long c(@NonNull okio.c cVar, long j) throws IOException {
            long c2 = super.c(cVar, j);
            this.p0 += c2 == -1 ? 0L : c2;
            if (c.this.q0 != null) {
                long j2 = this.q0;
                long j3 = this.p0;
                if (j2 != j3) {
                    this.q0 = j3;
                    c.t0.post(new RunnableC0104a());
                }
            }
            return c2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProgressResponseBody.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(String str, long j, long j2);
    }

    public c(String str, b bVar, e0 e0Var) {
        this.p0 = str;
        this.q0 = bVar;
        this.r0 = e0Var;
    }

    @Override // okhttp3.e0
    public long T() {
        return this.r0.T();
    }

    @Override // okhttp3.e0
    public okhttp3.x U() {
        return this.r0.U();
    }

    @Override // okhttp3.e0
    public e V() {
        if (this.s0 == null) {
            this.s0 = o.a(b(this.r0.V()));
        }
        return this.s0;
    }

    private x b(x xVar) {
        return new a(xVar);
    }
}
