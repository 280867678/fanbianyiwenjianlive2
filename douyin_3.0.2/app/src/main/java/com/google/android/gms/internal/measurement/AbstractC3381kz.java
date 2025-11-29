package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.AbstractC2989d;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.kz */
/* loaded from: classes.dex */
public interface AbstractC3381kz extends IInterface {
    void beginAdUnitExposure(String str, long j) throws RemoteException;

    void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException;

    void endAdUnitExposure(String str, long j) throws RemoteException;

    void generateEventId(AbstractC3408lz lzVar) throws RemoteException;

    void getAppInstanceId(AbstractC3408lz lzVar) throws RemoteException;

    void getCachedAppInstanceId(AbstractC3408lz lzVar) throws RemoteException;

    void getConditionalUserProperties(String str, String str2, AbstractC3408lz lzVar) throws RemoteException;

    void getCurrentScreenClass(AbstractC3408lz lzVar) throws RemoteException;

    void getCurrentScreenName(AbstractC3408lz lzVar) throws RemoteException;

    void getGmpAppId(AbstractC3408lz lzVar) throws RemoteException;

    void getMaxUserProperties(String str, AbstractC3408lz lzVar) throws RemoteException;

    void getTestFlag(AbstractC3408lz lzVar, int i) throws RemoteException;

    void getUserProperties(String str, String str2, boolean z, AbstractC3408lz lzVar) throws RemoteException;

    void initForTests(Map map) throws RemoteException;

    void initialize(AbstractC2989d dVar, zzv zzvVar, long j) throws RemoteException;

    void isDataCollectionEnabled(AbstractC3408lz lzVar) throws RemoteException;

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException;

    void logEventAndBundle(String str, String str2, Bundle bundle, AbstractC3408lz lzVar, long j) throws RemoteException;

    void logHealthData(int i, String str, AbstractC2989d dVar, AbstractC2989d dVar2, AbstractC2989d dVar3) throws RemoteException;

    void onActivityCreated(AbstractC2989d dVar, Bundle bundle, long j) throws RemoteException;

    void onActivityDestroyed(AbstractC2989d dVar, long j) throws RemoteException;

    void onActivityPaused(AbstractC2989d dVar, long j) throws RemoteException;

    void onActivityResumed(AbstractC2989d dVar, long j) throws RemoteException;

    void onActivitySaveInstanceState(AbstractC2989d dVar, AbstractC3408lz lzVar, long j) throws RemoteException;

    void onActivityStarted(AbstractC2989d dVar, long j) throws RemoteException;

    void onActivityStopped(AbstractC2989d dVar, long j) throws RemoteException;

    void performAction(Bundle bundle, AbstractC3408lz lzVar, long j) throws RemoteException;

    void registerOnMeasurementEventListener(AbstractC3414me meVar) throws RemoteException;

    void resetAnalyticsData(long j) throws RemoteException;

    void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException;

    void setCurrentScreen(AbstractC2989d dVar, String str, String str2, long j) throws RemoteException;

    void setDataCollectionEnabled(boolean z) throws RemoteException;

    void setEventInterceptor(AbstractC3414me meVar) throws RemoteException;

    void setInstanceIdProvider(AbstractC3415mf mfVar) throws RemoteException;

    void setMeasurementEnabled(boolean z, long j) throws RemoteException;

    void setMinimumSessionDuration(long j) throws RemoteException;

    void setSessionTimeoutDuration(long j) throws RemoteException;

    void setUserId(String str, long j) throws RemoteException;

    void setUserProperty(String str, String str2, AbstractC2989d dVar, boolean z, long j) throws RemoteException;

    void unregisterOnMeasurementEventListener(AbstractC3414me meVar) throws RemoteException;
}
