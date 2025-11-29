package tencent.p558r7;

import android.os.Bundle;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.r6 */
/* loaded from: classes.dex */
public final class RunnableC4975r6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f19358a;

    /* renamed from: b */
    public final /* synthetic */ String f19359b;

    /* renamed from: c */
    public final /* synthetic */ long f19360c;

    /* renamed from: d */
    public final /* synthetic */ Bundle f19361d;

    /* renamed from: e */
    public final /* synthetic */ boolean f19362e;

    /* renamed from: f */
    public final /* synthetic */ boolean f19363f;

    /* renamed from: g */
    public final /* synthetic */ boolean f19364g;

    /* renamed from: h */
    public final /* synthetic */ String f19365h;

    /* renamed from: i */
    public final /* synthetic */ C4904l7 f19366i;

    public RunnableC4975r6(C4904l7 l7Var, String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        this.f19366i = l7Var;
        this.f19358a = str;
        this.f19359b = str2;
        this.f19360c = j;
        this.f19361d = bundle;
        this.f19362e = z;
        this.f19363f = z2;
        this.f19364g = z3;
        this.f19365h = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19366i.m4099r(this.f19358a, this.f19359b, this.f19360c, this.f19361d, this.f19362e, this.f19363f, this.f19364g, this.f19365h);
    }
}
