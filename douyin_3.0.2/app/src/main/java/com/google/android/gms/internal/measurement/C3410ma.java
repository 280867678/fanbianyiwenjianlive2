package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.AbstractC2989d;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ma */
/* loaded from: classes.dex */
public final class C3410ma extends C3067a implements AbstractC3381kz {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3410ma(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void initialize(AbstractC2989d dVar, zzv zzvVar, long j) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, dVar);
        C3069ab.m18223a(a, zzvVar);
        a.writeLong(j);
        m18227b(1, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        Parcel a = m18229a();
        a.writeString(str);
        a.writeString(str2);
        C3069ab.m18223a(a, bundle);
        C3069ab.m18222a(a, z);
        C3069ab.m18222a(a, z2);
        a.writeLong(j);
        m18227b(2, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void logEventAndBundle(String str, String str2, Bundle bundle, AbstractC3408lz lzVar, long j) throws RemoteException {
        Parcel a = m18229a();
        a.writeString(str);
        a.writeString(str2);
        C3069ab.m18223a(a, bundle);
        C3069ab.m18225a(a, lzVar);
        a.writeLong(j);
        m18227b(3, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void setUserProperty(String str, String str2, AbstractC2989d dVar, boolean z, long j) throws RemoteException {
        Parcel a = m18229a();
        a.writeString(str);
        a.writeString(str2);
        C3069ab.m18225a(a, dVar);
        C3069ab.m18222a(a, z);
        a.writeLong(j);
        m18227b(4, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void getUserProperties(String str, String str2, boolean z, AbstractC3408lz lzVar) throws RemoteException {
        Parcel a = m18229a();
        a.writeString(str);
        a.writeString(str2);
        C3069ab.m18222a(a, z);
        C3069ab.m18225a(a, lzVar);
        m18227b(5, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void getMaxUserProperties(String str, AbstractC3408lz lzVar) throws RemoteException {
        Parcel a = m18229a();
        a.writeString(str);
        C3069ab.m18225a(a, lzVar);
        m18227b(6, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void setUserId(String str, long j) throws RemoteException {
        Parcel a = m18229a();
        a.writeString(str);
        a.writeLong(j);
        m18227b(7, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18223a(a, bundle);
        a.writeLong(j);
        m18227b(8, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel a = m18229a();
        a.writeString(str);
        a.writeString(str2);
        C3069ab.m18223a(a, bundle);
        m18227b(9, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void getConditionalUserProperties(String str, String str2, AbstractC3408lz lzVar) throws RemoteException {
        Parcel a = m18229a();
        a.writeString(str);
        a.writeString(str2);
        C3069ab.m18225a(a, lzVar);
        m18227b(10, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18222a(a, z);
        a.writeLong(j);
        m18227b(11, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void resetAnalyticsData(long j) throws RemoteException {
        Parcel a = m18229a();
        a.writeLong(j);
        m18227b(12, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void setMinimumSessionDuration(long j) throws RemoteException {
        Parcel a = m18229a();
        a.writeLong(j);
        m18227b(13, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void setSessionTimeoutDuration(long j) throws RemoteException {
        Parcel a = m18229a();
        a.writeLong(j);
        m18227b(14, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void setCurrentScreen(AbstractC2989d dVar, String str, String str2, long j) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, dVar);
        a.writeString(str);
        a.writeString(str2);
        a.writeLong(j);
        m18227b(15, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void getCurrentScreenName(AbstractC3408lz lzVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, lzVar);
        m18227b(16, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void getCurrentScreenClass(AbstractC3408lz lzVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, lzVar);
        m18227b(17, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void setInstanceIdProvider(AbstractC3415mf mfVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, mfVar);
        m18227b(18, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void getCachedAppInstanceId(AbstractC3408lz lzVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, lzVar);
        m18227b(19, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void getAppInstanceId(AbstractC3408lz lzVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, lzVar);
        m18227b(20, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void getGmpAppId(AbstractC3408lz lzVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, lzVar);
        m18227b(21, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void generateEventId(AbstractC3408lz lzVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, lzVar);
        m18227b(22, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void beginAdUnitExposure(String str, long j) throws RemoteException {
        Parcel a = m18229a();
        a.writeString(str);
        a.writeLong(j);
        m18227b(23, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void endAdUnitExposure(String str, long j) throws RemoteException {
        Parcel a = m18229a();
        a.writeString(str);
        a.writeLong(j);
        m18227b(24, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void onActivityStarted(AbstractC2989d dVar, long j) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, dVar);
        a.writeLong(j);
        m18227b(25, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void onActivityStopped(AbstractC2989d dVar, long j) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, dVar);
        a.writeLong(j);
        m18227b(26, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void onActivityCreated(AbstractC2989d dVar, Bundle bundle, long j) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, dVar);
        C3069ab.m18223a(a, bundle);
        a.writeLong(j);
        m18227b(27, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void onActivityDestroyed(AbstractC2989d dVar, long j) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, dVar);
        a.writeLong(j);
        m18227b(28, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void onActivityPaused(AbstractC2989d dVar, long j) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, dVar);
        a.writeLong(j);
        m18227b(29, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void onActivityResumed(AbstractC2989d dVar, long j) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, dVar);
        a.writeLong(j);
        m18227b(30, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void onActivitySaveInstanceState(AbstractC2989d dVar, AbstractC3408lz lzVar, long j) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, dVar);
        C3069ab.m18225a(a, lzVar);
        a.writeLong(j);
        m18227b(31, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void performAction(Bundle bundle, AbstractC3408lz lzVar, long j) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18223a(a, bundle);
        C3069ab.m18225a(a, lzVar);
        a.writeLong(j);
        m18227b(32, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void logHealthData(int i, String str, AbstractC2989d dVar, AbstractC2989d dVar2, AbstractC2989d dVar3) throws RemoteException {
        Parcel a = m18229a();
        a.writeInt(i);
        a.writeString(str);
        C3069ab.m18225a(a, dVar);
        C3069ab.m18225a(a, dVar2);
        C3069ab.m18225a(a, dVar3);
        m18227b(33, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void setEventInterceptor(AbstractC3414me meVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, meVar);
        m18227b(34, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void registerOnMeasurementEventListener(AbstractC3414me meVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, meVar);
        m18227b(35, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void unregisterOnMeasurementEventListener(AbstractC3414me meVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, meVar);
        m18227b(36, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void initForTests(Map map) throws RemoteException {
        Parcel a = m18229a();
        a.writeMap(map);
        m18227b(37, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void getTestFlag(AbstractC3408lz lzVar, int i) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, lzVar);
        a.writeInt(i);
        m18227b(38, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void setDataCollectionEnabled(boolean z) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18222a(a, z);
        m18227b(39, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public final void isDataCollectionEnabled(AbstractC3408lz lzVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18225a(a, lzVar);
        m18227b(40, a);
    }
}
