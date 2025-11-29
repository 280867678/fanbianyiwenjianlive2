package tencent.p210g0;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;

/* renamed from: tencent.g0.e */
/* loaded from: classes.dex */
public abstract class ResourcesCompat {

    /* compiled from: ResourcesCompat.java */
    /* renamed from: tencent.g0.e$a */
    /* loaded from: classes.dex */
    public class RunnableC2071a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Typeface f9496a;

        public RunnableC2071a(Typeface typeface) {
            this.f9496a = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResourcesCompat.this.mo5132e(this.f9496a);
        }
    }

    /* compiled from: ResourcesCompat.java */
    /* renamed from: tencent.g0.e$b */
    /* loaded from: classes.dex */
    public class RunnableC2072b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f9497a;

        public RunnableC2072b(int i) {
            this.f9497a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResourcesCompat.this.mo5133d(this.f9497a);
        }
    }

    /* renamed from: c */
    public static Handler m8521c(Handler handler) {
        return handler == null ? new Handler(Looper.getMainLooper()) : handler;
    }

    /* renamed from: a */
    public final void m8523a(int i, Handler handler) {
        m8521c(handler).post(new RunnableC2072b(i));
    }

    /* renamed from: b */
    public final void m8522b(Typeface typeface, Handler handler) {
        m8521c(handler).post(new RunnableC2071a(typeface));
    }

    /* renamed from: d */
    public abstract void mo5133d(int i);

    /* renamed from: e */
    public abstract void mo5132e(Typeface typeface);
}
