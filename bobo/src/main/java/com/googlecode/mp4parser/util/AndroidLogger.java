package com.googlecode.mp4parser.util;

import android.util.Log;
import com.microsoft.appcenter.Constants;

public class AndroidLogger extends Logger {
    private static final String TAG = "isoparser";
    String name;

    public AndroidLogger(String str) {
        this.name = str;
    }

    @Override // com.googlecode.mp4parser.util.Logger
    public void logDebug(String str) {
        Log.d(TAG, this.name + Constants.COMMON_SCHEMA_PREFIX_SEPARATOR + str);
    }

    @Override // com.googlecode.mp4parser.util.Logger
    public void logWarn(String str) {
        Log.w(TAG, this.name + Constants.COMMON_SCHEMA_PREFIX_SEPARATOR + str);
    }

    @Override // com.googlecode.mp4parser.util.Logger
    public void logError(String str) {
        Log.e(TAG, this.name + Constants.COMMON_SCHEMA_PREFIX_SEPARATOR + str);
    }
}
