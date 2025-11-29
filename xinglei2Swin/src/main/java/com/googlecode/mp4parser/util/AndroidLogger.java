package com.googlecode.mp4parser.util;

import android.util.Log;

public class AndroidLogger extends Logger {
    private static final String TAG = "isoparser";
    String name;

    public AndroidLogger(String str) {
        this.name = str;
    }

    public void logDebug(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.name);
        stringBuilder.append(":");
        stringBuilder.append(str);
        Log.d(TAG, stringBuilder.toString());
    }

    public void logWarn(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.name);
        stringBuilder.append(":");
        stringBuilder.append(str);
        Log.w(TAG, stringBuilder.toString());
    }

    public void logError(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.name);
        stringBuilder.append(":");
        stringBuilder.append(str);
        Log.e(TAG, stringBuilder.toString());
    }
}
