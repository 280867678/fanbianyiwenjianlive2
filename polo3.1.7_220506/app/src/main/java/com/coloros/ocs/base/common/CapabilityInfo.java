package com.coloros.ocs.base.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes.dex */
public class CapabilityInfo implements Parcelable {
    public static final Parcelable.Creator<CapabilityInfo> CREATOR = new C0882a();

    /* renamed from: b */
    public List<Feature> f1499b;

    /* renamed from: c */
    public int f1500c;

    /* renamed from: d */
    public AuthResult f1501d;

    /* renamed from: e */
    public IBinder f1502e;

    /* renamed from: com.coloros.ocs.base.common.CapabilityInfo$a */
    /* loaded from: classes.dex */
    public static class C0882a implements Parcelable.Creator<CapabilityInfo> {
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CapabilityInfo createFromParcel(Parcel parcel) {
            return new CapabilityInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ CapabilityInfo[] newArray(int i) {
            return new CapabilityInfo[i];
        }
    }

    public CapabilityInfo(List<Feature> list, int i, AuthResult authResult) {
        this(list, i, authResult, null);
    }

    /* renamed from: a */
    public void m20172a(IBinder iBinder) {
        this.f1502e = iBinder;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: n */
    public AuthResult m20171n() {
        return this.f1501d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f1499b);
        parcel.writeInt(this.f1500c);
        parcel.writeParcelable(this.f1501d, 0);
        parcel.writeStrongBinder(this.f1502e);
    }

    public CapabilityInfo(List<Feature> list, int i, AuthResult authResult, IBinder iBinder) {
        this.f1499b = list;
        this.f1500c = i;
        this.f1501d = authResult;
        this.f1502e = iBinder;
    }

    public CapabilityInfo(Parcel parcel) {
        this.f1499b = parcel.readArrayList(Feature.class.getClassLoader());
        this.f1500c = parcel.readInt();
        this.f1501d = (AuthResult) parcel.readParcelable(AuthResult.class.getClassLoader());
        this.f1502e = parcel.readStrongBinder();
    }
}
