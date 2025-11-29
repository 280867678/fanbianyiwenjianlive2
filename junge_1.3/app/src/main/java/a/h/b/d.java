package a.h.b;

import a.h.b.f;
import android.app.Application;

/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Application f746b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f.a f747c;

    public d(Application application, f.a aVar) {
        this.f746b = application;
        this.f747c = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f746b.unregisterActivityLifecycleCallbacks(this.f747c);
    }
}
