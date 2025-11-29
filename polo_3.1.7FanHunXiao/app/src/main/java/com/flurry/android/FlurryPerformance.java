package com.flurry.android;

import android.app.ActivityManager;
import android.content.Context;
import com.flurry.sdk.C1038b;
import com.flurry.sdk.C1150cy;
import com.flurry.sdk.C1168di;
import com.flurry.sdk.C1171dj;
import com.flurry.sdk.C1178dl;
import com.flurry.sdk.C1180dm;
import com.flurry.sdk.C1200dz;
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
    public static class HttpEventListener extends C1171dj.C1172a {

        /* loaded from: classes.dex */
        public static class Factory extends C1171dj.C1172a.C1173a {
            public Factory(String str) {
                super(str);
            }

            @Override // com.flurry.sdk.C1171dj.C1172a.C1173a
            public void setId(String str) {
                super.setId(str);
            }
        }

        public HttpEventListener(String str) {
            super(str);
        }

        @Override // com.flurry.sdk.C1171dj.C1172a
        public void setId(String str) {
            super.setId(str);
        }
    }

    /* loaded from: classes.dex */
    public static class HttpInterceptor extends C1171dj.C1174b {
        public HttpInterceptor(String str) {
            super(str);
        }

        @Override // com.flurry.sdk.C1171dj.C1174b
        public void setId(String str) {
            super.setId(str);
        }
    }

    /* loaded from: classes.dex */
    public static class ResourceLogger {

        /* renamed from: a */
        public C1180dm f2035a = new C1180dm();

        public ResourceLogger() {
            C1178dl.m19543a();
        }

        public void logEvent(String str) {
            if (C1178dl.m19539c()) {
                C1180dm dmVar = this.f2035a;
                if (C1178dl.m19539c()) {
                    double nanoTime = System.nanoTime() - dmVar.f2726a;
                    Double.isNaN(nanoTime);
                    HashMap hashMap = new HashMap();
                    hashMap.put("fl.id", str);
                    hashMap.put("fl.resource.time", Long.toString((long) (nanoTime / 1000000.0d)));
                    Runtime runtime = Runtime.getRuntime();
                    long freeMemory = (runtime.totalMemory() - runtime.freeMemory()) - dmVar.f2727b;
                    if (freeMemory < 0) {
                        freeMemory = 0;
                    }
                    hashMap.put("fl.resource.runtime.memory", Long.toString(freeMemory));
                    Context a = C1038b.m19815a();
                    if (a != null) {
                        ActivityManager.MemoryInfo a2 = C1178dl.m19541a(a);
                        long j = (a2.totalMem - a2.availMem) - dmVar.f2728c;
                        if (j < 0) {
                            j = 0;
                        }
                        hashMap.put("fl.resource.system.memory", Long.toString(j));
                    }
                    C1150cy.m19597c("ResourceLogging", "Logging parameters: ".concat(String.valueOf(hashMap)));
                    FlurryAgent.logEvent("Flurry.ResourceLog", hashMap);
                }
            }
        }
    }

    public static void reportFullyDrawn() {
        if (!C1200dz.m19512a(16)) {
            C1150cy.m19601b("FlurryPerformance", String.format(Locale.getDefault(), "Device SDK Version older than %d", 16));
            return;
        }
        C1168di a = C1168di.m19558a();
        if (a.f2689a && !a.f2691c) {
            a.f2691c = true;
            a.m19556a(C1038b.m19815a(), "onReportFullyDrawn", "fl.fully.drawn.time", "fl.fully.drawn.runtime.memory", "fl.fully.drawn.system.memory");
            if (a.f2690b) {
                a.m19553b();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class HttpLogger {

        /* renamed from: a */
        public long f2034a = System.nanoTime();

        public HttpLogger() {
            C1178dl.m19543a();
        }

        public void logEvent(String str, Request request, Response response) {
            if (C1178dl.m19540b()) {
                double nanoTime = System.nanoTime() - this.f2034a;
                Double.isNaN(nanoTime);
                C1171dj.m19549a(str, request.url().toString(), response.code(), response.request().url().toString(), (long) (nanoTime / 1000000.0d));
            }
        }

        public void logEvent(String str, String str2, int i, String str3) {
            if (C1178dl.m19540b()) {
                double nanoTime = System.nanoTime() - this.f2034a;
                Double.isNaN(nanoTime);
                C1171dj.m19549a(str, str2, i, str3, (long) (nanoTime / 1000000.0d));
            }
        }
    }
}
