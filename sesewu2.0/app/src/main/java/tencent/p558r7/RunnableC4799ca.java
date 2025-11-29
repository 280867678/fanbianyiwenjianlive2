package tencent.p558r7;

import android.os.Bundle;
import java.util.Objects;
import tencent.p279i7.C2384c;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.ca */
/* loaded from: classes.dex */
public final class RunnableC4799ca implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f18771a;

    /* renamed from: b */
    public final /* synthetic */ Bundle f18772b;

    /* renamed from: c */
    public final /* synthetic */ C4811da f18773c;

    public RunnableC4799ca(C4811da daVar, String str, Bundle bundle) {
        this.f18773c = daVar;
        this.f18771a = str;
        this.f18772b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4943oa Q = this.f18773c.f18796a.m4213Q();
        String str = this.f18771a;
        Bundle bundle = this.f18772b;
        Objects.requireNonNull((C2384c) this.f18773c.f18796a.mo4172f());
        C5016v t0 = Q.m3986t0(str, "_err", bundle, "auto", System.currentTimeMillis(), false, true);
        C4859ha haVar = this.f18773c.f18796a;
        Objects.requireNonNull(t0, "null reference");
        haVar.m4207j(t0, this.f18771a);
    }
}
