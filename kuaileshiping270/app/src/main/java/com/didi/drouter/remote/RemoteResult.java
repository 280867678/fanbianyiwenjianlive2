package com.didi.drouter.remote;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class RemoteResult implements Parcelable {
    public static final Parcelable.Creator<RemoteResult> CREATOR = new OooO00o();
    public String OooO0Oo;
    public Object OooO0o0;

    /* loaded from: classes6.dex */
    public static class OooO00o implements Parcelable.Creator<RemoteResult> {
        /* renamed from: OooO00o */
        public RemoteResult createFromParcel(Parcel parcel) {
            return new RemoteResult(parcel);
        }

        /* renamed from: OooO0O0 */
        public RemoteResult[] newArray(int i) {
            return new RemoteResult[i];
        }
    }

    public RemoteResult(String str) {
        this.OooO0Oo = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.OooO0Oo);
        parcel.writeValue(RemoteStream.OooO0Oo(this.OooO0o0));
    }

    public RemoteResult(Parcel parcel) {
        this.OooO0Oo = parcel.readString();
        this.OooO0o0 = RemoteStream.OooO0OO(parcel.readValue(RemoteResult.class.getClassLoader()));
    }
}
