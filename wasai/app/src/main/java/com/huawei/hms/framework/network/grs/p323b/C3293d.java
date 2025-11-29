package com.huawei.hms.framework.network.grs.p323b;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.imsdk.BaseConstants;
import com.tencent.qcloud.core.http.HttpConstants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;

/* renamed from: com.huawei.hms.framework.network.grs.b.d */
/* loaded from: classes.dex */
public class C3293d {

    /* renamed from: a */
    private static final String f15703a = "d";

    /* renamed from: b */
    private Map<String, List<String>> f15704b;

    /* renamed from: c */
    private byte[] f15705c;

    /* renamed from: d */
    private int f15706d;

    /* renamed from: e */
    private long f15707e;

    /* renamed from: f */
    private long f15708f;

    /* renamed from: g */
    private long f15709g;

    /* renamed from: h */
    private String f15710h;

    /* renamed from: i */
    private int f15711i;

    /* renamed from: j */
    private int f15712j;

    /* renamed from: k */
    private String f15713k;

    /* renamed from: l */
    private String f15714l;

    /* renamed from: m */
    private String f15715m;

    /* renamed from: n */
    private long f15716n;

    /* renamed from: o */
    private Exception f15717o;

    /* renamed from: p */
    private String f15718p;

    /* renamed from: q */
    private int f15719q;

    public C3293d(int i, Map<String, List<String>> map, byte[] bArr, long j) {
        this.f15706d = 0;
        this.f15711i = 2;
        this.f15712j = BaseConstants.ERR_SDK_FRIENDSHIP_INVALID_PROFILE_KEY;
        this.f15713k = "";
        this.f15714l = "";
        this.f15715m = "";
        this.f15716n = 0L;
        this.f15706d = i;
        this.f15704b = map;
        this.f15705c = bArr;
        this.f15707e = j;
        m8862n();
    }

    public C3293d(Exception exc, long j) {
        this.f15706d = 0;
        this.f15711i = 2;
        this.f15712j = BaseConstants.ERR_SDK_FRIENDSHIP_INVALID_PROFILE_KEY;
        this.f15713k = "";
        this.f15714l = "";
        this.f15715m = "";
        this.f15716n = 0L;
        this.f15717o = exc;
        this.f15707e = j;
    }

    /* renamed from: a */
    private void m8884a(Map<String, String> map) {
        long j;
        NumberFormatException e;
        if (map == null || map.size() <= 0) {
            Logger.m8952w(f15703a, "getExpireTime {headers == null} or {headers.size() <= 0}");
            return;
        }
        if (map.containsKey(COSRequestHeaderKey.CACHE_CONTROL)) {
            String str = map.get(COSRequestHeaderKey.CACHE_CONTROL);
            if (!TextUtils.isEmpty(str) && str.contains("max-age=")) {
                try {
                    j = Long.parseLong(str.substring(str.indexOf("max-age=") + 8));
                } catch (NumberFormatException e2) {
                    e = e2;
                    j = 0;
                }
                try {
                    Logger.m8953v(f15703a, "Cache-Control value{%s}", Long.valueOf(j));
                } catch (NumberFormatException e3) {
                    e = e3;
                    Logger.m8951w(f15703a, "getExpireTime addHeadersToResult NumberFormatException", e);
                    if (j > 0) {
                    }
                    j = 86400;
                    long j2 = j * 1000;
                    Logger.m8953v(f15703a, "convert expireTime{%s}", Long.valueOf(j2));
                    m8873d(String.valueOf(j2 + System.currentTimeMillis()));
                }
            }
            j = 0;
        } else {
            if (map.containsKey(COSRequestHeaderKey.EXPIRES)) {
                String str2 = map.get(COSRequestHeaderKey.EXPIRES);
                Logger.m8953v(f15703a, "expires is{%s}", str2);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss 'GMT'", Locale.ROOT);
                String str3 = null;
                if (map.containsKey(HttpConstants.Header.DATE)) {
                    str3 = map.get(HttpConstants.Header.DATE);
                }
                try {
                    j = (simpleDateFormat.parse(str2).getTime() - (TextUtils.isEmpty(str3) ? new Date() : simpleDateFormat.parse(str3)).getTime()) / 1000;
                } catch (ParseException e4) {
                    Logger.m8951w(f15703a, "getExpireTime ParseException.", e4);
                }
            } else {
                Logger.m8956i(f15703a, "response headers neither contains Cache-Control nor Expires.");
            }
            j = 0;
        }
        if (j > 0 || j > 2592000) {
            j = 86400;
        }
        long j22 = j * 1000;
        Logger.m8953v(f15703a, "convert expireTime{%s}", Long.valueOf(j22));
        m8873d(String.valueOf(j22 + System.currentTimeMillis()));
    }

    /* renamed from: b */
    private void m8882b(int i) {
        this.f15711i = i;
    }

    /* renamed from: b */
    private void m8880b(String str) {
        this.f15714l = str;
    }

    /* renamed from: b */
    private void m8879b(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            Logger.m8952w(f15703a, "getExpireTime {headers == null} or {headers.size() <= 0}");
            return;
        }
        long j = 0;
        if (map.containsKey("Retry-After")) {
            String str = map.get("Retry-After");
            if (!TextUtils.isEmpty(str)) {
                try {
                    j = Long.parseLong(str);
                } catch (NumberFormatException e) {
                    Logger.m8951w(f15703a, "getRetryAfter addHeadersToResult NumberFormatException", e);
                }
            }
        }
        long j2 = j * 1000;
        Logger.m8953v(f15703a, "convert retry-afterTime{%s}", Long.valueOf(j2));
        m8876c(j2);
    }

    /* renamed from: c */
    private void m8877c(int i) {
        this.f15712j = i;
    }

    /* renamed from: c */
    private void m8876c(long j) {
        this.f15716n = j;
    }

    /* renamed from: c */
    private void m8875c(String str) {
        this.f15710h = str;
    }

    /* renamed from: d */
    private void m8873d(String str) {
        this.f15715m = str;
    }

    /* renamed from: e */
    private void m8871e(String str) {
        this.f15713k = str;
    }

    /* renamed from: n */
    private void m8862n() {
        m8861o();
        m8859q();
    }

    /* renamed from: o */
    private void m8861o() {
        if (m8868h() || m8867i()) {
            Map<String, String> p = m8860p();
            try {
                if (m8868h()) {
                    m8884a(p);
                }
                if (m8867i()) {
                    m8879b(p);
                }
            } catch (JSONException e) {
                Logger.m8951w(f15703a, "parseHeader catch JSONException", e);
            }
        }
    }

    /* renamed from: p */
    private Map<String, String> m8860p() {
        HashMap hashMap = new HashMap(16);
        Map<String, List<String>> map = this.f15704b;
        if (map == null || map.size() <= 0) {
            Logger.m8954v(f15703a, "parseRespHeaders {respHeaders == null} or {respHeaders.size() <= 0}");
            return hashMap;
        }
        for (Map.Entry<String, List<String>> entry : this.f15704b.entrySet()) {
            hashMap.put(entry.getKey(), entry.getValue().get(0));
        }
        return hashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0060 A[Catch: JSONException -> 0x00a5, TryCatch #0 {JSONException -> 0x00a5, blocks: (B:6:0x0012, B:9:0x0028, B:10:0x002d, B:13:0x0038, B:14:0x003f, B:16:0x0045, B:23:0x0055, B:25:0x0060, B:27:0x0069, B:29:0x0074, B:31:0x007d, B:32:0x0081, B:34:0x0090, B:36:0x0098, B:38:0x00a1), top: B:42:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074 A[Catch: JSONException -> 0x00a5, TryCatch #0 {JSONException -> 0x00a5, blocks: (B:6:0x0012, B:9:0x0028, B:10:0x002d, B:13:0x0038, B:14:0x003f, B:16:0x0045, B:23:0x0055, B:25:0x0060, B:27:0x0069, B:29:0x0074, B:31:0x007d, B:32:0x0081, B:34:0x0090, B:36:0x0098, B:38:0x00a1), top: B:42:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090 A[Catch: JSONException -> 0x00a5, TryCatch #0 {JSONException -> 0x00a5, blocks: (B:6:0x0012, B:9:0x0028, B:10:0x002d, B:13:0x0038, B:14:0x003f, B:16:0x0045, B:23:0x0055, B:25:0x0060, B:27:0x0069, B:29:0x0074, B:31:0x007d, B:32:0x0081, B:34:0x0090, B:36:0x0098, B:38:0x00a1), top: B:42:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m8859q() {
        /*
            r6 = this;
            boolean r0 = r6.m8868h()
            r1 = 2
            if (r0 != 0) goto L_0x0012
            java.lang.String r0 = com.huawei.hms.framework.network.grs.p323b.C3293d.f15703a
            java.lang.String r2 = "GRSSDK parse server body all failed."
            com.huawei.hms.framework.common.Logger.m8956i(r0, r2)
            r6.m8882b(r1)
            return
        L_0x0012:
            byte[] r0 = r6.f15705c     // Catch: JSONException -> 0x00a5
            java.lang.String r0 = com.huawei.hms.framework.common.StringUtils.byte2Str(r0)     // Catch: JSONException -> 0x00a5
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: JSONException -> 0x00a5
            r2.<init>(r0)     // Catch: JSONException -> 0x00a5
            r3 = -1
            java.lang.String r4 = "isSuccess"
            boolean r4 = r2.has(r4)     // Catch: JSONException -> 0x00a5
            if (r4 == 0) goto L_0x002d
            java.lang.String r3 = "isSuccess"
        L_0x0028:
            int r3 = r2.getInt(r3)     // Catch: JSONException -> 0x00a5
            goto L_0x003f
        L_0x002d:
            java.lang.String r4 = "resultCode"
            boolean r4 = r2.has(r4)     // Catch: JSONException -> 0x00a5
            if (r4 == 0) goto L_0x0038
            java.lang.String r3 = "resultCode"
            goto L_0x0028
        L_0x0038:
            java.lang.String r4 = com.huawei.hms.framework.network.grs.p323b.C3293d.f15703a     // Catch: JSONException -> 0x00a5
            java.lang.String r5 = "sth. wrong because server errorcode's key."
            com.huawei.hms.framework.common.Logger.m8959e(r4, r5)     // Catch: JSONException -> 0x00a5
        L_0x003f:
            r6.m8882b(r3)     // Catch: JSONException -> 0x00a5
            r4 = 1
            if (r3 != 0) goto L_0x004f
            java.lang.String r5 = "services"
            boolean r0 = r0.contains(r5)     // Catch: JSONException -> 0x00a5
            if (r0 == 0) goto L_0x004f
            r0 = 1
            goto L_0x0050
        L_0x004f:
            r0 = 0
        L_0x0050:
            if (r3 == r4) goto L_0x0081
            if (r0 == 0) goto L_0x0055
            goto L_0x0081
        L_0x0055:
            r6.m8882b(r1)     // Catch: JSONException -> 0x00a5
            java.lang.String r0 = "errorCode"
            boolean r0 = r2.has(r0)     // Catch: JSONException -> 0x00a5
            if (r0 == 0) goto L_0x0067
            java.lang.String r0 = "errorCode"
            int r0 = r2.getInt(r0)     // Catch: JSONException -> 0x00a5
            goto L_0x0069
        L_0x0067:
            r0 = 9001(0x2329, float:1.2613E-41)
        L_0x0069:
            r6.m8877c(r0)     // Catch: JSONException -> 0x00a5
            java.lang.String r0 = "errorDesc"
            boolean r0 = r2.has(r0)     // Catch: JSONException -> 0x00a5
            if (r0 == 0) goto L_0x007b
            java.lang.String r0 = "errorDesc"
            java.lang.String r0 = r2.getString(r0)     // Catch: JSONException -> 0x00a5
            goto L_0x007d
        L_0x007b:
            java.lang.String r0 = ""
        L_0x007d:
            r6.m8871e(r0)     // Catch: JSONException -> 0x00a5
            goto L_0x00b0
        L_0x0081:
            java.lang.String r3 = "services"
            org.json.JSONObject r3 = r2.getJSONObject(r3)     // Catch: JSONException -> 0x00a5
            java.lang.String r3 = r3.toString()     // Catch: JSONException -> 0x00a5
            r6.m8875c(r3)     // Catch: JSONException -> 0x00a5
            if (r0 == 0) goto L_0x00b0
            java.lang.String r0 = "errorList"
            boolean r0 = r2.has(r0)     // Catch: JSONException -> 0x00a5
            if (r0 == 0) goto L_0x009f
            java.lang.String r0 = "errorList"
            java.lang.String r0 = r2.getString(r0)     // Catch: JSONException -> 0x00a5
            goto L_0x00a1
        L_0x009f:
            java.lang.String r0 = ""
        L_0x00a1:
            r6.m8880b(r0)     // Catch: JSONException -> 0x00a5
            goto L_0x00b0
        L_0x00a5:
            r0 = move-exception
            java.lang.String r2 = com.huawei.hms.framework.network.grs.p323b.C3293d.f15703a
            java.lang.String r3 = "GrsResponse GrsResponse(String result) JSONException"
            com.huawei.hms.framework.common.Logger.m8951w(r2, r3, r0)
            r6.m8882b(r1)
        L_0x00b0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.network.grs.p323b.C3293d.m8859q():void");
    }

    /* renamed from: a */
    public long m8888a() {
        return this.f15708f;
    }

    /* renamed from: a */
    public void m8887a(int i) {
        this.f15719q = i;
    }

    /* renamed from: a */
    public void m8886a(long j) {
        this.f15708f = j;
    }

    /* renamed from: a */
    public void m8885a(String str) {
        this.f15718p = str;
    }

    /* renamed from: b */
    public long m8883b() {
        return this.f15709g;
    }

    /* renamed from: b */
    public void m8881b(long j) {
        this.f15709g = j;
    }

    /* renamed from: c */
    public String m8878c() {
        return this.f15710h;
    }

    /* renamed from: d */
    public String m8874d() {
        return this.f15715m;
    }

    /* renamed from: e */
    public long m8872e() {
        return this.f15716n;
    }

    /* renamed from: f */
    public int m8870f() {
        return this.f15711i;
    }

    /* renamed from: g */
    public int m8869g() {
        return this.f15712j;
    }

    /* renamed from: h */
    public boolean m8868h() {
        return this.f15706d == 200;
    }

    /* renamed from: i */
    public boolean m8867i() {
        return this.f15706d == 503;
    }

    /* renamed from: j */
    public Exception m8866j() {
        return this.f15717o;
    }

    /* renamed from: k */
    public String m8865k() {
        return this.f15718p;
    }

    /* renamed from: l */
    public int m8864l() {
        return this.f15706d;
    }

    /* renamed from: m */
    public long m8863m() {
        return this.f15707e;
    }
}
