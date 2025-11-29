package b.b.a.c;

import b.b.a.c.d;

/* loaded from: classes2.dex */
public class c implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ d.a f97a;

    /* renamed from: b */
    public final /* synthetic */ Exception f98b;

    public c(d.a aVar, Exception exc) {
        this.f97a = aVar;
        this.f98b = exc;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f97a.b(this.f98b);
    }
}
