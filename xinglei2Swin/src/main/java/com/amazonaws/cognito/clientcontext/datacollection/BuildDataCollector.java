package com.amazonaws.cognito.clientcontext.datacollection;

import android.content.Context;
import android.os.Build;
import android.os.Build.VERSION;
import java.util.HashMap;
import java.util.Map;

public class BuildDataCollector extends DataCollector {
    public Map<String, String> collect(Context context) {
        context = new HashMap();
        context.put(DataRecordKey.BRAND, Build.BRAND);
        context.put(DataRecordKey.FINGERPRINT, Build.FINGERPRINT);
        context.put(DataRecordKey.HARDWARE, Build.HARDWARE);
        context.put(DataRecordKey.MODEL, Build.MODEL);
        context.put(DataRecordKey.PRODUCT, Build.PRODUCT);
        context.put(DataRecordKey.BUILD_TYPE, Build.TYPE);
        context.put(DataRecordKey.VERSION_RELEASE, VERSION.RELEASE);
        context.put(DataRecordKey.VERSION_SDK, VERSION.SDK);
        return context;
    }
}
