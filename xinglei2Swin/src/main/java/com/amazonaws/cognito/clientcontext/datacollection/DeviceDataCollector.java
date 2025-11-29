package com.amazonaws.cognito.clientcontext.datacollection;

import android.content.Context;
import android.view.Display;
import android.view.WindowManager;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.apache.commons.cli.HelpFormatter;

public class DeviceDataCollector extends DataCollector {
    protected static final String LOCAL_STORAGE_DEVICE_ID_KEY = "CognitoDeviceId";
    protected static final String LOCAL_STORAGE_PATH = "AWS.Cognito.ContextData";
    private static final String PLATFORM = "ANDROID";

    protected String getThirdPartyDeviceAgent() {
        return "android_id";
    }

    public Map<String, String> collect(Context context) {
        Map<String, String> hashMap = new HashMap();
        hashMap.put(DataRecordKey.TIMEZONE, getTimezoneOffset());
        hashMap.put(DataRecordKey.PLATFORM, PLATFORM);
        hashMap.put(DataRecordKey.THIRD_PARTY_DEVICE_AGENT, getThirdPartyDeviceAgent());
        hashMap.put(DataRecordKey.DEVICE_AGENT, getCognitoDeviceAgent(context));
        hashMap.put(DataRecordKey.DEVICE_LANGUAGE, getLanguage());
        context = getDisplay(context);
        hashMap.put(DataRecordKey.DEVICE_HEIGHT, String.valueOf(context.getHeight()));
        hashMap.put(DataRecordKey.DEVICE_WIDTH, String.valueOf(context.getWidth()));
        return hashMap;
    }

    private Display getDisplay(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    protected String getCognitoDeviceAgent(Context context) {
        context = context.getSharedPreferences(LOCAL_STORAGE_PATH, 0);
        if (context == null) {
            return null;
        }
        String str = LOCAL_STORAGE_DEVICE_ID_KEY;
        String string = context.getString(str, null);
        if (string != null) {
            return string;
        }
        string = UUID.randomUUID().toString();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(":");
        stringBuilder.append(new Date().getTime());
        string = stringBuilder.toString();
        context = context.edit();
        context.putString(str, string);
        context.apply();
        return string;
    }

    protected String getLanguage() {
        return Locale.getDefault().toString();
    }

    private String getTimezoneOffset() {
        long rawOffset = (long) getTimezone().getRawOffset();
        long toHours = TimeUnit.MILLISECONDS.toHours(rawOffset);
        rawOffset = TimeUnit.MILLISECONDS.toMinutes(rawOffset) - TimeUnit.HOURS.toMinutes(toHours);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(toHours < 0 ? HelpFormatter.DEFAULT_OPT_PREFIX : "");
        stringBuilder.append(String.format(Locale.US, "%02d:%02d", new Object[]{Long.valueOf(Math.abs(toHours)), Long.valueOf(rawOffset)}));
        return stringBuilder.toString();
    }

    protected TimeZone getTimezone() {
        return TimeZone.getDefault();
    }
}
