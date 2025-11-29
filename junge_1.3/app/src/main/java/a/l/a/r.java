package a.l.a;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class r implements Parcelable {
    public static final Parcelable.Creator<r> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    public final String f1070b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1071c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f1072d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1073e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1074f;

    /* renamed from: g  reason: collision with root package name */
    public final String f1075g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final Bundle k;
    public final boolean l;
    public final int m;
    public Bundle n;
    public Fragment o;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<r> {
        @Override // android.os.Parcelable.Creator
        public r createFromParcel(Parcel parcel) {
            return new r(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public r[] newArray(int i) {
            return new r[i];
        }
    }

    public r(Parcel parcel) {
        this.f1070b = parcel.readString();
        this.f1071c = parcel.readString();
        boolean z = true;
        this.f1072d = parcel.readInt() != 0;
        this.f1073e = parcel.readInt();
        this.f1074f = parcel.readInt();
        this.f1075g = parcel.readString();
        this.h = parcel.readInt() != 0;
        this.i = parcel.readInt() != 0;
        this.j = parcel.readInt() != 0;
        this.k = parcel.readBundle();
        this.l = parcel.readInt() == 0 ? false : z;
        this.n = parcel.readBundle();
        this.m = parcel.readInt();
    }

    public r(Fragment fragment) {
        this.f1070b = fragment.getClass().getName();
        this.f1071c = fragment.f1757f;
        this.f1072d = fragment.n;
        this.f1073e = fragment.w;
        this.f1074f = fragment.x;
        this.f1075g = fragment.y;
        this.h = fragment.B;
        this.i = fragment.m;
        this.j = fragment.A;
        this.k = fragment.f1758g;
        this.l = fragment.z;
        this.m = fragment.P.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f1070b);
        sb.append(" (");
        sb.append(this.f1071c);
        sb.append(")}:");
        if (this.f1072d) {
            sb.append(" fromLayout");
        }
        if (this.f1074f != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f1074f));
        }
        String str = this.f1075g;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f1075g);
        }
        if (this.h) {
            sb.append(" retainInstance");
        }
        if (this.i) {
            sb.append(" removing");
        }
        if (this.j) {
            sb.append(" detached");
        }
        if (this.l) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f1070b);
        parcel.writeString(this.f1071c);
        parcel.writeInt(this.f1072d ? 1 : 0);
        parcel.writeInt(this.f1073e);
        parcel.writeInt(this.f1074f);
        parcel.writeString(this.f1075g);
        parcel.writeInt(this.h ? 1 : 0);
        parcel.writeInt(this.i ? 1 : 0);
        parcel.writeInt(this.j ? 1 : 0);
        parcel.writeBundle(this.k);
        parcel.writeInt(this.l ? 1 : 0);
        parcel.writeBundle(this.n);
        parcel.writeInt(this.m);
    }
}
