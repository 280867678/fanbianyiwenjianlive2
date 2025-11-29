package com.amap.api.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.maps.model.CameraPosition;

/* loaded from: classes.dex */
public class AMapOptions implements Parcelable {
    public static final AMapOptionsCreator CREATOR = new AMapOptionsCreator();
    public static final int LOGO_MARGIN_BOTTOM = 2;
    public static final int LOGO_MARGIN_LEFT = 0;
    public static final int LOGO_MARGIN_RIGHT = 1;
    public static final int LOGO_POSITION_BOTTOM_CENTER = 1;
    public static final int LOGO_POSITION_BOTTOM_LEFT = 0;
    public static final int LOGO_POSITION_BOTTOM_RIGHT = 2;
    public static final int ZOOM_POSITION_RIGHT_BUTTOM = 2;
    public static final int ZOOM_POSITION_RIGHT_CENTER = 1;

    /* renamed from: h */
    private CameraPosition f11905h;

    /* renamed from: a */
    private int f11898a = 1;

    /* renamed from: b */
    private boolean f11899b = true;

    /* renamed from: c */
    private boolean f11900c = true;

    /* renamed from: d */
    private boolean f11901d = true;

    /* renamed from: e */
    private boolean f11902e = true;

    /* renamed from: f */
    private boolean f11903f = true;

    /* renamed from: g */
    private boolean f11904g = false;

    /* renamed from: i */
    private boolean f11906i = false;

    /* renamed from: j */
    private boolean f11907j = false;

    /* renamed from: k */
    private int f11908k = 0;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AMapOptions logoPosition(int i) {
        this.f11908k = i;
        return this;
    }

    public AMapOptions zOrderOnTop(boolean z) {
        this.f11904g = z;
        return this;
    }

    public AMapOptions mapType(int i) {
        this.f11898a = i;
        return this;
    }

    public AMapOptions camera(CameraPosition cameraPosition) {
        this.f11905h = cameraPosition;
        return this;
    }

    public AMapOptions scaleControlsEnabled(boolean z) {
        this.f11907j = z;
        return this;
    }

    public AMapOptions zoomControlsEnabled(boolean z) {
        this.f11903f = z;
        return this;
    }

    public AMapOptions compassEnabled(boolean z) {
        this.f11906i = z;
        return this;
    }

    public AMapOptions scrollGesturesEnabled(boolean z) {
        this.f11900c = z;
        return this;
    }

    public AMapOptions zoomGesturesEnabled(boolean z) {
        this.f11902e = z;
        return this;
    }

    public AMapOptions tiltGesturesEnabled(boolean z) {
        this.f11901d = z;
        return this;
    }

    public AMapOptions rotateGesturesEnabled(boolean z) {
        this.f11899b = z;
        return this;
    }

    public int getLogoPosition() {
        return this.f11908k;
    }

    public boolean getZOrderOnTop() {
        return this.f11904g;
    }

    public int getMapType() {
        return this.f11898a;
    }

    public CameraPosition getCamera() {
        return this.f11905h;
    }

    public boolean getScaleControlsEnabled() {
        return this.f11907j;
    }

    public boolean getZoomControlsEnabled() {
        return this.f11903f;
    }

    public boolean getCompassEnabled() {
        return this.f11906i;
    }

    public boolean getScrollGesturesEnabled() {
        return this.f11900c;
    }

    public boolean getZoomGesturesEnabled() {
        return this.f11902e;
    }

    public boolean getTiltGesturesEnabled() {
        return this.f11901d;
    }

    public boolean getRotateGesturesEnabled() {
        return this.f11899b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f11905h, i);
        parcel.writeInt(this.f11898a);
        parcel.writeBooleanArray(new boolean[]{this.f11899b, this.f11900c, this.f11901d, this.f11902e, this.f11903f, this.f11904g, this.f11906i, this.f11907j});
    }
}
