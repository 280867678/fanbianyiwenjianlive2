package e.j0;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final class b implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f3036a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f3037b;

    public b(String str, boolean z) {
        this.f3036a = str;
        this.f3037b = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f3036a);
        thread.setDaemon(this.f3037b);
        return thread;
    }
}
