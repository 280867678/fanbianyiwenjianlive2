package android.support.p025v4.app;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FragmentManager.java */
/* renamed from: android.support.v4.app.m */
/* loaded from: classes.dex */
public final class C0281m implements Parcelable {
    public static final Parcelable.Creator<C0281m> CREATOR = new Parcelable.Creator<C0281m>() { // from class: android.support.v4.app.m.1
        /* renamed from: a */
        public C0281m createFromParcel(Parcel parcel) {
            return new C0281m(parcel);
        }

        /* renamed from: a */
        public C0281m[] newArray(int i) {
            return new C0281m[i];
        }
    };

    /* renamed from: a */
    FragmentState[] f1743a;

    /* renamed from: b */
    int[] f1744b;

    /* renamed from: c */
    C0251d[] f1745c;

    /* renamed from: d */
    int f1746d;

    /* renamed from: e */
    int f1747e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C0281m() {
        this.f1746d = -1;
    }

    public C0281m(Parcel parcel) {
        this.f1746d = -1;
        this.f1743a = (FragmentState[]) parcel.createTypedArray(FragmentState.CREATOR);
        this.f1744b = parcel.createIntArray();
        this.f1745c = (C0251d[]) parcel.createTypedArray(C0251d.CREATOR);
        this.f1746d = parcel.readInt();
        this.f1747e = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedArray(this.f1743a, i);
        parcel.writeIntArray(this.f1744b);
        parcel.writeTypedArray(this.f1745c, i);
        parcel.writeInt(this.f1746d);
        parcel.writeInt(this.f1747e);
    }
}
