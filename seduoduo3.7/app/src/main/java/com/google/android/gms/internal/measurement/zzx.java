package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzx extends zza implements zzv {
    public zzx(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void beginAdUnitExposure(String str, long j) throws RemoteException {
        Parcel t = m24626t();
        t.writeString(str);
        t.writeLong(j);
        m24627b(23, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel t = m24626t();
        t.writeString(str);
        t.writeString(str2);
        zzb.m24574a(t, bundle);
        m24627b(9, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void clearMeasurementEnabled(long j) throws RemoteException {
        Parcel t = m24626t();
        t.writeLong(j);
        m24627b(43, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void endAdUnitExposure(String str, long j) throws RemoteException {
        Parcel t = m24626t();
        t.writeString(str);
        t.writeLong(j);
        m24627b(24, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void generateEventId(zzw zzwVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, zzwVar);
        m24627b(22, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void getAppInstanceId(zzw zzwVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, zzwVar);
        m24627b(20, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void getCachedAppInstanceId(zzw zzwVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, zzwVar);
        m24627b(19, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void getConditionalUserProperties(String str, String str2, zzw zzwVar) throws RemoteException {
        Parcel t = m24626t();
        t.writeString(str);
        t.writeString(str2);
        zzb.m24576a(t, zzwVar);
        m24627b(10, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void getCurrentScreenClass(zzw zzwVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, zzwVar);
        m24627b(17, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void getCurrentScreenName(zzw zzwVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, zzwVar);
        m24627b(16, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void getGmpAppId(zzw zzwVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, zzwVar);
        m24627b(21, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void getMaxUserProperties(String str, zzw zzwVar) throws RemoteException {
        Parcel t = m24626t();
        t.writeString(str);
        zzb.m24576a(t, zzwVar);
        m24627b(6, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void getTestFlag(zzw zzwVar, int i) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, zzwVar);
        t.writeInt(i);
        m24627b(38, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void getUserProperties(String str, String str2, boolean z, zzw zzwVar) throws RemoteException {
        Parcel t = m24626t();
        t.writeString(str);
        t.writeString(str2);
        zzb.m24573a(t, z);
        zzb.m24576a(t, zzwVar);
        m24627b(5, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void initialize(IObjectWrapper iObjectWrapper, zzae zzaeVar, long j) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, iObjectWrapper);
        zzb.m24574a(t, zzaeVar);
        t.writeLong(j);
        m24627b(1, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        Parcel t = m24626t();
        t.writeString(str);
        t.writeString(str2);
        zzb.m24574a(t, bundle);
        zzb.m24573a(t, z);
        zzb.m24573a(t, z2);
        t.writeLong(j);
        m24627b(2, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void logHealthData(int i, String str, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        Parcel t = m24626t();
        t.writeInt(i);
        t.writeString(str);
        zzb.m24576a(t, iObjectWrapper);
        zzb.m24576a(t, iObjectWrapper2);
        zzb.m24576a(t, iObjectWrapper3);
        m24627b(33, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void onActivityCreated(IObjectWrapper iObjectWrapper, Bundle bundle, long j) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, iObjectWrapper);
        zzb.m24574a(t, bundle);
        t.writeLong(j);
        m24627b(27, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void onActivityDestroyed(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, iObjectWrapper);
        t.writeLong(j);
        m24627b(28, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void onActivityPaused(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, iObjectWrapper);
        t.writeLong(j);
        m24627b(29, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void onActivityResumed(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, iObjectWrapper);
        t.writeLong(j);
        m24627b(30, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void onActivitySaveInstanceState(IObjectWrapper iObjectWrapper, zzw zzwVar, long j) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, iObjectWrapper);
        zzb.m24576a(t, zzwVar);
        t.writeLong(j);
        m24627b(31, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void onActivityStarted(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, iObjectWrapper);
        t.writeLong(j);
        m24627b(25, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void onActivityStopped(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, iObjectWrapper);
        t.writeLong(j);
        m24627b(26, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void performAction(Bundle bundle, zzw zzwVar, long j) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, bundle);
        zzb.m24576a(t, zzwVar);
        t.writeLong(j);
        m24627b(32, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void registerOnMeasurementEventListener(zzab zzabVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, zzabVar);
        m24627b(35, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void resetAnalyticsData(long j) throws RemoteException {
        Parcel t = m24626t();
        t.writeLong(j);
        m24627b(12, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, bundle);
        t.writeLong(j);
        m24627b(8, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void setConsent(Bundle bundle, long j) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, bundle);
        t.writeLong(j);
        m24627b(44, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void setCurrentScreen(IObjectWrapper iObjectWrapper, String str, String str2, long j) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, iObjectWrapper);
        t.writeString(str);
        t.writeString(str2);
        t.writeLong(j);
        m24627b(15, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void setDataCollectionEnabled(boolean z) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24573a(t, z);
        m24627b(39, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void setDefaultEventParameters(Bundle bundle) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, bundle);
        m24627b(42, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void setEventInterceptor(zzab zzabVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, zzabVar);
        m24627b(34, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24573a(t, z);
        t.writeLong(j);
        m24627b(11, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void setMinimumSessionDuration(long j) throws RemoteException {
        Parcel t = m24626t();
        t.writeLong(j);
        m24627b(13, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void setSessionTimeoutDuration(long j) throws RemoteException {
        Parcel t = m24626t();
        t.writeLong(j);
        m24627b(14, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void setUserId(String str, long j) throws RemoteException {
        Parcel t = m24626t();
        t.writeString(str);
        t.writeLong(j);
        m24627b(7, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void setUserProperty(String str, String str2, IObjectWrapper iObjectWrapper, boolean z, long j) throws RemoteException {
        Parcel t = m24626t();
        t.writeString(str);
        t.writeString(str2);
        zzb.m24576a(t, iObjectWrapper);
        zzb.m24573a(t, z);
        t.writeLong(j);
        m24627b(4, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void unregisterOnMeasurementEventListener(zzab zzabVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24576a(t, zzabVar);
        m24627b(36, t);
    }
}
