package com.amap.api.maps.model;

import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.imsdk.TIMImageElem;

/* loaded from: classes.dex */
public class MyLocationStyle implements Parcelable {
    public static final MyLocationStyleCreator CREATOR = new MyLocationStyleCreator();
    public static final String ERROR_CODE = "errorCode";
    public static final String ERROR_INFO = "errorInfo";
    public static final String LOCATION_TYPE = "locationType";
    public static final int LOCATION_TYPE_FOLLOW = 2;
    public static final int LOCATION_TYPE_FOLLOW_NO_CENTER = 6;
    public static final int LOCATION_TYPE_LOCATE = 1;
    public static final int LOCATION_TYPE_LOCATION_ROTATE = 4;
    public static final int LOCATION_TYPE_LOCATION_ROTATE_NO_CENTER = 5;
    public static final int LOCATION_TYPE_MAP_ROTATE = 3;
    public static final int LOCATION_TYPE_MAP_ROTATE_NO_CENTER = 7;
    public static final int LOCATION_TYPE_SHOW = 0;

    /* renamed from: a */
    private BitmapDescriptor f12099a;

    /* renamed from: b */
    private float f12100b = 0.5f;

    /* renamed from: c */
    private float f12101c = 0.5f;

    /* renamed from: d */
    private int f12102d = Color.argb(100, 0, 0, 180);

    /* renamed from: e */
    private int f12103e = Color.argb((int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN, 0, 0, 220);

    /* renamed from: f */
    private float f12104f = 1.0f;

    /* renamed from: g */
    private int f12105g = 4;

    /* renamed from: h */
    private long f12106h = 2000;

    /* renamed from: i */
    private boolean f12107i = true;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MyLocationStyle myLocationIcon(BitmapDescriptor bitmapDescriptor) {
        this.f12099a = bitmapDescriptor;
        return this;
    }

    public MyLocationStyle anchor(float f, float f2) {
        this.f12100b = f;
        this.f12101c = f2;
        return this;
    }

    public MyLocationStyle radiusFillColor(int i) {
        this.f12102d = i;
        return this;
    }

    public MyLocationStyle strokeColor(int i) {
        this.f12103e = i;
        return this;
    }

    public MyLocationStyle strokeWidth(float f) {
        this.f12104f = f;
        return this;
    }

    public MyLocationStyle myLocationType(int i) {
        this.f12105g = i;
        return this;
    }

    public MyLocationStyle interval(long j) {
        this.f12106h = j;
        return this;
    }

    public MyLocationStyle showMyLocation(boolean z) {
        this.f12107i = z;
        return this;
    }

    public BitmapDescriptor getMyLocationIcon() {
        return this.f12099a;
    }

    public float getAnchorU() {
        return this.f12100b;
    }

    public float getAnchorV() {
        return this.f12101c;
    }

    public int getRadiusFillColor() {
        return this.f12102d;
    }

    public int getStrokeColor() {
        return this.f12103e;
    }

    public float getStrokeWidth() {
        return this.f12104f;
    }

    public int getMyLocationType() {
        return this.f12105g;
    }

    public long getInterval() {
        return this.f12106h;
    }

    public boolean isMyLocationShowing() {
        return this.f12107i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f12099a, i);
        parcel.writeFloat(this.f12100b);
        parcel.writeFloat(this.f12101c);
        parcel.writeInt(this.f12102d);
        parcel.writeInt(this.f12103e);
        parcel.writeFloat(this.f12104f);
        parcel.writeInt(this.f12105g);
        parcel.writeLong(this.f12106h);
        parcel.writeBooleanArray(new boolean[]{this.f12107i});
    }
}
