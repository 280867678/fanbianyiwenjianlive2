package com.amap.api.p213a.p214a;

import android.text.TextUtils;
import java.net.Proxy;
import java.util.Map;

/* compiled from: Request.java */
/* renamed from: com.amap.api.a.a.ja */
/* loaded from: classes.dex */
public abstract class AbstractC2158ja {

    /* renamed from: a */
    int f10311a = 20000;

    /* renamed from: b */
    int f10312b = 20000;

    /* renamed from: c */
    Proxy f10313c = null;

    public byte[] getEntityBytes() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getIPDNSName() {
        return "";
    }

    public abstract Map<String, String> getParams();

    public abstract Map<String, String> getRequestHead();

    public abstract String getURL();

    public boolean isIgnoreGZip() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String m14384b() {
        byte[] entityBytes = getEntityBytes();
        if (entityBytes == null || entityBytes.length == 0) {
            return getURL();
        }
        Map<String, String> params = getParams();
        if (params == null) {
            return getURL();
        }
        String a = HttpUrlUtil.m14407a(params);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getURL());
        stringBuffer.append("?");
        stringBuffer.append(a);
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isIPRequest() {
        return !TextUtils.isEmpty(getIPDNSName());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public byte[] m14383c() {
        byte[] entityBytes = getEntityBytes();
        if (entityBytes != null && entityBytes.length != 0) {
            return entityBytes;
        }
        String a = HttpUrlUtil.m14407a(getParams());
        return !TextUtils.isEmpty(a) ? C2109gm.m14882a(a) : entityBytes;
    }

    public final void setConnectionTimeout(int i) {
        this.f10311a = i;
    }

    public final void setSoTimeout(int i) {
        this.f10312b = i;
    }

    public final void setProxy(Proxy proxy) {
        this.f10313c = proxy;
    }
}
