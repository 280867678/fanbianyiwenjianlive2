package com.amazonaws.mobileconnectors.cognitoidentityprovider.util;

import android.content.Context;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.UUID;

public class CognitoPinpointSharedContext {
    private static final Log LOGGER = LogFactory.getLog(CognitoPinpointSharedContext.class);
    private static final String PREFERENCES_AND_FILE_MANAGER_SUFFIX = "515d6767-01b7-49e5-8273-c8d11b0f331d";
    private static final String UNIQUE_ID_KEY = "UniqueId";

    public static String getPinpointEndpoint(Context context, String str) {
        return getPinpointEndpoint(context, str, UNIQUE_ID_KEY);
    }

    public static String getPinpointEndpoint(Context context, String str, String str2) {
        if (!(context == null || str == null)) {
            if (str2 != null) {
                try {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(PREFERENCES_AND_FILE_MANAGER_SUFFIX);
                    context = context.getSharedPreferences(stringBuilder.toString(), 0);
                    str = context.getString(str2, null);
                    if (str == null) {
                        str = UUID.randomUUID().toString();
                        context.edit().putString(str2, str).apply();
                    }
                    return str;
                } catch (Context context2) {
                    LOGGER.error("Error while reading from SharedPreferences", context2);
                }
            }
        }
        return null;
    }
}
