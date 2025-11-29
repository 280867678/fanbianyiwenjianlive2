package cn.jiguang.net;

import android.text.TextUtils;
import com.tencent.qcloud.core.http.HttpConstants;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;

/* loaded from: classes.dex */
public class HttpRequest {

    /* renamed from: a */
    private String f6228a;

    /* renamed from: d */
    private Map<String, String> f6231d;

    /* renamed from: f */
    private Object f6233f;

    /* renamed from: g */
    private boolean f6234g;

    /* renamed from: h */
    private boolean f6235h;

    /* renamed from: i */
    private boolean f6236i;

    /* renamed from: m */
    private SSLTrustManager f6240m;

    /* renamed from: n */
    private boolean f6241n;

    /* renamed from: o */
    private HostnameVerifier f6242o;

    /* renamed from: j */
    private boolean f6237j = true;

    /* renamed from: k */
    private boolean f6238k = false;

    /* renamed from: l */
    private boolean f6239l = false;

    /* renamed from: b */
    private int f6229b = -1;

    /* renamed from: c */
    private int f6230c = -1;

    /* renamed from: e */
    private Map<String, String> f6232e = new HashMap();

    public HttpRequest(String str) {
        this.f6228a = str;
    }

    public HttpRequest(String str, Map<String, String> map) {
        this.f6228a = str;
        this.f6231d = map;
    }

    public Object getBody() {
        return this.f6233f;
    }

    public int getConnectTimeout() {
        return this.f6229b;
    }

    public HostnameVerifier getHostnameVerifier() {
        return this.f6242o;
    }

    public byte[] getParas() {
        Object obj = this.f6233f;
        if (obj != null) {
            if (obj instanceof String) {
                if (!TextUtils.isEmpty((CharSequence) obj)) {
                    return ((String) this.f6233f).getBytes();
                }
            } else if (obj instanceof byte[]) {
                return (byte[]) obj;
            }
        }
        String joinParasWithEncodedValue = HttpUtils.joinParasWithEncodedValue(this.f6231d);
        if (!TextUtils.isEmpty(joinParasWithEncodedValue)) {
            return joinParasWithEncodedValue.getBytes();
        }
        return null;
    }

    public Map<String, String> getParasMap() {
        return this.f6231d;
    }

    public int getReadTimeout() {
        return this.f6230c;
    }

    public Map<String, String> getRequestProperties() {
        return this.f6232e;
    }

    public String getRequestProperty(String str) {
        return this.f6232e.get(str);
    }

    public SSLTrustManager getSslTrustManager() {
        return this.f6240m;
    }

    public String getUrl() {
        return this.f6228a;
    }

    public boolean isDoInPut() {
        return this.f6235h;
    }

    public boolean isDoOutPut() {
        return this.f6234g;
    }

    public boolean isHaveRspData() {
        return this.f6237j;
    }

    public boolean isNeedErrorInput() {
        return this.f6239l;
    }

    public boolean isNeedRetryIfHttpsFailed() {
        return this.f6241n;
    }

    public boolean isRspDatazip() {
        return this.f6238k;
    }

    public boolean isUseCaches() {
        return this.f6236i;
    }

    public void setBody(Object obj) {
        this.f6233f = obj;
    }

    public void setConnectTimeout(int i) {
        if (i >= 0) {
            this.f6229b = i;
            return;
        }
        throw new IllegalArgumentException("timeout can not be negative");
    }

    public void setDoInPut(boolean z) {
        this.f6235h = z;
    }

    public void setDoOutPut(boolean z) {
        this.f6234g = z;
    }

    public void setHaveRspData(boolean z) {
        this.f6237j = z;
    }

    public void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        this.f6242o = hostnameVerifier;
    }

    public void setNeedErrorInput(boolean z) {
        this.f6239l = z;
    }

    public void setNeedRetryIfHttpsFailed(boolean z) {
        this.f6241n = z;
    }

    public void setParasMap(Map<String, String> map) {
        this.f6231d = map;
    }

    public void setReadTimeout(int i) {
        if (i >= 0) {
            this.f6230c = i;
            return;
        }
        throw new IllegalArgumentException("timeout can not be negative");
    }

    public void setRequestProperties(Map<String, String> map) {
        this.f6232e = map;
    }

    public void setRequestProperty(String str, String str2) {
        this.f6232e.put(str, str2);
    }

    public void setRspDatazip(boolean z) {
        this.f6238k = z;
    }

    public void setSslTrustManager(SSLTrustManager sSLTrustManager) {
        this.f6240m = sSLTrustManager;
    }

    public void setUrl(String str) {
        this.f6228a = str;
    }

    public void setUseCaches(boolean z) {
        this.f6236i = z;
    }

    public void setUserAgent(String str) {
        this.f6232e.put(HttpConstants.Header.USER_AGENT, str);
    }
}
