package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.m.c */
/* loaded from: classes.dex */
public final class C2140c extends AbstractC2153i {
    public static final Parcelable.Creator<C2140c> CREATOR = new C2141a();

    /* renamed from: b */
    public final byte[] f9261b;

    /* renamed from: c.i.a.a.k2.m.c$a */
    /* loaded from: classes.dex */
    class C2141a implements Parcelable.Creator<C2140c> {
        C2141a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2140c createFromParcel(Parcel parcel) {
            return new C2140c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2140c[] newArray(int i) {
            return new C2140c[i];
        }
    }

    C2140c(Parcel parcel) {
        super((String) C2476p0.m17387i(parcel.readString()));
        this.f9261b = (byte[]) C2476p0.m17387i(parcel.createByteArray());
    }

    public C2140c(String str, byte[] bArr) {
        super(str);
        this.f9261b = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2140c.class != obj.getClass()) {
            return false;
        }
        C2140c c2140c = (C2140c) obj;
        return this.f9285a.equals(c2140c.f9285a) && Arrays.equals(this.f9261b, c2140c.f9261b);
    }

    public int hashCode() {
        return ((527 + this.f9285a.hashCode()) * 31) + Arrays.hashCode(this.f9261b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9285a);
        parcel.writeByteArray(this.f9261b);
    }
}
