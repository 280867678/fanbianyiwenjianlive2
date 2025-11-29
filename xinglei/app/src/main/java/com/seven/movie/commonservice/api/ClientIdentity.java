package com.seven.movie.commonservice.api;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import com.alipay.sdk.util.i;
import com.common.use.util.AppUtils;
import com.common.use.util.EncodeUtils;
import com.common.use.util.NetworkUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;

/* loaded from: classes10.dex */
public class ClientIdentity {
    private static ClientIdentity instance;
    private String factory;
    private String language;
    private String model;
    private String network;
    private String packageInfo;
    private String systemVersion;
    private String uuid;
    private String versionId;
    public String smallWebVersion = "";
    private int terminal = 2;
    private String channel = "5";
    private String system = "ANDROID";

    private ClientIdentity() {
    }

    public static ClientIdentity getDefault() {
        if (instance == null) {
            instance = new ClientIdentity();
        }
        return instance;
    }

    public String generationAppMark(Context context) {
        this.packageInfo = DeviceUtils.getPackage(context);
        this.versionId = AppUtils.getAppVersionName();
        return "APP/" + this.terminal + i.b + ServiceTransfer.getInstance().getAppKey() + i.b + encodeValue(this.packageInfo) + i.b + encodeValue(this.versionId) + i.b + encodeValue(this.smallWebVersion);
    }

    public String generationSYSMark() {
        this.systemVersion = Build.VERSION.RELEASE;
        return " SYS/" + this.system + i.b + encodeValue(this.systemVersion) + ";android";
    }

    public String generationFMMark() {
        this.factory = Build.MANUFACTURER;
        this.model = Build.MODEL;
        return " FM/" + encodeValue(this.factory) + i.b + encodeValue(this.model);
    }

    public String generationSDIMark() {
        this.uuid = SessionManager.getDefault().getUUId();
        return " SDI/" + this.uuid;
    }

    public String generationNEMark(Context context) {
        this.network = NetworkUtils.getNetText();
        if (this.network.equals("无网络")) {
            this.network = "UNKNOW";
        }
        return " NE/" + this.network;
    }

    public String generationLANGMark(Context context) {
        this.language = DeviceUtils.getLanguage(context);
        return " LANG/" + this.language;
    }

    public String getMarkInfo() {
        Application app = AppManager.getAppManager().getApp();
        return generationAppMark(app) + generationSYSMark() + generationFMMark() + generationSDIMark() + generationNEMark(app) + generationLANGMark(app);
    }

    public String encodeValue(String str) {
        return EncodeUtils.urlEncode(str, "UTF-8");
    }

    public String getChannel() {
        return String.valueOf(ServiceTransfer.getInstance().getAppKey());
    }

    public String getPackageId() {
        return ServiceTransfer.getInstance().getChannel();
    }

    public String getVersioinId() {
        return this.versionId;
    }

    public int getTerminal() {
        return this.terminal;
    }
}
