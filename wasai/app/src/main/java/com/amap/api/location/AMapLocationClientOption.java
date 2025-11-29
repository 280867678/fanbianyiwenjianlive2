package com.amap.api.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.p232b.C2607cm;
import com.tencent.imsdk.BaseConstants;

/* loaded from: classes.dex */
public class AMapLocationClientOption implements Parcelable, Cloneable {

    /* renamed from: b */
    private long f11843b;

    /* renamed from: c */
    private long f11844c;

    /* renamed from: d */
    private boolean f11845d;

    /* renamed from: e */
    private boolean f11846e;

    /* renamed from: f */
    private boolean f11847f;

    /* renamed from: g */
    private boolean f11848g;

    /* renamed from: h */
    private boolean f11849h;

    /* renamed from: i */
    private AMapLocationMode f11850i;

    /* renamed from: k */
    private boolean f11851k;

    /* renamed from: l */
    private boolean f11852l;

    /* renamed from: m */
    private boolean f11853m;

    /* renamed from: n */
    private boolean f11854n;

    /* renamed from: o */
    private boolean f11855o;

    /* renamed from: p */
    private boolean f11856p;

    /* renamed from: q */
    private boolean f11857q;

    /* renamed from: r */
    private long f11858r;

    /* renamed from: s */
    private GeoLanguage f11859s;

    /* renamed from: u */
    private float f11860u;

    /* renamed from: v */
    private AMapLocationPurpose f11861v;

    /* renamed from: j */
    private static AMapLocationProtocol f11841j = AMapLocationProtocol.HTTP;

    /* renamed from: a */
    static String f11840a = "";

    /* renamed from: t */
    private static boolean f11842t = true;
    public static final Parcelable.Creator<AMapLocationClientOption> CREATOR = new Parcelable.Creator<AMapLocationClientOption>() { // from class: com.amap.api.location.AMapLocationClientOption.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AMapLocationClientOption createFromParcel(Parcel parcel) {
            return new AMapLocationClientOption(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ AMapLocationClientOption[] newArray(int i) {
            return new AMapLocationClientOption[i];
        }
    };
    public static boolean OPEN_ALWAYS_SCAN_WIFI = true;

    /* loaded from: classes.dex */
    public enum AMapLocationMode {
        Battery_Saving,
        Device_Sensors,
        Hight_Accuracy
    }

    /* loaded from: classes.dex */
    public enum AMapLocationProtocol {
        HTTP(0),
        HTTPS(1);
        

        /* renamed from: a */
        private int f11865a;

        AMapLocationProtocol(int i) {
            this.f11865a = i;
        }

        public final int getValue() {
            return this.f11865a;
        }
    }

    /* loaded from: classes.dex */
    public enum AMapLocationPurpose {
        SignIn,
        Transport,
        Sport
    }

    /* loaded from: classes.dex */
    public enum GeoLanguage {
        DEFAULT,
        ZH,
        EN
    }

    public AMapLocationClientOption() {
        this.f11843b = 2000L;
        this.f11844c = C2607cm.f12958f;
        this.f11845d = false;
        this.f11846e = true;
        this.f11847f = true;
        this.f11848g = true;
        this.f11849h = true;
        this.f11850i = AMapLocationMode.Hight_Accuracy;
        this.f11851k = false;
        this.f11852l = false;
        this.f11853m = true;
        this.f11854n = true;
        this.f11855o = false;
        this.f11856p = false;
        this.f11857q = true;
        this.f11858r = BaseConstants.DEFAULT_MSG_TIMEOUT;
        this.f11859s = GeoLanguage.DEFAULT;
        this.f11860u = 0.0f;
        this.f11861v = null;
    }

    protected AMapLocationClientOption(Parcel parcel) {
        this.f11843b = 2000L;
        this.f11844c = C2607cm.f12958f;
        boolean z = false;
        this.f11845d = false;
        this.f11846e = true;
        this.f11847f = true;
        this.f11848g = true;
        this.f11849h = true;
        this.f11850i = AMapLocationMode.Hight_Accuracy;
        this.f11851k = false;
        this.f11852l = false;
        this.f11853m = true;
        this.f11854n = true;
        this.f11855o = false;
        this.f11856p = false;
        this.f11857q = true;
        this.f11858r = BaseConstants.DEFAULT_MSG_TIMEOUT;
        this.f11859s = GeoLanguage.DEFAULT;
        this.f11860u = 0.0f;
        AMapLocationPurpose aMapLocationPurpose = null;
        this.f11861v = null;
        this.f11843b = parcel.readLong();
        this.f11844c = parcel.readLong();
        this.f11845d = parcel.readByte() != 0;
        this.f11846e = parcel.readByte() != 0;
        this.f11847f = parcel.readByte() != 0;
        this.f11848g = parcel.readByte() != 0;
        this.f11849h = parcel.readByte() != 0;
        int readInt = parcel.readInt();
        this.f11850i = readInt == -1 ? AMapLocationMode.Hight_Accuracy : AMapLocationMode.values()[readInt];
        this.f11851k = parcel.readByte() != 0;
        this.f11852l = parcel.readByte() != 0;
        this.f11853m = parcel.readByte() != 0;
        this.f11854n = parcel.readByte() != 0;
        this.f11855o = parcel.readByte() != 0;
        this.f11856p = parcel.readByte() != 0;
        this.f11857q = parcel.readByte() != 0;
        this.f11858r = parcel.readLong();
        int readInt2 = parcel.readInt();
        f11841j = readInt2 == -1 ? AMapLocationProtocol.HTTP : AMapLocationProtocol.values()[readInt2];
        int readInt3 = parcel.readInt();
        this.f11859s = readInt3 == -1 ? GeoLanguage.DEFAULT : GeoLanguage.values()[readInt3];
        f11842t = parcel.readByte() != 0;
        this.f11860u = parcel.readFloat();
        int readInt4 = parcel.readInt();
        this.f11861v = readInt4 != -1 ? AMapLocationPurpose.values()[readInt4] : aMapLocationPurpose;
        OPEN_ALWAYS_SCAN_WIFI = parcel.readByte() != 0 ? true : z;
    }

    public static String getAPIKEY() {
        return f11840a;
    }

    public static boolean isDownloadCoordinateConvertLibrary() {
        return f11842t;
    }

    public static boolean isOpenAlwaysScanWifi() {
        return OPEN_ALWAYS_SCAN_WIFI;
    }

    public static void setDownloadCoordinateConvertLibrary(boolean z) {
        f11842t = z;
    }

    public static void setLocationProtocol(AMapLocationProtocol aMapLocationProtocol) {
        f11841j = aMapLocationProtocol;
    }

    public static void setOpenAlwaysScanWifi(boolean z) {
        OPEN_ALWAYS_SCAN_WIFI = z;
    }

    public AMapLocationClientOption clone() {
        try {
            super.clone();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        aMapLocationClientOption.f11843b = this.f11843b;
        aMapLocationClientOption.f11845d = this.f11845d;
        aMapLocationClientOption.f11850i = this.f11850i;
        aMapLocationClientOption.f11846e = this.f11846e;
        aMapLocationClientOption.f11851k = this.f11851k;
        aMapLocationClientOption.f11852l = this.f11852l;
        aMapLocationClientOption.f11847f = this.f11847f;
        aMapLocationClientOption.f11848g = this.f11848g;
        aMapLocationClientOption.f11844c = this.f11844c;
        aMapLocationClientOption.f11853m = this.f11853m;
        aMapLocationClientOption.f11854n = this.f11854n;
        aMapLocationClientOption.f11855o = this.f11855o;
        aMapLocationClientOption.f11856p = isSensorEnable();
        aMapLocationClientOption.f11857q = isWifiScan();
        aMapLocationClientOption.f11858r = this.f11858r;
        setLocationProtocol(getLocationProtocol());
        aMapLocationClientOption.f11859s = this.f11859s;
        setDownloadCoordinateConvertLibrary(isDownloadCoordinateConvertLibrary());
        aMapLocationClientOption.f11860u = this.f11860u;
        aMapLocationClientOption.f11861v = this.f11861v;
        setOpenAlwaysScanWifi(isOpenAlwaysScanWifi());
        return aMapLocationClientOption;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getDeviceModeDistanceFilter() {
        return this.f11860u;
    }

    public GeoLanguage getGeoLanguage() {
        return this.f11859s;
    }

    public long getHttpTimeOut() {
        return this.f11844c;
    }

    public long getInterval() {
        return this.f11843b;
    }

    public long getLastLocationLifeCycle() {
        return this.f11858r;
    }

    public AMapLocationMode getLocationMode() {
        return this.f11850i;
    }

    public AMapLocationProtocol getLocationProtocol() {
        return f11841j;
    }

    public AMapLocationPurpose getLocationPurpose() {
        return this.f11861v;
    }

    public boolean isGpsFirst() {
        return this.f11852l;
    }

    public boolean isKillProcess() {
        return this.f11851k;
    }

    public boolean isLocationCacheEnable() {
        return this.f11854n;
    }

    public boolean isMockEnable() {
        return this.f11846e;
    }

    public boolean isNeedAddress() {
        return this.f11847f;
    }

    public boolean isOffset() {
        return this.f11853m;
    }

    public boolean isOnceLocation() {
        return this.f11845d;
    }

    public boolean isOnceLocationLatest() {
        return this.f11855o;
    }

    public boolean isSensorEnable() {
        return this.f11856p;
    }

    public boolean isWifiActiveScan() {
        return this.f11848g;
    }

    public boolean isWifiScan() {
        return this.f11857q;
    }

    public AMapLocationClientOption setDeviceModeDistanceFilter(float f) {
        this.f11860u = f;
        return this;
    }

    public AMapLocationClientOption setGeoLanguage(GeoLanguage geoLanguage) {
        this.f11859s = geoLanguage;
        return this;
    }

    public AMapLocationClientOption setGpsFirst(boolean z) {
        this.f11852l = z;
        return this;
    }

    public AMapLocationClientOption setHttpTimeOut(long j) {
        this.f11844c = j;
        return this;
    }

    public AMapLocationClientOption setInterval(long j) {
        if (j <= 800) {
            j = 800;
        }
        this.f11843b = j;
        return this;
    }

    public AMapLocationClientOption setKillProcess(boolean z) {
        this.f11851k = z;
        return this;
    }

    public AMapLocationClientOption setLastLocationLifeCycle(long j) {
        this.f11858r = j;
        return this;
    }

    public AMapLocationClientOption setLocationCacheEnable(boolean z) {
        this.f11854n = z;
        return this;
    }

    public AMapLocationClientOption setLocationMode(AMapLocationMode aMapLocationMode) {
        this.f11850i = aMapLocationMode;
        return this;
    }

    public AMapLocationClientOption setLocationPurpose(AMapLocationPurpose aMapLocationPurpose) {
        this.f11861v = aMapLocationPurpose;
        if (aMapLocationPurpose != null) {
            switch (aMapLocationPurpose) {
                case SignIn:
                    this.f11850i = AMapLocationMode.Hight_Accuracy;
                    this.f11845d = true;
                    this.f11855o = true;
                    this.f11852l = false;
                    this.f11846e = false;
                    this.f11857q = true;
                    break;
                case Transport:
                case Sport:
                    this.f11850i = AMapLocationMode.Hight_Accuracy;
                    this.f11845d = false;
                    this.f11855o = false;
                    this.f11852l = true;
                    this.f11846e = false;
                    this.f11857q = true;
                    break;
            }
        }
        return this;
    }

    public AMapLocationClientOption setMockEnable(boolean z) {
        this.f11846e = z;
        return this;
    }

    public AMapLocationClientOption setNeedAddress(boolean z) {
        this.f11847f = z;
        return this;
    }

    public AMapLocationClientOption setOffset(boolean z) {
        this.f11853m = z;
        return this;
    }

    public AMapLocationClientOption setOnceLocation(boolean z) {
        this.f11845d = z;
        return this;
    }

    public AMapLocationClientOption setOnceLocationLatest(boolean z) {
        this.f11855o = z;
        return this;
    }

    public AMapLocationClientOption setSensorEnable(boolean z) {
        this.f11856p = z;
        return this;
    }

    public AMapLocationClientOption setWifiActiveScan(boolean z) {
        this.f11848g = z;
        this.f11849h = z;
        return this;
    }

    public AMapLocationClientOption setWifiScan(boolean z) {
        this.f11857q = z;
        this.f11848g = this.f11857q ? this.f11849h : false;
        return this;
    }

    public String toString() {
        return "interval:" + String.valueOf(this.f11843b) + "#isOnceLocation:" + String.valueOf(this.f11845d) + "#locationMode:" + String.valueOf(this.f11850i) + "#locationProtocol:" + String.valueOf(f11841j) + "#isMockEnable:" + String.valueOf(this.f11846e) + "#isKillProcess:" + String.valueOf(this.f11851k) + "#isGpsFirst:" + String.valueOf(this.f11852l) + "#isNeedAddress:" + String.valueOf(this.f11847f) + "#isWifiActiveScan:" + String.valueOf(this.f11848g) + "#wifiScan:" + String.valueOf(this.f11857q) + "#httpTimeOut:" + String.valueOf(this.f11844c) + "#isLocationCacheEnable:" + String.valueOf(this.f11854n) + "#isOnceLocationLatest:" + String.valueOf(this.f11855o) + "#sensorEnable:" + String.valueOf(this.f11856p) + "#geoLanguage:" + String.valueOf(this.f11859s) + "#locationPurpose:" + String.valueOf(this.f11861v) + "#";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f11843b);
        parcel.writeLong(this.f11844c);
        parcel.writeByte(this.f11845d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f11846e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f11847f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f11848g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f11849h ? (byte) 1 : (byte) 0);
        AMapLocationMode aMapLocationMode = this.f11850i;
        int i2 = -1;
        parcel.writeInt(aMapLocationMode == null ? -1 : aMapLocationMode.ordinal());
        parcel.writeByte(this.f11851k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f11852l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f11853m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f11854n ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f11855o ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f11856p ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f11857q ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f11858r);
        parcel.writeInt(f11841j == null ? -1 : getLocationProtocol().ordinal());
        GeoLanguage geoLanguage = this.f11859s;
        parcel.writeInt(geoLanguage == null ? -1 : geoLanguage.ordinal());
        parcel.writeByte(f11842t ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.f11860u);
        AMapLocationPurpose aMapLocationPurpose = this.f11861v;
        if (aMapLocationPurpose != null) {
            i2 = aMapLocationPurpose.ordinal();
        }
        parcel.writeInt(i2);
        parcel.writeInt(OPEN_ALWAYS_SCAN_WIFI ? 1 : 0);
    }
}
