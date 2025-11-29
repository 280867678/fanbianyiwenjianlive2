package com.tencent.beacon.core.info;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.beacon.base.net.p033c.NetUtils;
import com.tencent.beacon.p023a.p026c.AppInfo;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p026c.DeviceInfo;
import com.tencent.beacon.qimei.QimeiSDK;

/* loaded from: classes2.dex */
public class BeaconPubParams {
    public static BeaconPubParams sParamsHolder;
    public String allSsid;
    public String androidId;
    public String appFirstInstallTime;
    public String appLastUpdatedTime;
    public String appVersion;
    public String beaconId;
    public String boundleId;
    public String brand;
    public String cid;
    public Context context;
    public String dpi;
    public String dtImei2;
    public String dtMeid;
    public String dtMf;
    public String fingerprint;
    public String gpu;
    public String hardwareOs;
    public String imei;
    public String imsi;
    public String isRooted;
    public String language;
    public String mac;
    public String model;
    public String modelApn;
    public String networkType;
    public String osVersion;
    public String platform;
    public String productId;
    public String qimei;
    public String resolution;
    public String sdkId;
    public String sdkVersion;
    public String wifiMac;
    public String wifiSsid;

    public BeaconPubParams(Context context) {
        this.context = context;
        init(context);
    }

    public static synchronized BeaconPubParams getPubParams(Context context) {
        BeaconPubParams beaconPubParams;
        synchronized (BeaconPubParams.class) {
            if (sParamsHolder == null) {
                synchronized (BeaconPubParams.class) {
                    if (sParamsHolder == null) {
                        sParamsHolder = new BeaconPubParams(context);
                    }
                }
            }
            sParamsHolder.refresh();
            beaconPubParams = sParamsHolder;
        }
        return beaconPubParams;
    }

    private void init(Context context) {
        if (context != context.getApplicationContext()) {
            context = context.getApplicationContext();
        }
        BeaconInfo d = BeaconInfo.m13006d();
        d.m13014a(context);
        DeviceInfo k = DeviceInfo.m12984k();
        this.appVersion = AppInfo.m13033a();
        this.boundleId = AppInfo.m13029b();
        this.sdkId = d.m13002h();
        this.sdkVersion = d.m13001i();
        this.productId = d.m13004f();
        this.beaconId = QimeiSDK.getInstance().getBeaconIdInfo();
        this.appFirstInstallTime = AppInfo.m13032a(context);
        this.appLastUpdatedTime = k.m12995a(context);
        this.platform = String.valueOf((int) d.m13003g());
        this.dtMf = k.m12980o();
        this.osVersion = k.m12975t();
        this.hardwareOs = k.m12989f() + "_" + k.m12990e();
        this.brand = Build.BRAND;
        this.model = Build.MODEL;
        this.language = k.m12982m();
        this.resolution = k.m12974u();
        this.dpi = String.valueOf(k.m12972w());
        this.gpu = "";
        this.isRooted = k.m12983l() ? "1" : "0";
        this.fingerprint = k.m12973v();
        this.qimei = QimeiSDK.getInstance().getQimeiInternal();
        this.mac = k.m12981n();
        this.wifiMac = k.m12970y();
        this.wifiSsid = k.m12969z();
        this.allSsid = k.m12992c();
        this.cid = k.m12978q();
    }

    private void refresh() {
        DeviceInfo k = DeviceInfo.m12984k();
        this.networkType = k.m12977r();
        this.modelApn = NetUtils.m12774c();
        if (TextUtils.isEmpty(this.imei)) {
            this.imei = k.m12987h();
        }
        if (TextUtils.isEmpty(this.dtImei2)) {
            this.dtImei2 = k.m12986i();
        }
        if (TextUtils.isEmpty(this.dtMeid)) {
            this.dtMeid = k.m12979p();
        }
        if (TextUtils.isEmpty(this.imsi)) {
            this.imsi = k.m12985j();
        }
        if (TextUtils.isEmpty(this.androidId)) {
            this.androidId = k.m12991d();
        }
    }

    public String getAllSsid() {
        return this.allSsid;
    }

    public String getAndroidId() {
        return this.androidId;
    }

    public String getAppFirstInstallTime() {
        return this.appFirstInstallTime;
    }

    public String getAppLastUpdatedTime() {
        return this.appLastUpdatedTime;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getBeaconId() {
        return this.beaconId;
    }

    public String getBoundleId() {
        return this.boundleId;
    }

    public String getBrand() {
        return this.brand;
    }

    public String getCid() {
        return this.cid;
    }

    public String getDpi() {
        return this.dpi;
    }

    public String getDtImei2() {
        return this.dtImei2;
    }

    public String getDtMeid() {
        return this.dtMeid;
    }

    public String getDtMf() {
        return this.dtMf;
    }

    public String getFingerprint() {
        return this.fingerprint;
    }

    public String getHardwareOs() {
        return this.hardwareOs;
    }

    public String getImei() {
        return this.imei;
    }

    public String getImsi() {
        return this.imsi;
    }

    public String getIsRooted() {
        return this.isRooted;
    }

    public String getLanguage() {
        return this.language;
    }

    public String getMac() {
        return this.mac;
    }

    public String getModel() {
        return this.model;
    }

    public String getModelApn() {
        return this.modelApn;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public String getPlatform() {
        return this.platform;
    }

    public String getProductId() {
        return this.productId;
    }

    public String getQimei() {
        return this.qimei;
    }

    public String getResolution() {
        return this.resolution;
    }

    public String getSdkId() {
        return this.sdkId;
    }

    public String getSdkVersion() {
        return this.sdkVersion;
    }

    public String getWifiMac() {
        return this.wifiMac;
    }

    public String getWifiSsid() {
        return this.wifiSsid;
    }

    public String toString() {
        return super.toString();
    }
}
