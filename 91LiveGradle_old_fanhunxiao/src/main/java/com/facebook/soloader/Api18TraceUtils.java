package com.facebook.soloader;

import android.annotation.TargetApi;
import android.os.Trace;

/* access modifiers changed from: package-private */
@DoNotOptimize
@TargetApi(18)
public class Api18TraceUtils {
    Api18TraceUtils() {
    }

    public static void beginTraceSection(String str) {
        Trace.beginSection(str);
    }

    public static void endSection() {
        Trace.endSection();
    }
}
