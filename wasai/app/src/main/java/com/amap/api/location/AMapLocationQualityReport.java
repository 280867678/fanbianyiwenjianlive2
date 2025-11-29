package com.amap.api.location;

import com.amap.api.location.AMapLocationClientOption;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.p232b.C2607cm;

/* loaded from: classes.dex */
public class AMapLocationQualityReport implements Cloneable {
    public static final int GPS_STATUS_MODE_SAVING = 3;
    public static final int GPS_STATUS_NOGPSPERMISSION = 4;
    public static final int GPS_STATUS_NOGPSPROVIDER = 1;
    public static final int GPS_STATUS_OFF = 2;
    public static final int GPS_STATUS_OK = 0;

    /* renamed from: b */
    private boolean f11871b = false;

    /* renamed from: c */
    private int f11872c = 2;

    /* renamed from: d */
    private int f11873d = 0;

    /* renamed from: e */
    private String f11874e = GrsBaseInfo.CountryCodeSource.UNKNOWN;

    /* renamed from: f */
    private long f11875f = 0;

    /* renamed from: a */
    AMapLocationClientOption.AMapLocationMode f11870a = AMapLocationClientOption.AMapLocationMode.Hight_Accuracy;

    /* JADX INFO: Access modifiers changed from: protected */
    public AMapLocationQualityReport clone() {
        AMapLocationQualityReport aMapLocationQualityReport = new AMapLocationQualityReport();
        try {
            super.clone();
        } catch (Throwable unused) {
        }
        try {
            aMapLocationQualityReport.setGpsStatus(this.f11872c);
            aMapLocationQualityReport.setGPSSatellites(this.f11873d);
            aMapLocationQualityReport.setWifiAble(this.f11871b);
            aMapLocationQualityReport.setNetUseTime(this.f11875f);
            aMapLocationQualityReport.setNetworkType(this.f11874e);
            aMapLocationQualityReport.setLocationMode(this.f11870a);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocationQualityReport", "clone");
        }
        return aMapLocationQualityReport;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getAdviseMessage() {
        /*
            r3 = this;
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            com.amap.api.location.AMapLocationClientOption$AMapLocationMode r1 = r3.f11870a
            com.amap.api.location.AMapLocationClientOption$AMapLocationMode r2 = com.amap.api.location.AMapLocationClientOption.AMapLocationMode.Battery_Saving
            if (r1 == r2) goto L_0x0030
            int r1 = r3.f11872c
            if (r1 == 0) goto L_0x0022
            switch(r1) {
                case 1: goto L_0x001c;
                case 2: goto L_0x0019;
                case 3: goto L_0x0016;
                case 4: goto L_0x0013;
                default: goto L_0x0012;
            }
        L_0x0012:
            goto L_0x0030
        L_0x0013:
            java.lang.String r1 = "您的设置禁用了GPS定位权限，开启GPS定位权限有助于提高定位的精确度\n"
            goto L_0x001e
        L_0x0016:
            java.lang.String r1 = "您的设备当前设置的定位模式不包含GPS定位，选择包含GPS模式的定位模式有助于提高定位的精确度\n"
            goto L_0x001e
        L_0x0019:
            java.lang.String r1 = "您的设备关闭了GPS定位功能，开启GPS定位功能有助于提高定位的精确度\n"
            goto L_0x001e
        L_0x001c:
            java.lang.String r1 = "您的设备没有GPS模块或者GPS模块异常，无法进行GPS定位\n"
        L_0x001e:
            r0.append(r1)
            goto L_0x0030
        L_0x0022:
            com.amap.api.location.AMapLocationClientOption$AMapLocationMode r1 = r3.f11870a
            com.amap.api.location.AMapLocationClientOption$AMapLocationMode r2 = com.amap.api.location.AMapLocationClientOption.AMapLocationMode.Device_Sensors
            if (r1 != r2) goto L_0x0030
            int r1 = r3.f11873d
            r2 = 4
            if (r1 >= r2) goto L_0x0030
            java.lang.String r1 = "当前GPS信号弱，位置更新可能会延迟\n"
            goto L_0x001e
        L_0x0030:
            com.amap.api.location.AMapLocationClientOption$AMapLocationMode r1 = r3.f11870a
            com.amap.api.location.AMapLocationClientOption$AMapLocationMode r2 = com.amap.api.location.AMapLocationClientOption.AMapLocationMode.Device_Sensors
            if (r1 == r2) goto L_0x005c
            java.lang.String r1 = "DISCONNECTED"
            java.lang.String r2 = r3.f11874e
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0046
            java.lang.String r1 = "您的设备未连接到网络，无法进行网络定位\n"
        L_0x0042:
            r0.append(r1)
            goto L_0x0053
        L_0x0046:
            java.lang.String r1 = "2G"
            java.lang.String r2 = r3.f11874e
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0053
            java.lang.String r1 = "您的设备网络状态不太好，网络定位可能会有延迟\n"
            goto L_0x0042
        L_0x0053:
            boolean r1 = r3.f11871b
            if (r1 != 0) goto L_0x005c
            java.lang.String r1 = "您的设备WIFI开关已关闭，打开WIFI开关有助于提高定位的成功率\n"
            r0.append(r1)
        L_0x005c:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.location.AMapLocationQualityReport.getAdviseMessage():java.lang.String");
    }

    public int getGPSSatellites() {
        return this.f11873d;
    }

    public int getGPSStatus() {
        return this.f11872c;
    }

    public long getNetUseTime() {
        return this.f11875f;
    }

    public String getNetworkType() {
        return this.f11874e;
    }

    public boolean isWifiAble() {
        return this.f11871b;
    }

    public void setGPSSatellites(int i) {
        this.f11873d = i;
    }

    public void setGpsStatus(int i) {
        this.f11872c = i;
    }

    public void setLocationMode(AMapLocationClientOption.AMapLocationMode aMapLocationMode) {
        this.f11870a = aMapLocationMode;
    }

    public void setNetUseTime(long j) {
        this.f11875f = j;
    }

    public void setNetworkType(String str) {
        this.f11874e = str;
    }

    public void setWifiAble(boolean z) {
        this.f11871b = z;
    }
}
