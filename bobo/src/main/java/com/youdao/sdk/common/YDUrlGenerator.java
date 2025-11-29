package com.youdao.sdk.common;

import android.content.Context;
import com.youdao.sdk.app.other.h;
import com.youdao.sdk.app.other.t;
import com.youdao.sdk.app.other.v;
import java.util.Map;
import kbuild.autoconf;

public class YDUrlGenerator extends t {
    public YDUrlGenerator(Context context) {
        super(context);
    }

    @Override // com.youdao.sdk.app.other.t
    public YDUrlGenerator withAppKey(String str) {
        this.appKey = str;
        return this;
    }

    @Override // com.youdao.sdk.app.other.t
    public Map<String, String> generateUrlMap() {
        setAppKey(this.appKey);
        setKeywords(this.mKeywords);
        h a = h.a(this.mContext);
        setSdkVersion(a.o());
        setApiVersion(a.p());
        setDeviceInfo(a.l(), a.m(), a.n());
        setUdid(a.i());
        setAUid(a.j());
        setTimezone(v.c());
        setOrientation(a.a());
        setDensity(a.e());
        String f = a.f();
        setMccCode(f);
        setMncCode(f);
        setImei(a.c());
        setIsoCountryCode(a.g());
        setCarrierName(a.h());
        setNetworkType(a.b());
        setDetailNetworkType(a.d());
        setAppVersion(a.q());
        setPackage(a.r());
        setOsType();
        setWifi();
        setScreen(a.k());
        return this.parameters;
    }

    /* access modifiers changed from: protected */
    public void setOsType() {
        addParam("osType", autoconf.CONFIG_USERLAND_NAME);
    }

    /* access modifiers changed from: protected */
    public void setScreen(String str) {
        addParam("screen", str);
    }

    /* access modifiers changed from: protected */
    @Override // com.youdao.sdk.app.other.t
    public void setSdkVersion(String str) {
        addParam("sdkversion", str);
    }

    /* access modifiers changed from: protected */
    @Override // com.youdao.sdk.app.other.g
    public void setApiVersion(String str) {
        addParam("version", str);
    }
}
