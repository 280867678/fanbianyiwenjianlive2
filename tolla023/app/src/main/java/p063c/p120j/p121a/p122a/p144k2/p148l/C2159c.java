package p063c.p120j.p121a.p122a.p144k2.p148l;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.C2137b;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.k2.l.c */
/* loaded from: classes.dex */
public final class C2159c implements C2134a.AbstractC2136b {
    public static final Parcelable.Creator<C2159c> CREATOR = new C2160a();

    /* renamed from: a */
    public final byte[] f9281a;

    /* renamed from: b */
    public final String f9282b;

    /* renamed from: c */
    public final String f9283c;

    /* renamed from: c.j.a.a.k2.l.c$a */
    /* loaded from: classes.dex */
    class C2160a implements Parcelable.Creator<C2159c> {
        C2160a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2159c createFromParcel(Parcel parcel) {
            return new C2159c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2159c[] newArray(int i) {
            return new C2159c[i];
        }
    }

    C2159c(Parcel parcel) {
        this.f9281a = (byte[]) C2469f.m18567e(parcel.createByteArray());
        this.f9282b = parcel.readString();
        this.f9283c = parcel.readString();
    }

    public C2159c(byte[] bArr, String str, String str2) {
        this.f9281a = bArr;
        this.f9282b = str;
        this.f9283c = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2159c.class == obj.getClass()) {
            return Arrays.equals(this.f9281a, ((C2159c) obj).f9281a);
        }
        return false;
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: f */
    public /* synthetic */ C2545v0 mo12780f() {
        return C2137b.m19640b(this);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f9281a);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f9282b, this.f9283c, Integer.valueOf(this.f9281a.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.f9281a);
        parcel.writeString(this.f9282b);
        parcel.writeString(this.f9283c);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: z */
    public /* synthetic */ byte[] mo12779z() {
        return C2137b.m19641a(this);
    }
}
