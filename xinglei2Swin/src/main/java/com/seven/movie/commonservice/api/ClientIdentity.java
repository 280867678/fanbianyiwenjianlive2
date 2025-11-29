package com.seven.movie.commonservice.api;

import android.content.Context;
import android.os.Build;
import android.os.Build.VERSION;
import com.alipay.sdk.util.i;
import com.common.use.util.AppUtils;
import com.common.use.util.EncodeUtils;
import com.common.use.util.NetworkUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;

public class ClientIdentity {
    private static ClientIdentity instance;
    private String channel = "5";
    private String factory;
    private String language;
    private String model;
    private String network;
    private String packageInfo;
    public String smallWebVersion = "";
    private String system = "ANDROID";
    private String systemVersion;
    private int terminal = 2;
    private String uuid;
    private String versionId;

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
        context = new StringBuilder();
        context.append("APP/");
        context.append(this.terminal);
        String str = i.b;
        context.append(str);
        context.append(ServiceTransfer.getInstance().getAppKey());
        context.append(str);
        context.append(encodeValue(this.packageInfo));
        context.append(str);
        context.append(encodeValue(this.versionId));
        context.append(str);
        context.append(encodeValue(this.smallWebVersion));
        return context.toString();
    }

    public String generationSYSMark() {
        this.systemVersion = VERSION.RELEASE;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" SYS/");
        stringBuilder.append(this.system);
        stringBuilder.append(i.b);
        stringBuilder.append(encodeValue(this.systemVersion));
        stringBuilder.append(";android");
        return stringBuilder.toString();
    }

    public String generationFMMark() {
        this.factory = Build.MANUFACTURER;
        this.model = Build.MODEL;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" FM/");
        stringBuilder.append(encodeValue(this.factory));
        stringBuilder.append(i.b);
        stringBuilder.append(encodeValue(this.model));
        return stringBuilder.toString();
    }

    public String generationSDIMark() {
        this.uuid = SessionManager.getDefault().getUUId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" SDI/");
        stringBuilder.append(this.uuid);
        return stringBuilder.toString();
    }

    public String generationNEMark(Context context) {
        this.network = NetworkUtils.getNetText();
        if (this.network.equals("无网络") != null) {
            this.network = "UNKNOW";
        }
        context = new StringBuilder();
        context.append(" NE/");
        context.append(this.network);
        return context.toString();
    }

    public String generationLANGMark(Context context) {
        this.language = DeviceUtils.getLanguage(context);
        context = new StringBuilder();
        context.append(" LANG/");
        context.append(this.language);
        return context.toString();
    }

    public String getMarkInfo() {
        Context app = AppManager.getAppManager().getApp();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(generationAppMark(app));
        stringBuilder.append(generationSYSMark());
        stringBuilder.append(generationFMMark());
        stringBuilder.append(generationSDIMark());
        stringBuilder.append(generationNEMark(app));
        stringBuilder.append(generationLANGMark(app));
        return stringBuilder.toString();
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
