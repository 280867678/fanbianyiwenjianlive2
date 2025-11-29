package e.t.a.d;

import java.util.LinkedList;

/* compiled from: TrackTaskManager.java */
/* loaded from: classes2.dex */
public class t {

    /* renamed from: b  reason: collision with root package name */
    public static t f11776b;

    /* renamed from: a  reason: collision with root package name */
    public final LinkedList<Runnable> f11777a = new LinkedList<>();

    public static synchronized t b() {
        t tVar;
        synchronized (t.class) {
            try {
                if (f11776b == null) {
                    f11776b = new t();
                }
            } catch (Exception unused) {
            }
            tVar = f11776b;
        }
        return tVar;
    }

    public void a(Runnable runnable) {
        try {
            synchronized (this.f11777a) {
                this.f11777a.addLast(runnable);
            }
        } catch (Exception unused) {
        }
    }

    public Runnable a() {
        try {
            synchronized (this.f11777a) {
                if (this.f11777a.size() <= 0) {
                    return null;
                }
                return this.f11777a.removeFirst();
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
