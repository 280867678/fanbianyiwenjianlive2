package tencent.p465o7;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import tencent.p341k7.AbstractC2846a;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.x0 */
/* loaded from: classes.dex */
public final class C4012x0 extends C3847m0 implements AbstractC4040z0 {
    public C4012x0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void beginAdUnitExposure(String str, long j) {
        Parcel A = m5982A();
        A.writeString(str);
        A.writeLong(j);
        m5980C(23, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel A = m5982A();
        A.writeString(str);
        A.writeString(str2);
        C3877o0.m5823c(A, bundle);
        m5980C(9, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void endAdUnitExposure(String str, long j) {
        Parcel A = m5982A();
        A.writeString(str);
        A.writeLong(j);
        m5980C(24, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void generateEventId(AbstractC3698c1 c1Var) {
        Parcel A = m5982A();
        C3877o0.m5822d(A, c1Var);
        m5980C(22, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void getCachedAppInstanceId(AbstractC3698c1 c1Var) {
        Parcel A = m5982A();
        C3877o0.m5822d(A, c1Var);
        m5980C(19, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void getConditionalUserProperties(String str, String str2, AbstractC3698c1 c1Var) {
        Parcel A = m5982A();
        A.writeString(str);
        A.writeString(str2);
        C3877o0.m5822d(A, c1Var);
        m5980C(10, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void getCurrentScreenClass(AbstractC3698c1 c1Var) {
        Parcel A = m5982A();
        C3877o0.m5822d(A, c1Var);
        m5980C(17, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void getCurrentScreenName(AbstractC3698c1 c1Var) {
        Parcel A = m5982A();
        C3877o0.m5822d(A, c1Var);
        m5980C(16, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void getGmpAppId(AbstractC3698c1 c1Var) {
        Parcel A = m5982A();
        C3877o0.m5822d(A, c1Var);
        m5980C(21, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void getMaxUserProperties(String str, AbstractC3698c1 c1Var) {
        Parcel A = m5982A();
        A.writeString(str);
        C3877o0.m5822d(A, c1Var);
        m5980C(6, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void getUserProperties(String str, String str2, boolean z, AbstractC3698c1 c1Var) {
        Parcel A = m5982A();
        A.writeString(str);
        A.writeString(str2);
        ClassLoader classLoader = C3877o0.f15963a;
        A.writeInt(z ? 1 : 0);
        C3877o0.m5822d(A, c1Var);
        m5980C(5, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void initialize(AbstractC2846a aVar, C3788i1 i1Var, long j) {
        Parcel A = m5982A();
        C3877o0.m5822d(A, aVar);
        C3877o0.m5823c(A, i1Var);
        A.writeLong(j);
        m5980C(1, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        Parcel A = m5982A();
        A.writeString(str);
        A.writeString(str2);
        C3877o0.m5823c(A, bundle);
        A.writeInt(z ? 1 : 0);
        A.writeInt(z2 ? 1 : 0);
        A.writeLong(j);
        m5980C(2, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void logHealthData(int i, String str, AbstractC2846a aVar, AbstractC2846a aVar2, AbstractC2846a aVar3) {
        Parcel A = m5982A();
        A.writeInt(5);
        A.writeString(str);
        C3877o0.m5822d(A, aVar);
        C3877o0.m5822d(A, aVar2);
        C3877o0.m5822d(A, aVar3);
        m5980C(33, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void onActivityCreated(AbstractC2846a aVar, Bundle bundle, long j) {
        Parcel A = m5982A();
        C3877o0.m5822d(A, aVar);
        C3877o0.m5823c(A, bundle);
        A.writeLong(j);
        m5980C(27, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void onActivityDestroyed(AbstractC2846a aVar, long j) {
        Parcel A = m5982A();
        C3877o0.m5822d(A, aVar);
        A.writeLong(j);
        m5980C(28, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void onActivityPaused(AbstractC2846a aVar, long j) {
        Parcel A = m5982A();
        C3877o0.m5822d(A, aVar);
        A.writeLong(j);
        m5980C(29, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void onActivityResumed(AbstractC2846a aVar, long j) {
        Parcel A = m5982A();
        C3877o0.m5822d(A, aVar);
        A.writeLong(j);
        m5980C(30, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void onActivitySaveInstanceState(AbstractC2846a aVar, AbstractC3698c1 c1Var, long j) {
        Parcel A = m5982A();
        C3877o0.m5822d(A, aVar);
        C3877o0.m5822d(A, c1Var);
        A.writeLong(j);
        m5980C(31, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void onActivityStarted(AbstractC2846a aVar, long j) {
        Parcel A = m5982A();
        C3877o0.m5822d(A, aVar);
        A.writeLong(j);
        m5980C(25, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void onActivityStopped(AbstractC2846a aVar, long j) {
        Parcel A = m5982A();
        C3877o0.m5822d(A, aVar);
        A.writeLong(j);
        m5980C(26, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void registerOnMeasurementEventListener(AbstractC3743f1 f1Var) {
        Parcel A = m5982A();
        C3877o0.m5822d(A, f1Var);
        m5980C(35, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel A = m5982A();
        C3877o0.m5823c(A, bundle);
        A.writeLong(j);
        m5980C(8, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void setCurrentScreen(AbstractC2846a aVar, String str, String str2, long j) {
        Parcel A = m5982A();
        C3877o0.m5822d(A, aVar);
        A.writeString(str);
        A.writeString(str2);
        A.writeLong(j);
        m5980C(15, A);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public final void setDataCollectionEnabled(boolean z) {
        Parcel A = m5982A();
        ClassLoader classLoader = C3877o0.f15963a;
        A.writeInt(z ? 1 : 0);
        m5980C(39, A);
    }
}
