package p063c.p118i.p119a.p120a.p142k2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.a */
/* loaded from: classes.dex */
public final class C2110a implements Parcelable {
    public static final Parcelable.Creator<C2110a> CREATOR = new C2111a();

    /* renamed from: a */
    private final AbstractC2112b[] f9208a;

    /* renamed from: c.i.a.a.k2.a$a */
    /* loaded from: classes.dex */
    class C2111a implements Parcelable.Creator<C2110a> {
        C2111a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2110a createFromParcel(Parcel parcel) {
            return new C2110a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2110a[] newArray(int i) {
            return new C2110a[i];
        }
    }

    /* renamed from: c.i.a.a.k2.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC2112b extends Parcelable {
        /* renamed from: f */
        C2521v0 mo11870f();

        /* renamed from: z */
        byte[] mo11869z();
    }

    C2110a(Parcel parcel) {
        this.f9208a = new AbstractC2112b[parcel.readInt()];
        int i = 0;
        while (true) {
            AbstractC2112b[] abstractC2112bArr = this.f9208a;
            if (i < abstractC2112bArr.length) {
                abstractC2112bArr[i] = (AbstractC2112b) parcel.readParcelable(AbstractC2112b.class.getClassLoader());
                i++;
            } else {
                return;
            }
        }
    }

    public C2110a(List<? extends AbstractC2112b> list) {
        this.f9208a = (AbstractC2112b[]) list.toArray(new AbstractC2112b[0]);
    }

    public C2110a(AbstractC2112b... abstractC2112bArr) {
        this.f9208a = abstractC2112bArr;
    }

    /* renamed from: C */
    public C2110a m18640C(C2110a c2110a) {
        return c2110a == null ? this : m18637l(c2110a.f9208a);
    }

    /* renamed from: D */
    public AbstractC2112b m18639D(int i) {
        return this.f9208a[i];
    }

    /* renamed from: E */
    public int m18638E() {
        return this.f9208a.length;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2110a.class == obj.getClass()) {
            return Arrays.equals(this.f9208a, ((C2110a) obj).f9208a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f9208a);
    }

    /* renamed from: l */
    public C2110a m18637l(AbstractC2112b... abstractC2112bArr) {
        return abstractC2112bArr.length == 0 ? this : new C2110a((AbstractC2112b[]) C2476p0.m17454A0(this.f9208a, abstractC2112bArr));
    }

    public String toString() {
        String valueOf = String.valueOf(Arrays.toString(this.f9208a));
        return valueOf.length() != 0 ? "entries=".concat(valueOf) : new String("entries=");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9208a.length);
        for (AbstractC2112b abstractC2112b : this.f9208a) {
            parcel.writeParcelable(abstractC2112b, 0);
        }
    }
}
