package tencent.p558r7;

import android.content.SharedPreferences;
import java.util.Objects;
import tencent.p279i7.C2384c;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.l4 */
/* loaded from: classes.dex */
public final class C4901l4 {

    /* renamed from: a */
    public final String f19050a;

    /* renamed from: b */
    public final String f19051b;

    /* renamed from: c */
    public final String f19052c;

    /* renamed from: d */
    public final long f19053d;

    /* renamed from: e */
    public final /* synthetic */ C4925n4 f19054e;

    public /* synthetic */ C4901l4(C4925n4 n4Var, long j) {
        this.f19054e = n4Var;
        C5817h0.m2436n("health_monitor");
        C5817h0.m2454h(j > 0);
        this.f19050a = "health_monitor:start";
        this.f19051b = "health_monitor:count";
        this.f19052c = "health_monitor:value";
        this.f19053d = j;
    }

    /* renamed from: a */
    public final void m4116a() {
        this.f19054e.mo4266h();
        Objects.requireNonNull((C2384c) this.f19054e.f18755a.f18962n);
        long currentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor edit = this.f19054e.m4051o().edit();
        edit.remove(this.f19051b);
        edit.remove(this.f19052c);
        edit.putLong(this.f19050a, currentTimeMillis);
        edit.apply();
    }
}
