package tencent.p558r7;

import android.content.ComponentName;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.u8 */
/* loaded from: classes.dex */
public final class RunnableC5013u8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ComponentName f19468a;

    /* renamed from: b */
    public final /* synthetic */ ServiceConnectionC5073z8 f19469b;

    public RunnableC5013u8(ServiceConnectionC5073z8 z8Var, ComponentName componentName) {
        this.f19469b = z8Var;
        this.f19468a = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4773a9.m4342w(this.f19469b.f19602c, this.f19468a);
    }
}
