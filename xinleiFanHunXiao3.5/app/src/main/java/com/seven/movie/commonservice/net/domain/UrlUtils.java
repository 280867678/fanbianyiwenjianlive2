package com.seven.movie.commonservice.net.domain;

import android.text.TextUtils;
import com.seven.movie.commonsdk.utils.AesUtil;
import com.slzhibo.library.utils.LogConstants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class UrlUtils {
    private int brandId;
    private String appId = "";
    private String appKey = "";
    private String domain = "";
    private String downloadDomain = "";

    /* renamed from: pt */
    private String f1951pt = "";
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
    */
    private String getStr() {
        String str;
        StringBuilder sb = new StringBuilder();
        InputStream inputStream = null;
        try {
            try {
                inputStream = getClass().getResourceAsStream("/META-INF/module_mine.kotlin_module");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb.append(readLine);
                }
                str = sb.toString();
            } catch (Exception e) {
                e.printStackTrace();
                str = "";
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
            throw th;
        }
    }

    private void initJson(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(AesUtil.decryptHex(str, AesUtil.aesFileKey));
                this.appKey = jSONObject.getString("appKey");
                this.appId = jSONObject.getString(LogConstants.APP_ID);
                this.brandId = jSONObject.getInt("brandId");
                this.downloadDomain = jSONObject.getString("downloadDomain");
                this.f1951pt = jSONObject.getString("potatoCustomer");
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
        return this.f1951pt;
    }

    public String getPotatoDownloadUrl() {
        return this.potatoDownloadUrl;
    }

    public int getBrandId() {
        return this.brandId;
    }
}
