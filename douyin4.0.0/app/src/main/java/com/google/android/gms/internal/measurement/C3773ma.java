package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.AbstractC3352d;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ma */
/* loaded from: classes.dex */
public final class C3773ma extends C3430a implements AbstractC3744kz {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3773ma(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void initialize(AbstractC3352d dVar, zzv zzvVar, long j) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, dVar);
        C3432ab.m20808a(a, zzvVar);
        a.writeLong(j);
        m20812b(1, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        Parcel a = m20814a();
        a.writeString(str);
        a.writeString(str2);
        C3432ab.m20808a(a, bundle);
        C3432ab.m20807a(a, z);
        C3432ab.m20807a(a, z2);
        a.writeLong(j);
        m20812b(2, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void logEventAndBundle(String str, String str2, Bundle bundle, AbstractC3771lz lzVar, long j) throws RemoteException {
        Parcel a = m20814a();
        a.writeString(str);
        a.writeString(str2);
        C3432ab.m20808a(a, bundle);
        C3432ab.m20810a(a, lzVar);
        a.writeLong(j);
        m20812b(3, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void setUserProperty(String str, String str2, AbstractC3352d dVar, boolean z, long j) throws RemoteException {
        Parcel a = m20814a();
        a.writeString(str);
        a.writeString(str2);
        C3432ab.m20810a(a, dVar);
        C3432ab.m20807a(a, z);
        a.writeLong(j);
        m20812b(4, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void getUserProperties(String str, String str2, boolean z, AbstractC3771lz lzVar) throws RemoteException {
        Parcel a = m20814a();
        a.writeString(str);
        a.writeString(str2);
        C3432ab.m20807a(a, z);
        C3432ab.m20810a(a, lzVar);
        m20812b(5, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void getMaxUserProperties(String str, AbstractC3771lz lzVar) throws RemoteException {
        Parcel a = m20814a();
        a.writeString(str);
        C3432ab.m20810a(a, lzVar);
        m20812b(6, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void setUserId(String str, long j) throws RemoteException {
        Parcel a = m20814a();
        a.writeString(str);
        a.writeLong(j);
        m20812b(7, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20808a(a, bundle);
        a.writeLong(j);
        m20812b(8, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel a = m20814a();
        a.writeString(str);
        a.writeString(str2);
        C3432ab.m20808a(a, bundle);
        m20812b(9, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void getConditionalUserProperties(String str, String str2, AbstractC3771lz lzVar) throws RemoteException {
        Parcel a = m20814a();
        a.writeString(str);
        a.writeString(str2);
        C3432ab.m20810a(a, lzVar);
        m20812b(10, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20807a(a, z);
        a.writeLong(j);
        m20812b(11, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void resetAnalyticsData(long j) throws RemoteException {
        Parcel a = m20814a();
        a.writeLong(j);
        m20812b(12, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void setMinimumSessionDuration(long j) throws RemoteException {
        Parcel a = m20814a();
        a.writeLong(j);
        m20812b(13, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void setSessionTimeoutDuration(long j) throws RemoteException {
        Parcel a = m20814a();
        a.writeLong(j);
        m20812b(14, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void setCurrentScreen(AbstractC3352d dVar, String str, String str2, long j) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, dVar);
        a.writeString(str);
        a.writeString(str2);
        a.writeLong(j);
        m20812b(15, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void getCurrentScreenName(AbstractC3771lz lzVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, lzVar);
        m20812b(16, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void getCurrentScreenClass(AbstractC3771lz lzVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, lzVar);
        m20812b(17, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void setInstanceIdProvider(AbstractC3778mf mfVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, mfVar);
        m20812b(18, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void getCachedAppInstanceId(AbstractC3771lz lzVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, lzVar);
        m20812b(19, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void getAppInstanceId(AbstractC3771lz lzVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, lzVar);
        m20812b(20, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void getGmpAppId(AbstractC3771lz lzVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, lzVar);
        m20812b(21, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void generateEventId(AbstractC3771lz lzVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, lzVar);
        m20812b(22, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void beginAdUnitExposure(String str, long j) throws RemoteException {
        Parcel a = m20814a();
        a.writeString(str);
        a.writeLong(j);
        m20812b(23, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void endAdUnitExposure(String str, long j) throws RemoteException {
        Parcel a = m20814a();
        a.writeString(str);
        a.writeLong(j);
        m20812b(24, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void onActivityStarted(AbstractC3352d dVar, long j) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, dVar);
        a.writeLong(j);
        m20812b(25, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void onActivityStopped(AbstractC3352d dVar, long j) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, dVar);
        a.writeLong(j);
        m20812b(26, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void onActivityCreated(AbstractC3352d dVar, Bundle bundle, long j) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, dVar);
        C3432ab.m20808a(a, bundle);
        a.writeLong(j);
        m20812b(27, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void onActivityDestroyed(AbstractC3352d dVar, long j) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, dVar);
        a.writeLong(j);
        m20812b(28, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void onActivityPaused(AbstractC3352d dVar, long j) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, dVar);
        a.writeLong(j);
        m20812b(29, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void onActivityResumed(AbstractC3352d dVar, long j) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, dVar);
        a.writeLong(j);
        m20812b(30, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void onActivitySaveInstanceState(AbstractC3352d dVar, AbstractC3771lz lzVar, long j) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, dVar);
        C3432ab.m20810a(a, lzVar);
        a.writeLong(j);
        m20812b(31, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void performAction(Bundle bundle, AbstractC3771lz lzVar, long j) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20808a(a, bundle);
        C3432ab.m20810a(a, lzVar);
        a.writeLong(j);
        m20812b(32, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void logHealthData(int i, String str, AbstractC3352d dVar, AbstractC3352d dVar2, AbstractC3352d dVar3) throws RemoteException {
        Parcel a = m20814a();
        a.writeInt(i);
        a.writeString(str);
        C3432ab.m20810a(a, dVar);
        C3432ab.m20810a(a, dVar2);
        C3432ab.m20810a(a, dVar3);
        m20812b(33, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void setEventInterceptor(AbstractC3777me meVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, meVar);
        m20812b(34, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void registerOnMeasurementEventListener(AbstractC3777me meVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, meVar);
        m20812b(35, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void unregisterOnMeasurementEventListener(AbstractC3777me meVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, meVar);
        m20812b(36, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void initForTests(Map map) throws RemoteException {
        Parcel a = m20814a();
        a.writeMap(map);
        m20812b(37, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void getTestFlag(AbstractC3771lz lzVar, int i) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, lzVar);
        a.writeInt(i);
        m20812b(38, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void setDataCollectionEnabled(boolean z) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20807a(a, z);
        m20812b(39, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public final void isDataCollectionEnabled(AbstractC3771lz lzVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20810a(a, lzVar);
        m20812b(40, a);
    }
}
