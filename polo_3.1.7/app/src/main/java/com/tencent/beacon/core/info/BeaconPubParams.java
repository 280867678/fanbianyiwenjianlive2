package com.tencent.beacon.core.info;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.beacon.a.c.b;
import com.tencent.beacon.a.c.c;
import com.tencent.beacon.a.c.e;
import com.tencent.beacon.base.net.c.d;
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
        c d2 = c.d();
        d2.a(context);
        e k = e.k();
        this.appVersion = b.a();
        this.boundleId = b.b();
        this.sdkId = d2.h();
        this.sdkVersion = d2.i();
        this.productId = d2.f();
        this.beaconId = QimeiSDK.getInstance().getBeaconIdInfo();
        this.appFirstInstallTime = b.a(context);
        this.appLastUpdatedTime = k.a(context);
        this.platform = String.valueOf((int) d2.g());
        this.dtMf = k.o();
        this.osVersion = k.t();
        this.hardwareOs = k.f() + "_" + k.e();
        this.brand = Build.BRAND;
        this.model = Build.MODEL;
        this.language = k.m();
        this.resolution = k.u();
        this.dpi = String.valueOf(k.w());
        this.gpu = "";
        this.isRooted = k.l() ? "1" : "0";
        this.fingerprint = k.v();
        this.qimei = QimeiSDK.getInstance().getQimeiInternal();
        this.mac = k.n();
        this.wifiMac = k.y();
        this.wifiSsid = k.z();
        this.allSsid = k.c();
        this.cid = k.q();
    }

    private void refresh() {
        e k = e.k();
        this.networkType = k.r();
        this.modelApn = d.c();
        if (TextUtils.isEmpty(this.imei)) {
            this.imei = k.h();
        }
        if (TextUtils.isEmpty(this.dtImei2)) {
            this.dtImei2 = k.i();
        }
        if (TextUtils.isEmpty(this.dtMeid)) {
            this.dtMeid = k.p();
        }
        if (TextUtils.isEmpty(this.imsi)) {
            this.imsi = k.j();
        }
        if (TextUtils.isEmpty(this.androidId)) {
            this.androidId = k.d();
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
