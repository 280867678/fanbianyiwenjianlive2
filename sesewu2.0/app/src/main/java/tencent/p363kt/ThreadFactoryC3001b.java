package tencent.p363kt;

import java.util.concurrent.ThreadFactory;

/* compiled from: lambda */
/* renamed from: tencent.kt.b */
/* loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC3001b implements ThreadFactory {

    /* renamed from: a */
    public final /* synthetic */ String f12971a;

    /* renamed from: b */
    public final /* synthetic */ boolean f12972b;

    public /* synthetic */ ThreadFactoryC3001b(String str, boolean z) {
        this.f12971a = str;
        this.f12972b = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.f12971a;
        boolean z = this.f12972b;
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(z);
        return thread;
    }
}
