package com.huawei.hms.p331i.p333b;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.huawei.hms.framework.common.SystemPropUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.support.p344d.HMSLog;
import com.tencent.cos.xml.BuildConfig;
import java.util.Locale;

/* renamed from: com.huawei.hms.i.b.a */
/* loaded from: classes.dex */
public class CountryCodeBean {

    /* renamed from: b */
    private String f16015b;

    /* renamed from: a */
    private String f16014a = GrsBaseInfo.CountryCodeSource.UNKNOWN;

    /* renamed from: c */
    private boolean f16016c = false;

    public CountryCodeBean(Context context, boolean z) {
        this.f16015b = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        m8298a(context, z);
        this.f16015b = this.f16015b.toUpperCase(Locale.ENGLISH);
    }

    /* renamed from: a */
    public String m8299a() {
        return this.f16015b;
    }

    /* renamed from: a */
    private void m8298a(Context context, boolean z) {
        if (context != null) {
            try {
                m8294d();
                if (m8297b()) {
                    HMSLog.m7977b("CountryCodeBean", "getCountryCode get country code from VENDOR_COUNTRY");
                    return;
                }
                m8296b(context, z);
                if (m8297b()) {
                    HMSLog.m7977b("CountryCodeBean", "getCountryCode get country code from SIM_COUNTRY");
                    return;
                }
                m8293e();
                if (m8297b()) {
                    HMSLog.m7977b("CountryCodeBean", "getCountryCode get country code from LOCALE_INFO");
                }
            } catch (Exception unused) {
                HMSLog.m7976c("CountryCodeBean", "get CountryCode error");
            }
        } else {
            throw new NullPointerException("context must be not null.Please provide app's Context");
        }
    }

    /* renamed from: b */
    private boolean m8297b() {
        return !GrsBaseInfo.CountryCodeSource.UNKNOWN.equals(this.f16015b);
    }

    /* renamed from: c */
    private void m8295c() {
        String str = this.f16015b;
        if (str == null || str.length() != 2) {
            this.f16015b = GrsBaseInfo.CountryCodeSource.UNKNOWN;
            this.f16014a = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
    }

    /* renamed from: d */
    private void m8294d() {
        this.f16014a = GrsBaseInfo.CountryCodeSource.VENDOR_COUNTRY;
        this.f16015b = SystemPropUtils.getProperty("get", "ro.hw.country", "android.os.SystemProperties", GrsBaseInfo.CountryCodeSource.UNKNOWN);
        if (BuildConfig.FLAVOR.equalsIgnoreCase(this.f16015b)) {
            this.f16016c = true;
        }
        if ("eu".equalsIgnoreCase(this.f16015b) || "la".equalsIgnoreCase(this.f16015b)) {
            this.f16015b = GrsBaseInfo.CountryCodeSource.UNKNOWN;
            this.f16014a = GrsBaseInfo.CountryCodeSource.UNKNOWN;
            return;
        }
        m8295c();
    }

    /* renamed from: b */
    private void m8296b(Context context, boolean z) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService("phone");
        if (telephonyManager != null) {
            if (!z || telephonyManager.getPhoneType() == 2) {
                HMSLog.m7977b("CountryCodeBean", "getCountryCode get country code from SIM_COUNTRY");
                this.f16015b = telephonyManager.getSimCountryIso();
                this.f16014a = GrsBaseInfo.CountryCodeSource.SIM_COUNTRY;
            } else {
                HMSLog.m7977b("CountryCodeBean", "getCountryCode get country code from NETWORK_COUNTRY");
                this.f16015b = telephonyManager.getNetworkCountryIso();
                this.f16014a = GrsBaseInfo.CountryCodeSource.NETWORK_COUNTRY;
            }
        }
        m8295c();
    }

    /* renamed from: e */
    private void m8293e() {
        this.f16015b = SystemPropUtils.getProperty("get", "ro.product.locale.region", "android.os.SystemProperties", GrsBaseInfo.CountryCodeSource.UNKNOWN);
        this.f16014a = GrsBaseInfo.CountryCodeSource.LOCALE_INFO;
        if (!"cn".equalsIgnoreCase(this.f16015b) && !this.f16016c) {
            HMSLog.m7976c("CountryCodeBean", "countryCode from system language is not reliable.");
            this.f16015b = GrsBaseInfo.CountryCodeSource.UNKNOWN;
            this.f16014a = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
    }
}
