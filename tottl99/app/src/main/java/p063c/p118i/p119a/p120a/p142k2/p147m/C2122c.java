package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.m.c */
/* loaded from: classes.dex */
public final class C2122c extends AbstractC2135i {
    public static final Parcelable.Creator<C2122c> CREATOR = new C2123a();

    /* renamed from: b */
    public final byte[] f9255b;

    /* renamed from: c.i.a.a.k2.m.c$a */
    /* loaded from: classes.dex */
    class C2123a implements Parcelable.Creator<C2122c> {
        C2123a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2122c createFromParcel(Parcel parcel) {
            return new C2122c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2122c[] newArray(int i) {
            return new C2122c[i];
        }
    }

    C2122c(Parcel parcel) {
        super((String) C2458p0.m11962i(parcel.readString()));
        this.f9255b = (byte[]) C2458p0.m11962i(parcel.createByteArray());
    }

    public C2122c(String str, byte[] bArr) {
        super(str);
        this.f9255b = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2122c.class != obj.getClass()) {
            return false;
        }
        C2122c c2122c = (C2122c) obj;
        return this.f9279a.equals(c2122c.f9279a) && Arrays.equals(this.f9255b, c2122c.f9255b);
    }

    public int hashCode() {
        return ((527 + this.f9279a.hashCode()) * 31) + Arrays.hashCode(this.f9255b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9279a);
        parcel.writeByteArray(this.f9255b);
    }
}
