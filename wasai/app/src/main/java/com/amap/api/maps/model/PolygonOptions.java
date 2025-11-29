package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class PolygonOptions implements Parcelable {
    public static final PolygonOptionsCreator CREATOR = new PolygonOptionsCreator();

    /* renamed from: a */
    String f12131a;

    /* renamed from: c */
    private float f12133c = 10.0f;

    /* renamed from: d */
    private int f12134d = -16777216;

    /* renamed from: e */
    private int f12135e = -16777216;

    /* renamed from: f */
    private float f12136f = 0.0f;

    /* renamed from: g */
    private boolean f12137g = true;

    /* renamed from: b */
    private final List<LatLng> f12132b = new ArrayList();

    /* renamed from: h */
    private List<BaseHoleOptions> f12138h = new ArrayList();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f12132b);
        parcel.writeFloat(this.f12133c);
        parcel.writeInt(this.f12134d);
        parcel.writeInt(this.f12135e);
        parcel.writeFloat(this.f12136f);
        parcel.writeByte(this.f12137g ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f12131a);
        parcel.writeList(this.f12138h);
    }

    public PolygonOptions add(LatLng latLng) {
        try {
            this.f12132b.add(latLng);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this;
    }

    public PolygonOptions add(LatLng... latLngArr) {
        try {
            this.f12132b.addAll(Arrays.asList(latLngArr));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this;
    }

    public PolygonOptions addAll(Iterable<LatLng> iterable) {
        try {
            for (LatLng latLng : iterable) {
                this.f12132b.add(latLng);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this;
    }

    public PolygonOptions addHoles(BaseHoleOptions... baseHoleOptionsArr) {
        try {
            this.f12138h.addAll(Arrays.asList(baseHoleOptionsArr));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this;
    }

    public PolygonOptions addHoles(Iterable<BaseHoleOptions> iterable) {
        try {
            for (BaseHoleOptions baseHoleOptions : iterable) {
                this.f12138h.add(baseHoleOptions);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this;
    }

    public PolygonOptions strokeWidth(float f) {
        this.f12133c = f;
        return this;
    }

    public PolygonOptions strokeColor(int i) {
        this.f12134d = i;
        return this;
    }

    public PolygonOptions fillColor(int i) {
        this.f12135e = i;
        return this;
    }

    public PolygonOptions zIndex(float f) {
        this.f12136f = f;
        return this;
    }

    public PolygonOptions visible(boolean z) {
        this.f12137g = z;
        return this;
    }

    public List<LatLng> getPoints() {
        return this.f12132b;
    }

    public float getStrokeWidth() {
        return this.f12133c;
    }

    public int getStrokeColor() {
        return this.f12134d;
    }

    public int getFillColor() {
        return this.f12135e;
    }

    public float getZIndex() {
        return this.f12136f;
    }

    public boolean isVisible() {
        return this.f12137g;
    }

    public List<BaseHoleOptions> getHoleOptions() {
        return this.f12138h;
    }
}
