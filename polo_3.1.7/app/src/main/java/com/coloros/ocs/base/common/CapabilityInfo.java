package com.coloros.ocs.base.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes.dex */
public class CapabilityInfo implements Parcelable {
    public static final Parcelable.Creator<CapabilityInfo> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    public List<Feature> f928b;

    /* renamed from: c  reason: collision with root package name */
    public int f929c;

    /* renamed from: d  reason: collision with root package name */
    public AuthResult f930d;

    /* renamed from: e  reason: collision with root package name */
    public IBinder f931e;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<CapabilityInfo> {
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CapabilityInfo createFromParcel(Parcel parcel) {
            return new CapabilityInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ CapabilityInfo[] newArray(int i2) {
            return new CapabilityInfo[i2];
        }
    }

    public CapabilityInfo(List<Feature> list, int i2, AuthResult authResult) {
        this(list, i2, authResult, null);
    }

    public void a(IBinder iBinder) {
        this.f931e = iBinder;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AuthResult n() {
        return this.f930d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeList(this.f928b);
        parcel.writeInt(this.f929c);
        parcel.writeParcelable(this.f930d, 0);
        parcel.writeStrongBinder(this.f931e);
    }

    public CapabilityInfo(List<Feature> list, int i2, AuthResult authResult, IBinder iBinder) {
        this.f928b = list;
        this.f929c = i2;
        this.f930d = authResult;
        this.f931e = iBinder;
    }

    public CapabilityInfo(Parcel parcel) {
        this.f928b = parcel.readArrayList(Feature.class.getClassLoader());
        this.f929c = parcel.readInt();
        this.f930d = (AuthResult) parcel.readParcelable(AuthResult.class.getClassLoader());
        this.f931e = parcel.readStrongBinder();
    }
}
