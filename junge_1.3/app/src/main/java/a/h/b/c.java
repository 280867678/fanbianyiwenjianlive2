package a.h.b;

import a.h.b.f;

/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f.a f744b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f745c;

    public c(f.a aVar, Object obj) {
        this.f744b = aVar;
        this.f745c = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f744b.f757a = this.f745c;
    }
}
