package com.tencent.mmkv;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class ParcelableMMKV implements Parcelable {
    public static final Parcelable.Creator<ParcelableMMKV> CREATOR = new OooO00o();
    public final String OooO0Oo;
    public int OooO0o;
    public int OooO0o0;
    public String OooO0oO;

    /* loaded from: classes3.dex */
    public class OooO00o implements Parcelable.Creator<ParcelableMMKV> {
        /* renamed from: OooO00o */
        public ParcelableMMKV createFromParcel(Parcel parcel) {
            String readString = parcel.readString();
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel);
            ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel);
            String readString2 = parcel.readString();
            if (parcelFileDescriptor == null || parcelFileDescriptor2 == null) {
                return null;
            }
            return new ParcelableMMKV(readString, parcelFileDescriptor.detachFd(), parcelFileDescriptor2.detachFd(), readString2, null);
        }

        /* renamed from: OooO0O0 */
        public ParcelableMMKV[] newArray(int i) {
            return new ParcelableMMKV[i];
        }
    }

    public /* synthetic */ ParcelableMMKV(String str, int i, int i2, String str2, OooO00o oooO00o) {
        this(str, i, i2, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        try {
            parcel.writeString(this.OooO0Oo);
            ParcelFileDescriptor fromFd = ParcelFileDescriptor.fromFd(this.OooO0o0);
            ParcelFileDescriptor fromFd2 = ParcelFileDescriptor.fromFd(this.OooO0o);
            int i2 = i | 1;
            fromFd.writeToParcel(parcel, i2);
            fromFd2.writeToParcel(parcel, i2);
            if (this.OooO0oO != null) {
                parcel.writeString(this.OooO0oO);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ParcelableMMKV(String str, int i, int i2, String str2) {
        this.OooO0o0 = -1;
        this.OooO0o = -1;
        this.OooO0oO = null;
        this.OooO0Oo = str;
        this.OooO0o0 = i;
        this.OooO0o = i2;
        this.OooO0oO = str2;
    }
}
