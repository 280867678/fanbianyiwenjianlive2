package b.b.a.c;

import b.b.a.c.d;

/* loaded from: classes2.dex */
public class c implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ d.a f85a;

    /* renamed from: b */
    public final /* synthetic */ Exception f86b;

    public c(d.a aVar, Exception exc) {
        this.f85a = aVar;
        this.f86b = exc;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f85a.b(this.f86b);
    }
}
