package android.support.p025v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: android.support.v4.media.session.ParcelableVolumeInfo */
/* loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new Parcelable.Creator<ParcelableVolumeInfo>() { // from class: android.support.v4.media.session.ParcelableVolumeInfo.1
        /* renamed from: a */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        /* renamed from: a */
        public ParcelableVolumeInfo[] newArray(int i) {
            return new ParcelableVolumeInfo[i];
        }
    };

    /* renamed from: a */
    public int f2367a;

    /* renamed from: b */
    public int f2368b;

    /* renamed from: c */
    public int f2369c;

    /* renamed from: d */
    public int f2370d;

    /* renamed from: e */
    public int f2371e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f2367a = parcel.readInt();
        this.f2369c = parcel.readInt();
        this.f2370d = parcel.readInt();
        this.f2371e = parcel.readInt();
        this.f2368b = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f2367a);
        parcel.writeInt(this.f2369c);
        parcel.writeInt(this.f2370d);
        parcel.writeInt(this.f2371e);
        parcel.writeInt(this.f2368b);
    }
}
