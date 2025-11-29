package com.microsoft.appcenter.reactnative.crashes;

import android.util.Log;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.microsoft.appcenter.crashes.AbstractCrashesListener;
import com.microsoft.appcenter.crashes.model.ErrorReport;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* access modifiers changed from: package-private */
public class AppCenterReactNativeCrashesListener extends AbstractCrashesListener {
    private static final String ON_BEFORE_SENDING_EVENT = "AppCenterErrorReportOnBeforeSending";
    private static final String ON_SENDING_FAILED_EVENT = "AppCenterErrorReportOnSendingFailed";
    private static final String ON_SENDING_SUCCEEDED_EVENT = "AppCenterErrorReportOnSendingSucceeded";
    private LifecycleEventListener lifecycleEventListener = new LifecycleEventListener() {
        /* class com.microsoft.appcenter.reactnative.crashes.AppCenterReactNativeCrashesListener.AnonymousClass1 */

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostDestroy() {
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostPause() {
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostResume() {
            AppCenterReactNativeCrashesListener.this.mReactApplicationContext.removeLifecycleEventListener(AppCenterReactNativeCrashesListener.this.lifecycleEventListener);
            AppCenterReactNativeCrashesListener.this.replayPendingEvents();
        }
    };
    private List<Map.Entry<String, WritableMap>> mPendingEvents = new ArrayList();
    private ReactApplicationContext mReactApplicationContext;

    AppCenterReactNativeCrashesListener() {
    }

    public final void setReactApplicationContext(ReactApplicationContext reactApplicationContext) {
        this.mReactApplicationContext = reactApplicationContext;
    }

    @Override // com.microsoft.appcenter.crashes.CrashesListener, com.microsoft.appcenter.crashes.AbstractCrashesListener
    public void onBeforeSending(ErrorReport errorReport) {
        AppCenterReactNativeCrashesUtils.logInfo("Sending error report: " + errorReport.getId());
        try {
            sendEvent(ON_BEFORE_SENDING_EVENT, AppCenterReactNativeCrashesUtils.convertErrorReportToWritableMap(errorReport));
        } catch (JSONException e) {
            AppCenterReactNativeCrashesUtils.logError("Failed to send onBeforeSending event:");
            AppCenterReactNativeCrashesUtils.logError(Log.getStackTraceString(e));
        }
    }

    @Override // com.microsoft.appcenter.crashes.CrashesListener, com.microsoft.appcenter.crashes.AbstractCrashesListener
    public void onSendingFailed(ErrorReport errorReport, Exception exc) {
        AppCenterReactNativeCrashesUtils.logError("Failed to send error report: " + errorReport.getId());
        AppCenterReactNativeCrashesUtils.logError(Log.getStackTraceString(exc));
        try {
            sendEvent(ON_SENDING_FAILED_EVENT, AppCenterReactNativeCrashesUtils.convertErrorReportToWritableMap(errorReport));
        } catch (JSONException e) {
            AppCenterReactNativeCrashesUtils.logError("Failed to send onSendingFailed event:");
            AppCenterReactNativeCrashesUtils.logError(Log.getStackTraceString(e));
        }
    }

    @Override // com.microsoft.appcenter.crashes.CrashesListener, com.microsoft.appcenter.crashes.AbstractCrashesListener
    public void onSendingSucceeded(ErrorReport errorReport) {
        AppCenterReactNativeCrashesUtils.logInfo("Successfully Sent error report: " + errorReport.getId());
        try {
            sendEvent(ON_SENDING_SUCCEEDED_EVENT, AppCenterReactNativeCrashesUtils.convertErrorReportToWritableMap(errorReport));
        } catch (JSONException e) {
            AppCenterReactNativeCrashesUtils.logError("Failed to send onSendingSucceeded event:");
            AppCenterReactNativeCrashesUtils.logError(Log.getStackTraceString(e));
        }
    }

    private void sendEvent(String str, WritableMap writableMap) {
        ReactApplicationContext reactApplicationContext = this.mReactApplicationContext;
        if (reactApplicationContext == null) {
            return;
        }
        if (reactApplicationContext.hasActiveCatalystInstance()) {
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.mReactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, writableMap);
            return;
        }
        this.mPendingEvents.add(new AbstractMap.SimpleEntry(str, writableMap));
        this.mReactApplicationContext.addLifecycleEventListener(this.lifecycleEventListener);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void replayPendingEvents() {
        for (Map.Entry<String, WritableMap> entry : this.mPendingEvents) {
            sendEvent(entry.getKey(), entry.getValue());
        }
        this.mPendingEvents.clear();
    }
}
