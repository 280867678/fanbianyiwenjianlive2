package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.AbstractC3352d;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.kz */
/* loaded from: classes.dex */
public interface AbstractC3744kz extends IInterface {
    void beginAdUnitExposure(String str, long j) throws RemoteException;

    void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException;

    void endAdUnitExposure(String str, long j) throws RemoteException;

    void generateEventId(AbstractC3771lz lzVar) throws RemoteException;

    void getAppInstanceId(AbstractC3771lz lzVar) throws RemoteException;

    void getCachedAppInstanceId(AbstractC3771lz lzVar) throws RemoteException;

    void getConditionalUserProperties(String str, String str2, AbstractC3771lz lzVar) throws RemoteException;

    void getCurrentScreenClass(AbstractC3771lz lzVar) throws RemoteException;

    void getCurrentScreenName(AbstractC3771lz lzVar) throws RemoteException;

    void getGmpAppId(AbstractC3771lz lzVar) throws RemoteException;

    void getMaxUserProperties(String str, AbstractC3771lz lzVar) throws RemoteException;

    void getTestFlag(AbstractC3771lz lzVar, int i) throws RemoteException;

    void getUserProperties(String str, String str2, boolean z, AbstractC3771lz lzVar) throws RemoteException;

    void initForTests(Map map) throws RemoteException;

    void initialize(AbstractC3352d dVar, zzv zzvVar, long j) throws RemoteException;

    void isDataCollectionEnabled(AbstractC3771lz lzVar) throws RemoteException;

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException;

    void logEventAndBundle(String str, String str2, Bundle bundle, AbstractC3771lz lzVar, long j) throws RemoteException;

    void logHealthData(int i, String str, AbstractC3352d dVar, AbstractC3352d dVar2, AbstractC3352d dVar3) throws RemoteException;

    void onActivityCreated(AbstractC3352d dVar, Bundle bundle, long j) throws RemoteException;

    void onActivityDestroyed(AbstractC3352d dVar, long j) throws RemoteException;

    void onActivityPaused(AbstractC3352d dVar, long j) throws RemoteException;

    void onActivityResumed(AbstractC3352d dVar, long j) throws RemoteException;

    void onActivitySaveInstanceState(AbstractC3352d dVar, AbstractC3771lz lzVar, long j) throws RemoteException;

    void onActivityStarted(AbstractC3352d dVar, long j) throws RemoteException;

    void onActivityStopped(AbstractC3352d dVar, long j) throws RemoteException;

    void performAction(Bundle bundle, AbstractC3771lz lzVar, long j) throws RemoteException;

    void registerOnMeasurementEventListener(AbstractC3777me meVar) throws RemoteException;

    void resetAnalyticsData(long j) throws RemoteException;

    void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException;

    void setCurrentScreen(AbstractC3352d dVar, String str, String str2, long j) throws RemoteException;

    void setDataCollectionEnabled(boolean z) throws RemoteException;

    void setEventInterceptor(AbstractC3777me meVar) throws RemoteException;

    void setInstanceIdProvider(AbstractC3778mf mfVar) throws RemoteException;

    void setMeasurementEnabled(boolean z, long j) throws RemoteException;

    void setMinimumSessionDuration(long j) throws RemoteException;

    void setSessionTimeoutDuration(long j) throws RemoteException;

    void setUserId(String str, long j) throws RemoteException;

    void setUserProperty(String str, String str2, AbstractC3352d dVar, boolean z, long j) throws RemoteException;

    void unregisterOnMeasurementEventListener(AbstractC3777me meVar) throws RemoteException;
}
