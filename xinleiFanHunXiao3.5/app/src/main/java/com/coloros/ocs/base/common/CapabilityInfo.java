package com.coloros.ocs.base.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes7.dex */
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
    private List<Feature> f939a;

    /* renamed from: b */
    private int f940b;

    /* renamed from: c */
    private AuthResult f941c;

    /* renamed from: d */
    private IBinder f942d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CapabilityInfo(List<Feature> list, int i, AuthResult authResult) {
        this(list, i, authResult, null);
    }

    public CapabilityInfo(List<Feature> list, int i, AuthResult authResult, IBinder iBinder) {
        this.f939a = list;
        this.f940b = i;
        this.f941c = authResult;
        this.f942d = iBinder;
    }

    public List<Feature> getFeatures() {
        return this.f939a;
    }

    public int getVersion() {
        return this.f940b;
    }

    public AuthResult getAuthResult() {
        return this.f941c;
    }

    public IBinder getBinder() {
        return this.f942d;
    }

    public void setBinder(IBinder iBinder) {
        this.f942d = iBinder;
    }

    protected CapabilityInfo(Parcel parcel) {
        this.f939a = parcel.readArrayList(Feature.class.getClassLoader());
        this.f940b = parcel.readInt();
        this.f941c = (AuthResult) parcel.readParcelable(AuthResult.class.getClassLoader());
        this.f942d = parcel.readStrongBinder();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f939a);
        parcel.writeInt(this.f940b);
        parcel.writeParcelable(this.f941c, 0);
        parcel.writeStrongBinder(this.f942d);
    }
}
