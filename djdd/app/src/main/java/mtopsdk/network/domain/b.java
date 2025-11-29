package mtopsdk.network.domain;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: ParcelableRequestBodyImpl.java */
/* loaded from: classes.dex */
final class b implements Parcelable.Creator<ParcelableRequestBodyImpl> {
    @Override // android.os.Parcelable.Creator
    public final ParcelableRequestBodyImpl createFromParcel(Parcel parcel) {
        return new ParcelableRequestBodyImpl(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final ParcelableRequestBodyImpl[] newArray(int i2) {
        return new ParcelableRequestBodyImpl[i2];
    }
}
