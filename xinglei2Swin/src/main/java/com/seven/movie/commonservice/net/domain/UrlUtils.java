package com.seven.movie.commonservice.net.domain;

import android.text.TextUtils;
import com.seven.movie.commonsdk.utils.AesUtil;
import com.slzhibo.library.utils.LogConstants;
import org.json.JSONObject;

public class UrlUtils {
    private String appId;
    private String appKey;
    private int brandId;
    private String domain;
    private String downloadDomain;
    private String potatoDownloadUrl;
    private String pt;

    public UrlUtils() {
        String str = "";
        this.appId = str;
        this.appKey = str;
        this.domain = str;
        this.downloadDomain = str;
        this.pt = str;
        this.potatoDownloadUrl = str;
        initJson(getStr());
    }

    private java.lang.String getStr() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = 0;
        r2 = "/META-INF/module_mine.kotlin_module";	 Catch:{ Exception -> 0x0030 }
        r3 = r4.getClass();	 Catch:{ Exception -> 0x0030 }
        r1 = r3.getResourceAsStream(r2);	 Catch:{ Exception -> 0x0030 }
        r2 = new java.io.BufferedReader;	 Catch:{ Exception -> 0x0030 }
        r3 = new java.io.InputStreamReader;	 Catch:{ Exception -> 0x0030 }
        r3.<init>(r1);	 Catch:{ Exception -> 0x0030 }
        r2.<init>(r3);	 Catch:{ Exception -> 0x0030 }
    L_0x001a:
        r3 = r2.readLine();	 Catch:{ Exception -> 0x0030 }
        if (r3 == 0) goto L_0x0024;	 Catch:{ Exception -> 0x0030 }
    L_0x0020:
        r0.append(r3);	 Catch:{ Exception -> 0x0030 }
        goto L_0x001a;	 Catch:{ Exception -> 0x0030 }
    L_0x0024:
        r0 = r0.toString();	 Catch:{ Exception -> 0x0030 }
        if (r1 == 0) goto L_0x0039;
    L_0x002a:
        r1.close();	 Catch:{ IOException -> 0x0039 }
        goto L_0x0039;
    L_0x002e:
        r0 = move-exception;
        goto L_0x003a;
    L_0x0030:
        r0 = move-exception;
        r0.printStackTrace();	 Catch:{ all -> 0x002e }
        r0 = "";	 Catch:{ all -> 0x002e }
        if (r1 == 0) goto L_0x0039;
    L_0x0038:
        goto L_0x002a;
    L_0x0039:
        return r0;
    L_0x003a:
        if (r1 == 0) goto L_0x003f;
    L_0x003c:
        r1.close();	 Catch:{ IOException -> 0x003f }
    L_0x003f:
        goto L_0x0041;
    L_0x0040:
        throw r0;
    L_0x0041:
        goto L_0x0040;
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
        } catch (String str2) {
            str2.printStackTrace();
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
