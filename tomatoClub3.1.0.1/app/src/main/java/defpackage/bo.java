package defpackage;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;

/* compiled from: AndroidSpringLooperFactory.java */
/* renamed from: bo  reason: default package */
/* loaded from: classes2.dex */
abstract class bo {

    /* compiled from: AndroidSpringLooperFactory.java */
    @TargetApi(16)
    /* renamed from: bo$a */
    /* loaded from: classes2.dex */
    private static class a extends jo {
        private final Choreographer b;
        private final Choreographer.FrameCallback c = new Choreographer$FrameCallbackC0006a();
        private boolean d;
        private long e;

        /* compiled from: AndroidSpringLooperFactory.java */
        /* renamed from: bo$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class Choreographer$FrameCallbackC0006a implements Choreographer.FrameCallback {
            Choreographer$FrameCallbackC0006a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                if (a.this.d && a.this.a != null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    a aVar = a.this;
                    aVar.a.b(uptimeMillis - aVar.e);
                    a.this.e = uptimeMillis;
                    a.this.b.postFrameCallback(a.this.c);
                }
            }
        }

        public a(Choreographer choreographer) {
            this.b = choreographer;
        }

        public static a c() {
            return new a(Choreographer.getInstance());
        }

        @Override // defpackage.jo
        public void b() {
            this.d = false;
            this.b.removeFrameCallback(this.c);
        }

        @Override // defpackage.jo
        public void a() {
            if (!this.d) {
                this.d = true;
                this.e = SystemClock.uptimeMillis();
                this.b.removeFrameCallback(this.c);
                this.b.postFrameCallback(this.c);
            }
        }
    }

    /* compiled from: AndroidSpringLooperFactory.java */
    /* renamed from: bo$b */
    /* loaded from: classes2.dex */
    private static class b extends jo {
        private final Handler b;
        private final Runnable c = new a();
        private boolean d;
        private long e;

        /* compiled from: AndroidSpringLooperFactory.java */
        /* renamed from: bo$b$a */
        /* loaded from: classes2.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (b.this.d && b.this.a != null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    b bVar = b.this;
                    bVar.a.b(uptimeMillis - bVar.e);
                    b.this.e = uptimeMillis;
                    b.this.b.post(b.this.c);
                }
            }
        }

        public b(Handler handler) {
            this.b = handler;
        }

        public static jo c() {
            return new b(new Handler());
        }

        @Override // defpackage.jo
        public void b() {
            this.d = false;
            this.b.removeCallbacks(this.c);
        }

        @Override // defpackage.jo
        public void a() {
            if (!this.d) {
                this.d = true;
                this.e = SystemClock.uptimeMillis();
                this.b.removeCallbacks(this.c);
                this.b.post(this.c);
            }
        }
    }

    public static jo a() {
        if (Build.VERSION.SDK_INT >= 16) {
            return a.c();
        }
        return b.c();
    }
}
