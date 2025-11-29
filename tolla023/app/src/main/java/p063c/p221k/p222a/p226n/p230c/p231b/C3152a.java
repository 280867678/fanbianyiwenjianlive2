package p063c.p221k.p222a.p226n.p230c.p231b;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: c.k.a.n.c.b.a */
/* loaded from: classes.dex */
public class C3152a implements Parcelable {
    public static final Parcelable.Creator<C3152a> CREATOR = new C3153a();

    /* renamed from: a */
    public String f13140a;

    /* renamed from: b */
    public String f13141b;

    /* renamed from: c.k.a.n.c.b.a$a */
    /* loaded from: classes.dex */
    static class C3153a implements Parcelable.Creator<C3152a> {
        C3153a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C3152a createFromParcel(Parcel parcel) {
            return new C3152a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C3152a[] newArray(int i) {
            return new C3152a[i];
        }
    }

    protected C3152a(Parcel parcel) {
        this.f13140a = parcel.readString();
        this.f13141b = parcel.readString();
    }

    public C3152a(String str, String str2) {
        this.f13140a = str;
        this.f13141b = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f13140a);
        parcel.writeString(this.f13141b);
    }
}
