package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.fm.openinstall.c.b;
import com.fm.openinstall.c.c;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: y6  reason: default package */
/* loaded from: classes.dex */
public abstract class y6 implements Runnable {
    private Handler a = new Handler(Looper.getMainLooper());
    private ExecutorService b;
    private w6 c;
    private long d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y6(ExecutorService executorService, w6 w6Var, long j) {
        c8.a(y6.class);
        this.b = executorService;
        this.c = w6Var;
        this.d = j;
    }

    public abstract b a(long j);

    public void a(String str) {
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar;
        Future submit = this.b.submit(new z6(this));
        try {
            bVar = (b) submit.get(this.d, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            submit.cancel(true);
            b bVar2 = new b(c.ERROR, -4);
            bVar2.a("request timeout : " + e.getMessage());
            bVar = bVar2;
        } catch (Exception e2) {
            bVar = new b(c.ERROR, -2);
            bVar.a("request error : " + e2.getMessage());
        }
        this.a.post(new a7(this, bVar));
    }
}
