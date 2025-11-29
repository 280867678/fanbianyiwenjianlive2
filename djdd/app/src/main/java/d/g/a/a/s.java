package d.g.a.a;

import java.lang.ref.WeakReference;

/* compiled from: RequestHandle.java */
/* loaded from: classes.dex */
public class s {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<b> f9490a;

    public s(b bVar) {
        this.f9490a = new WeakReference<>(bVar);
    }

    public boolean a(boolean z) {
        b bVar = this.f9490a.get();
        return bVar == null || bVar.a(z);
    }

    public boolean b() {
        b bVar = this.f9490a.get();
        return bVar == null || bVar.b();
    }

    public boolean c() {
        boolean z = a() || b();
        if (z) {
            this.f9490a.clear();
        }
        return z;
    }

    public boolean a() {
        b bVar = this.f9490a.get();
        return bVar == null || bVar.a();
    }
}
