package com.flurry.android;

import android.app.ActivityManager;
import android.content.Context;
import com.flurry.sdk.b;
import com.flurry.sdk.cy;
import com.flurry.sdk.di;
import com.flurry.sdk.dj;
import com.flurry.sdk.dl;
import com.flurry.sdk.dm;
import com.flurry.sdk.dz;
import java.util.HashMap;
import java.util.Locale;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes.dex */
public class FlurryPerformance {
    public static int NONE = 0;
    public static final String PERFORMANCE_CONFIG_FLAGS = "Flurry_PerformanceFlags";
    public static int COLD_START = 1;
    public static int SCREEN_TIME = 2;
    public static int ALL = COLD_START | SCREEN_TIME;

    /* loaded from: classes.dex */
    public static class HttpEventListener extends dj.a {

        /* loaded from: classes.dex */
        public static class Factory extends dj.a.C0019a {
            public Factory(String str) {
                super(str);
            }

            @Override // com.flurry.sdk.dj.a.C0019a
            public void setId(String str) {
                super.setId(str);
            }
        }

        public HttpEventListener(String str) {
            super(str);
        }

        @Override // com.flurry.sdk.dj.a
        public void setId(String str) {
            super.setId(str);
        }
    }

    /* loaded from: classes.dex */
    public static class HttpInterceptor extends dj.b {
        public HttpInterceptor(String str) {
            super(str);
        }

        @Override // com.flurry.sdk.dj.b
        public void setId(String str) {
            super.setId(str);
        }
    }

    /* loaded from: classes.dex */
    public static class ResourceLogger {

        /* renamed from: a  reason: collision with root package name */
        public dm f1279a = new dm();

        public ResourceLogger() {
            dl.a();
        }

        public void logEvent(String str) {
            if (dl.c()) {
                dm dmVar = this.f1279a;
                if (dl.c()) {
                    double nanoTime = System.nanoTime() - dmVar.f1925a;
                    Double.isNaN(nanoTime);
                    HashMap hashMap = new HashMap();
                    hashMap.put("fl.id", str);
                    hashMap.put("fl.resource.time", Long.toString((long) (nanoTime / 1000000.0d)));
                    Runtime runtime = Runtime.getRuntime();
                    long freeMemory = (runtime.totalMemory() - runtime.freeMemory()) - dmVar.f1926b;
                    if (freeMemory < 0) {
                        freeMemory = 0;
                    }
                    hashMap.put("fl.resource.runtime.memory", Long.toString(freeMemory));
                    Context a2 = b.a();
                    if (a2 != null) {
                        ActivityManager.MemoryInfo a3 = dl.a(a2);
                        long j = (a3.totalMem - a3.availMem) - dmVar.f1927c;
                        if (j < 0) {
                            j = 0;
                        }
                        hashMap.put("fl.resource.system.memory", Long.toString(j));
                    }
                    cy.c("ResourceLogging", "Logging parameters: ".concat(String.valueOf(hashMap)));
                    FlurryAgent.logEvent("Flurry.ResourceLog", hashMap);
                }
            }
        }
    }

    public static void reportFullyDrawn() {
        if (!dz.a(16)) {
            cy.b("FlurryPerformance", String.format(Locale.getDefault(), "Device SDK Version older than %d", 16));
            return;
        }
        di a2 = di.a();
        if (a2.f1891a && !a2.f1893c) {
            a2.f1893c = true;
            a2.a(b.a(), "onReportFullyDrawn", "fl.fully.drawn.time", "fl.fully.drawn.runtime.memory", "fl.fully.drawn.system.memory");
            if (a2.f1892b) {
                a2.b();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class HttpLogger {

        /* renamed from: a  reason: collision with root package name */
        public long f1278a = System.nanoTime();

        public HttpLogger() {
            dl.a();
        }

        public void logEvent(String str, Request request, Response response) {
            if (dl.b()) {
                double nanoTime = System.nanoTime() - this.f1278a;
                Double.isNaN(nanoTime);
                dj.a(str, request.url().toString(), response.code(), response.request().url().toString(), (long) (nanoTime / 1000000.0d));
            }
        }

        public void logEvent(String str, String str2, int i2, String str3) {
            if (dl.b()) {
                double nanoTime = System.nanoTime() - this.f1278a;
                Double.isNaN(nanoTime);
                dj.a(str, str2, i2, str3, (long) (nanoTime / 1000000.0d));
            }
        }
    }
}
