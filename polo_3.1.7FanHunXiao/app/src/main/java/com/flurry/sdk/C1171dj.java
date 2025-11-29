package com.flurry.sdk;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.flurry.android.FlurryAgent;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

/* renamed from: com.flurry.sdk.dj */
/* loaded from: classes.dex */
public final class C1171dj {

    /* renamed from: com.flurry.sdk.dj$a */
    /* loaded from: classes.dex */
    public static class C1172a extends EventListener {

        /* renamed from: a */
        public static final AtomicLong f2700a = new AtomicLong(1);

        /* renamed from: c */
        public String f2702c;

        /* renamed from: f */
        public long f2705f;

        /* renamed from: g */
        public long f2706g;

        /* renamed from: h */
        public long f2707h;

        /* renamed from: b */
        public long f2701b = f2700a.getAndIncrement();

        /* renamed from: e */
        public long f2704e = System.nanoTime();

        /* renamed from: i */
        public boolean f2708i = false;

        /* renamed from: d */
        public Map<String, String> f2703d = new HashMap();

        /* renamed from: com.flurry.sdk.dj$a$a */
        /* loaded from: classes.dex */
        public static class C1173a implements EventListener.Factory {

            /* renamed from: a */
            public String f2709a;

            public C1173a(String str) {
                C1178dl.m19543a();
                this.f2709a = str;
            }

            public void setId(String str) {
                this.f2709a = str;
            }

            @Override // okhttp3.EventListener.Factory
            public C1172a create(Call call) {
                return new C1172a(this.f2709a);
            }
        }

        public C1172a(String str) {
            C1178dl.m19543a();
            this.f2702c = str;
        }

        /* renamed from: a */
        private void m19548a() {
            if (C1178dl.m19540b()) {
                double nanoTime = System.nanoTime() - this.f2704e;
                Double.isNaN(nanoTime);
                this.f2703d.put("fl.total.time", Long.toString((long) (nanoTime / 1000000.0d)));
                C1150cy.m19597c("HttpLogging", "Logging parameters: " + this.f2703d);
                FlurryAgent.logEvent("Flurry.HTTPRequestTime", this.f2703d);
            }
        }

        /* renamed from: b */
        private boolean m19547b() {
            try {
                int parseInt = Integer.parseInt(this.f2703d.get("fl.response.code"));
                return parseInt >= 300 && parseInt < 400;
            } catch (NumberFormatException unused) {
                return false;
            }
        }

        @Override // okhttp3.EventListener
        public void callEnd(Call call) {
            if (!m19547b()) {
                m19548a();
            }
        }

        @Override // okhttp3.EventListener
        public void callFailed(Call call, IOException iOException) {
            if ((!this.f2703d.containsKey("fl.response.code") || m19547b()) && "timeout".equals(iOException.getMessage())) {
                this.f2703d.put("fl.response.code", Integer.toString(TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH));
            }
            m19548a();
        }

        @Override // okhttp3.EventListener
        public void callStart(Call call) {
            this.f2703d.clear();
            this.f2703d.put("fl.id", this.f2702c);
            this.f2704e = System.nanoTime();
            Request request = call.request();
            if (request != null) {
                this.f2703d.put("fl.request.url", request.url().toString());
            }
        }

        @Override // okhttp3.EventListener
        public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable Protocol protocol) {
            double nanoTime = System.nanoTime() - this.f2706g;
            Double.isNaN(nanoTime);
            this.f2703d.put("fl.connect.time", Long.toString((long) (nanoTime / 1000000.0d)));
        }

        @Override // okhttp3.EventListener
        public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
            this.f2706g = System.nanoTime();
        }

        @Override // okhttp3.EventListener
        public void dnsEnd(Call call, String str, List<InetAddress> list) {
            double nanoTime = System.nanoTime() - this.f2705f;
            Double.isNaN(nanoTime);
            this.f2703d.put("fl.dns.time", Long.toString((long) (nanoTime / 1000000.0d)));
        }

        @Override // okhttp3.EventListener
        public void dnsStart(Call call, String str) {
            this.f2705f = System.nanoTime();
        }

        @Override // okhttp3.EventListener
        public void requestBodyEnd(Call call, long j) {
            this.f2707h = System.nanoTime();
        }

        @Override // okhttp3.EventListener
        public void requestBodyStart(Call call) {
        }

        @Override // okhttp3.EventListener
        public void requestHeadersEnd(Call call, Request request) {
            if (!this.f2708i) {
                this.f2708i = true;
                this.f2703d.put("fl.request.url", request.url().toString());
            }
            this.f2707h = System.nanoTime();
        }

        @Override // okhttp3.EventListener
        public void requestHeadersStart(Call call) {
        }

        @Override // okhttp3.EventListener
        public void responseBodyEnd(Call call, long j) {
            if (m19547b()) {
                double nanoTime = System.nanoTime() - this.f2704e;
                Double.isNaN(nanoTime);
                this.f2703d.put("fl.redirect.time", Long.toString((long) (nanoTime / 1000000.0d)));
            }
            double nanoTime2 = System.nanoTime() - this.f2707h;
            Double.isNaN(nanoTime2);
            this.f2703d.put("fl.transfer.time", Long.toString((long) (nanoTime2 / 1000000.0d)));
        }

        @Override // okhttp3.EventListener
        public void responseBodyStart(Call call) {
        }

        @Override // okhttp3.EventListener
        public void responseHeadersEnd(Call call, Response response) {
            int code = response.code();
            String httpUrl = response.request().url().toString();
            this.f2703d.put("fl.response.code", Integer.toString(code));
            this.f2703d.put("fl.response.url", httpUrl);
            double nanoTime = System.nanoTime() - this.f2707h;
            Double.isNaN(nanoTime);
            this.f2703d.put("fl.response.time", Long.toString((long) (nanoTime / 1000000.0d)));
        }

        @Override // okhttp3.EventListener
        public void responseHeadersStart(Call call) {
        }

        public void setId(String str) {
            this.f2702c = str;
        }
    }

    /* renamed from: com.flurry.sdk.dj$b */
    /* loaded from: classes.dex */
    public static class C1174b implements Interceptor {

        /* renamed from: a */
        public String f2710a;

        public C1174b(String str) {
            C1178dl.m19543a();
            this.f2710a = str;
        }

        @Override // okhttp3.Interceptor
        @NonNull
        public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
            Request request = chain.request();
            long nanoTime = System.nanoTime();
            String httpUrl = request.url().toString();
            C1150cy.m19609a(3, "HttpLogging", "Sending request for ".concat(String.valueOf(httpUrl)));
            Response proceed = chain.proceed(request);
            double nanoTime2 = System.nanoTime() - nanoTime;
            Double.isNaN(nanoTime2);
            long j = (long) (nanoTime2 / 1000000.0d);
            int code = proceed.code();
            String httpUrl2 = proceed.request().url().toString();
            C1150cy.m19609a(3, "HttpLogging", "Received response " + code + " for " + httpUrl2 + " in " + j + " ms");
            C1171dj.m19549a(this.f2710a, httpUrl, code, httpUrl2, j);
            return proceed;
        }

        public void setId(String str) {
            this.f2710a = str;
        }
    }

    /* renamed from: a */
    public static void m19549a(String str, String str2, int i, String str3, long j) {
        if (C1178dl.m19540b()) {
            HashMap hashMap = new HashMap();
            hashMap.put("fl.id", str);
            hashMap.put("fl.request.url", str2);
            hashMap.put("fl.response.code", Integer.toString(i));
            hashMap.put("fl.response.url", str3);
            hashMap.put("fl.total.time", Long.toString(j));
            C1150cy.m19597c("HttpLogging", "Logging parameters: ".concat(String.valueOf(hashMap)));
            FlurryAgent.logEvent("Flurry.HTTPRequestTime", hashMap);
        }
    }
}
