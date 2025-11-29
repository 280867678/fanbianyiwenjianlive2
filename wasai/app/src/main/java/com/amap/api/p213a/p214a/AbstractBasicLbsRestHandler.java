package com.amap.api.p213a.p214a;

import android.content.Context;
import com.tencent.qcloud.core.http.HttpConstants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: com.amap.api.a.a.fs */
/* loaded from: classes.dex */
public abstract class AbstractBasicLbsRestHandler<T, V> extends AbstractBasicHandler<T, V> {
    @Override // com.amap.api.p213a.p214a.AbstractBasicHandler
    /* renamed from: d */
    protected V mo15105d() {
        return null;
    }

    /* renamed from: e */
    protected abstract String mo15100e();

    @Override // com.amap.api.p213a.p214a.AbstractAMapRequest, com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getParams() {
        return null;
    }

    public AbstractBasicLbsRestHandler(Context context, T t) {
        super(context, t);
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public byte[] getEntityBytes() {
        try {
            return mo15100e().getBytes("utf-8");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.p213a.p214a.AbstractAMapRequest, com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getRequestHead() {
        HashMap hashMap = new HashMap(16);
        hashMap.put(HttpConstants.Header.CONTENT_TYPE, " application/json");
        hashMap.put("Accept-Encoding", "gzip");
        hashMap.put(HttpConstants.Header.USER_AGENT, "AMAP SDK Android Trace 6.5.0");
        hashMap.put("x-INFO", ClientInfo.m15018b(this.f9740f));
        hashMap.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", "6.5.0", "trace"));
        hashMap.put("logversion", "2.1");
        return hashMap;
    }
}
