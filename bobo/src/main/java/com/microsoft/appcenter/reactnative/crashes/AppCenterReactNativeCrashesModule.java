package com.microsoft.appcenter.reactnative.crashes;

import android.app.Application;
import android.util.Base64;
import android.util.Log;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.microsoft.appcenter.AppCenter;
import com.microsoft.appcenter.crashes.Crashes;
import com.microsoft.appcenter.crashes.WrapperSdkExceptionManager;
import com.microsoft.appcenter.crashes.ingestion.models.ErrorAttachmentLog;
import com.microsoft.appcenter.crashes.model.ErrorReport;
import com.microsoft.appcenter.reactnative.shared.AppCenterReactNativeShared;
import com.microsoft.appcenter.utils.async.AppCenterConsumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class AppCenterReactNativeCrashesModule extends BaseJavaModule {
    private static final int ALWAYS_SEND = 2;
    private static final String CONTENT_TYPE_FIELD = "contentType";
    private static final String DATA_FIELD = "data";
    private static final int DONT_SEND = 0;
    private static final String FILE_NAME_FIELD = "fileName";
    private static final int SEND = 1;
    private static final String TEXT_FIELD = "text";
    private AppCenterReactNativeCrashesListener mCrashListener = new AppCenterReactNativeCrashesListener();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "AppCenterReactNativeCrashes";
    }

    public AppCenterReactNativeCrashesModule(Application application, boolean z) {
        WrapperSdkExceptionManager.setAutomaticProcessing(z);
        Crashes.setListener(this.mCrashListener);
        AppCenterReactNativeShared.configureAppCenter(application);
        if (AppCenter.isConfigured()) {
            AppCenter.start(Crashes.class);
        }
    }

    public void setReactApplicationContext(ReactApplicationContext reactApplicationContext) {
        AppCenterReactNativeCrashesUtils.logDebug("Setting react context");
        this.mCrashListener.setReactApplicationContext(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        return new HashMap();
    }

    @ReactMethod
    public void lastSessionCrashReport(final Promise promise) {
        Crashes.getLastSessionCrashReport().thenAccept(new AppCenterConsumer<ErrorReport>() {
            /* class com.microsoft.appcenter.reactnative.crashes.AppCenterReactNativeCrashesModule.AnonymousClass1 */

            public void accept(ErrorReport errorReport) {
                promise.resolve(errorReport != null ? AppCenterReactNativeCrashesUtils.convertErrorReportToWritableMapOrEmpty(errorReport) : null);
            }
        });
    }

    @ReactMethod
    public void hasCrashedInLastSession(final Promise promise) {
        Crashes.hasCrashedInLastSession().thenAccept(new AppCenterConsumer<Boolean>() {
            /* class com.microsoft.appcenter.reactnative.crashes.AppCenterReactNativeCrashesModule.AnonymousClass2 */

            public void accept(Boolean bool) {
                promise.resolve(bool);
            }
        });
    }

    @ReactMethod
    public void setEnabled(boolean z, final Promise promise) {
        Crashes.setEnabled(z).thenAccept(new AppCenterConsumer<Void>() {
            /* class com.microsoft.appcenter.reactnative.crashes.AppCenterReactNativeCrashesModule.AnonymousClass3 */

            public void accept(Void r2) {
                promise.resolve(r2);
            }
        });
    }

    @ReactMethod
    public void isEnabled(final Promise promise) {
        Crashes.isEnabled().thenAccept(new AppCenterConsumer<Boolean>() {
            /* class com.microsoft.appcenter.reactnative.crashes.AppCenterReactNativeCrashesModule.AnonymousClass4 */

            public void accept(Boolean bool) {
                promise.resolve(bool);
            }
        });
    }

    @ReactMethod
    public void generateTestCrash(final Promise promise) {
        new Thread(new Runnable() {
            /* class com.microsoft.appcenter.reactnative.crashes.AppCenterReactNativeCrashesModule.AnonymousClass5 */

            public void run() {
                Crashes.generateTestCrash();
                promise.resolve(null);
            }
        }).start();
    }

    @ReactMethod
    public void notifyWithUserConfirmation(int i) {
        if (i == 0) {
            i = 1;
        } else if (i == 1) {
            i = 0;
        } else if (i == 2) {
            i = 2;
        }
        Crashes.notifyUserConfirmation(i);
    }

    @ReactMethod
    public void getUnprocessedCrashReports(final Promise promise) {
        WrapperSdkExceptionManager.getUnprocessedErrorReports().thenAccept(new AppCenterConsumer<Collection<ErrorReport>>() {
            /* class com.microsoft.appcenter.reactnative.crashes.AppCenterReactNativeCrashesModule.AnonymousClass6 */

            public void accept(Collection<ErrorReport> collection) {
                promise.resolve(AppCenterReactNativeCrashesUtils.convertErrorReportsToWritableArrayOrEmpty(collection));
            }
        });
    }

    @ReactMethod
    public void sendCrashReportsOrAwaitUserConfirmationForFilteredIds(ReadableArray readableArray, final Promise promise) {
        int size = readableArray.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(readableArray.getString(i));
        }
        WrapperSdkExceptionManager.sendCrashReportsOrAwaitUserConfirmation(arrayList).thenAccept(new AppCenterConsumer<Boolean>() {
            /* class com.microsoft.appcenter.reactnative.crashes.AppCenterReactNativeCrashesModule.AnonymousClass7 */

            public void accept(Boolean bool) {
                promise.resolve(bool);
            }
        });
    }

    @ReactMethod
    public void sendErrorAttachments(ReadableArray readableArray, String str) {
        try {
            LinkedList linkedList = new LinkedList();
            for (int i = 0; i < readableArray.size(); i++) {
                ReadableMap map = readableArray.getMap(i);
                String str2 = null;
                if (map.hasKey(FILE_NAME_FIELD)) {
                    str2 = map.getString(FILE_NAME_FIELD);
                }
                if (map.hasKey("text")) {
                    linkedList.add(ErrorAttachmentLog.attachmentWithText(map.getString("text"), str2));
                } else {
                    linkedList.add(ErrorAttachmentLog.attachmentWithBinary(Base64.decode(map.getString("data"), 0), str2, map.getString(CONTENT_TYPE_FIELD)));
                }
            }
            WrapperSdkExceptionManager.sendErrorAttachments(str, linkedList);
        } catch (Exception e) {
            AppCenterReactNativeCrashesUtils.logError("Failed to get error attachment for report: " + str);
            AppCenterReactNativeCrashesUtils.logError(Log.getStackTraceString(e));
        }
    }
}
