package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.d;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class ac extends a implements za {
    /* JADX INFO: Access modifiers changed from: package-private */
    public ac(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void beginAdUnitExposure(String str, long j) throws RemoteException {
        Parcel v = v();
        v.writeString(str);
        v.writeLong(j);
        b(23, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel v = v();
        v.writeString(str);
        v.writeString(str2);
        b0.a(v, bundle);
        b(9, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void endAdUnitExposure(String str, long j) throws RemoteException {
        Parcel v = v();
        v.writeString(str);
        v.writeLong(j);
        b(24, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void generateEventId(zb zbVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, zbVar);
        b(22, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void getAppInstanceId(zb zbVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, zbVar);
        b(20, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void getCachedAppInstanceId(zb zbVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, zbVar);
        b(19, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void getConditionalUserProperties(String str, String str2, zb zbVar) throws RemoteException {
        Parcel v = v();
        v.writeString(str);
        v.writeString(str2);
        b0.a(v, zbVar);
        b(10, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void getCurrentScreenClass(zb zbVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, zbVar);
        b(17, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void getCurrentScreenName(zb zbVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, zbVar);
        b(16, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void getGmpAppId(zb zbVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, zbVar);
        b(21, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void getMaxUserProperties(String str, zb zbVar) throws RemoteException {
        Parcel v = v();
        v.writeString(str);
        b0.a(v, zbVar);
        b(6, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void getTestFlag(zb zbVar, int i) throws RemoteException {
        Parcel v = v();
        b0.a(v, zbVar);
        v.writeInt(i);
        b(38, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void getUserProperties(String str, String str2, boolean z, zb zbVar) throws RemoteException {
        Parcel v = v();
        v.writeString(str);
        v.writeString(str2);
        b0.a(v, z);
        b0.a(v, zbVar);
        b(5, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void initForTests(Map map) throws RemoteException {
        Parcel v = v();
        v.writeMap(map);
        b(37, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void initialize(d dVar, zzv zzvVar, long j) throws RemoteException {
        Parcel v = v();
        b0.a(v, dVar);
        b0.a(v, zzvVar);
        v.writeLong(j);
        b(1, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void isDataCollectionEnabled(zb zbVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, zbVar);
        b(40, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        Parcel v = v();
        v.writeString(str);
        v.writeString(str2);
        b0.a(v, bundle);
        b0.a(v, z);
        b0.a(v, z2);
        v.writeLong(j);
        b(2, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void logEventAndBundle(String str, String str2, Bundle bundle, zb zbVar, long j) throws RemoteException {
        Parcel v = v();
        v.writeString(str);
        v.writeString(str2);
        b0.a(v, bundle);
        b0.a(v, zbVar);
        v.writeLong(j);
        b(3, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void logHealthData(int i, String str, d dVar, d dVar2, d dVar3) throws RemoteException {
        Parcel v = v();
        v.writeInt(i);
        v.writeString(str);
        b0.a(v, dVar);
        b0.a(v, dVar2);
        b0.a(v, dVar3);
        b(33, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void onActivityCreated(d dVar, Bundle bundle, long j) throws RemoteException {
        Parcel v = v();
        b0.a(v, dVar);
        b0.a(v, bundle);
        v.writeLong(j);
        b(27, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void onActivityDestroyed(d dVar, long j) throws RemoteException {
        Parcel v = v();
        b0.a(v, dVar);
        v.writeLong(j);
        b(28, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void onActivityPaused(d dVar, long j) throws RemoteException {
        Parcel v = v();
        b0.a(v, dVar);
        v.writeLong(j);
        b(29, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void onActivityResumed(d dVar, long j) throws RemoteException {
        Parcel v = v();
        b0.a(v, dVar);
        v.writeLong(j);
        b(30, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void onActivitySaveInstanceState(d dVar, zb zbVar, long j) throws RemoteException {
        Parcel v = v();
        b0.a(v, dVar);
        b0.a(v, zbVar);
        v.writeLong(j);
        b(31, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void onActivityStarted(d dVar, long j) throws RemoteException {
        Parcel v = v();
        b0.a(v, dVar);
        v.writeLong(j);
        b(25, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void onActivityStopped(d dVar, long j) throws RemoteException {
        Parcel v = v();
        b0.a(v, dVar);
        v.writeLong(j);
        b(26, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void performAction(Bundle bundle, zb zbVar, long j) throws RemoteException {
        Parcel v = v();
        b0.a(v, bundle);
        b0.a(v, zbVar);
        v.writeLong(j);
        b(32, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void registerOnMeasurementEventListener(ec ecVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, ecVar);
        b(35, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void resetAnalyticsData(long j) throws RemoteException {
        Parcel v = v();
        v.writeLong(j);
        b(12, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        Parcel v = v();
        b0.a(v, bundle);
        v.writeLong(j);
        b(8, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void setCurrentScreen(d dVar, String str, String str2, long j) throws RemoteException {
        Parcel v = v();
        b0.a(v, dVar);
        v.writeString(str);
        v.writeString(str2);
        v.writeLong(j);
        b(15, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void setDataCollectionEnabled(boolean z) throws RemoteException {
        Parcel v = v();
        b0.a(v, z);
        b(39, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void setEventInterceptor(ec ecVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, ecVar);
        b(34, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void setInstanceIdProvider(fc fcVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, fcVar);
        b(18, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        Parcel v = v();
        b0.a(v, z);
        v.writeLong(j);
        b(11, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void setMinimumSessionDuration(long j) throws RemoteException {
        Parcel v = v();
        v.writeLong(j);
        b(13, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void setSessionTimeoutDuration(long j) throws RemoteException {
        Parcel v = v();
        v.writeLong(j);
        b(14, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void setUserId(String str, long j) throws RemoteException {
        Parcel v = v();
        v.writeString(str);
        v.writeLong(j);
        b(7, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void setUserProperty(String str, String str2, d dVar, boolean z, long j) throws RemoteException {
        Parcel v = v();
        v.writeString(str);
        v.writeString(str2);
        b0.a(v, dVar);
        b0.a(v, z);
        v.writeLong(j);
        b(4, v);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public final void unregisterOnMeasurementEventListener(ec ecVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, ecVar);
        b(36, v);
    }
}
