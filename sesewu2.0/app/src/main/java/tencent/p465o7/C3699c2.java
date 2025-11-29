package tencent.p465o7;

import android.os.Bundle;
import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.c2 */
/* loaded from: classes.dex */
public final class C3699c2 extends AbstractRunnableC3714d2 {

    /* renamed from: e */
    public final /* synthetic */ Long f15574e;

    /* renamed from: f */
    public final /* synthetic */ String f15575f;

    /* renamed from: g */
    public final /* synthetic */ String f15576g;

    /* renamed from: h */
    public final /* synthetic */ Bundle f15577h;

    /* renamed from: i */
    public final /* synthetic */ boolean f15578i;

    /* renamed from: j */
    public final /* synthetic */ boolean f15579j;

    /* renamed from: k */
    public final /* synthetic */ C3879o2 f15580k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3699c2(C3879o2 o2Var, Long l, String str, String str2, Bundle bundle, boolean z, boolean z2) {
        super(o2Var, true);
        this.f15580k = o2Var;
        this.f15574e = l;
        this.f15575f = str;
        this.f15576g = str2;
        this.f15577h = bundle;
        this.f15578i = z;
        this.f15579j = z2;
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: a */
    public final void mo5550a() {
        Long l = this.f15574e;
        long longValue = l == null ? this.f15595a : l.longValue();
        AbstractC4040z0 z0Var = this.f15580k.f15977h;
        Objects.requireNonNull(z0Var, "null reference");
        z0Var.logEvent(this.f15575f, this.f15576g, this.f15577h, this.f15578i, this.f15579j, longValue);
    }
}
