package tencent.p558r7;

import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.v8 */
/* loaded from: classes.dex */
public final class RunnableC5025v8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC4960q3 f19487a;

    /* renamed from: b */
    public final /* synthetic */ ServiceConnectionC5073z8 f19488b;

    public RunnableC5025v8(ServiceConnectionC5073z8 z8Var, AbstractC4960q3 q3Var) {
        this.f19488b = z8Var;
        this.f19487a = q3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f19488b) {
            this.f19488b.f19600a = false;
            if (!this.f19488b.f19602c.m4351n()) {
                this.f19488b.f19602c.f18755a.mo4174d().f19585m.m3909a("Connected to remote service");
                C4773a9 a9Var = this.f19488b.f19602c;
                AbstractC4960q3 q3Var = this.f19487a;
                a9Var.mo4266h();
                Objects.requireNonNull(q3Var, "null reference");
                a9Var.f18670d = q3Var;
                a9Var.m4346s();
                a9Var.m4347r();
            }
        }
    }
}
