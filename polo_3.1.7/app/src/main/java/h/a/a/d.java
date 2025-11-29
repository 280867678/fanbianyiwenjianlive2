package h.a.a;

import android.os.Looper;
import h.a.a.f;
import h.a.a.g;
import h.a.a.q.a;
import h.a.a.r.b;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: EventBusBuilder.java */
/* loaded from: classes2.dex */
public class d {
    public static final ExecutorService m = Executors.newCachedThreadPool();

    /* renamed from: e  reason: collision with root package name */
    public boolean f14665e;

    /* renamed from: g  reason: collision with root package name */
    public boolean f14667g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f14668h;
    public List<b> j;
    public f k;
    public g l;

    /* renamed from: a  reason: collision with root package name */
    public boolean f14661a = true;

    /* renamed from: b  reason: collision with root package name */
    public boolean f14662b = true;

    /* renamed from: c  reason: collision with root package name */
    public boolean f14663c = true;

    /* renamed from: d  reason: collision with root package name */
    public boolean f14664d = true;

    /* renamed from: f  reason: collision with root package name */
    public boolean f14666f = true;

    /* renamed from: i  reason: collision with root package name */
    public ExecutorService f14669i = m;

    public static Object c() {
        try {
            return Looper.getMainLooper();
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public f a() {
        f fVar = this.k;
        return fVar != null ? fVar : f.a.a();
    }

    public g b() {
        Object c2;
        g gVar = this.l;
        if (gVar != null) {
            return gVar;
        }
        if (!a.a() || (c2 = c()) == null) {
            return null;
        }
        return new g.a((Looper) c2);
    }
}
