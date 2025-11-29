package defpackage;

import android.content.Context;
import android.os.Build;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: t7  reason: default package */
/* loaded from: classes.dex */
public class t7 {
    private static volatile t7 k;
    private Context c;
    private o7 h;
    private boolean j;
    private LinkedBlockingQueue a = new LinkedBlockingQueue(1);
    private Long b = null;
    private Object e = new Object();
    private volatile boolean f = true;
    private long i = System.currentTimeMillis();
    private ExecutorService d = new ThreadPoolExecutor(1, 1, 0, TimeUnit.SECONDS, new LinkedBlockingQueue(30), new u7(this), new v7(this));
    private Thread g = new Thread(new w7(this));

    private t7(Context context) {
        c8.a(t7.class);
        this.c = context;
        this.j = d8.b(this.c, "FM_first_background", true);
        this.h = Build.VERSION.SDK_INT >= 14 ? new p7(this.c, this) : new r7(this.c, this);
    }

    public static t7 a(Context context) {
        if (k == null) {
            synchronized (t7.class) {
                if (k == null) {
                    k = new t7(context);
                }
            }
        }
        return k;
    }

    private void a(String str) {
        this.d.execute(new x7(this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d() {
        if (this.b == null) {
            return false;
        }
        return this.b.longValue() * 1000 < System.currentTimeMillis() - this.i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.d.execute(new y7(this));
    }

    public void a() {
        this.f = true;
        this.g.start();
        this.h.a();
    }

    public void a(long j) {
        this.b = Long.valueOf(j);
    }

    public void b() {
        this.f = false;
        this.h.b();
    }

    public void b(long j) {
        if (j > 1) {
            long currentTimeMillis = System.currentTimeMillis();
            a(currentTimeMillis + "," + j + ";");
            if (this.j) {
                e();
                d8.a(this.c, "FM_first_background", false);
                this.j = false;
            }
        }
    }

    public void c() {
        e8.b(this.c, "AliveLog.txt");
        this.i = System.currentTimeMillis();
    }
}
