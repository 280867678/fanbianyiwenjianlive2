package tencent.p558r7;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import tencent.p465o7.AbstractC3698c1;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@20.1.2 */
/* renamed from: tencent.r7.pa */
/* loaded from: classes.dex */
public final class RunnableC4955pa implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC3698c1 f19301a;

    /* renamed from: b */
    public final /* synthetic */ AppMeasurementDynamiteService f19302b;

    public RunnableC4955pa(AppMeasurementDynamiteService appMeasurementDynamiteService, AbstractC3698c1 c1Var) {
        this.f19302b = appMeasurementDynamiteService;
        this.f19301a = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19302b.f1935a.m4178A().m4036C(this.f19301a, this.f19302b.f1935a.m4176b());
    }
}
