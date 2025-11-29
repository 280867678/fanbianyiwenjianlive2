package com.amap.api.maps.model;

import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class NavigateArrowOptions implements Parcelable {
    public static final NavigateArrowOptionsCreator CREATOR = new NavigateArrowOptionsCreator();

    /* renamed from: a */
    String f12117a;

    /* renamed from: c */
    private float f12119c = 10.0f;

    /* renamed from: d */
    private int f12120d = Color.argb(221, 87, 235, 204);

    /* renamed from: e */
    private int f12121e = Color.argb(170, 0, 172, 146);

    /* renamed from: f */
    private float f12122f = 0.0f;

    /* renamed from: g */
    private boolean f12123g = true;

    /* renamed from: b */
    private final List<LatLng> f12118b = new ArrayList();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NavigateArrowOptions add(LatLng latLng) {
        this.f12118b.add(latLng);
        return this;
    }

    public NavigateArrowOptions add(LatLng... latLngArr) {
        this.f12118b.addAll(Arrays.asList(latLngArr));
        return this;
    }

    public NavigateArrowOptions addAll(Iterable<LatLng> iterable) {
        for (LatLng latLng : iterable) {
            this.f12118b.add(latLng);
        }
        return this;
    }

    public NavigateArrowOptions width(float f) {
        this.f12119c = f;
        return this;
    }

    public NavigateArrowOptions topColor(int i) {
        this.f12120d = i;
        return this;
    }

    @Deprecated
    public NavigateArrowOptions sideColor(int i) {
        this.f12121e = i;
        return this;
    }

    public NavigateArrowOptions zIndex(float f) {
        this.f12122f = f;
        return this;
    }

    public NavigateArrowOptions visible(boolean z) {
        this.f12123g = z;
        return this;
    }

    public List<LatLng> getPoints() {
        return this.f12118b;
    }

    public float getWidth() {
        return this.f12119c;
    }

    public int getTopColor() {
        return this.f12120d;
    }

    @Deprecated
    public int getSideColor() {
        return this.f12121e;
    }

    public float getZIndex() {
        return this.f12122f;
    }

    public boolean isVisible() {
        return this.f12123g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f12118b);
        parcel.writeFloat(this.f12119c);
        parcel.writeInt(this.f12120d);
        parcel.writeInt(this.f12121e);
        parcel.writeFloat(this.f12122f);
        parcel.writeByte(this.f12123g ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f12117a);
    }
}
