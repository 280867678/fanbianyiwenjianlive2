package p063c.p219j.p220a.p224n.p226b.p227b;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* renamed from: c.j.a.n.b.b.c */
/* loaded from: classes.dex */
public class C3106c implements Parcelable {
    public static final Parcelable.Creator<C3106c> CREATOR = new C3107a();

    /* renamed from: a */
    public Uri f13087a;

    /* renamed from: b */
    public String f13088b;

    /* renamed from: c */
    public String f13089c;

    /* renamed from: d */
    public String f13090d;

    /* renamed from: e */
    public int f13091e;

    /* renamed from: f */
    public int f13092f;

    /* renamed from: g */
    public long f13093g;

    /* renamed from: h */
    public long f13094h;

    /* renamed from: i */
    public long f13095i;

    /* renamed from: j */
    public boolean f13096j;

    /* renamed from: k */
    public boolean f13097k;

    /* renamed from: c.j.a.n.b.b.c$a */
    /* loaded from: classes.dex */
    static class C3107a implements Parcelable.Creator<C3106c> {
        C3107a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C3106c createFromParcel(Parcel parcel) {
            return new C3106c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C3106c[] newArray(int i) {
            return new C3106c[i];
        }
    }

    protected C3106c(Parcel parcel) {
        this.f13087a = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f13088b = parcel.readString();
        this.f13089c = parcel.readString();
        this.f13090d = parcel.readString();
        this.f13091e = parcel.readInt();
        this.f13092f = parcel.readInt();
        this.f13093g = parcel.readLong();
        this.f13094h = parcel.readLong();
        this.f13095i = parcel.readLong();
        boolean z = true;
        this.f13096j = parcel.readByte() != 0;
        this.f13097k = parcel.readByte() == 0 ? false : z;
    }

    public C3106c(String str, Uri uri, String str2, long j, int i, int i2, long j2, long j3, String str3) {
        this.f13088b = str;
        this.f13087a = uri;
        this.f13089c = str2;
        this.f13095i = j;
        this.f13091e = i;
        this.f13092f = i2;
        this.f13090d = str3;
        this.f13093g = j2;
        this.f13094h = j3;
        this.f13096j = false;
        this.f13097k = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        try {
            return this.f13089c.equalsIgnoreCase(((C3106c) obj).f13089c);
        } catch (ClassCastException e) {
            Log.e("Photo", "equals: " + Log.getStackTraceString(e));
            return super.equals(obj);
        }
    }

    public String toString() {
        return "Photo{name='" + this.f13088b + "', uri='" + this.f13087a.toString() + "', path='" + this.f13089c + "', time=" + this.f13095i + "', minWidth=" + this.f13091e + "', minHeight=" + this.f13092f + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f13087a, i);
        parcel.writeString(this.f13088b);
        parcel.writeString(this.f13089c);
        parcel.writeString(this.f13090d);
        parcel.writeInt(this.f13091e);
        parcel.writeInt(this.f13092f);
        parcel.writeLong(this.f13093g);
        parcel.writeLong(this.f13094h);
        parcel.writeLong(this.f13095i);
        parcel.writeByte(this.f13096j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f13097k ? (byte) 1 : (byte) 0);
    }
}
