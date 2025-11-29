package tencent.p804z5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* renamed from: tencent.z5.r0 */
/* loaded from: classes.dex */
public final class TrackGroupArray implements Parcelable {

    /* renamed from: a */
    public final int f27210a;

    /* renamed from: b */
    public final TrackGroup[] f27211b;

    /* renamed from: c */
    public int f27212c;

    /* renamed from: d */
    public static final TrackGroupArray f27209d = new TrackGroupArray(new TrackGroup[0]);
    public static final Parcelable.Creator<TrackGroupArray> CREATOR = new C7166a();

    /* compiled from: TrackGroupArray.java */
    /* renamed from: tencent.z5.r0$a */
    /* loaded from: classes.dex */
    public class C7166a implements Parcelable.Creator<TrackGroupArray> {
        @Override // android.os.Parcelable.Creator
        public TrackGroupArray createFromParcel(Parcel parcel) {
            return new TrackGroupArray(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public TrackGroupArray[] newArray(int i) {
            return new TrackGroupArray[i];
        }
    }

    public TrackGroupArray(TrackGroup... q0VarArr) {
        this.f27211b = q0VarArr;
        this.f27210a = q0VarArr.length;
    }

    /* renamed from: a */
    public int m236a(TrackGroup q0Var) {
        for (int i = 0; i < this.f27210a; i++) {
            if (this.f27211b[i] == q0Var) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public boolean m235b() {
        return this.f27210a == 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackGroupArray.class != obj.getClass()) {
            return false;
        }
        TrackGroupArray r0Var = (TrackGroupArray) obj;
        return this.f27210a == r0Var.f27210a && Arrays.equals(this.f27211b, r0Var.f27211b);
    }

    public int hashCode() {
        if (this.f27212c == 0) {
            this.f27212c = Arrays.hashCode(this.f27211b);
        }
        return this.f27212c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f27210a);
        for (int i2 = 0; i2 < this.f27210a; i2++) {
            parcel.writeParcelable(this.f27211b[i2], 0);
        }
    }

    public TrackGroupArray(Parcel parcel) {
        int readInt = parcel.readInt();
        this.f27210a = readInt;
        this.f27211b = new TrackGroup[readInt];
        for (int i = 0; i < this.f27210a; i++) {
            this.f27211b[i] = (TrackGroup) parcel.readParcelable(TrackGroup.class.getClassLoader());
        }
    }
}
