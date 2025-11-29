package com.seven.movie.commonservice.net.transfer;

import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonsdk.BuildConfig;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;

public class ServiceTransfer {
    public static final String APP_KEY_PACKAGE_CODE = "app_key_package_code";
    public static final int APP_KEY_USE_TYPE_OPEN_INSTALL = 1;
    public static final int APP_KEY_USE_TYPE_SYSTEM_SETTING = 2;
    private static ServiceTransfer instance;
    private String appKey;
    private int appKeyUseType = 1;
    private String app_domain;
    private int brandId;
    private String channel;
    private String downloadDomain;
    private Integer merchantId;
    private boolean openDomain;
    private String openInstallAppKey;
    private String packageCode;
    private String potatoDownloadUrl;
    private String promotionKey;
    private String pt;

    public ServiceTransfer() {
        String str = "";
        this.downloadDomain = str;
        this.pt = str;
        this.potatoDownloadUrl = str;
    }

    public static ServiceTransfer getInstance() {
        if (instance == null) {
            instance = new ServiceTransfer();
        }
        return instance;
    }

    public String getApp_domain() {
        return this.app_domain;
    }

    public void setApp_domain(String str) {
        this.app_domain = str;
    }

    public String getChannel() {
        return !TextUtils.isEmpty(this.channel) ? this.channel : "";
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public String getPackageCode() {
        if (TextUtils.isEmpty(this.packageCode)) {
            this.packageCode = SessionManager.getDefault().getCommonCache(APP_KEY_PACKAGE_CODE);
        }
        return this.packageCode;
    }

    public void setPackageCode(String str) {
        SessionManager.getDefault().putCommonCache(APP_KEY_PACKAGE_CODE, str);
        this.packageCode = str;
    }

    public String getAppKey() {
        Object packageCode = getPackageCode();
        if (!TextUtils.isEmpty(packageCode)) {
            return packageCode;
        }
        if (getInstance().getAppKeyUseType() == 1) {
            packageCode = getInstance().getOpenInstallAppKey();
            if (!StringUtils.isEmpty(packageCode)) {
                return packageCode;
            }
            getInstance().setAppKeyUseType(2);
        }
        return this.appKey;
    }

    public String appKey() {
        return this.appKey;
    }

    public void setAppKey(String str) {
        this.appKey = str;
    }

    public String getPromotionKey() {
        return this.promotionKey;
    }

    public void setPromotionKey(String str) {
        this.promotionKey = str;
    }

    public Integer getMerchantId() {
        return this.merchantId;
    }

    public void setMerchantId(Integer num) {
        this.merchantId = num;
    }

    public boolean isOpenDomain() {
        return this.openDomain;
    }

    public void setOpenDomain(boolean z) {
        this.openDomain = z;
    }

    public int getAppKeyUseType() {
        return this.appKeyUseType;
    }

    public void setAppKeyUseType(int i) {
        this.appKeyUseType = i;
    }

    public String getOpenInstallAppKey() {
        return this.openInstallAppKey;
    }

    public void setOpenInstallAppKey(String str) {
        this.openInstallAppKey = str;
    }

    public int getBrandId() {
        return this.brandId;
    }

    public void setBrandId(int i) {
        this.brandId = i;
    }

    public void init() {
        initLocalSetting();
        initChannelSetting();
    }

    public void initLocalSetting() {
        setApp_domain(BuildConfig.API);
        setChannel(BuildConfig.CHNNEL);
        setAppKey(BuildConfig.APPKEY);
        setPromotionKey(BuildConfig.PROMOTION_KEY);
        setMerchantId(BuildConfig.MERCHANT_ID);
        setOpenDomain(true);
    }

    public boolean initChannelSetting() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = new com.seven.movie.commonservice.net.domain.SubPackage;
        r0.<init>();
        r0.loadRes();
        r1 = r0.getDownloadDomain();
        r1 = android.text.TextUtils.isEmpty(r1);
        if (r1 != 0) goto L_0x0018;
    L_0x0012:
        r1 = r0.getDownloadDomain();
        r2.downloadDomain = r1;
    L_0x0018:
        r1 = r0.getPt();
        r1 = android.text.TextUtils.isEmpty(r1);
        if (r1 != 0) goto L_0x0028;
    L_0x0022:
        r1 = r0.getPt();
        r2.pt = r1;
    L_0x0028:
        r1 = r0.getPotatoDownloadUrl();
        r1 = android.text.TextUtils.isEmpty(r1);
        if (r1 != 0) goto L_0x0038;
    L_0x0032:
        r1 = r0.getPotatoDownloadUrl();
        r2.potatoDownloadUrl = r1;
    L_0x0038:
        r1 = r0.getAppKey();
        r1 = android.text.TextUtils.isEmpty(r1);
        if (r1 != 0) goto L_0x006e;
    L_0x0042:
        r1 = r0.getAppId();
        r1 = android.text.TextUtils.isEmpty(r1);
        if (r1 != 0) goto L_0x006e;
    L_0x004c:
        r1 = r0.getAppId();	 Catch:{ Exception -> 0x0057 }
        r1 = java.lang.Integer.valueOf(r1);	 Catch:{ Exception -> 0x0057 }
        r1.intValue();	 Catch:{ Exception -> 0x0057 }
    L_0x0057:
        r1 = r0.getAppId();
        r2.setChannel(r1);
        r1 = r0.getAppKey();
        r2.setAppKey(r1);
        r0 = r0.getBrandId();
        r2.setBrandId(r0);
        r0 = 1;
        return r0;
    L_0x006e:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonservice.net.transfer.ServiceTransfer.initChannelSetting():boolean");
    }

    public boolean isPromotion() {
        if (StringUtils.isEmpty(this.promotionKey) || StringUtils.equalsIgnoreCase(this.promotionKey, "-1")) {
            return false;
        }
        Integer num = this.merchantId;
        if (num == null || num.intValue() == 0) {
            return false;
        }
        return true;
    }

    public boolean isPromotion(String str) {
        if (StringUtils.isEmpty(str) || !isPromotion()) {
            return false;
        }
        Object obj = ApiConstant.PROMOTION_URL;
        if (StringUtils.isEmpty(obj) || obj.trim().toLowerCase().equals(str.trim().toLowerCase()) == null) {
            return false;
        }
        return true;
    }

    public boolean isJC(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        Object obj = ApiConstant.JC_URL;
        if (StringUtils.isEmpty(obj) || obj.trim().toLowerCase().equals(str.trim().toLowerCase()) == null) {
            return false;
        }
        return true;
    }

    public boolean isUpload(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        Object obj = ApiConstant.STS_URL;
        if (StringUtils.isEmpty(obj) || obj.trim().toLowerCase().equals(str.trim().toLowerCase()) == null) {
            return false;
        }
        return true;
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
