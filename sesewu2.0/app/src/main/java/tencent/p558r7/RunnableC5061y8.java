package tencent.p558r7;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@20.1.2 */
/* renamed from: tencent.r7.y8 */
/* loaded from: classes.dex */
public final class RunnableC5061y8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4967qa f19561a;

    /* renamed from: b */
    public final /* synthetic */ AppMeasurementDynamiteService f19562b;

    public RunnableC5061y8(AppMeasurementDynamiteService appMeasurementDynamiteService, C4967qa qaVar) {
        this.f19562b = appMeasurementDynamiteService;
        this.f19561a = qaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19562b.f1935a.m4156v().m4092y(this.f19561a);
    }
}
