package com.amap.api.p213a.p214a;

import android.content.Context;
import com.tencent.imsdk.BaseConstants;
import com.tencent.qcloud.core.http.HttpConstants;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;

/* compiled from: AuthRequest.java */
/* renamed from: com.amap.api.a.a.hi */
/* loaded from: classes.dex */
public class C2117hi extends AbstractBasicHandler<String, C2118a> {

    /* renamed from: h */
    private int[] f10052h = {10000, 0, BaseConstants.ERR_SVR_GROUP_RSP_SIZE_LIMIT, BaseConstants.ERR_SVR_GROUP_ACCOUNT_NOT_FOUND, 10020, BaseConstants.ERR_SVR_GROUP_GROUPID_IN_USED, 10022, BaseConstants.ERR_SVR_GROUP_SEND_MSG_FREQ_LIMIT};

    /* compiled from: AuthRequest.java */
    /* renamed from: com.amap.api.a.a.hi$a */
    /* loaded from: classes.dex */
    public static class C2118a {

        /* renamed from: b */
        public String f10054b;

        /* renamed from: c */
        public String f10055c;

        /* renamed from: a */
        public int f10053a = -1;

        /* renamed from: d */
        public boolean f10056d = false;
    }

    public C2117hi(Context context, String str) {
        super(context, str);
        this.f9741g = "/feedback";
        this.isPostFlag = false;
    }

    @Override // com.amap.api.p213a.p214a.AbstractAMapRequest, com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getRequestHead() {
        SDKInfo e = C2044en.m15376e();
        String b = e != null ? e.m14909b() : null;
        Hashtable hashtable = new Hashtable(16);
        hashtable.put(HttpConstants.Header.USER_AGENT, ConfigableConst.f10687c);
        hashtable.put("Accept-Encoding", "gzip");
        hashtable.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", b, "3dmap"));
        hashtable.put("x-INFO", ClientInfo.m15025a(this.f9740f));
        hashtable.put("key", AppInfo.m15053f(this.f9740f));
        hashtable.put("logversion", "2.1");
        return hashtable;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003b, code lost:
        r0.f10056d = true;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.amap.api.p213a.p214a.C2117hi.C2118a mo14724c(java.lang.String r6) throws com.amap.api.p213a.p214a.AMapException {
        /*
            r5 = this;
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: Throwable -> 0x0043
            r0.<init>(r6)     // Catch: Throwable -> 0x0043
            r6 = -1
            java.lang.String r1 = ""
            java.lang.String r2 = ""
            java.lang.String r3 = "errcode"
            boolean r3 = r0.has(r3)     // Catch: Throwable -> 0x0043
            if (r3 == 0) goto L_0x0024
            java.lang.String r6 = "errcode"
            int r6 = r0.optInt(r6)     // Catch: Throwable -> 0x0043
            java.lang.String r1 = "errmsg"
            java.lang.String r1 = r0.optString(r1)     // Catch: Throwable -> 0x0043
            java.lang.String r2 = "errdetail"
            java.lang.String r2 = r0.optString(r2)     // Catch: Throwable -> 0x0043
        L_0x0024:
            com.amap.api.a.a.hi$a r0 = new com.amap.api.a.a.hi$a     // Catch: Throwable -> 0x0043
            r0.<init>()     // Catch: Throwable -> 0x0043
            r0.f10053a = r6     // Catch: Throwable -> 0x0043
            r0.f10054b = r1     // Catch: Throwable -> 0x0043
            r0.f10055c = r2     // Catch: Throwable -> 0x0043
            r1 = 0
            r0.f10056d = r1     // Catch: Throwable -> 0x0043
            int[] r2 = r5.f10052h     // Catch: Throwable -> 0x0043
            int r3 = r2.length     // Catch: Throwable -> 0x0043
        L_0x0035:
            if (r1 >= r3) goto L_0x0042
            r4 = r2[r1]     // Catch: Throwable -> 0x0043
            if (r4 != r6) goto L_0x003f
            r6 = 1
            r0.f10056d = r6     // Catch: Throwable -> 0x0043
            goto L_0x0042
        L_0x003f:
            int r1 = r1 + 1
            goto L_0x0035
        L_0x0042:
            return r0
        L_0x0043:
            r6 = move-exception
            r6.printStackTrace()
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.C2117hi.mo14724c(java.lang.String):com.amap.api.a.a.hi$a");
    }

    @Override // com.amap.api.p213a.p214a.AbstractAMapRequest, com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getParams() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("key", AppInfo.m15053f(this.f9740f));
        hashtable.put("pname", "3dmap");
        String a = ClientInfo.m15026a();
        String a2 = ClientInfo.m15022a(this.f9740f, a, C2109gm.m14870c(hashtable));
        hashtable.put("ts", a);
        hashtable.put("scode", a2);
        return hashtable;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public String getURL() {
        return "http://restapi.amap.com/v4" + this.f9741g;
    }
}
