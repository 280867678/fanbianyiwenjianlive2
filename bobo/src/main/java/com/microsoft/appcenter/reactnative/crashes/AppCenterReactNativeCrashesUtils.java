package com.microsoft.appcenter.reactnative.crashes;

import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.microsoft.appcenter.crashes.model.ErrorReport;
import com.microsoft.appcenter.ingestion.models.Device;
import com.slzhibo.library.analytics.AopConstants;
import java.util.Collection;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* access modifiers changed from: package-private */
public class AppCenterReactNativeCrashesUtils {
    private static final String LOG_TAG = "AppCenterCrashes";

    AppCenterReactNativeCrashesUtils() {
    }

    static void logError(String str) {
        Log.e("AppCenterCrashes", str);
    }

    static void logInfo(String str) {
        Log.i("AppCenterCrashes", str);
    }

    static void logDebug(String str) {
        Log.d("AppCenterCrashes", str);
    }

    static WritableMap convertErrorReportToWritableMap(ErrorReport errorReport) throws JSONException {
        WritableMap writableMap;
        if (errorReport == null) {
            return Arguments.createMap();
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putString("id", errorReport.getId());
        createMap.putString("threadName", errorReport.getThreadName());
        createMap.putString("appErrorTime", "" + errorReport.getAppErrorTime().getTime());
        createMap.putString("appStartTime", "" + errorReport.getAppStartTime().getTime());
        createMap.putString("exception", Log.getStackTraceString(errorReport.getThrowable()));
        createMap.putString("exceptionReason", errorReport.getThrowable().getMessage());
        Device device = errorReport.getDevice();
        if (device != null) {
            JSONStringer jSONStringer = new JSONStringer();
            jSONStringer.object();
            device.write(jSONStringer);
            jSONStringer.endObject();
            writableMap = RNUtils.convertJsonObjectToWritableMap(new JSONObject(jSONStringer.toString()));
        } else {
            writableMap = Arguments.createMap();
        }
        createMap.putMap(AopConstants.DEVICE_KEY, writableMap);
        return createMap;
    }

    private static WritableArray convertErrorReportsToWritableArray(Collection<ErrorReport> collection) throws JSONException {
        WritableArray createArray = Arguments.createArray();
        for (ErrorReport errorReport : collection) {
            createArray.pushMap(convertErrorReportToWritableMap(errorReport));
        }
        return createArray;
    }

    static WritableArray convertErrorReportsToWritableArrayOrEmpty(Collection<ErrorReport> collection) {
        try {
            return convertErrorReportsToWritableArray(collection);
        } catch (JSONException e) {
            logError("Unable to serialize crash reports");
            logError(Log.getStackTraceString(e));
            return Arguments.createArray();
        }
    }

    static WritableMap convertErrorReportToWritableMapOrEmpty(ErrorReport errorReport) {
        try {
            return convertErrorReportToWritableMap(errorReport);
        } catch (JSONException e) {
            logError("Unable to serialize crash report");
            logError(Log.getStackTraceString(e));
            return Arguments.createMap();
        }
    }
}
