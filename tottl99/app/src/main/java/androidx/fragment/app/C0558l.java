package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"BanParcelableUsage"})
/* renamed from: androidx.fragment.app.l */
/* loaded from: classes.dex */
public final class C0558l implements Parcelable {
    public static final Parcelable.Creator<C0558l> CREATOR = new C0559a();

    /* renamed from: a */
    ArrayList<C0562n> f3139a;

    /* renamed from: b */
    ArrayList<String> f3140b;

    /* renamed from: c */
    C0530b[] f3141c;

    /* renamed from: d */
    int f3142d;

    /* renamed from: e */
    String f3143e;

    /* renamed from: androidx.fragment.app.l$a */
    /* loaded from: classes.dex */
    static class C0559a implements Parcelable.Creator<C0558l> {
        C0559a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C0558l createFromParcel(Parcel parcel) {
            return new C0558l(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C0558l[] newArray(int i) {
            return new C0558l[i];
        }
    }

    public C0558l() {
        this.f3143e = null;
    }

    public C0558l(Parcel parcel) {
        this.f3143e = null;
        this.f3139a = parcel.createTypedArrayList(C0562n.CREATOR);
        this.f3140b = parcel.createStringArrayList();
        this.f3141c = (C0530b[]) parcel.createTypedArray(C0530b.CREATOR);
        this.f3142d = parcel.readInt();
        this.f3143e = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f3139a);
        parcel.writeStringList(this.f3140b);
        parcel.writeTypedArray(this.f3141c, i);
        parcel.writeInt(this.f3142d);
        parcel.writeString(this.f3143e);
    }
}
