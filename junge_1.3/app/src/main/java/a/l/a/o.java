package a.l.a;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class o implements Parcelable {
    public static final Parcelable.Creator<o> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    public ArrayList<r> f1055b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList<String> f1056c;

    /* renamed from: d  reason: collision with root package name */
    public b[] f1057d;

    /* renamed from: e  reason: collision with root package name */
    public String f1058e;

    /* renamed from: f  reason: collision with root package name */
    public int f1059f;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<o> {
        @Override // android.os.Parcelable.Creator
        public o createFromParcel(Parcel parcel) {
            return new o(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public o[] newArray(int i) {
            return new o[i];
        }
    }

    public o() {
        this.f1058e = null;
    }

    public o(Parcel parcel) {
        this.f1058e = null;
        this.f1055b = parcel.createTypedArrayList(r.CREATOR);
        this.f1056c = parcel.createStringArrayList();
        this.f1057d = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f1058e = parcel.readString();
        this.f1059f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f1055b);
        parcel.writeStringList(this.f1056c);
        parcel.writeTypedArray(this.f1057d, i);
        parcel.writeString(this.f1058e);
        parcel.writeInt(this.f1059f);
    }
}
