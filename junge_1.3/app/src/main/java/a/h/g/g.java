package a.h.g;

import a.h.g.f;
import android.os.Handler;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public class g implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Callable f857b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Handler f858c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ f.c f859d;

    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Object f860b;

        public a(Object obj) {
            this.f860b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.f859d.a(this.f860b);
        }
    }

    public g(f fVar, Callable callable, Handler handler, f.c cVar) {
        this.f857b = callable;
        this.f858c = handler;
        this.f859d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        try {
            obj = this.f857b.call();
        } catch (Exception unused) {
            obj = null;
        }
        this.f858c.post(new a(obj));
    }
}
