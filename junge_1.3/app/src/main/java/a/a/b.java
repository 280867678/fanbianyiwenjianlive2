package a.a;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public boolean f0a;

    /* renamed from: b  reason: collision with root package name */
    public CopyOnWriteArrayList<a> f1b = new CopyOnWriteArrayList<>();

    public b(boolean z) {
        this.f0a = z;
    }

    public abstract void a();

    public final void b() {
        Iterator<a> it = this.f1b.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }
}
