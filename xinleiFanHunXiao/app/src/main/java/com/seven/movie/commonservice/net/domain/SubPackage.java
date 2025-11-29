package com.seven.movie.commonservice.net.domain;

import android.util.Log;
import com.common.use.util.StringUtils;
import com.seven.movie.commonsdk.utils.AesUtil;
import com.slzhibo.library.utils.LogConstants;
import java.io.BufferedReader;
import java.io.InputStreamReader;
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
    */
    public void loadRes() {
        BufferedReader bufferedReader;
        Exception e;
        ?? r0 = "/META-INF/app.properties";
        try {
            try {
                try {
                    r0 = getClass().getResourceAsStream(r0);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            } catch (Exception e3) {
                e = e3;
                bufferedReader = null;
                r0 = 0;
            } catch (Throwable th) {
                th = th;
                bufferedReader = null;
                r0 = 0;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(r0));
            try {
                Properties properties = new Properties();
                properties.load(bufferedReader);
                parseRes(properties);
                Log.i("Sub", "a-" + this.appKey);
                try {
                    bufferedReader.close();
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            } catch (Exception e5) {
                e = e5;
                e.printStackTrace();
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception e6) {
                        e6.printStackTrace();
                    }
                }
                if (r0 != 0) {
                    r0.close();
                    r0 = r0;
                }
                return;
            }
        } catch (Exception e7) {
            e = e7;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Exception e8) {
                    e8.printStackTrace();
                }
            }
            if (r0 != 0) {
                try {
                    r0.close();
                } catch (Exception e9) {
                    e9.printStackTrace();
                }
            }
            throw th;
        }
        if (r0 != 0) {
            r0.close();
            r0 = r0;
        }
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
