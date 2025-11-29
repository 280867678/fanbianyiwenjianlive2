package android.support.p000v4.media;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;

@SuppressLint({"BanParcelableUsage"})
/* renamed from: android.support.v4.media.RatingCompat */
/* loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new C0003a();

    /* renamed from: a */
    public final int f13a;

    /* renamed from: b */
    public final float f14b;

    /* renamed from: android.support.v4.media.RatingCompat$a */
    /* loaded from: classes.dex */
    public class C0003a implements Parcelable.Creator<RatingCompat> {
        @Override // android.os.Parcelable.Creator
        public RatingCompat createFromParcel(Parcel parcel) {
            return new RatingCompat(parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        public RatingCompat[] newArray(int i) {
            return new RatingCompat[i];
        }
    }

    public RatingCompat(int i, float f) {
        this.f13a = i;
        this.f14b = f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.f13a;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Rating:style=");
        T.append(this.f13a);
        T.append(" rating=");
        float f = this.f14b;
        T.append(f < 0.0f ? "unrated" : String.valueOf(f));
        return T.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f13a);
        parcel.writeFloat(this.f14b);
    }
}
