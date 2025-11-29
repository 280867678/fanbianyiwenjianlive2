package tencent.p365l0;

import android.os.Handler;
import java.util.concurrent.Callable;
import tencent.p427n0.Consumer;

/* compiled from: RequestExecutor.java */
/* renamed from: tencent.l0.o */
/* loaded from: classes.dex */
public class RunnableC3014o<T> implements Runnable {

    /* renamed from: a */
    public Callable<T> f13025a;

    /* renamed from: b */
    public Consumer<T> f13026b;

    /* renamed from: c */
    public Handler f13027c;

    /* compiled from: RequestExecutor.java */
    /* renamed from: tencent.l0.o$a */
    /* loaded from: classes.dex */
    public class RunnableC3015a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Consumer f13028a;

        /* renamed from: b */
        public final /* synthetic */ Object f13029b;

        public RunnableC3015a(RunnableC3014o oVar, Consumer aVar, Object obj) {
            this.f13028a = aVar;
            this.f13029b = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            this.f13028a.accept(this.f13029b);
        }
    }

    public RunnableC3014o(Handler handler, Callable<T> callable, Consumer<T> aVar) {
        this.f13025a = callable;
        this.f13026b = aVar;
        this.f13027c = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        T t;
        try {
            t = this.f13025a.call();
        } catch (Exception unused) {
            t = null;
        }
        this.f13027c.post(new RunnableC3015a(this, this.f13026b, t));
    }
}
