package f.a.d0;

import f.a.b0.i.c;
import f.a.r;
import f.a.y.b;

/* compiled from: DefaultObserver.java */
/* loaded from: classes2.dex */
public abstract class a<T> implements r<T> {

    /* renamed from: b  reason: collision with root package name */
    public b f14501b;

    public void a() {
    }

    @Override // f.a.r
    public final void onSubscribe(b bVar) {
        if (c.a(this.f14501b, bVar, getClass())) {
            this.f14501b = bVar;
            a();
        }
    }
}
