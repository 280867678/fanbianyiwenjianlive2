package f.a.x.c;

import android.os.Handler;
import android.os.Looper;
import f.a.s;
import java.util.concurrent.Callable;

/* compiled from: AndroidSchedulers.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final s f14571a = f.a.x.b.a.b(new CallableC0181a());

    /* compiled from: AndroidSchedulers.java */
    /* renamed from: f.a.x.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class CallableC0181a implements Callable<s> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public s call() throws Exception {
            return b.f14572a;
        }
    }

    /* compiled from: AndroidSchedulers.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final s f14572a = new f.a.x.c.b(new Handler(Looper.getMainLooper()), false);
    }

    public static s a() {
        return f.a.x.b.a.a(f14571a);
    }
}
