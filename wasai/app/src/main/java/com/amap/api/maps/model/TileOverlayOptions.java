package com.amap.api.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class TileOverlayOptions implements Parcelable {
    public static final TileOverlayOptionsCreator CREATOR = new TileOverlayOptionsCreator();

    /* renamed from: a */
    private final int f12188a;

    /* renamed from: b */
    private TileProvider f12189b;

    /* renamed from: c */
    private boolean f12190c;

    /* renamed from: d */
    private float f12191d;

    /* renamed from: e */
    private int f12192e;

    /* renamed from: f */
    private long f12193f;

    /* renamed from: g */
    private String f12194g;

    /* renamed from: h */
    private boolean f12195h;

    /* renamed from: i */
    private boolean f12196i;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TileOverlayOptions() {
        this.f12190c = true;
        this.f12192e = 5242880;
        this.f12193f = 20971520L;
        this.f12194g = null;
        this.f12195h = true;
        this.f12196i = true;
        this.f12188a = 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TileOverlayOptions(int i, IBinder iBinder, boolean z, float f) {
        this.f12190c = true;
        this.f12192e = 5242880;
        this.f12193f = 20971520L;
        this.f12194g = null;
        this.f12195h = true;
        this.f12196i = true;
        this.f12188a = i;
        this.f12190c = z;
        this.f12191d = f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f12188a);
        parcel.writeValue(this.f12189b);
        parcel.writeByte(this.f12190c ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.f12191d);
        parcel.writeInt(this.f12192e);
        parcel.writeLong(this.f12193f);
        parcel.writeString(this.f12194g);
        parcel.writeByte(this.f12195h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f12196i ? (byte) 1 : (byte) 0);
    }

    public TileOverlayOptions tileProvider(TileProvider tileProvider) {
        this.f12189b = tileProvider;
        return this;
    }

    public TileOverlayOptions zIndex(float f) {
        this.f12191d = f;
        return this;
    }

    public TileOverlayOptions visible(boolean z) {
        this.f12190c = z;
        return this;
    }

    public TileOverlayOptions memCacheSize(int i) {
        this.f12192e = i;
        return this;
    }

    public TileOverlayOptions diskCacheSize(int i) {
        this.f12193f = i * 1024;
        return this;
    }

    public TileOverlayOptions diskCacheDir(String str) {
        this.f12194g = str;
        return this;
    }

    public TileOverlayOptions memoryCacheEnabled(boolean z) {
        this.f12195h = z;
        return this;
    }

    public TileOverlayOptions diskCacheEnabled(boolean z) {
        this.f12196i = z;
        return this;
    }

    public TileProvider getTileProvider() {
        return this.f12189b;
    }

    public float getZIndex() {
        return this.f12191d;
    }

    public boolean isVisible() {
        return this.f12190c;
    }

    public int getMemCacheSize() {
        return this.f12192e;
    }

    public long getDiskCacheSize() {
        return this.f12193f;
    }

    public String getDiskCacheDir() {
        return this.f12194g;
    }

    public boolean getMemoryCacheEnabled() {
        return this.f12195h;
    }

    public boolean getDiskCacheEnabled() {
        return this.f12196i;
    }
}
