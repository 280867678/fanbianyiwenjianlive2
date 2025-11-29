package p063c.p219j.p220a.p224n.p228c.p229b;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: c.j.a.n.c.b.a */
/* loaded from: classes.dex */
public class C3128a implements Parcelable {
    public static final Parcelable.Creator<C3128a> CREATOR = new C3129a();

    /* renamed from: a */
    public String f13112a;

    /* renamed from: b */
    public String f13113b;

    /* renamed from: c.j.a.n.c.b.a$a */
    /* loaded from: classes.dex */
    static class C3129a implements Parcelable.Creator<C3128a> {
        C3129a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C3128a createFromParcel(Parcel parcel) {
            return new C3128a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C3128a[] newArray(int i) {
            return new C3128a[i];
        }
    }

    protected C3128a(Parcel parcel) {
        this.f13112a = parcel.readString();
        this.f13113b = parcel.readString();
    }

    public C3128a(String str, String str2) {
        this.f13112a = str;
        this.f13113b = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f13112a);
        parcel.writeString(this.f13113b);
    }
}
