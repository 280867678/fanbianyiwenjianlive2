package com.coloros.ocs.base.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes2.dex */
public class CapabilityInfo implements Parcelable {
    public static final Parcelable.Creator<CapabilityInfo> CREATOR = new Parcelable.Creator<CapabilityInfo>() { // from class: com.coloros.ocs.base.common.CapabilityInfo.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ CapabilityInfo[] newArray(int i) {
            return new CapabilityInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CapabilityInfo createFromParcel(Parcel parcel) {
            return new CapabilityInfo(parcel);
        }
    };

    /* renamed from: a */
    private List<Feature> f11797a;

    /* renamed from: b */
    private int f11798b;

    /* renamed from: c */
    private AuthResult f11799c;

    /* renamed from: d */
    private IBinder f11800d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CapabilityInfo(List<Feature> list, int i, AuthResult authResult) {
        this(list, i, authResult, null);
    }

    public CapabilityInfo(List<Feature> list, int i, AuthResult authResult, IBinder iBinder) {
        this.f11797a = list;
        this.f11798b = i;
        this.f11799c = authResult;
        this.f11800d = iBinder;
    }

    /* renamed from: a */
    public List<Feature> m57041a() {
        return this.f11797a;
    }

    /* renamed from: b */
    public int m57039b() {
        return this.f11798b;
    }

    /* renamed from: c */
    public AuthResult m57038c() {
        return this.f11799c;
    }

    /* renamed from: d */
    public IBinder m57037d() {
        return this.f11800d;
    }

    /* renamed from: a */
    public void m57040a(IBinder iBinder) {
        this.f11800d = iBinder;
    }

    protected CapabilityInfo(Parcel parcel) {
        this.f11797a = parcel.readArrayList(Feature.class.getClassLoader());
        this.f11798b = parcel.readInt();
        this.f11799c = (AuthResult) parcel.readParcelable(AuthResult.class.getClassLoader());
        this.f11800d = parcel.readStrongBinder();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f11797a);
        parcel.writeInt(this.f11798b);
        parcel.writeParcelable(this.f11799c, 0);
        parcel.writeStrongBinder(this.f11800d);
    }
}
