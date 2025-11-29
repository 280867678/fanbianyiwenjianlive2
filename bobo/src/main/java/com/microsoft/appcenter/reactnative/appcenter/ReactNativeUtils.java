package com.microsoft.appcenter.reactnative.appcenter;

import android.util.Log;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.microsoft.appcenter.CustomProperties;
import com.microsoft.appcenter.ingestion.models.CommonProperties;
import com.microsoft.appcenter.ingestion.models.properties.BooleanTypedProperty;
import com.microsoft.appcenter.ingestion.models.properties.StringTypedProperty;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import javax.annotation.Nullable;

public class ReactNativeUtils {
    private static final ThreadLocal<DateFormat> DATETIME_FORMAT = new ThreadLocal<DateFormat>() {
        /* class com.microsoft.appcenter.reactnative.appcenter.ReactNativeUtils.AnonymousClass1 */

        /* access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.ms'Z'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat;
        }
    };
    private static final String DATE_KEY = "RNDate";
    private static final String LOG_TAG = "AppCenter";

    /* access modifiers changed from: package-private */
    /* renamed from: com.microsoft.appcenter.reactnative.appcenter.ReactNativeUtils$2  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$facebook$react$bridge$ReadableType = new int[ReadableType.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0035 */
        static {
            $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Null.ordinal()] = 1;
            $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Boolean.ordinal()] = 2;
            $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Number.ordinal()] = 3;
            $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.String.ordinal()] = 4;
            $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Map.ordinal()] = 5;
        }
    }

    private static Object toObject(@Nullable ReadableMap readableMap, String str) {
        if (readableMap == null) {
            return null;
        }
        int i = AnonymousClass2.$SwitchMap$com$facebook$react$bridge$ReadableType[readableMap.getType(str).ordinal()];
        if (i == 1) {
            return null;
        }
        if (i == 2) {
            return Boolean.valueOf(readableMap.getBoolean(str));
        }
        if (i == 3) {
            double d = readableMap.getDouble(str);
            int i2 = (int) d;
            if (d == ((double) i2)) {
                return Integer.valueOf(i2);
            }
            return Double.valueOf(d);
        } else if (i == 4) {
            return readableMap.getString(str);
        } else {
            if (i == 5) {
                return toMap(readableMap.getMap(str));
            }
            throw new IllegalArgumentException("Could not convert object with key: " + str + ".");
        }
    }

    private static Map<String, Object> toMap(@Nullable ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
        if (!keySetIterator.hasNextKey()) {
            return null;
        }
        HashMap hashMap = new HashMap();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            hashMap.put(nextKey, toObject(readableMap, nextKey));
        }
        return hashMap;
    }

    private static Date tryToGetDate(@Nullable ReadableMap readableMap) {
        Map<String, Object> map = toMap(readableMap);
        if (map == null || map.size() != 1 || !map.containsKey(DATE_KEY)) {
            return null;
        }
        try {
            return DATETIME_FORMAT.get().parse(map.get(DATE_KEY).toString());
        } catch (ParseException unused) {
            logError("Unable to parse date for value");
            return null;
        }
    }

    public static void logError(String str) {
        Log.e("AppCenter", str);
    }

    public static void logInfo(String str) {
        Log.i("AppCenter", str);
    }

    public static void logDebug(String str) {
        Log.d("AppCenter", str);
    }

    static CustomProperties toCustomProperties(ReadableMap readableMap) {
        CustomProperties customProperties = new CustomProperties();
        ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            ReadableMap map = readableMap.getMap(nextKey);
            String string = map.getString("type");
            char c = 65535;
            switch (string.hashCode()) {
                case -1034364087:
                    if (string.equals("number")) {
                        c = 2;
                        break;
                    }
                    break;
                case -891985903:
                    if (string.equals(StringTypedProperty.TYPE)) {
                        c = 1;
                        break;
                    }
                    break;
                case -295034484:
                    if (string.equals("date-time")) {
                        c = 4;
                        break;
                    }
                    break;
                case 64711720:
                    if (string.equals(BooleanTypedProperty.TYPE)) {
                        c = 3;
                        break;
                    }
                    break;
                case 94746189:
                    if (string.equals("clear")) {
                        c = 0;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                customProperties.clear(nextKey);
            } else if (c == 1) {
                customProperties.set(nextKey, map.getString(CommonProperties.VALUE));
            } else if (c == 2) {
                customProperties.set(nextKey, Double.valueOf(map.getDouble(CommonProperties.VALUE)));
            } else if (c == 3) {
                customProperties.set(nextKey, map.getBoolean(CommonProperties.VALUE));
            } else if (c == 4) {
                customProperties.set(nextKey, new Date((long) map.getDouble(CommonProperties.VALUE)));
            }
        }
        return customProperties;
    }
}
