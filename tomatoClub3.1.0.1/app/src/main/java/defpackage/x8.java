package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: x8  reason: default package */
/* loaded from: classes.dex */
public class x8 {
    private c c;
    private boolean d;
    private long a = 1000;
    private final Runnable e = new a();
    private final Handler f = new b(Looper.getMainLooper());
    private int b = 0;

    /* renamed from: x8$a */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            x8.a(x8.this);
            if (x8.this.c != null) {
                x8.this.c.a(x8.this.b, x8.this.a);
            }
            if (!x8.this.d) {
                x8.this.f.sendEmptyMessage(0);
            }
        }
    }

    /* renamed from: x8$b */
    /* loaded from: classes.dex */
    class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        x8.this.b = 0;
                        x8.this.f.removeCallbacks(x8.this.e);
                    } else {
                        return;
                    }
                }
                x8.this.f.removeMessages(0);
                return;
            }
            x8.this.f.postDelayed(x8.this.e, x8.this.a);
        }
    }

    /* renamed from: x8$c */
    /* loaded from: classes.dex */
    public interface c {
        void a(int i, long j);
    }

    public x8() {
        this.d = false;
        this.d = true;
    }

    static /* synthetic */ int a(x8 x8Var) {
        int i = x8Var.b;
        x8Var.b = i + 1;
        return i;
    }

    public void a() {
        a(true);
    }

    public void a(long j) {
        this.a = j;
    }

    public void a(c cVar) {
        this.c = cVar;
    }

    public void a(boolean z) {
        this.d = false;
        if (z) {
            this.b = 0;
        }
        this.f.sendEmptyMessage(0);
    }

    public void b() {
        this.f.removeCallbacksAndMessages(null);
        this.d = true;
    }

    public boolean c() {
        return !this.d;
    }
}
