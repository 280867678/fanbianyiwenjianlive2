package com.amap.api.maps.model;

import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class TextOptions implements Parcelable {
    public static final TextOptionsCreator CREATOR = new TextOptionsCreator();

    /* renamed from: a */
    String f12172a;

    /* renamed from: b */
    private LatLng f12173b;

    /* renamed from: c */
    private String f12174c;

    /* renamed from: e */
    private float f12176e;

    /* renamed from: j */
    private Object f12181j;

    /* renamed from: d */
    private Typeface f12175d = Typeface.DEFAULT;

    /* renamed from: f */
    private int f12177f = 4;

    /* renamed from: g */
    private int f12178g = 32;

    /* renamed from: h */
    private int f12179h = -1;

    /* renamed from: i */
    private int f12180i = -16777216;

    /* renamed from: k */
    private int f12182k = 20;

    /* renamed from: l */
    private float f12183l = 0.0f;

    /* renamed from: m */
    private boolean f12184m = true;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f12172a);
        Bundle bundle = new Bundle();
        LatLng latLng = this.f12173b;
        if (latLng != null) {
            bundle.putDouble("lat", latLng.latitude);
            bundle.putDouble("lng", this.f12173b.longitude);
        }
        parcel.writeBundle(bundle);
        parcel.writeString(this.f12174c);
        parcel.writeInt(this.f12175d.getStyle());
        parcel.writeFloat(this.f12176e);
        parcel.writeInt(this.f12177f);
        parcel.writeInt(this.f12178g);
        parcel.writeInt(this.f12179h);
        parcel.writeInt(this.f12180i);
        parcel.writeInt(this.f12182k);
        parcel.writeFloat(this.f12183l);
        parcel.writeByte(this.f12184m ? (byte) 1 : (byte) 0);
        if (this.f12181j instanceof Parcelable) {
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("obj", (Parcelable) this.f12181j);
            parcel.writeBundle(bundle2);
        }
    }

    public TextOptions position(LatLng latLng) {
        this.f12173b = latLng;
        return this;
    }

    public TextOptions text(String str) {
        this.f12174c = str;
        return this;
    }

    public TextOptions typeface(Typeface typeface) {
        if (typeface != null) {
            this.f12175d = typeface;
        }
        return this;
    }

    public TextOptions visible(boolean z) {
        this.f12184m = z;
        return this;
    }

    public TextOptions zIndex(float f) {
        this.f12183l = f;
        return this;
    }

    public TextOptions rotate(float f) {
        this.f12176e = f;
        return this;
    }

    public TextOptions align(int i, int i2) {
        this.f12177f = i;
        this.f12178g = i2;
        return this;
    }

    public TextOptions backgroundColor(int i) {
        this.f12179h = i;
        return this;
    }

    public TextOptions setObject(Object obj) {
        this.f12181j = obj;
        return this;
    }

    public TextOptions fontColor(int i) {
        this.f12180i = i;
        return this;
    }

    public TextOptions fontSize(int i) {
        this.f12182k = i;
        return this;
    }

    public LatLng getPosition() {
        return this.f12173b;
    }

    public String getText() {
        return this.f12174c;
    }

    public Typeface getTypeface() {
        return this.f12175d;
    }

    public float getRotate() {
        return this.f12176e;
    }

    public int getAlignX() {
        return this.f12177f;
    }

    public int getAlignY() {
        return this.f12178g;
    }

    public int getBackgroundColor() {
        return this.f12179h;
    }

    public int getFontColor() {
        return this.f12180i;
    }

    public Object getObject() {
        return this.f12181j;
    }

    public int getFontSize() {
        return this.f12182k;
    }

    public float getZIndex() {
        return this.f12183l;
    }

    public boolean isVisible() {
        return this.f12184m;
    }
}
