package com.seven.movie.commonservice.net.domain;

import com.common.use.util.StringUtils;
import com.seven.movie.commonsdk.utils.AesUtil;
import com.slzhibo.library.utils.LogConstants;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Properties;

/* loaded from: classes10.dex */
public class SubPackage {
    private int brandId;
    private String appId = "";
    private String appKey = "";
    private String domain = "";
    private String downloadDomain = "";

    /* renamed from: pt */
    private String f1950pt = "";
    private String potatoDownloadUrl = "";

    /* JADX WARN: Removed duplicated region for block: B:42:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void loadRes() {
        BufferedReader bufferedReader;
        Throwable th;
        InputStream inputStream;
        Exception e;
        try {
            try {
                inputStream = getClass().getResourceAsStream("/META-INF/app.properties");
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    try {
                        try {
                            Properties properties = new Properties();
                            properties.load(bufferedReader);
                            parseRes(properties);
                            try {
                                bufferedReader.close();
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        } catch (Exception e3) {
                            e = e3;
                            e.printStackTrace();
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception e4) {
                                    e4.printStackTrace();
                                }
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Exception e5) {
                                e5.printStackTrace();
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Exception e6) {
                                e6.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e7) {
                    e = e7;
                    bufferedReader = null;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                    if (bufferedReader != null) {
                    }
                    if (inputStream != null) {
                    }
                    throw th;
                }
            } catch (Exception e8) {
                e8.printStackTrace();
                return;
            }
        } catch (Exception e9) {
            e = e9;
            bufferedReader = null;
            inputStream = null;
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
            inputStream = null;
        }
        if (inputStream != null) {
            inputStream.close();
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
            this.f1950pt = decodeValue(properties, "potatoCustomer");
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
        return this.f1950pt;
    }

    public String getPotatoDownloadUrl() {
        return this.potatoDownloadUrl;
    }
}
