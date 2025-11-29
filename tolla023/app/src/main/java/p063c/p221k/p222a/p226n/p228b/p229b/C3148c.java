package p063c.p221k.p222a.p226n.p228b.p229b;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* renamed from: c.k.a.n.b.b.c */
/* loaded from: classes.dex */
public class C3148c implements Parcelable {
    public static final Parcelable.Creator<C3148c> CREATOR = new C3149a();

    /* renamed from: a */
    public Uri f13121a;

    /* renamed from: b */
    public String f13122b;

    /* renamed from: c */
    public String f13123c;

    /* renamed from: d */
    public String f13124d;

    /* renamed from: e */
    public int f13125e;

    /* renamed from: f */
    public int f13126f;

    /* renamed from: g */
    public long f13127g;

    /* renamed from: h */
    public long f13128h;

    /* renamed from: i */
    public long f13129i;

    /* renamed from: j */
    public boolean f13130j;

    /* renamed from: k */
    public boolean f13131k;

    /* renamed from: c.k.a.n.b.b.c$a */
    /* loaded from: classes.dex */
    static class C3149a implements Parcelable.Creator<C3148c> {
        C3149a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C3148c createFromParcel(Parcel parcel) {
            return new C3148c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C3148c[] newArray(int i) {
            return new C3148c[i];
        }
    }

    protected C3148c(Parcel parcel) {
        this.f13121a = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f13122b = parcel.readString();
        this.f13123c = parcel.readString();
        this.f13124d = parcel.readString();
        this.f13125e = parcel.readInt();
        this.f13126f = parcel.readInt();
        this.f13127g = parcel.readLong();
        this.f13128h = parcel.readLong();
        this.f13129i = parcel.readLong();
        boolean z = true;
        this.f13130j = parcel.readByte() != 0;
        this.f13131k = parcel.readByte() == 0 ? false : z;
    }

    public C3148c(String str, Uri uri, String str2, long j, int i, int i2, long j2, long j3, String str3) {
        this.f13122b = str;
        this.f13121a = uri;
        this.f13123c = str2;
        this.f13129i = j;
        this.f13125e = i;
        this.f13126f = i2;
        this.f13124d = str3;
        this.f13127g = j2;
        this.f13128h = j3;
        this.f13130j = false;
        this.f13131k = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        try {
            return this.f13123c.equalsIgnoreCase(((C3148c) obj).f13123c);
        } catch (ClassCastException e) {
            Log.e("Photo", "equals: " + Log.getStackTraceString(e));
            return super.equals(obj);
        }
    }

    public String toString() {
        return "Photo{name='" + this.f13122b + "', uri='" + this.f13121a.toString() + "', path='" + this.f13123c + "', time=" + this.f13129i + "', minWidth=" + this.f13125e + "', minHeight=" + this.f13126f + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f13121a, i);
        parcel.writeString(this.f13122b);
        parcel.writeString(this.f13123c);
        parcel.writeString(this.f13124d);
        parcel.writeInt(this.f13125e);
        parcel.writeInt(this.f13126f);
        parcel.writeLong(this.f13127g);
        parcel.writeLong(this.f13128h);
        parcel.writeLong(this.f13129i);
        parcel.writeByte(this.f13130j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f13131k ? (byte) 1 : (byte) 0);
    }
}
