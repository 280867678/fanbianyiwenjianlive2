package i.b.a.q;

import android.app.Activity;
import android.util.Log;
import java.lang.reflect.Constructor;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: AsyncExecutor.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f12678a;

    /* renamed from: b  reason: collision with root package name */
    private final Constructor<?> f12679b;

    /* renamed from: c  reason: collision with root package name */
    private final i.b.a.c f12680c;

    /* renamed from: d  reason: collision with root package name */
    private final Object f12681d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AsyncExecutor.java */
    /* renamed from: i.b.a.q.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0342a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f12682a;

        RunnableC0342a(c cVar) {
            this.f12682a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f12682a.run();
            } catch (Exception e2) {
                try {
                    Object newInstance = a.this.f12679b.newInstance(e2);
                    if (newInstance instanceof g) {
                        ((g) newInstance).a(a.this.f12681d);
                    }
                    a.this.f12680c.c(newInstance);
                } catch (Exception e3) {
                    Log.e(i.b.a.c.TAG, "Original exception:", e2);
                    throw new RuntimeException("Could not create failure event", e3);
                }
            }
        }
    }

    /* compiled from: AsyncExecutor.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private Executor f12684a;

        /* renamed from: b  reason: collision with root package name */
        private Class<?> f12685b;

        /* renamed from: c  reason: collision with root package name */
        private i.b.a.c f12686c;

        /* synthetic */ b(RunnableC0342a aVar) {
            this();
        }

        public b a(Executor executor) {
            this.f12684a = executor;
            return this;
        }

        private b() {
        }

        public b a(Class<?> cls) {
            this.f12685b = cls;
            return this;
        }

        public b a(i.b.a.c cVar) {
            this.f12686c = cVar;
            return this;
        }

        public a a() {
            return a((Object) null);
        }

        public a a(Activity activity) {
            return a((Object) activity.getClass());
        }

        public a a(Object obj) {
            if (this.f12686c == null) {
                this.f12686c = i.b.a.c.e();
            }
            if (this.f12684a == null) {
                this.f12684a = Executors.newCachedThreadPool();
            }
            if (this.f12685b == null) {
                this.f12685b = h.class;
            }
            return new a(this.f12684a, this.f12686c, this.f12685b, obj, null);
        }
    }

    /* compiled from: AsyncExecutor.java */
    /* loaded from: classes.dex */
    public interface c {
        void run() throws Exception;
    }

    /* synthetic */ a(Executor executor, i.b.a.c cVar, Class cls, Object obj, RunnableC0342a aVar) {
        this(executor, cVar, cls, obj);
    }

    private a(Executor executor, i.b.a.c cVar, Class<?> cls, Object obj) {
        this.f12678a = executor;
        this.f12680c = cVar;
        this.f12681d = obj;
        try {
            this.f12679b = cls.getConstructor(Throwable.class);
        } catch (NoSuchMethodException e2) {
            throw new RuntimeException("Failure event class must have a constructor with one parameter of type Throwable", e2);
        }
    }

    public static b a() {
        return new b(null);
    }

    public static a b() {
        return new b(null).a();
    }

    public void a(c cVar) {
        this.f12678a.execute(new RunnableC0342a(cVar));
    }
}
