package cn.jiguang.net;

import android.text.TextUtils;
import com.p416ut.device.AidConstants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class HttpResponse {

    /* renamed from: a */
    private String f6243a;

    /* renamed from: b */
    private String f6244b;

    /* renamed from: c */
    private Map<String, Object> f6245c;

    /* renamed from: d */
    private int f6246d;

    /* renamed from: e */
    private long f6247e;

    /* renamed from: f */
    private boolean f6248f;

    /* renamed from: g */
    private boolean f6249g;

    /* renamed from: h */
    private int f6250h;

    public HttpResponse() {
        this.f6250h = -1;
        this.f6245c = new HashMap();
    }

    public HttpResponse(String str) {
        this.f6250h = -1;
        this.f6243a = str;
        this.f6246d = 0;
        this.f6248f = false;
        this.f6249g = false;
        this.f6245c = new HashMap();
    }

    /* renamed from: a */
    private int m19234a() {
        int indexOf;
        try {
            String str = (String) this.f6245c.get("cache-control");
            if (TextUtils.isEmpty(str) || (indexOf = str.indexOf("max-age=")) == -1) {
                return -1;
            }
            int indexOf2 = str.indexOf(",", indexOf);
            return Integer.parseInt(indexOf2 != -1 ? str.substring(indexOf + 8, indexOf2) : str.substring(indexOf + 8));
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    /* renamed from: b */
    private long m19233b() {
        int a = m19234a();
        if (a != -1) {
            return System.currentTimeMillis() + (a * AidConstants.EVENT_REQUEST_STARTED);
        }
        if (!TextUtils.isEmpty(getExpiresHeader())) {
            return HttpUtils.parseGmtTime(getExpiresHeader());
        }
        return -1L;
    }

    public long getExpiredTime() {
        if (this.f6249g) {
            return this.f6247e;
        }
        this.f6249g = true;
        long b = m19233b();
        this.f6247e = b;
        return b;
    }

    public String getExpiresHeader() {
        try {
            if (this.f6245c == null) {
                return null;
            }
            return (String) this.f6245c.get("expires");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getResponseBody() {
        return this.f6244b;
    }

    public int getResponseCode() {
        return this.f6250h;
    }

    public int getType() {
        return this.f6246d;
    }

    public String getUrl() {
        return this.f6243a;
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > this.f6247e;
    }

    public boolean isInCache() {
        return this.f6248f;
    }

    public void setExpiredTime(long j) {
        this.f6249g = true;
        this.f6247e = j;
    }

    public HttpResponse setInCache(boolean z) {
        this.f6248f = z;
        return this;
    }

    public void setResponseBody(String str) {
        this.f6244b = str;
    }

    public void setResponseCode(int i) {
        this.f6250h = i;
    }

    public void setResponseHeader(String str, String str2) {
        Map<String, Object> map = this.f6245c;
        if (map != null) {
            map.put(str, str2);
        }
    }

    public void setResponseHeaders(Map<String, Object> map) {
        this.f6245c = map;
    }

    public void setType(int i) {
        if (i >= 0) {
            this.f6246d = i;
            return;
        }
        throw new IllegalArgumentException("The type of HttpResponse cannot be smaller than 0.");
    }

    public void setUrl(String str) {
        this.f6243a = str;
    }

    public String toString() {
        return "HttpResponse{responseBody='" + this.f6244b + "', responseCode=" + this.f6250h + '}';
    }
}
