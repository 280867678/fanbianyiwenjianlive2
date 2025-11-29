package p063c.p219j.p220a.p224n.p228c.p229b;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: c.j.a.n.c.b.a */
/* loaded from: classes.dex */
public class C3110a implements Parcelable {
    public static final Parcelable.Creator<C3110a> CREATOR = new C3111a();

    /* renamed from: a */
    public String f13106a;

    /* renamed from: b */
    public String f13107b;

    /* renamed from: c.j.a.n.c.b.a$a */
    /* loaded from: classes.dex */
    static class C3111a implements Parcelable.Creator<C3110a> {
        C3111a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C3110a createFromParcel(Parcel parcel) {
            return new C3110a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C3110a[] newArray(int i) {
            return new C3110a[i];
        }
    }

    protected C3110a(Parcel parcel) {
        this.f13106a = parcel.readString();
        this.f13107b = parcel.readString();
    }

    public C3110a(String str, String str2) {
        this.f13106a = str;
        this.f13107b = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f13106a);
        parcel.writeString(this.f13107b);
    }
}
