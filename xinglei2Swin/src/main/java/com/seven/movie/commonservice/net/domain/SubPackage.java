package com.seven.movie.commonservice.net.domain;

import android.util.Log;
import com.common.use.util.StringUtils;
import com.seven.movie.commonsdk.utils.AesUtil;
import com.slzhibo.library.utils.LogConstants;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Properties;

public class SubPackage {
    private String appId;
    private String appKey;
    private int brandId;
    private String domain;
    private String downloadDomain;
    private String potatoDownloadUrl;
    private String pt;

    public SubPackage() {
        String str = "";
        this.appId = str;
        this.appKey = str;
        this.domain = str;
        this.downloadDomain = str;
        this.pt = str;
        this.potatoDownloadUrl = str;
    }

    public void loadRes() {
        BufferedReader bufferedReader;
        Exception exception;
        Throwable th;
        InputStream resourceAsStream;
        try {
            resourceAsStream = getClass().getResourceAsStream("/META-INF/app.properties");
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(resourceAsStream));
            } catch (Exception e) {
                Exception exception2 = e;
                bufferedReader = null;
                exception = exception2;
                try {
                    exception.printStackTrace();
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception exception3) {
                            exception3.printStackTrace();
                        }
                    }
                    if (resourceAsStream == null) {
                        resourceAsStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    if (resourceAsStream != null) {
                        try {
                            resourceAsStream.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                Throwable th4 = th3;
                bufferedReader = null;
                th = th4;
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
                throw th;
            }
            try {
                Properties properties = new Properties();
                properties.load(bufferedReader);
                parseRes(properties);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("a-");
                stringBuilder.append(this.appKey);
                Log.i("Sub", stringBuilder.toString());
                try {
                    bufferedReader.close();
                } catch (Exception exception32) {
                    exception32.printStackTrace();
                }
                if (resourceAsStream != null) {
                    try {
                        resourceAsStream.close();
                    } catch (Exception e32) {
                        e32.printStackTrace();
                    }
                }
            } catch (Exception e4) {
                exception32 = e4;
                exception32.printStackTrace();
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (resourceAsStream == null) {
                    resourceAsStream.close();
                }
            }
        } catch (Exception e322) {
            bufferedReader = null;
            exception32 = e322;
            resourceAsStream = bufferedReader;
            exception32.printStackTrace();
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            if (resourceAsStream == null) {
                resourceAsStream.close();
            }
        } catch (Throwable th5) {
            bufferedReader = null;
            th = th5;
            resourceAsStream = bufferedReader;
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
            throw th;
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
        String str2 = "";
        properties = properties.getProperty(str, str2);
        if (StringUtils.isEmpty(properties) != null) {
            return str2;
        }
        return AesUtil.decryptHex(properties, AesUtil.aesFileKey);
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
