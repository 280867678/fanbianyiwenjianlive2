package com.slzhibo.library.p018ui.view.widget.guideview;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* renamed from: com.slzhibo.library.ui.view.widget.guideview.Configuration */
/* loaded from: classes2.dex */
public class Configuration implements Parcelable {
    public static final Parcelable.Creator<Configuration> CREATOR = new C2896a();

    /* renamed from: c */
    public Bitmap f8630c;

    /* renamed from: b */
    public View f8629b = null;

    /* renamed from: d */
    public int f8631d = 0;

    /* renamed from: e */
    public int f8632e = 0;

    /* renamed from: f */
    public int f8633f = 0;

    /* renamed from: g */
    public int f8634g = 0;

    /* renamed from: h */
    public int f8635h = 0;

    /* renamed from: i */
    public boolean f8636i = false;

    /* renamed from: j */
    public int f8637j = 255;

    /* renamed from: k */
    public int f8638k = -1;

    /* renamed from: l */
    public int f8639l = -1;

    /* renamed from: m */
    public int f8640m = 0;

    /* renamed from: n */
    public int f8641n = 0;

    /* renamed from: o */
    public int f8642o = 17170444;

    /* renamed from: p */
    public boolean f8643p = true;

    /* renamed from: q */
    public boolean f8644q = false;

    /* renamed from: r */
    public int f8645r = -1;

    /* renamed from: s */
    public int f8646s = -1;

    /* renamed from: com.slzhibo.library.ui.view.widget.guideview.Configuration$a */
    /* loaded from: classes2.dex */
    public static class C2896a implements Parcelable.Creator<Configuration> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Configuration createFromParcel(Parcel parcel) {
            Configuration configuration = new Configuration();
            configuration.f8637j = parcel.readInt();
            configuration.f8638k = parcel.readInt();
            configuration.f8639l = parcel.readInt();
            configuration.f8642o = parcel.readInt();
            configuration.f8640m = parcel.readInt();
            configuration.f8631d = parcel.readInt();
            configuration.f8632e = parcel.readInt();
            configuration.f8633f = parcel.readInt();
            configuration.f8634g = parcel.readInt();
            configuration.f8635h = parcel.readInt();
            configuration.f8641n = parcel.readInt();
            boolean z = false;
            configuration.f8643p = parcel.readByte() == 1;
            if (parcel.readByte() == 1) {
                z = true;
            }
            configuration.f8644q = z;
            return configuration;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Configuration[] newArray(int i) {
            return new Configuration[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f8637j);
        parcel.writeInt(this.f8638k);
        parcel.writeInt(this.f8639l);
        parcel.writeInt(this.f8642o);
        parcel.writeInt(this.f8640m);
        parcel.writeInt(this.f8631d);
        parcel.writeInt(this.f8632e);
        parcel.writeInt(this.f8633f);
        parcel.writeInt(this.f8634g);
        parcel.writeInt(this.f8635h);
        parcel.writeInt(this.f8641n);
        parcel.writeByte(this.f8643p ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f8644q ? (byte) 1 : (byte) 0);
    }
}
