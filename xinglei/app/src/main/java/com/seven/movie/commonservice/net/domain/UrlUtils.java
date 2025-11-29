package com.seven.movie.commonservice.net.domain;

import android.text.TextUtils;
import com.seven.movie.commonsdk.utils.AesUtil;
import com.slzhibo.library.utils.LogConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class UrlUtils {
    private int brandId;
    private String appId = "";
    private String appKey = "";
    private String domain = "";
    private String downloadDomain = "";
    private String pt = "";
    private String potatoDownloadUrl = "";

    public UrlUtils() {
        initJson(getStr());
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
        if (r1 == null) goto L_0x0039;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
        if (r1 != null) goto L_0x002a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002a, code lost:
        r1.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String getStr() {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            java.lang.String r2 = "/META-INF/module_mine.kotlin_module"
            java.lang.Class r3 = r4.getClass()     // Catch: all -> 0x002e, Exception -> 0x0030
            java.io.InputStream r1 = r3.getResourceAsStream(r2)     // Catch: all -> 0x002e, Exception -> 0x0030
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: all -> 0x002e, Exception -> 0x0030
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: all -> 0x002e, Exception -> 0x0030
            r3.<init>(r1)     // Catch: all -> 0x002e, Exception -> 0x0030
            r2.<init>(r3)     // Catch: all -> 0x002e, Exception -> 0x0030
        L_0x001a:
            java.lang.String r3 = r2.readLine()     // Catch: all -> 0x002e, Exception -> 0x0030
            if (r3 == 0) goto L_0x0024
            r0.append(r3)     // Catch: all -> 0x002e, Exception -> 0x0030
            goto L_0x001a
        L_0x0024:
            java.lang.String r0 = r0.toString()     // Catch: all -> 0x002e, Exception -> 0x0030
            if (r1 == 0) goto L_0x0039
        L_0x002a:
            r1.close()     // Catch: IOException -> 0x0039
            goto L_0x0039
        L_0x002e:
            r0 = move-exception
            goto L_0x003a
        L_0x0030:
            r0 = move-exception
            r0.printStackTrace()     // Catch: all -> 0x002e
            java.lang.String r0 = ""
            if (r1 == 0) goto L_0x0039
            goto L_0x002a
        L_0x0039:
            return r0
        L_0x003a:
            if (r1 == 0) goto L_0x003f
            r1.close()     // Catch: IOException -> 0x003f
        L_0x003f:
            goto L_0x0041
        L_0x0040:
            throw r0
        L_0x0041:
            goto L_0x0040
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonservice.net.domain.UrlUtils.getStr():java.lang.String");
    }

    private void initJson(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(AesUtil.decryptHex(str, AesUtil.aesFileKey));
                this.appKey = jSONObject.getString("appKey");
                this.appId = jSONObject.getString(LogConstants.APP_ID);
                this.brandId = jSONObject.getInt("brandId");
                this.downloadDomain = jSONObject.getString("downloadDomain");
                this.pt = jSONObject.getString("potatoCustomer");
                this.potatoDownloadUrl = jSONObject.getString("potatoDownloadUrl");
                PackInfoManager.setDomain(jSONObject.getString("domain"));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public String getAppKey() {
        return this.appKey;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getDownloadDomain() {
        return this.downloadDomain;
    }

    public String getPt() {
        return this.pt;
    }

    public String getPotatoDownloadUrl() {
        return this.potatoDownloadUrl;
    }

    public int getBrandId() {
        return this.brandId;
    }
}
