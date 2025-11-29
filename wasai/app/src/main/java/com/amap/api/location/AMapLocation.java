package com.amap.api.location;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.amap.api.maps.model.MyLocationStyle;
import com.p232b.C2607cm;
import com.p232b.C2613cu;
import com.tencent.open.SocialConstants;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AMapLocation extends Location implements Parcelable, Cloneable {
    public static final String COORD_TYPE_GCJ02 = "GCJ02";
    public static final String COORD_TYPE_WGS84 = "WGS84";
    public static final Parcelable.Creator<AMapLocation> CREATOR = new Parcelable.Creator<AMapLocation>() { // from class: com.amap.api.location.AMapLocation.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AMapLocation createFromParcel(Parcel parcel) {
            AMapLocation aMapLocation = new AMapLocation((Location) Location.CREATOR.createFromParcel(parcel));
            aMapLocation.f11819h = parcel.readString();
            aMapLocation.f11820i = parcel.readString();
            aMapLocation.f11834w = parcel.readString();
            aMapLocation.f11812a = parcel.readString();
            aMapLocation.f11816e = parcel.readString();
            aMapLocation.f11818g = parcel.readString();
            aMapLocation.f11822k = parcel.readString();
            aMapLocation.f11817f = parcel.readString();
            aMapLocation.f11827p = parcel.readInt();
            aMapLocation.f11828q = parcel.readString();
            aMapLocation.f11813b = parcel.readString();
            boolean z = true;
            aMapLocation.f11810A = parcel.readInt() != 0;
            aMapLocation.f11826o = parcel.readInt() != 0;
            aMapLocation.f11831t = parcel.readDouble();
            aMapLocation.f11829r = parcel.readString();
            aMapLocation.f11830s = parcel.readInt();
            aMapLocation.f11832u = parcel.readDouble();
            if (parcel.readInt() == 0) {
                z = false;
            }
            aMapLocation.f11836y = z;
            aMapLocation.f11825n = parcel.readString();
            aMapLocation.f11821j = parcel.readString();
            aMapLocation.f11815d = parcel.readString();
            aMapLocation.f11823l = parcel.readString();
            aMapLocation.f11833v = parcel.readInt();
            aMapLocation.f11835x = parcel.readInt();
            aMapLocation.f11824m = parcel.readString();
            aMapLocation.f11837z = parcel.readString();
            aMapLocation.f11811B = parcel.readString();
            return aMapLocation;
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ AMapLocation[] newArray(int i) {
            return new AMapLocation[i];
        }
    };
    public static final int ERROR_CODE_AIRPLANEMODE_WIFIOFF = 18;
    public static final int ERROR_CODE_FAILURE_AUTH = 7;
    public static final int ERROR_CODE_FAILURE_CELL = 11;
    public static final int ERROR_CODE_FAILURE_CONNECTION = 4;
    public static final int ERROR_CODE_FAILURE_INIT = 9;
    public static final int ERROR_CODE_FAILURE_LOCATION = 6;
    public static final int ERROR_CODE_FAILURE_LOCATION_PARAMETER = 3;
    public static final int ERROR_CODE_FAILURE_LOCATION_PERMISSION = 12;
    public static final int ERROR_CODE_FAILURE_NOENOUGHSATELLITES = 14;
    public static final int ERROR_CODE_FAILURE_NOWIFIANDAP = 13;
    public static final int ERROR_CODE_FAILURE_PARSER = 5;
    public static final int ERROR_CODE_FAILURE_SIMULATION_LOCATION = 15;
    public static final int ERROR_CODE_FAILURE_WIFI_INFO = 2;
    public static final int ERROR_CODE_INVALID_PARAMETER = 1;
    public static final int ERROR_CODE_NOCGI_WIFIOFF = 19;
    public static final int ERROR_CODE_SERVICE_FAIL = 10;
    public static final int ERROR_CODE_UNKNOWN = 8;
    public static final int GPS_ACCURACY_BAD = 0;
    public static final int GPS_ACCURACY_GOOD = 1;
    public static final int GPS_ACCURACY_UNKNOWN = -1;
    public static final int LOCATION_SUCCESS = 0;
    public static final int LOCATION_TYPE_AMAP = 7;
    public static final int LOCATION_TYPE_CELL = 6;
    public static final int LOCATION_TYPE_FAST = 3;
    public static final int LOCATION_TYPE_FIX_CACHE = 4;
    public static final int LOCATION_TYPE_GPS = 1;
    public static final int LOCATION_TYPE_LAST_LOCATION_CACHE = 9;
    public static final int LOCATION_TYPE_OFFLINE = 8;
    public static final int LOCATION_TYPE_SAME_REQ = 2;
    public static final int LOCATION_TYPE_WIFI = 5;

    /* renamed from: A */
    private boolean f11810A;

    /* renamed from: B */
    private String f11811B;

    /* renamed from: a */
    protected String f11812a;

    /* renamed from: b */
    protected String f11813b;

    /* renamed from: c */
    AMapLocationQualityReport f11814c;

    /* renamed from: d */
    private String f11815d;

    /* renamed from: e */
    private String f11816e;

    /* renamed from: f */
    private String f11817f;

    /* renamed from: g */
    private String f11818g;

    /* renamed from: h */
    private String f11819h;

    /* renamed from: i */
    private String f11820i;

    /* renamed from: j */
    private String f11821j;

    /* renamed from: k */
    private String f11822k;

    /* renamed from: l */
    private String f11823l;

    /* renamed from: m */
    private String f11824m;

    /* renamed from: n */
    private String f11825n;

    /* renamed from: o */
    private boolean f11826o;

    /* renamed from: p */
    private int f11827p;

    /* renamed from: q */
    private String f11828q;

    /* renamed from: r */
    private String f11829r;

    /* renamed from: s */
    private int f11830s;

    /* renamed from: t */
    private double f11831t;

    /* renamed from: u */
    private double f11832u;

    /* renamed from: v */
    private int f11833v;

    /* renamed from: w */
    private String f11834w;

    /* renamed from: x */
    private int f11835x;

    /* renamed from: y */
    private boolean f11836y;

    /* renamed from: z */
    private String f11837z;

    public AMapLocation(Location location) {
        super(location);
        this.f11815d = "";
        this.f11816e = "";
        this.f11817f = "";
        this.f11818g = "";
        this.f11819h = "";
        this.f11820i = "";
        this.f11821j = "";
        this.f11822k = "";
        this.f11823l = "";
        this.f11824m = "";
        this.f11825n = "";
        this.f11826o = true;
        this.f11827p = 0;
        this.f11828q = "success";
        this.f11829r = "";
        this.f11830s = 0;
        this.f11831t = 0.0d;
        this.f11832u = 0.0d;
        this.f11833v = 0;
        this.f11834w = "";
        this.f11835x = -1;
        this.f11836y = false;
        this.f11837z = "";
        this.f11810A = false;
        this.f11812a = "";
        this.f11813b = "";
        this.f11814c = new AMapLocationQualityReport();
        this.f11811B = COORD_TYPE_GCJ02;
        this.f11831t = location.getLatitude();
        this.f11832u = location.getLongitude();
    }

    public AMapLocation(String str) {
        super(str);
        this.f11815d = "";
        this.f11816e = "";
        this.f11817f = "";
        this.f11818g = "";
        this.f11819h = "";
        this.f11820i = "";
        this.f11821j = "";
        this.f11822k = "";
        this.f11823l = "";
        this.f11824m = "";
        this.f11825n = "";
        this.f11826o = true;
        this.f11827p = 0;
        this.f11828q = "success";
        this.f11829r = "";
        this.f11830s = 0;
        this.f11831t = 0.0d;
        this.f11832u = 0.0d;
        this.f11833v = 0;
        this.f11834w = "";
        this.f11835x = -1;
        this.f11836y = false;
        this.f11837z = "";
        this.f11810A = false;
        this.f11812a = "";
        this.f11813b = "";
        this.f11814c = new AMapLocationQualityReport();
        this.f11811B = COORD_TYPE_GCJ02;
    }

    public AMapLocation clone() {
        try {
            super.clone();
        } catch (Throwable unused) {
        }
        AMapLocation aMapLocation = new AMapLocation(this);
        try {
            aMapLocation.setLatitude(this.f11831t);
            aMapLocation.setLongitude(this.f11832u);
            aMapLocation.setAdCode(this.f11819h);
            aMapLocation.setAddress(this.f11820i);
            aMapLocation.setAoiName(this.f11834w);
            aMapLocation.setBuildingId(this.f11812a);
            aMapLocation.setCity(this.f11816e);
            aMapLocation.setCityCode(this.f11818g);
            aMapLocation.setCountry(this.f11822k);
            aMapLocation.setDistrict(this.f11817f);
            aMapLocation.setErrorCode(this.f11827p);
            aMapLocation.setErrorInfo(this.f11828q);
            aMapLocation.setFloor(this.f11813b);
            aMapLocation.setFixLastLocation(this.f11810A);
            aMapLocation.setOffset(this.f11826o);
            aMapLocation.setLocationDetail(this.f11829r);
            aMapLocation.setLocationType(this.f11830s);
            aMapLocation.setMock(this.f11836y);
            aMapLocation.setNumber(this.f11825n);
            aMapLocation.setPoiName(this.f11821j);
            aMapLocation.setProvince(this.f11815d);
            aMapLocation.setRoad(this.f11823l);
            aMapLocation.setSatellites(this.f11833v);
            aMapLocation.setGpsAccuracyStatus(this.f11835x);
            aMapLocation.setStreet(this.f11824m);
            aMapLocation.setDescription(this.f11837z);
            aMapLocation.setExtras(getExtras());
            if (this.f11814c != null) {
                aMapLocation.setLocationQualityReport(this.f11814c.clone());
            }
            aMapLocation.setCoordType(this.f11811B);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocation", "clone");
        }
        return aMapLocation;
    }

    @Override // android.location.Location, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.location.Location
    public float getAccuracy() {
        return super.getAccuracy();
    }

    public String getAdCode() {
        return this.f11819h;
    }

    public String getAddress() {
        return this.f11820i;
    }

    @Override // android.location.Location
    public double getAltitude() {
        return super.getAltitude();
    }

    public String getAoiName() {
        return this.f11834w;
    }

    @Override // android.location.Location
    public float getBearing() {
        return super.getBearing();
    }

    public String getBuildingId() {
        return this.f11812a;
    }

    public String getCity() {
        return this.f11816e;
    }

    public String getCityCode() {
        return this.f11818g;
    }

    public String getCoordType() {
        return this.f11811B;
    }

    public String getCountry() {
        return this.f11822k;
    }

    public String getDescription() {
        return this.f11837z;
    }

    public String getDistrict() {
        return this.f11817f;
    }

    public int getErrorCode() {
        return this.f11827p;
    }

    public String getErrorInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f11828q);
        if (this.f11827p != 0) {
            sb.append(" 请到http://lbs.amap.com/api/android-location-sdk/guide/utilities/errorcode/查看错误码说明");
            sb.append(",错误详细信息:" + this.f11829r);
        }
        return sb.toString();
    }

    public String getFloor() {
        return this.f11813b;
    }

    public int getGpsAccuracyStatus() {
        return this.f11835x;
    }

    @Override // android.location.Location
    public double getLatitude() {
        return this.f11831t;
    }

    public String getLocationDetail() {
        return this.f11829r;
    }

    public AMapLocationQualityReport getLocationQualityReport() {
        return this.f11814c;
    }

    public int getLocationType() {
        return this.f11830s;
    }

    @Override // android.location.Location
    public double getLongitude() {
        return this.f11832u;
    }

    public String getPoiName() {
        return this.f11821j;
    }

    @Override // android.location.Location
    public String getProvider() {
        return super.getProvider();
    }

    public String getProvince() {
        return this.f11815d;
    }

    public String getRoad() {
        return this.f11823l;
    }

    public int getSatellites() {
        return this.f11833v;
    }

    @Override // android.location.Location
    public float getSpeed() {
        return super.getSpeed();
    }

    public String getStreet() {
        return this.f11824m;
    }

    public String getStreetNum() {
        return this.f11825n;
    }

    public boolean isFixLastLocation() {
        return this.f11810A;
    }

    public boolean isMock() {
        return this.f11836y;
    }

    public boolean isOffset() {
        return this.f11826o;
    }

    public void setAdCode(String str) {
        this.f11819h = str;
    }

    public void setAddress(String str) {
        this.f11820i = str;
    }

    public void setAoiName(String str) {
        this.f11834w = str;
    }

    public void setBuildingId(String str) {
        this.f11812a = str;
    }

    public void setCity(String str) {
        this.f11816e = str;
    }

    public void setCityCode(String str) {
        this.f11818g = str;
    }

    public void setCoordType(String str) {
        this.f11811B = str;
    }

    public void setCountry(String str) {
        this.f11822k = str;
    }

    public void setDescription(String str) {
        this.f11837z = str;
    }

    public void setDistrict(String str) {
        this.f11817f = str;
    }

    public void setErrorCode(int i) {
        if (this.f11827p == 0) {
            this.f11828q = C2613cu.m11987b(i);
            this.f11827p = i;
        }
    }

    public void setErrorInfo(String str) {
        this.f11828q = str;
    }

    public void setFixLastLocation(boolean z) {
        this.f11810A = z;
    }

    public void setFloor(String str) {
        if (!TextUtils.isEmpty(str)) {
            str = str.replace("F", "");
            try {
                Integer.parseInt(str);
            } catch (Throwable th) {
                str = null;
                C2607cm.m12093a(th, "AmapLoc", "setFloor");
            }
        }
        this.f11813b = str;
    }

    public void setGpsAccuracyStatus(int i) {
        this.f11835x = i;
    }

    @Override // android.location.Location
    public void setLatitude(double d) {
        this.f11831t = d;
    }

    public void setLocationDetail(String str) {
        this.f11829r = str;
    }

    public void setLocationQualityReport(AMapLocationQualityReport aMapLocationQualityReport) {
        if (aMapLocationQualityReport != null) {
            this.f11814c = aMapLocationQualityReport;
        }
    }

    public void setLocationType(int i) {
        this.f11830s = i;
    }

    @Override // android.location.Location
    public void setLongitude(double d) {
        this.f11832u = d;
    }

    public void setMock(boolean z) {
        this.f11836y = z;
    }

    public void setNumber(String str) {
        this.f11825n = str;
    }

    public void setOffset(boolean z) {
        this.f11826o = z;
    }

    public void setPoiName(String str) {
        this.f11821j = str;
    }

    public void setProvince(String str) {
        this.f11815d = str;
    }

    public void setRoad(String str) {
        this.f11823l = str;
    }

    public void setSatellites(int i) {
        this.f11833v = i;
    }

    public void setStreet(String str) {
        this.f11824m = str;
    }

    public JSONObject toJson(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            switch (i) {
                case 1:
                    try {
                        jSONObject.put("altitude", getAltitude());
                        jSONObject.put("speed", getSpeed());
                        jSONObject.put("bearing", getBearing());
                    } catch (Throwable unused) {
                    }
                    jSONObject.put("citycode", this.f11818g);
                    jSONObject.put("adcode", this.f11819h);
                    jSONObject.put("country", this.f11822k);
                    jSONObject.put("province", this.f11815d);
                    jSONObject.put("city", this.f11816e);
                    jSONObject.put("district", this.f11817f);
                    jSONObject.put("road", this.f11823l);
                    jSONObject.put("street", this.f11824m);
                    jSONObject.put("number", this.f11825n);
                    jSONObject.put("poiname", this.f11821j);
                    jSONObject.put(MyLocationStyle.ERROR_CODE, this.f11827p);
                    jSONObject.put(MyLocationStyle.ERROR_INFO, this.f11828q);
                    jSONObject.put(MyLocationStyle.LOCATION_TYPE, this.f11830s);
                    jSONObject.put("locationDetail", this.f11829r);
                    jSONObject.put("aoiname", this.f11834w);
                    jSONObject.put("address", this.f11820i);
                    jSONObject.put("poiid", this.f11812a);
                    jSONObject.put("floor", this.f11813b);
                    jSONObject.put(SocialConstants.PARAM_COMMENT, this.f11837z);
                case 2:
                    jSONObject.put("time", getTime());
                    break;
                case 3:
                    break;
                default:
                    return jSONObject;
            }
            jSONObject.put("provider", getProvider());
            jSONObject.put("lon", getLongitude());
            jSONObject.put("lat", getLatitude());
            jSONObject.put("accuracy", getAccuracy());
            jSONObject.put("isOffset", this.f11826o);
            jSONObject.put("isFixLastLocation", this.f11810A);
            jSONObject.put("coordType", this.f11811B);
            return jSONObject;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLoc", "toStr");
            return null;
        }
    }

    public String toStr() {
        return toStr(1);
    }

    public String toStr(int i) {
        JSONObject jSONObject;
        try {
            jSONObject = toJson(i);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocation", "toStr part2");
            jSONObject = null;
        }
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.toString();
    }

    @Override // android.location.Location
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append("latitude=" + this.f11831t + "#");
            stringBuffer.append("longitude=" + this.f11832u + "#");
            stringBuffer.append("province=" + this.f11815d + "#");
            stringBuffer.append("coordType=" + this.f11811B + "#");
            stringBuffer.append("city=" + this.f11816e + "#");
            stringBuffer.append("district=" + this.f11817f + "#");
            stringBuffer.append("cityCode=" + this.f11818g + "#");
            stringBuffer.append("adCode=" + this.f11819h + "#");
            stringBuffer.append("address=" + this.f11820i + "#");
            stringBuffer.append("country=" + this.f11822k + "#");
            stringBuffer.append("road=" + this.f11823l + "#");
            stringBuffer.append("poiName=" + this.f11821j + "#");
            stringBuffer.append("street=" + this.f11824m + "#");
            stringBuffer.append("streetNum=" + this.f11825n + "#");
            stringBuffer.append("aoiName=" + this.f11834w + "#");
            stringBuffer.append("poiid=" + this.f11812a + "#");
            stringBuffer.append("floor=" + this.f11813b + "#");
            stringBuffer.append("errorCode=" + this.f11827p + "#");
            stringBuffer.append("errorInfo=" + this.f11828q + "#");
            stringBuffer.append("locationDetail=" + this.f11829r + "#");
            stringBuffer.append("description=" + this.f11837z + "#");
            StringBuilder sb = new StringBuilder("locationType=");
            sb.append(this.f11830s);
            stringBuffer.append(sb.toString());
        } catch (Throwable unused) {
        }
        return stringBuffer.toString();
    }

    @Override // android.location.Location, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        try {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f11819h);
            parcel.writeString(this.f11820i);
            parcel.writeString(this.f11834w);
            parcel.writeString(this.f11812a);
            parcel.writeString(this.f11816e);
            parcel.writeString(this.f11818g);
            parcel.writeString(this.f11822k);
            parcel.writeString(this.f11817f);
            parcel.writeInt(this.f11827p);
            parcel.writeString(this.f11828q);
            parcel.writeString(this.f11813b);
            int i2 = 1;
            parcel.writeInt(this.f11810A ? 1 : 0);
            parcel.writeInt(this.f11826o ? 1 : 0);
            parcel.writeDouble(this.f11831t);
            parcel.writeString(this.f11829r);
            parcel.writeInt(this.f11830s);
            parcel.writeDouble(this.f11832u);
            if (!this.f11836y) {
                i2 = 0;
            }
            parcel.writeInt(i2);
            parcel.writeString(this.f11825n);
            parcel.writeString(this.f11821j);
            parcel.writeString(this.f11815d);
            parcel.writeString(this.f11823l);
            parcel.writeInt(this.f11833v);
            parcel.writeInt(this.f11835x);
            parcel.writeString(this.f11824m);
            parcel.writeString(this.f11837z);
            parcel.writeString(this.f11811B);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocation", "writeToParcel");
        }
    }
}
