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

/* loaded from: classes.dex */
public final class dj {

    /* loaded from: classes.dex */
    public static class a extends EventListener {

        /* renamed from: a  reason: collision with root package name */
        public static final AtomicLong f1901a = new AtomicLong(1);

        /* renamed from: c  reason: collision with root package name */
        public String f1903c;

        /* renamed from: f  reason: collision with root package name */
        public long f1906f;

        /* renamed from: g  reason: collision with root package name */
        public long f1907g;

        /* renamed from: h  reason: collision with root package name */
        public long f1908h;

        /* renamed from: b  reason: collision with root package name */
        public long f1902b = f1901a.getAndIncrement();

        /* renamed from: e  reason: collision with root package name */
        public long f1905e = System.nanoTime();

        /* renamed from: i  reason: collision with root package name */
        public boolean f1909i = false;

        /* renamed from: d  reason: collision with root package name */
        public Map<String, String> f1904d = new HashMap();

        /* renamed from: com.flurry.sdk.dj$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0019a implements EventListener.Factory {

            /* renamed from: a  reason: collision with root package name */
            public String f1910a;

            public C0019a(String str) {
                dl.a();
                this.f1910a = str;
            }

            public void setId(String str) {
                this.f1910a = str;
            }

            @Override // okhttp3.EventListener.Factory
            public a create(Call call) {
                return new a(this.f1910a);
            }
        }

        public a(String str) {
            dl.a();
            this.f1903c = str;
        }

        private void a() {
            if (dl.b()) {
                double nanoTime = System.nanoTime() - this.f1905e;
                Double.isNaN(nanoTime);
                this.f1904d.put("fl.total.time", Long.toString((long) (nanoTime / 1000000.0d)));
                cy.c("HttpLogging", "Logging parameters: " + this.f1904d);
                FlurryAgent.logEvent("Flurry.HTTPRequestTime", this.f1904d);
            }
        }

        private boolean b() {
            try {
                int parseInt = Integer.parseInt(this.f1904d.get("fl.response.code"));
                return parseInt >= 300 && parseInt < 400;
            } catch (NumberFormatException unused) {
                return false;
            }
        }

        @Override // okhttp3.EventListener
        public void callEnd(Call call) {
            if (!b()) {
                a();
            }
        }

        @Override // okhttp3.EventListener
        public void callFailed(Call call, IOException iOException) {
            if ((!this.f1904d.containsKey("fl.response.code") || b()) && "timeout".equals(iOException.getMessage())) {
                this.f1904d.put("fl.response.code", Integer.toString(TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH));
            }
            a();
        }

        @Override // okhttp3.EventListener
        public void callStart(Call call) {
            this.f1904d.clear();
            this.f1904d.put("fl.id", this.f1903c);
            this.f1905e = System.nanoTime();
            Request request = call.request();
            if (request != null) {
                this.f1904d.put("fl.request.url", request.url().toString());
            }
        }

        @Override // okhttp3.EventListener
        public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable Protocol protocol) {
            double nanoTime = System.nanoTime() - this.f1907g;
            Double.isNaN(nanoTime);
            this.f1904d.put("fl.connect.time", Long.toString((long) (nanoTime / 1000000.0d)));
        }

        @Override // okhttp3.EventListener
        public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
            this.f1907g = System.nanoTime();
        }

        @Override // okhttp3.EventListener
        public void dnsEnd(Call call, String str, List<InetAddress> list) {
            double nanoTime = System.nanoTime() - this.f1906f;
            Double.isNaN(nanoTime);
            this.f1904d.put("fl.dns.time", Long.toString((long) (nanoTime / 1000000.0d)));
        }

        @Override // okhttp3.EventListener
        public void dnsStart(Call call, String str) {
            this.f1906f = System.nanoTime();
        }

        @Override // okhttp3.EventListener
        public void requestBodyEnd(Call call, long j) {
            this.f1908h = System.nanoTime();
        }

        @Override // okhttp3.EventListener
        public void requestBodyStart(Call call) {
        }

        @Override // okhttp3.EventListener
        public void requestHeadersEnd(Call call, Request request) {
            if (!this.f1909i) {
                this.f1909i = true;
                this.f1904d.put("fl.request.url", request.url().toString());
            }
            this.f1908h = System.nanoTime();
        }

        @Override // okhttp3.EventListener
        public void requestHeadersStart(Call call) {
        }

        @Override // okhttp3.EventListener
        public void responseBodyEnd(Call call, long j) {
            if (b()) {
                double nanoTime = System.nanoTime() - this.f1905e;
                Double.isNaN(nanoTime);
                this.f1904d.put("fl.redirect.time", Long.toString((long) (nanoTime / 1000000.0d)));
            }
            double nanoTime2 = System.nanoTime() - this.f1908h;
            Double.isNaN(nanoTime2);
            this.f1904d.put("fl.transfer.time", Long.toString((long) (nanoTime2 / 1000000.0d)));
        }

        @Override // okhttp3.EventListener
        public void responseBodyStart(Call call) {
        }

        @Override // okhttp3.EventListener
        public void responseHeadersEnd(Call call, Response response) {
            int code = response.code();
            String httpUrl = response.request().url().toString();
            this.f1904d.put("fl.response.code", Integer.toString(code));
            this.f1904d.put("fl.response.url", httpUrl);
            double nanoTime = System.nanoTime() - this.f1908h;
            Double.isNaN(nanoTime);
            this.f1904d.put("fl.response.time", Long.toString((long) (nanoTime / 1000000.0d)));
        }

        @Override // okhttp3.EventListener
        public void responseHeadersStart(Call call) {
        }

        public void setId(String str) {
            this.f1903c = str;
        }
    }

    /* loaded from: classes.dex */
    public static class b implements Interceptor {

        /* renamed from: a  reason: collision with root package name */
        public String f1911a;

        public b(String str) {
            dl.a();
            this.f1911a = str;
        }

        @Override // okhttp3.Interceptor
        @NonNull
        public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
            Request request = chain.request();
            long nanoTime = System.nanoTime();
            String httpUrl = request.url().toString();
            cy.a(3, "HttpLogging", "Sending request for ".concat(String.valueOf(httpUrl)));
            Response proceed = chain.proceed(request);
            double nanoTime2 = System.nanoTime() - nanoTime;
            Double.isNaN(nanoTime2);
            long j = (long) (nanoTime2 / 1000000.0d);
            int code = proceed.code();
            String httpUrl2 = proceed.request().url().toString();
            cy.a(3, "HttpLogging", "Received response " + code + " for " + httpUrl2 + " in " + j + " ms");
            dj.a(this.f1911a, httpUrl, code, httpUrl2, j);
            return proceed;
        }

        public void setId(String str) {
            this.f1911a = str;
        }
    }

    public static void a(String str, String str2, int i2, String str3, long j) {
        if (dl.b()) {
            HashMap hashMap = new HashMap();
            hashMap.put("fl.id", str);
            hashMap.put("fl.request.url", str2);
            hashMap.put("fl.response.code", Integer.toString(i2));
            hashMap.put("fl.response.url", str3);
            hashMap.put("fl.total.time", Long.toString(j));
            cy.c("HttpLogging", "Logging parameters: ".concat(String.valueOf(hashMap)));
            FlurryAgent.logEvent("Flurry.HTTPRequestTime", hashMap);
        }
    }
}
