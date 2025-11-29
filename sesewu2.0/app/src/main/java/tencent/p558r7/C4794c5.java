package tencent.p558r7;

import java.lang.Thread;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.c5 */
/* loaded from: classes.dex */
public final class C4794c5 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    public final String f18753a;

    /* renamed from: b */
    public final /* synthetic */ C4830f5 f18754b;

    public C4794c5(C4830f5 f5Var, String str) {
        this.f18754b = f5Var;
        this.f18753a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.f18754b.f18755a.mo4174d().f19578f.m3908b(this.f18753a, th);
    }
}
