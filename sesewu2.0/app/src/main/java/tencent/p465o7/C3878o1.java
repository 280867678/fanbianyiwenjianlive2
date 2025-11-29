package tencent.p465o7;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.Objects;
import tencent.p341k7.BinderC2848b;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.o1 */
/* loaded from: classes.dex */
public final class C3878o1 extends AbstractRunnableC3714d2 {

    /* renamed from: e */
    public final /* synthetic */ String f15964e;

    /* renamed from: f */
    public final /* synthetic */ String f15965f;

    /* renamed from: g */
    public final /* synthetic */ Context f15966g;

    /* renamed from: h */
    public final /* synthetic */ Bundle f15967h;

    /* renamed from: i */
    public final /* synthetic */ C3879o2 f15968i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3878o1(C3879o2 o2Var, String str, String str2, Context context, Bundle bundle) {
        super(o2Var, true);
        this.f15968i = o2Var;
        this.f15964e = str;
        this.f15965f = str2;
        this.f15966g = context;
        this.f15967h = bundle;
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: a */
    public final void mo5550a() {
        String str;
        String str2;
        String str3;
        int d;
        try {
            AbstractC4040z0 z0Var = null;
            if (C3879o2.m5819c(this.f15964e, this.f15965f)) {
                String str4 = this.f15965f;
                str2 = this.f15964e;
                str = str4;
                str3 = this.f15968i.f15970a;
            } else {
                str3 = null;
                str2 = null;
                str = null;
            }
            Objects.requireNonNull(this.f15966g, "null reference");
            C3879o2 o2Var = this.f15968i;
            Context context = this.f15966g;
            Objects.requireNonNull(o2Var);
            try {
                z0Var = AbstractBinderC4026y0.asInterface(DynamiteModule.m11909c(context, DynamiteModule.f1915b, ModuleDescriptor.MODULE_ID).m11910b("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
            } catch (DynamiteModule.C0334a e) {
                o2Var.m5821a(e, true, false);
            }
            o2Var.f15977h = z0Var;
            if (this.f15968i.f15977h == null) {
                Log.w(this.f15968i.f15970a, "Failed to connect to measurement client.");
                return;
            }
            int a = DynamiteModule.m11911a(this.f15966g, ModuleDescriptor.MODULE_ID);
            C3788i1 i1Var = new C3788i1(61000L, Math.max(a, d), DynamiteModule.m11908d(this.f15966g, ModuleDescriptor.MODULE_ID, false) < a, str3, str2, str, this.f15967h, C5817h0.m2409z0(this.f15966g));
            AbstractC4040z0 z0Var2 = this.f15968i.f15977h;
            Objects.requireNonNull(z0Var2, "null reference");
            z0Var2.initialize(new BinderC2848b(this.f15966g), i1Var, this.f15595a);
        } catch (Exception e2) {
            this.f15968i.m5821a(e2, true, false);
        }
    }
}
