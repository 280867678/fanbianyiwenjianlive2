package com.amap.api.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* loaded from: classes.dex */
public final class GroundOverlayOptions implements Parcelable {
    public static final GroundOverlayOptionsCreator CREATOR = new GroundOverlayOptionsCreator();
    public static final float NO_DIMENSION = -1.0f;

    /* renamed from: a */
    private final int f12034a;

    /* renamed from: b */
    private BitmapDescriptor f12035b;

    /* renamed from: c */
    private LatLng f12036c;

    /* renamed from: d */
    private float f12037d;

    /* renamed from: e */
    private float f12038e;

    /* renamed from: f */
    private LatLngBounds f12039f;

    /* renamed from: g */
    private float f12040g;

    /* renamed from: h */
    private float f12041h;

    /* renamed from: i */
    private boolean f12042i;

    /* renamed from: j */
    private float f12043j;

    /* renamed from: k */
    private float f12044k;

    /* renamed from: l */
    private float f12045l;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GroundOverlayOptions(int i, IBinder iBinder, LatLng latLng, float f, float f2, LatLngBounds latLngBounds, float f3, float f4, boolean z, float f5, float f6, float f7) {
        this.f12041h = 0.0f;
        this.f12042i = true;
        this.f12043j = 0.0f;
        this.f12044k = 0.5f;
        this.f12045l = 0.5f;
        this.f12034a = i;
        this.f12035b = BitmapDescriptorFactory.fromBitmap(null);
        this.f12036c = latLng;
        this.f12037d = f;
        this.f12038e = f2;
        this.f12039f = latLngBounds;
        this.f12040g = f3;
        this.f12041h = f4;
        this.f12042i = z;
        this.f12043j = f5;
        this.f12044k = f6;
        this.f12045l = f7;
    }

    public GroundOverlayOptions() {
        this.f12041h = 0.0f;
        this.f12042i = true;
        this.f12043j = 0.0f;
        this.f12044k = 0.5f;
        this.f12045l = 0.5f;
        this.f12034a = 1;
    }

    public GroundOverlayOptions image(BitmapDescriptor bitmapDescriptor) {
        this.f12035b = bitmapDescriptor;
        return this;
    }

    public GroundOverlayOptions anchor(float f, float f2) {
        this.f12044k = f;
        this.f12045l = f2;
        return this;
    }

    public GroundOverlayOptions position(LatLng latLng, float f) {
        if (this.f12039f != null) {
            Log.w("GroundOverlayOptions", "Position has already been set using positionFromBounds");
        }
        if (latLng == null) {
            Log.w("GroundOverlayOptions", "Location must be specified");
        }
        if (f <= 0.0f) {
            Log.w("GroundOverlayOptions", "Width must be non-negative");
        }
        return m12749a(latLng, f, f);
    }

    public GroundOverlayOptions position(LatLng latLng, float f, float f2) {
        if (this.f12039f != null) {
            Log.w("GroundOverlayOptions", "Position has already been set using positionFromBounds");
        }
        if (latLng == null) {
            Log.w("GroundOverlayOptions", "Location must be specified");
        }
        if (f <= 0.0f || f2 <= 0.0f) {
            Log.w("GroundOverlayOptions", "Width and Height must be non-negative");
        }
        return m12749a(latLng, f, f2);
    }

    /* renamed from: a */
    private GroundOverlayOptions m12749a(LatLng latLng, float f, float f2) {
        this.f12036c = latLng;
        this.f12037d = f;
        this.f12038e = f2;
        return this;
    }

    public GroundOverlayOptions positionFromBounds(LatLngBounds latLngBounds) {
        if (this.f12036c != null) {
            Log.w("GroundOverlayOptions", "Position has already been set using position: " + this.f12036c);
        }
        this.f12039f = latLngBounds;
        return this;
    }

    public GroundOverlayOptions bearing(float f) {
        this.f12040g = f;
        return this;
    }

    public GroundOverlayOptions zIndex(float f) {
        this.f12041h = f;
        return this;
    }

    public GroundOverlayOptions visible(boolean z) {
        this.f12042i = z;
        return this;
    }

    public GroundOverlayOptions transparency(float f) {
        if (f < 0.0f) {
            Log.w("GroundOverlayOptions", "Transparency must be in the range [0..1]");
            f = 0.0f;
        }
        this.f12043j = f;
        return this;
    }

    public BitmapDescriptor getImage() {
        return this.f12035b;
    }

    public LatLng getLocation() {
        return this.f12036c;
    }

    public float getWidth() {
        return this.f12037d;
    }

    public float getHeight() {
        return this.f12038e;
    }

    public LatLngBounds getBounds() {
        return this.f12039f;
    }

    public float getBearing() {
        return this.f12040g;
    }

    public float getZIndex() {
        return this.f12041h;
    }

    public float getTransparency() {
        return this.f12043j;
    }

    public float getAnchorU() {
        return this.f12044k;
    }

    public float getAnchorV() {
        return this.f12045l;
    }

    public boolean isVisible() {
        return this.f12042i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f12034a);
        parcel.writeParcelable(this.f12035b, i);
        parcel.writeParcelable(this.f12036c, i);
        parcel.writeFloat(this.f12037d);
        parcel.writeFloat(this.f12038e);
        parcel.writeParcelable(this.f12039f, i);
        parcel.writeFloat(this.f12040g);
        parcel.writeFloat(this.f12041h);
        parcel.writeByte(this.f12042i ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.f12043j);
        parcel.writeFloat(this.f12044k);
        parcel.writeFloat(this.f12045l);
    }
}
