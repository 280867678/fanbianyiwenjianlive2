package com.amap.api.p215b.p216a;

import com.amap.api.maps.AMapException;

/* compiled from: AMapCoreException.java */
/* renamed from: com.amap.api.b.a.i */
/* loaded from: classes.dex */
public class C2343i extends Exception {

    /* renamed from: a */
    private String f11297a;

    /* renamed from: b */
    private String f11298b;

    /* renamed from: c */
    private String f11299c;

    /* renamed from: d */
    private String f11300d;

    /* renamed from: e */
    private int f11301e;

    public C2343i(String str) {
        super(str);
        this.f11297a = AMapException.ERROR_UNKNOWN;
        this.f11298b = "";
        this.f11299c = "1900";
        this.f11300d = "UnknownError";
        this.f11301e = -1;
        this.f11297a = str;
        m13240a(str);
    }

    public C2343i(String str, String str2) {
        this(str);
        this.f11298b = str2;
    }

    /* renamed from: a */
    public String m13242a() {
        return this.f11297a;
    }

    /* renamed from: b */
    public String m13239b() {
        return this.f11299c;
    }

    /* renamed from: c */
    public String m13238c() {
        return this.f11300d;
    }

    /* renamed from: d */
    public String m13237d() {
        return this.f11298b;
    }

    /* renamed from: a */
    public void m13241a(int i) {
        this.f11301e = i;
    }

    /* renamed from: a */
    private void m13240a(String str) {
        if (AMapException.ERROR_IO.equals(str)) {
            this.f11301e = 21;
            this.f11299c = "1902";
            this.f11300d = "IOException";
        } else if (AMapException.ERROR_SOCKET.equals(str)) {
            this.f11301e = 22;
        } else if (AMapException.ERROR_SOCKE_TIME_OUT.equals(str)) {
            this.f11301e = 23;
            this.f11299c = "1802";
            this.f11300d = "SocketTimeoutException";
        } else if (AMapException.ERROR_INVALID_PARAMETER.equals(str)) {
            this.f11301e = 24;
            this.f11299c = "1901";
            this.f11300d = "IllegalArgumentException";
        } else if (AMapException.ERROR_NULL_PARAMETER.equals(str)) {
            this.f11301e = 25;
            this.f11299c = "1903";
            this.f11300d = "NullPointException";
        } else if (AMapException.ERROR_URL.equals(str)) {
            this.f11301e = 26;
            this.f11299c = "1803";
            this.f11300d = "MalformedURLException";
        } else if (AMapException.ERROR_UNKNOW_HOST.equals(str)) {
            this.f11301e = 27;
            this.f11299c = "1804";
            this.f11300d = "UnknownHostException";
        } else if (AMapException.ERROR_UNKNOW_SERVICE.equals(str)) {
            this.f11301e = 28;
            this.f11299c = "1805";
            this.f11300d = "CannotConnectToHostException";
        } else if (AMapException.ERROR_PROTOCOL.equals(str)) {
            this.f11301e = 29;
            this.f11299c = "1801";
            this.f11300d = "ProtocolException";
        } else if (AMapException.ERROR_CONNECTION.equals(str)) {
            this.f11301e = 30;
            this.f11299c = "1806";
            this.f11300d = "ConnectionException";
        } else if (AMapException.ERROR_UNKNOWN.equals(str)) {
            this.f11301e = 31;
        } else if (AMapException.ERROR_FAILURE_AUTH.equals(str)) {
            this.f11301e = 32;
        } else if ("requeust is null".equals(str)) {
            this.f11301e = 1;
        } else if ("request url is empty".equals(str)) {
            this.f11301e = 2;
        } else if ("response is null".equals(str)) {
            this.f11301e = 3;
        } else if ("thread pool has exception".equals(str)) {
            this.f11301e = 4;
        } else if ("sdk name is invalid".equals(str)) {
            this.f11301e = 5;
        } else if ("sdk info is null".equals(str)) {
            this.f11301e = 6;
        } else if ("sdk packages is null".equals(str)) {
            this.f11301e = 7;
        } else if ("线程池为空".equals(str)) {
            this.f11301e = 8;
        } else if ("获取对象错误".equals(str)) {
            this.f11301e = 101;
        } else {
            this.f11301e = -1;
        }
    }
}
