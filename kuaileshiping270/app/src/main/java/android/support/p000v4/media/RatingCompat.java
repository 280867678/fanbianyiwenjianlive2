package android.support.p000v4.media;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: android.support.v4.media.RatingCompat */
/* loaded from: classes7.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new OooO00o();
    public final int OooO0Oo;
    public final float OooO0o0;

    /* renamed from: android.support.v4.media.RatingCompat$OooO00o */
    /* loaded from: classes7.dex */
    public static class OooO00o implements Parcelable.Creator<RatingCompat> {
        /* renamed from: OooO00o */
        public RatingCompat createFromParcel(Parcel parcel) {
            return new RatingCompat(parcel.readInt(), parcel.readFloat());
        }

        /* renamed from: OooO0O0 */
        public RatingCompat[] newArray(int i) {
            return new RatingCompat[i];
        }
    }

    public RatingCompat(int i, float f) {
        this.OooO0Oo = i;
        this.OooO0o0 = f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.OooO0Oo;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Rating:style=");
        sb.append(this.OooO0Oo);
        sb.append(" rating=");
        float f = this.OooO0o0;
        sb.append(f < 0.0f ? "unrated" : String.valueOf(f));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.OooO0Oo);
        parcel.writeFloat(this.OooO0o0);
    }
}
