package p063c.p219j.p220a.p224n.p226b.p227b;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* renamed from: c.j.a.n.b.b.c */
/* loaded from: classes.dex */
public class C3124c implements Parcelable {
    public static final Parcelable.Creator<C3124c> CREATOR = new C3125a();

    /* renamed from: a */
    public Uri f13093a;

    /* renamed from: b */
    public String f13094b;

    /* renamed from: c */
    public String f13095c;

    /* renamed from: d */
    public String f13096d;

    /* renamed from: e */
    public int f13097e;

    /* renamed from: f */
    public int f13098f;

    /* renamed from: g */
    public long f13099g;

    /* renamed from: h */
    public long f13100h;

    /* renamed from: i */
    public long f13101i;

    /* renamed from: j */
    public boolean f13102j;

    /* renamed from: k */
    public boolean f13103k;

    /* renamed from: c.j.a.n.b.b.c$a */
    /* loaded from: classes.dex */
    static class C3125a implements Parcelable.Creator<C3124c> {
        C3125a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C3124c createFromParcel(Parcel parcel) {
            return new C3124c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C3124c[] newArray(int i) {
            return new C3124c[i];
        }
    }

    protected C3124c(Parcel parcel) {
        this.f13093a = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f13094b = parcel.readString();
        this.f13095c = parcel.readString();
        this.f13096d = parcel.readString();
        this.f13097e = parcel.readInt();
        this.f13098f = parcel.readInt();
        this.f13099g = parcel.readLong();
        this.f13100h = parcel.readLong();
        this.f13101i = parcel.readLong();
        boolean z = true;
        this.f13102j = parcel.readByte() != 0;
        this.f13103k = parcel.readByte() == 0 ? false : z;
    }

    public C3124c(String str, Uri uri, String str2, long j, int i, int i2, long j2, long j3, String str3) {
        this.f13094b = str;
        this.f13093a = uri;
        this.f13095c = str2;
        this.f13101i = j;
        this.f13097e = i;
        this.f13098f = i2;
        this.f13096d = str3;
        this.f13099g = j2;
        this.f13100h = j3;
        this.f13102j = false;
        this.f13103k = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        try {
            return this.f13095c.equalsIgnoreCase(((C3124c) obj).f13095c);
        } catch (ClassCastException e) {
            Log.e("Photo", "equals: " + Log.getStackTraceString(e));
            return super.equals(obj);
        }
    }

    public String toString() {
        return "Photo{name='" + this.f13094b + "', uri='" + this.f13093a.toString() + "', path='" + this.f13095c + "', time=" + this.f13101i + "', minWidth=" + this.f13097e + "', minHeight=" + this.f13098f + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f13093a, i);
        parcel.writeString(this.f13094b);
        parcel.writeString(this.f13095c);
        parcel.writeString(this.f13096d);
        parcel.writeInt(this.f13097e);
        parcel.writeInt(this.f13098f);
        parcel.writeLong(this.f13099g);
        parcel.writeLong(this.f13100h);
        parcel.writeLong(this.f13101i);
        parcel.writeByte(this.f13102j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f13103k ? (byte) 1 : (byte) 0);
    }
}
