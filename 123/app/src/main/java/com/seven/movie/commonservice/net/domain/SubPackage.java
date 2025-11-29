package com.seven.movie.commonservice.net.domain;

import com.common.use.util.StringUtils;
import com.seven.movie.commonsdk.utils.AesUtil;
import com.slzhibo.library.utils.LogConstants;
import java.util.Properties;

/* loaded from: classes10.dex */
public class SubPackage {
    private int brandId;
    private String appId = "";
    private String appKey = "";
    private String domain = "";
    private String downloadDomain = "";
    private String pt = "";
    private String potatoDownloadUrl = "";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.seven.movie.commonservice.net.domain.SubPackage, java.lang.Object] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void loadRes() {
        /*
            r6 = this;
            java.lang.String r0 = "/META-INF/app.properties"
            r1 = 0
            java.lang.Class r2 = r6.getClass()     // Catch: all -> 0x0052, Exception -> 0x0057
            java.io.InputStream r0 = r2.getResourceAsStream(r0)     // Catch: all -> 0x0052, Exception -> 0x0057
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: all -> 0x0048, Exception -> 0x004d
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: all -> 0x0048, Exception -> 0x004d
            r3.<init>(r0)     // Catch: all -> 0x0048, Exception -> 0x004d
            r2.<init>(r3)     // Catch: all -> 0x0048, Exception -> 0x004d
            java.util.Properties r1 = new java.util.Properties     // Catch: Exception -> 0x0046, all -> 0x0073
            r1.<init>()     // Catch: Exception -> 0x0046, all -> 0x0073
            r1.load(r2)     // Catch: Exception -> 0x0046, all -> 0x0073
            r6.parseRes(r1)     // Catch: Exception -> 0x0046, all -> 0x0073
            java.lang.String r1 = "Sub"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: Exception -> 0x0046, all -> 0x0073
            r3.<init>()     // Catch: Exception -> 0x0046, all -> 0x0073
            java.lang.String r4 = "a-"
            r3.append(r4)     // Catch: Exception -> 0x0046, all -> 0x0073
            java.lang.String r4 = r6.appKey     // Catch: Exception -> 0x0046, all -> 0x0073
            r3.append(r4)     // Catch: Exception -> 0x0046, all -> 0x0073
            java.lang.String r3 = r3.toString()     // Catch: Exception -> 0x0046, all -> 0x0073
            android.util.Log.i(r1, r3)     // Catch: Exception -> 0x0046, all -> 0x0073
            r2.close()     // Catch: Exception -> 0x003c
            goto L_0x0040
        L_0x003c:
            r1 = move-exception
            r1.printStackTrace()
        L_0x0040:
            if (r0 == 0) goto L_0x0072
            r0.close()     // Catch: Exception -> 0x006e
            goto L_0x0072
        L_0x0046:
            r1 = move-exception
            goto L_0x005b
        L_0x0048:
            r2 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
            goto L_0x0074
        L_0x004d:
            r2 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
            goto L_0x005b
        L_0x0052:
            r0 = move-exception
            r2 = r1
            r1 = r0
            r0 = r2
            goto L_0x0074
        L_0x0057:
            r0 = move-exception
            r2 = r1
            r1 = r0
            r0 = r2
        L_0x005b:
            r1.printStackTrace()     // Catch: all -> 0x0073
            if (r2 == 0) goto L_0x0068
            r2.close()     // Catch: Exception -> 0x0064
            goto L_0x0068
        L_0x0064:
            r1 = move-exception
            r1.printStackTrace()
        L_0x0068:
            if (r0 == 0) goto L_0x0072
            r0.close()     // Catch: Exception -> 0x006e
            goto L_0x0072
        L_0x006e:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0072:
            return
        L_0x0073:
            r1 = move-exception
        L_0x0074:
            if (r2 == 0) goto L_0x007e
            r2.close()     // Catch: Exception -> 0x007a
            goto L_0x007e
        L_0x007a:
            r2 = move-exception
            r2.printStackTrace()
        L_0x007e:
            if (r0 == 0) goto L_0x0088
            r0.close()     // Catch: Exception -> 0x0084
            goto L_0x0088
        L_0x0084:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0088:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonservice.net.domain.SubPackage.loadRes():void");
    }

    private void parseRes(Properties properties) {
        if (properties != null) {
            try {
                this.brandId = Integer.parseInt(decodeValue(properties, "brandId"));
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.appId = decodeValue(properties, LogConstants.APP_ID);
            this.appKey = decodeValue(properties, "appKey");
            String decodeValue = decodeValue(properties, "domain");
            this.downloadDomain = decodeValue(properties, "downloadDomain");
            this.pt = decodeValue(properties, "potatoCustomer");
            this.potatoDownloadUrl = decodeValue(properties, "potatoDownloadUrl");
            PackInfoManager.setDomain(decodeValue);
        }
    }

    private String decodeValue(Properties properties, String str) {
        String property = properties.getProperty(str, "");
        if (StringUtils.isEmpty(property)) {
            return "";
        }
        return AesUtil.decryptHex(property, AesUtil.aesFileKey);
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppKey() {
        return this.appKey;
    }

    public String getDomain() {
        return this.domain;
    }

    public int getBrandId() {
        return this.brandId;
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
}
