package com.youdao.sdk.common;

import android.content.Context;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.youdao.sdk.app.other.AbstractC4833t;
import com.youdao.sdk.app.other.C4827h;
import com.youdao.sdk.app.other.C4835v;
import java.util.Map;

public class YDUrlGenerator extends AbstractC4833t {
    public YDUrlGenerator(Context context) {
        super(context);
    }

    public YDUrlGenerator withAppKey(String str) {
        this.appKey = str;
        return this;
    }

    public Map<String, String> generateUrlMap() {
        setAppKey(this.appKey);
        setKeywords(this.mKeywords);
        C4827h a = C4827h.m3167a(this.mContext);
        setSdkVersion(a.mo53233o());
        setApiVersion(a.mo53234p());
        setDeviceInfo(a.mo53230l(), a.mo53231m(), a.mo53232n());
        setUdid(a.mo53227i());
        setAUid(a.mo53228j());
        setTimezone(C4835v.m3201c());
        setOrientation(a.mo53219a());
        setDensity(a.mo53223e());
        String f = a.mo53224f();
        setMccCode(f);
        setMncCode(f);
        setImei(a.mo53221c());
        setIsoCountryCode(a.mo53225g());
        setCarrierName(a.mo53226h());
        setNetworkType(a.mo53220b());
        setDetailNetworkType(a.mo53222d());
        setAppVersion(a.mo53235q());
        setPackage(a.mo53236r());
        setOsType();
        setWifi();
        setScreen(a.mo53229k());
        return this.parameters;
    }

    /* access modifiers changed from: protected */
    public void setOsType() {
        addParam("osType", "Android");
    }

    /* access modifiers changed from: protected */
    public void setScreen(String str) {
        addParam("screen", str);
    }

    /* access modifiers changed from: protected */
    public void setSdkVersion(String str) {
        addParam("sdkversion", str);
    }

    /* access modifiers changed from: protected */
    public void setApiVersion(String str) {
        addParam(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, str);
    }
}
