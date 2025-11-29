package p063c.p120j.p121a.p122a.p144k2.p149m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.m.c */
/* loaded from: classes.dex */
public final class C2164c extends AbstractC2177i {
    public static final Parcelable.Creator<C2164c> CREATOR = new C2165a();

    /* renamed from: b */
    public final byte[] f9289b;

    /* renamed from: c.j.a.a.k2.m.c$a */
    /* loaded from: classes.dex */
    class C2165a implements Parcelable.Creator<C2164c> {
        C2165a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2164c createFromParcel(Parcel parcel) {
            return new C2164c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2164c[] newArray(int i) {
            return new C2164c[i];
        }
    }

    C2164c(Parcel parcel) {
        super((String) C2500p0.m18394i(parcel.readString()));
        this.f9289b = (byte[]) C2500p0.m18394i(parcel.createByteArray());
    }

    public C2164c(String str, byte[] bArr) {
        super(str);
        this.f9289b = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2164c.class != obj.getClass()) {
            return false;
        }
        C2164c c2164c = (C2164c) obj;
        return this.f9313a.equals(c2164c.f9313a) && Arrays.equals(this.f9289b, c2164c.f9289b);
    }

    public int hashCode() {
        return ((527 + this.f9313a.hashCode()) * 31) + Arrays.hashCode(this.f9289b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9313a);
        parcel.writeByteArray(this.f9289b);
    }
}
