package tencent.p465o7;

import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;
import tencent.p341k7.AbstractC2846a;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.z0 */
/* loaded from: classes.dex */
public interface AbstractC4040z0 extends IInterface {
    void beginAdUnitExposure(String str, long j);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j);

    void endAdUnitExposure(String str, long j);

    void generateEventId(AbstractC3698c1 c1Var);

    void getAppInstanceId(AbstractC3698c1 c1Var);

    void getCachedAppInstanceId(AbstractC3698c1 c1Var);

    void getConditionalUserProperties(String str, String str2, AbstractC3698c1 c1Var);

    void getCurrentScreenClass(AbstractC3698c1 c1Var);

    void getCurrentScreenName(AbstractC3698c1 c1Var);

    void getGmpAppId(AbstractC3698c1 c1Var);

    void getMaxUserProperties(String str, AbstractC3698c1 c1Var);

    void getTestFlag(AbstractC3698c1 c1Var, int i);

    void getUserProperties(String str, String str2, boolean z, AbstractC3698c1 c1Var);

    void initForTests(Map map);

    void initialize(AbstractC2846a aVar, C3788i1 i1Var, long j);

    void isDataCollectionEnabled(AbstractC3698c1 c1Var);

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j);

    void logEventAndBundle(String str, String str2, Bundle bundle, AbstractC3698c1 c1Var, long j);

    void logHealthData(int i, String str, AbstractC2846a aVar, AbstractC2846a aVar2, AbstractC2846a aVar3);

    void onActivityCreated(AbstractC2846a aVar, Bundle bundle, long j);

    void onActivityDestroyed(AbstractC2846a aVar, long j);

    void onActivityPaused(AbstractC2846a aVar, long j);

    void onActivityResumed(AbstractC2846a aVar, long j);

    void onActivitySaveInstanceState(AbstractC2846a aVar, AbstractC3698c1 c1Var, long j);

    void onActivityStarted(AbstractC2846a aVar, long j);

    void onActivityStopped(AbstractC2846a aVar, long j);

    void performAction(Bundle bundle, AbstractC3698c1 c1Var, long j);

    void registerOnMeasurementEventListener(AbstractC3743f1 f1Var);

    void resetAnalyticsData(long j);

    void setConditionalUserProperty(Bundle bundle, long j);

    void setConsent(Bundle bundle, long j);

    void setConsentThirdParty(Bundle bundle, long j);

    void setCurrentScreen(AbstractC2846a aVar, String str, String str2, long j);

    void setDataCollectionEnabled(boolean z);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(AbstractC3743f1 f1Var);

    void setInstanceIdProvider(AbstractC3773h1 h1Var);

    void setMeasurementEnabled(boolean z, long j);

    void setMinimumSessionDuration(long j);

    void setSessionTimeoutDuration(long j);

    void setUserId(String str, long j);

    void setUserProperty(String str, String str2, AbstractC2846a aVar, boolean z, long j);

    void unregisterOnMeasurementEventListener(AbstractC3743f1 f1Var);
}
