package com.success.wtsecret.network;

import com.success.wtsecret.network.WTHttpRequest;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.success.wtsecret.network.a */
/* loaded from: classes5.dex */
public class C12026a {

    /* renamed from: a */
    private ExecutorService f40853a;

    public C12026a(int i) {
        if (i < 1) {
            this.f40853a = Executors.newSingleThreadExecutor();
        }
        this.f40853a = Executors.newFixedThreadPool(i);
    }

    /* renamed from: a */
    public Object m31611a(final String str, final String str2, final String str3) {
        try {
            try {
                Object obj = this.f40853a.submit(new Callable() { // from class: com.success.wtsecret.network.-$$Lambda$a$zSesUTHNDv8eqTn1eRyoljBQyhc
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Object b;
                        b = C12026a.m31609b(str, str2, str3);
                        return b;
                    }
                }).get();
                this.f40853a.shutdown();
                if (!this.f40853a.isShutdown()) {
                    this.f40853a.shutdown();
                }
                return obj;
            } catch (Exception e) {
                e.printStackTrace();
                if (this.f40853a.isShutdown()) {
                    return null;
                }
                this.f40853a.shutdown();
                return null;
            }
        } catch (Throwable th) {
            if (!this.f40853a.isShutdown()) {
                this.f40853a.shutdown();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ Object m31609b(String str, String str2, String str3) throws Exception {
        try {
            return WTHttpRequest.m31764a((CharSequence) str, str2, str3).m31653o();
        } catch (WTHttpRequest.HttpRequestException e) {
            return e;
        }
    }

    /* renamed from: a */
    public String m31610a(final String str, final Map<String, Object> map) {
        try {
            try {
                String str2 = (String) this.f40853a.submit(new Callable() { // from class: com.success.wtsecret.network.-$$Lambda$a$cNJR93PbqPqkwV7f2khyrcK8HNw
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String b;
                        b = C12026a.m31608b(str, map);
                        return b;
                    }
                }).get();
                this.f40853a.shutdown();
                if (!this.f40853a.isShutdown()) {
                    this.f40853a.shutdown();
                }
                return str2;
            } catch (Exception e) {
                e.printStackTrace();
                if (this.f40853a.isShutdown()) {
                    return null;
                }
                this.f40853a.shutdown();
                return null;
            }
        } catch (Throwable th) {
            if (!this.f40853a.isShutdown()) {
                this.f40853a.shutdown();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ String m31608b(String str, Map map) throws Exception {
        String o = WTHttpRequest.m31762a((CharSequence) str, (Map<?, ?>) map, true).m31653o();
        return o == null ? "{\"message\" :\"网络错误\"}" : o;
    }
}
