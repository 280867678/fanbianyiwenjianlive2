package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class MarkerOptions implements Parcelable {
    public static final MarkerOptionsCreator CREATOR = new MarkerOptionsCreator();

    /* renamed from: a */
    String f12067a;

    /* renamed from: f */
    float f12072f;

    /* renamed from: g */
    private LatLng f12073g;

    /* renamed from: h */
    private String f12074h;

    /* renamed from: i */
    private String f12075i;

    /* renamed from: v */
    private boolean f12088v;

    /* renamed from: j */
    private float f12076j = 0.5f;

    /* renamed from: k */
    private float f12077k = 1.0f;

    /* renamed from: l */
    private float f12078l = 0.0f;

    /* renamed from: m */
    private boolean f12079m = false;

    /* renamed from: n */
    private boolean f12080n = true;

    /* renamed from: o */
    private boolean f12081o = false;

    /* renamed from: p */
    private int f12082p = 0;

    /* renamed from: q */
    private int f12083q = 0;

    /* renamed from: r */
    private ArrayList<BitmapDescriptor> f12084r = new ArrayList<>();

    /* renamed from: s */
    private int f12085s = 20;

    /* renamed from: t */
    private boolean f12086t = false;

    /* renamed from: u */
    private boolean f12087u = false;

    /* renamed from: b */
    float f12068b = 1.0f;

    /* renamed from: c */
    boolean f12069c = false;

    /* renamed from: d */
    boolean f12070d = true;

    /* renamed from: e */
    int f12071e = 5;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MarkerOptions icons(ArrayList<BitmapDescriptor> arrayList) {
        this.f12084r = arrayList;
        return this;
    }

    public ArrayList<BitmapDescriptor> getIcons() {
        return this.f12084r;
    }

    public MarkerOptions period(int i) {
        if (i <= 1) {
            this.f12085s = 1;
        } else {
            this.f12085s = i;
        }
        return this;
    }

    public int getPeriod() {
        return this.f12085s;
    }

    public boolean isPerspective() {
        return this.f12081o;
    }

    public MarkerOptions perspective(boolean z) {
        this.f12081o = z;
        return this;
    }

    public MarkerOptions position(LatLng latLng) {
        this.f12073g = latLng;
        return this;
    }

    public MarkerOptions setFlat(boolean z) {
        this.f12087u = z;
        return this;
    }

    /* renamed from: a */
    private void m12723a() {
        if (this.f12084r == null) {
            try {
                this.f12084r = new ArrayList<>();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public MarkerOptions icon(BitmapDescriptor bitmapDescriptor) {
        try {
            m12723a();
            this.f12084r.clear();
            this.f12084r.add(bitmapDescriptor);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this;
    }

    public MarkerOptions anchor(float f, float f2) {
        this.f12076j = f;
        this.f12077k = f2;
        return this;
    }

    public MarkerOptions setInfoWindowOffset(int i, int i2) {
        this.f12082p = i;
        this.f12083q = i2;
        return this;
    }

    public MarkerOptions title(String str) {
        this.f12074h = str;
        return this;
    }

    public MarkerOptions snippet(String str) {
        this.f12075i = str;
        return this;
    }

    public MarkerOptions draggable(boolean z) {
        this.f12079m = z;
        return this;
    }

    public MarkerOptions visible(boolean z) {
        this.f12080n = z;
        return this;
    }

    public MarkerOptions setGps(boolean z) {
        this.f12086t = z;
        return this;
    }

    public LatLng getPosition() {
        return this.f12073g;
    }

    public String getTitle() {
        return this.f12074h;
    }

    public String getSnippet() {
        return this.f12075i;
    }

    public BitmapDescriptor getIcon() {
        ArrayList<BitmapDescriptor> arrayList = this.f12084r;
        if (arrayList == null || arrayList.size() == 0) {
            return null;
        }
        return this.f12084r.get(0);
    }

    public float getAnchorU() {
        return this.f12076j;
    }

    public int getInfoWindowOffsetX() {
        return this.f12082p;
    }

    public int getInfoWindowOffsetY() {
        return this.f12083q;
    }

    public float getAnchorV() {
        return this.f12077k;
    }

    public boolean isDraggable() {
        return this.f12079m;
    }

    public boolean isVisible() {
        return this.f12080n;
    }

    public boolean isGps() {
        return this.f12086t;
    }

    public boolean isFlat() {
        return this.f12087u;
    }

    public MarkerOptions zIndex(float f) {
        this.f12078l = f;
        return this;
    }

    public float getZIndex() {
        return this.f12078l;
    }

    public MarkerOptions alpha(float f) {
        this.f12068b = f;
        return this;
    }

    public float getAlpha() {
        return this.f12068b;
    }

    public MarkerOptions autoOverturnInfoWindow(boolean z) {
        this.f12069c = z;
        return this;
    }

    public boolean isInfoWindowAutoOverturn() {
        return this.f12069c;
    }

    public MarkerOptions displayLevel(int i) {
        this.f12071e = i;
        return this;
    }

    public int getDisplayLevel() {
        return this.f12071e;
    }

    public MarkerOptions rotateAngle(float f) {
        this.f12072f = f;
        return this;
    }

    public float getRotateAngle() {
        return this.f12072f;
    }

    public MarkerOptions infoWindowEnable(boolean z) {
        this.f12070d = z;
        return this;
    }

    public boolean isInfoWindowEnable() {
        return this.f12070d;
    }

    public MarkerOptions belowMaskLayer(boolean z) {
        this.f12088v = z;
        return this;
    }

    public boolean isBelowMaskLayer() {
        return this.f12088v;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f12073g, i);
        parcel.writeString(this.f12074h);
        parcel.writeString(this.f12075i);
        parcel.writeFloat(this.f12076j);
        parcel.writeFloat(this.f12077k);
        parcel.writeInt(this.f12082p);
        parcel.writeInt(this.f12083q);
        parcel.writeBooleanArray(new boolean[]{this.f12080n, this.f12079m, this.f12086t, this.f12087u, this.f12069c, this.f12070d, this.f12088v});
        parcel.writeString(this.f12067a);
        parcel.writeInt(this.f12085s);
        parcel.writeList(this.f12084r);
        parcel.writeFloat(this.f12078l);
        parcel.writeFloat(this.f12068b);
        parcel.writeInt(this.f12071e);
        parcel.writeFloat(this.f12072f);
        ArrayList<BitmapDescriptor> arrayList = this.f12084r;
        if (arrayList != null && arrayList.size() != 0) {
            parcel.writeParcelable(this.f12084r.get(0), i);
        }
    }
}
