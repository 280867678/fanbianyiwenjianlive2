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

    /* renamed from: a  reason: collision with root package name */
    private List<Feature> f463a;

    /* renamed from: b  reason: collision with root package name */
    private int f464b;
    private AuthResult c;
    private IBinder d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CapabilityInfo(List<Feature> list, int i, AuthResult authResult) {
        this(list, i, authResult, null);
    }

    public CapabilityInfo(List<Feature> list, int i, AuthResult authResult, IBinder iBinder) {
        this.f463a = list;
        this.f464b = i;
        this.c = authResult;
        this.d = iBinder;
    }

    public AuthResult getAuthResult() {
        return this.c;
    }

    public void setBinder(IBinder iBinder) {
        this.d = iBinder;
    }

    protected CapabilityInfo(Parcel parcel) {
        this.f463a = parcel.readArrayList(Feature.class.getClassLoader());
        this.f464b = parcel.readInt();
        this.c = (AuthResult) parcel.readParcelable(AuthResult.class.getClassLoader());
        this.d = parcel.readStrongBinder();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f463a);
        parcel.writeInt(this.f464b);
        parcel.writeParcelable(this.c, 0);
        parcel.writeStrongBinder(this.d);
    }
}
