package com.coloros.ocs.base.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public class CapabilityInfo implements Parcelable {
    public static final Parcelable.Creator<CapabilityInfo> CREATOR = new Parcelable.Creator<CapabilityInfo>() {
        /* class com.coloros.ocs.base.common.CapabilityInfo.C12081 */

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ CapabilityInfo[] newArray(int i) {
            return new CapabilityInfo[i];
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CapabilityInfo createFromParcel(Parcel parcel) {
            return new CapabilityInfo(parcel);
        }
    };

    /* renamed from: a */
    private List<Feature> f1254a;

    /* renamed from: b */
    private int f1255b;

    /* renamed from: c */
    private AuthResult f1256c;

    /* renamed from: d */
    private IBinder f1257d;

    public int describeContents() {
        return 0;
    }

    public CapabilityInfo(List<Feature> list, int i, AuthResult authResult) {
        this(list, i, authResult, null);
    }

    public CapabilityInfo(List<Feature> list, int i, AuthResult authResult, IBinder iBinder) {
        this.f1254a = list;
        this.f1255b = i;
        this.f1256c = authResult;
        this.f1257d = iBinder;
    }

    public AuthResult getAuthResult() {
        return this.f1256c;
    }

    public void setBinder(IBinder iBinder) {
        this.f1257d = iBinder;
    }

    protected CapabilityInfo(Parcel parcel) {
        this.f1254a = parcel.readArrayList(Feature.class.getClassLoader());
        this.f1255b = parcel.readInt();
        this.f1256c = (AuthResult) parcel.readParcelable(AuthResult.class.getClassLoader());
        this.f1257d = parcel.readStrongBinder();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f1254a);
        parcel.writeInt(this.f1255b);
        parcel.writeParcelable(this.f1256c, 0);
        parcel.writeStrongBinder(this.f1257d);
    }
}
