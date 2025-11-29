package com.amap.api.p213a.p214a;

import com.amap.api.maps.AMapException;

/* renamed from: com.amap.api.a.a.fy */
/* loaded from: classes.dex */
public class AMapCoreException extends Exception {

    /* renamed from: a */
    private String f9792a;

    /* renamed from: b */
    private String f9793b;

    /* renamed from: c */
    private String f9794c;

    /* renamed from: d */
    private String f9795d;

    /* renamed from: e */
    private int f9796e;

    public AMapCoreException(String str) {
        super(str);
        this.f9792a = AMapException.ERROR_UNKNOWN;
        this.f9793b = "";
        this.f9794c = "1900";
        this.f9795d = "UnknownError";
        this.f9796e = -1;
        this.f9792a = str;
        m15066a(str);
    }

    public AMapCoreException(String str, String str2) {
        this(str);
        this.f9793b = str2;
    }

    /* renamed from: a */
    public String m15068a() {
        return this.f9792a;
    }

    /* renamed from: b */
    public String m15065b() {
        return this.f9794c;
    }

    /* renamed from: c */
    public String m15064c() {
        return this.f9795d;
    }

    /* renamed from: d */
    public String m15063d() {
        return this.f9793b;
    }

    /* renamed from: a */
    public void m15067a(int i) {
        this.f9796e = i;
    }

    /* renamed from: a */
    private void m15066a(String str) {
        if (AMapException.ERROR_IO.equals(str)) {
            this.f9796e = 21;
            this.f9794c = "1902";
            this.f9795d = "IOException";
        } else if (AMapException.ERROR_SOCKET.equals(str)) {
            this.f9796e = 22;
        } else if (AMapException.ERROR_SOCKE_TIME_OUT.equals(str)) {
            this.f9796e = 23;
            this.f9794c = "1802";
            this.f9795d = "SocketTimeoutException";
        } else if (AMapException.ERROR_INVALID_PARAMETER.equals(str)) {
            this.f9796e = 24;
            this.f9794c = "1901";
            this.f9795d = "IllegalArgumentException";
        } else if (AMapException.ERROR_NULL_PARAMETER.equals(str)) {
            this.f9796e = 25;
            this.f9794c = "1903";
            this.f9795d = "NullPointException";
        } else if (AMapException.ERROR_URL.equals(str)) {
            this.f9796e = 26;
            this.f9794c = "1803";
            this.f9795d = "MalformedURLException";
        } else if (AMapException.ERROR_UNKNOW_HOST.equals(str)) {
            this.f9796e = 27;
            this.f9794c = "1804";
            this.f9795d = "UnknownHostException";
        } else if (AMapException.ERROR_UNKNOW_SERVICE.equals(str)) {
            this.f9796e = 28;
            this.f9794c = "1805";
            this.f9795d = "CannotConnectToHostException";
        } else if (AMapException.ERROR_PROTOCOL.equals(str)) {
            this.f9796e = 29;
            this.f9794c = "1801";
            this.f9795d = "ProtocolException";
        } else if (AMapException.ERROR_CONNECTION.equals(str)) {
            this.f9796e = 30;
            this.f9794c = "1806";
            this.f9795d = "ConnectionException";
        } else if (AMapException.ERROR_UNKNOWN.equals(str)) {
            this.f9796e = 31;
        } else if (AMapException.ERROR_FAILURE_AUTH.equals(str)) {
            this.f9796e = 32;
        } else if ("requeust is null".equals(str)) {
            this.f9796e = 1;
        } else if ("request url is empty".equals(str)) {
            this.f9796e = 2;
        } else if ("response is null".equals(str)) {
            this.f9796e = 3;
        } else if ("thread pool has exception".equals(str)) {
            this.f9796e = 4;
        } else if ("sdk name is invalid".equals(str)) {
            this.f9796e = 5;
        } else if ("sdk info is null".equals(str)) {
            this.f9796e = 6;
        } else if ("sdk packages is null".equals(str)) {
            this.f9796e = 7;
        } else if ("线程池为空".equals(str)) {
            this.f9796e = 8;
        } else if ("获取对象错误".equals(str)) {
            this.f9796e = 101;
        } else {
            this.f9796e = -1;
        }
    }
}
