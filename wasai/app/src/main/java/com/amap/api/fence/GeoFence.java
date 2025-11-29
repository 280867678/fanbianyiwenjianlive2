package com.amap.api.fence;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.DPoint;
import com.p232b.C2613cu;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class GeoFence implements Parcelable {
    public static final int ADDGEOFENCE_SUCCESS = 0;
    public static final String BUNDLE_KEY_CUSTOMID = "customId";
    public static final String BUNDLE_KEY_FENCE = "fence";
    public static final String BUNDLE_KEY_FENCEID = "fenceid";
    public static final String BUNDLE_KEY_FENCESTATUS = "event";
    public static final String BUNDLE_KEY_LOCERRORCODE = "location_errorcode";
    public static final Parcelable.Creator<GeoFence> CREATOR = new Parcelable.Creator<GeoFence>() { // from class: com.amap.api.fence.GeoFence.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ GeoFence createFromParcel(Parcel parcel) {
            return new GeoFence(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ GeoFence[] newArray(int i) {
            return new GeoFence[i];
        }
    };
    public static final int ERROR_CODE_EXISTS = 17;
    public static final int ERROR_CODE_FAILURE_AUTH = 7;
    public static final int ERROR_CODE_FAILURE_CONNECTION = 4;
    public static final int ERROR_CODE_FAILURE_PARSER = 5;
    public static final int ERROR_CODE_INVALID_PARAMETER = 1;
    public static final int ERROR_CODE_UNKNOWN = 8;
    public static final int ERROR_NO_VALIDFENCE = 16;
    public static final int STATUS_IN = 1;
    public static final int STATUS_LOCFAIL = 4;
    public static final int STATUS_OUT = 2;
    public static final int STATUS_STAYED = 3;
    public static final int STATUS_UNKNOWN = 0;
    public static final int TYPE_AMAPPOI = 2;
    public static final int TYPE_DISTRICT = 3;
    public static final int TYPE_POLYGON = 1;
    public static final int TYPE_ROUND = 0;

    /* renamed from: a */
    private String f11779a;

    /* renamed from: b */
    private String f11780b;

    /* renamed from: c */
    private String f11781c;

    /* renamed from: d */
    private PendingIntent f11782d;

    /* renamed from: e */
    private int f11783e;

    /* renamed from: f */
    private PoiItem f11784f;

    /* renamed from: g */
    private List<DistrictItem> f11785g;

    /* renamed from: h */
    private List<List<DPoint>> f11786h;

    /* renamed from: i */
    private float f11787i;

    /* renamed from: j */
    private long f11788j;

    /* renamed from: k */
    private int f11789k;

    /* renamed from: l */
    private float f11790l;

    /* renamed from: m */
    private float f11791m;

    /* renamed from: n */
    private DPoint f11792n;

    /* renamed from: o */
    private int f11793o;

    /* renamed from: p */
    private long f11794p;

    /* renamed from: q */
    private boolean f11795q;

    /* renamed from: r */
    private AMapLocation f11796r;

    public GeoFence() {
        this.f11782d = null;
        this.f11783e = 0;
        this.f11784f = null;
        this.f11785g = null;
        this.f11787i = 0.0f;
        this.f11788j = -1L;
        this.f11789k = 1;
        this.f11790l = 0.0f;
        this.f11791m = 0.0f;
        this.f11792n = null;
        this.f11793o = 0;
        this.f11794p = -1L;
        this.f11795q = true;
        this.f11796r = null;
    }

    protected GeoFence(Parcel parcel) {
        this.f11782d = null;
        boolean z = false;
        this.f11783e = 0;
        this.f11784f = null;
        this.f11785g = null;
        this.f11787i = 0.0f;
        this.f11788j = -1L;
        this.f11789k = 1;
        this.f11790l = 0.0f;
        this.f11791m = 0.0f;
        this.f11792n = null;
        this.f11793o = 0;
        this.f11794p = -1L;
        this.f11795q = true;
        this.f11796r = null;
        this.f11779a = parcel.readString();
        this.f11780b = parcel.readString();
        this.f11781c = parcel.readString();
        this.f11782d = (PendingIntent) parcel.readParcelable(PendingIntent.class.getClassLoader());
        this.f11783e = parcel.readInt();
        this.f11784f = (PoiItem) parcel.readParcelable(PoiItem.class.getClassLoader());
        this.f11785g = parcel.createTypedArrayList(DistrictItem.CREATOR);
        this.f11787i = parcel.readFloat();
        this.f11788j = parcel.readLong();
        this.f11789k = parcel.readInt();
        this.f11790l = parcel.readFloat();
        this.f11791m = parcel.readFloat();
        this.f11792n = (DPoint) parcel.readParcelable(DPoint.class.getClassLoader());
        this.f11793o = parcel.readInt();
        this.f11794p = parcel.readLong();
        int readInt = parcel.readInt();
        if (readInt != 0) {
            this.f11786h = new ArrayList();
            for (int i = 0; i < readInt; i++) {
                this.f11786h.add(parcel.createTypedArrayList(DPoint.CREATOR));
            }
        }
        this.f11795q = parcel.readByte() != 0 ? true : z;
        this.f11796r = (AMapLocation) parcel.readParcelable(AMapLocation.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GeoFence)) {
            return false;
        }
        GeoFence geoFence = (GeoFence) obj;
        if (TextUtils.isEmpty(this.f11780b)) {
            if (!TextUtils.isEmpty(geoFence.f11780b)) {
                return false;
            }
        } else if (!this.f11780b.equals(geoFence.f11780b)) {
            return false;
        }
        DPoint dPoint = this.f11792n;
        if (dPoint == null) {
            if (geoFence.f11792n != null) {
                return false;
            }
        } else if (!dPoint.equals(geoFence.f11792n)) {
            return false;
        }
        if (this.f11787i != geoFence.f11787i) {
            return false;
        }
        List<List<DPoint>> list = this.f11786h;
        return list == null ? geoFence.f11786h == null : list.equals(geoFence.f11786h);
    }

    public int getActivatesAction() {
        return this.f11789k;
    }

    public DPoint getCenter() {
        return this.f11792n;
    }

    public AMapLocation getCurrentLocation() {
        return this.f11796r;
    }

    public String getCustomId() {
        return this.f11780b;
    }

    public List<DistrictItem> getDistrictItemList() {
        return this.f11785g;
    }

    public long getEnterTime() {
        return this.f11794p;
    }

    public long getExpiration() {
        return this.f11788j;
    }

    public String getFenceId() {
        return this.f11779a;
    }

    public float getMaxDis2Center() {
        return this.f11791m;
    }

    public float getMinDis2Center() {
        return this.f11790l;
    }

    public PendingIntent getPendingIntent() {
        return this.f11782d;
    }

    public String getPendingIntentAction() {
        return this.f11781c;
    }

    public PoiItem getPoiItem() {
        return this.f11784f;
    }

    public List<List<DPoint>> getPointList() {
        return this.f11786h;
    }

    public float getRadius() {
        return this.f11787i;
    }

    public int getStatus() {
        return this.f11793o;
    }

    public int getType() {
        return this.f11783e;
    }

    public int hashCode() {
        return this.f11780b.hashCode() + this.f11786h.hashCode() + this.f11792n.hashCode() + ((int) (this.f11787i * 100.0f));
    }

    public boolean isAble() {
        return this.f11795q;
    }

    public void setAble(boolean z) {
        this.f11795q = z;
    }

    public void setActivatesAction(int i) {
        this.f11789k = i;
    }

    public void setCenter(DPoint dPoint) {
        this.f11792n = dPoint;
    }

    public void setCurrentLocation(AMapLocation aMapLocation) {
        this.f11796r = aMapLocation.clone();
    }

    public void setCustomId(String str) {
        this.f11780b = str;
    }

    public void setDistrictItemList(List<DistrictItem> list) {
        this.f11785g = list;
    }

    public void setEnterTime(long j) {
        this.f11794p = j;
    }

    public void setExpiration(long j) {
        this.f11788j = j < 0 ? -1L : j + C2613cu.m11989b();
    }

    public void setFenceId(String str) {
        this.f11779a = str;
    }

    public void setMaxDis2Center(float f) {
        this.f11791m = f;
    }

    public void setMinDis2Center(float f) {
        this.f11790l = f;
    }

    public void setPendingIntent(PendingIntent pendingIntent) {
        this.f11782d = pendingIntent;
    }

    public void setPendingIntentAction(String str) {
        this.f11781c = str;
    }

    public void setPoiItem(PoiItem poiItem) {
        this.f11784f = poiItem;
    }

    public void setPointList(List<List<DPoint>> list) {
        this.f11786h = list;
    }

    public void setRadius(float f) {
        this.f11787i = f;
    }

    public void setStatus(int i) {
        this.f11793o = i;
    }

    public void setType(int i) {
        this.f11783e = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11779a);
        parcel.writeString(this.f11780b);
        parcel.writeString(this.f11781c);
        parcel.writeParcelable(this.f11782d, i);
        parcel.writeInt(this.f11783e);
        parcel.writeParcelable(this.f11784f, i);
        parcel.writeTypedList(this.f11785g);
        parcel.writeFloat(this.f11787i);
        parcel.writeLong(this.f11788j);
        parcel.writeInt(this.f11789k);
        parcel.writeFloat(this.f11790l);
        parcel.writeFloat(this.f11791m);
        parcel.writeParcelable(this.f11792n, i);
        parcel.writeInt(this.f11793o);
        parcel.writeLong(this.f11794p);
        List<List<DPoint>> list = this.f11786h;
        if (list != null && !list.isEmpty()) {
            parcel.writeInt(this.f11786h.size());
            for (List<DPoint> list2 : this.f11786h) {
                parcel.writeTypedList(list2);
            }
        }
        parcel.writeByte(this.f11795q ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f11796r, i);
    }
}
