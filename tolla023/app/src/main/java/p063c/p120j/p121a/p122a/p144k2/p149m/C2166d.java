package p063c.p120j.p121a.p122a.p144k2.p149m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.m.d */
/* loaded from: classes.dex */
public final class C2166d extends AbstractC2177i {
    public static final Parcelable.Creator<C2166d> CREATOR = new C2167a();

    /* renamed from: b */
    public final String f9290b;

    /* renamed from: c */
    public final int f9291c;

    /* renamed from: d */
    public final int f9292d;

    /* renamed from: e */
    public final long f9293e;

    /* renamed from: f */
    public final long f9294f;

    /* renamed from: g */
    private final AbstractC2177i[] f9295g;

    /* renamed from: c.j.a.a.k2.m.d$a */
    /* loaded from: classes.dex */
    class C2167a implements Parcelable.Creator<C2166d> {
        C2167a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2166d createFromParcel(Parcel parcel) {
            return new C2166d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2166d[] newArray(int i) {
            return new C2166d[i];
        }
    }

    C2166d(Parcel parcel) {
        super("CHAP");
        this.f9290b = (String) C2500p0.m18394i(parcel.readString());
        this.f9291c = parcel.readInt();
        this.f9292d = parcel.readInt();
        this.f9293e = parcel.readLong();
        this.f9294f = parcel.readLong();
        int readInt = parcel.readInt();
        this.f9295g = new AbstractC2177i[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f9295g[i] = (AbstractC2177i) parcel.readParcelable(AbstractC2177i.class.getClassLoader());
        }
    }

    public C2166d(String str, int i, int i2, long j, long j2, AbstractC2177i[] abstractC2177iArr) {
        super("CHAP");
        this.f9290b = str;
        this.f9291c = i;
        this.f9292d = i2;
        this.f9293e = j;
        this.f9294f = j2;
        this.f9295g = abstractC2177iArr;
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.p149m.AbstractC2177i, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2166d.class != obj.getClass()) {
            return false;
        }
        C2166d c2166d = (C2166d) obj;
        return this.f9291c == c2166d.f9291c && this.f9292d == c2166d.f9292d && this.f9293e == c2166d.f9293e && this.f9294f == c2166d.f9294f && C2500p0.m18408b(this.f9290b, c2166d.f9290b) && Arrays.equals(this.f9295g, c2166d.f9295g);
    }

    public int hashCode() {
        int i = (((((((527 + this.f9291c) * 31) + this.f9292d) * 31) + ((int) this.f9293e)) * 31) + ((int) this.f9294f)) * 31;
        String str = this.f9290b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9290b);
        parcel.writeInt(this.f9291c);
        parcel.writeInt(this.f9292d);
        parcel.writeLong(this.f9293e);
        parcel.writeLong(this.f9294f);
        parcel.writeInt(this.f9295g.length);
        for (AbstractC2177i abstractC2177i : this.f9295g) {
            parcel.writeParcelable(abstractC2177i, 0);
        }
    }
}
