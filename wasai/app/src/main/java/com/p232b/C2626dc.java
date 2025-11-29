package com.p232b;

import com.amap.api.maps.AMapException;

/* compiled from: AMapCoreException.java */
/* renamed from: com.b.dc */
/* loaded from: classes.dex */
public final class C2626dc extends Exception {

    /* renamed from: a */
    private String f13103a;

    /* renamed from: b */
    private String f13104b;

    /* renamed from: c */
    private String f13105c;

    /* renamed from: d */
    private String f13106d;

    /* renamed from: e */
    private int f13107e;

    public C2626dc(String str) {
        super(str);
        this.f13103a = AMapException.ERROR_UNKNOWN;
        this.f13104b = "";
        this.f13105c = "1900";
        this.f13106d = "UnknownError";
        this.f13107e = -1;
        this.f13103a = str;
        if (AMapException.ERROR_IO.equals(str)) {
            this.f13107e = 21;
            this.f13105c = "1902";
            this.f13106d = "IOException";
        } else if (AMapException.ERROR_SOCKET.equals(str)) {
            this.f13107e = 22;
        } else if (AMapException.ERROR_SOCKE_TIME_OUT.equals(str)) {
            this.f13107e = 23;
            this.f13105c = "1802";
            this.f13106d = "SocketTimeoutException";
        } else if (AMapException.ERROR_INVALID_PARAMETER.equals(str)) {
            this.f13107e = 24;
            this.f13105c = "1901";
            this.f13106d = "IllegalArgumentException";
        } else if (AMapException.ERROR_NULL_PARAMETER.equals(str)) {
            this.f13107e = 25;
            this.f13105c = "1903";
            this.f13106d = "NullPointException";
        } else if (AMapException.ERROR_URL.equals(str)) {
            this.f13107e = 26;
            this.f13105c = "1803";
            this.f13106d = "MalformedURLException";
        } else if (AMapException.ERROR_UNKNOW_HOST.equals(str)) {
            this.f13107e = 27;
            this.f13105c = "1804";
            this.f13106d = "UnknownHostException";
        } else if (AMapException.ERROR_UNKNOW_SERVICE.equals(str)) {
            this.f13107e = 28;
            this.f13105c = "1805";
            this.f13106d = "CannotConnectToHostException";
        } else if (AMapException.ERROR_PROTOCOL.equals(str)) {
            this.f13107e = 29;
            this.f13105c = "1801";
            this.f13106d = "ProtocolException";
        } else if (AMapException.ERROR_CONNECTION.equals(str)) {
            this.f13107e = 30;
            this.f13105c = "1806";
            this.f13106d = "ConnectionException";
        } else if (AMapException.ERROR_UNKNOWN.equals(str)) {
            this.f13107e = 31;
        } else if (AMapException.ERROR_FAILURE_AUTH.equals(str)) {
            this.f13107e = 32;
        } else if ("requeust is null".equals(str)) {
            this.f13107e = 1;
        } else if ("request url is empty".equals(str)) {
            this.f13107e = 2;
        } else if ("response is null".equals(str)) {
            this.f13107e = 3;
        } else if ("thread pool has exception".equals(str)) {
            this.f13107e = 4;
        } else if ("sdk name is invalid".equals(str)) {
            this.f13107e = 5;
        } else if ("sdk info is null".equals(str)) {
            this.f13107e = 6;
        } else if ("sdk packages is null".equals(str)) {
            this.f13107e = 7;
        } else if ("线程池为空".equals(str)) {
            this.f13107e = 8;
        } else if ("获取对象错误".equals(str)) {
            this.f13107e = 101;
        } else {
            this.f13107e = -1;
        }
    }

    public C2626dc(String str, String str2) {
        this(str);
        this.f13104b = str2;
    }

    /* renamed from: a */
    public final String m11867a() {
        return this.f13103a;
    }

    /* renamed from: a */
    public final void m11866a(int i) {
        this.f13107e = i;
    }

    /* renamed from: b */
    public final String m11865b() {
        return this.f13105c;
    }

    /* renamed from: c */
    public final String m11864c() {
        return this.f13106d;
    }

    /* renamed from: d */
    public final String m11863d() {
        return this.f13104b;
    }

    /* renamed from: e */
    public final int m11862e() {
        return this.f13107e;
    }
}
