package com.youdao.sdk.common;

import android.content.Context;
import com.youdao.sdk.app.other.AbstractC8953t;
import com.youdao.sdk.app.other.C8939h;
import com.youdao.sdk.app.other.C8955v;
import java.util.Map;
import kbuild.autoconf;

/* loaded from: classes10.dex */
public class YDUrlGenerator extends AbstractC8953t {
    public YDUrlGenerator(Context context) {
        super(context);
    }

    @Override // com.youdao.sdk.app.other.AbstractC8953t
    public YDUrlGenerator withAppKey(String str) {
        this.appKey = str;
        return this;
    }

    @Override // com.youdao.sdk.app.other.AbstractC8953t
    public Map<String, String> generateUrlMap() {
        setAppKey(this.appKey);
        setKeywords(this.mKeywords);
        C8939h a = C8939h.m211a(this.mContext);
        setSdkVersion(a.m193o());
        setApiVersion(a.m192p());
        setDeviceInfo(a.m196l(), a.m195m(), a.m194n());
        setUdid(a.m199i());
        setAUid(a.m198j());
        setTimezone(C8955v.m170c());
        setOrientation(a.m212a());
        setDensity(a.m204e());
        String f = a.m202f();
        setMccCode(f);
        setMncCode(f);
        setImei(a.m208c());
        setIsoCountryCode(a.m201g());
        setCarrierName(a.m200h());
        setNetworkType(a.m210b());
        setDetailNetworkType(a.m206d());
        setAppVersion(a.m191q());
        setPackage(a.m190r());
        setOsType();
        setWifi();
        setScreen(a.m197k());
        return this.parameters;
    }

    protected void setOsType() {
        addParam("osType", autoconf.CONFIG_USERLAND_NAME);
    }

    protected void setScreen(String str) {
        addParam("screen", str);
    }

    @Override // com.youdao.sdk.app.other.AbstractC8953t
    protected void setSdkVersion(String str) {
        addParam("sdkversion", str);
    }

    @Override // com.youdao.sdk.app.other.AbstractC8938g
    protected void setApiVersion(String str) {
        addParam("version", str);
    }
}
