package p063c.p120j.p121a.p122a.p144k2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.a */
/* loaded from: classes.dex */
public final class C2134a implements Parcelable {
    public static final Parcelable.Creator<C2134a> CREATOR = new C2135a();

    /* renamed from: a */
    private final AbstractC2136b[] f9236a;

    /* renamed from: c.j.a.a.k2.a$a */
    /* loaded from: classes.dex */
    class C2135a implements Parcelable.Creator<C2134a> {
        C2135a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2134a createFromParcel(Parcel parcel) {
            return new C2134a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2134a[] newArray(int i) {
            return new C2134a[i];
        }
    }

    /* renamed from: c.j.a.a.k2.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC2136b extends Parcelable {
        /* renamed from: f */
        C2545v0 mo12780f();

        /* renamed from: z */
        byte[] mo12779z();
    }

    C2134a(Parcel parcel) {
        this.f9236a = new AbstractC2136b[parcel.readInt()];
        int i = 0;
        while (true) {
            AbstractC2136b[] abstractC2136bArr = this.f9236a;
            if (i < abstractC2136bArr.length) {
                abstractC2136bArr[i] = (AbstractC2136b) parcel.readParcelable(AbstractC2136b.class.getClassLoader());
                i++;
            } else {
                return;
            }
        }
    }

    public C2134a(List<? extends AbstractC2136b> list) {
        this.f9236a = (AbstractC2136b[]) list.toArray(new AbstractC2136b[0]);
    }

    public C2134a(AbstractC2136b... abstractC2136bArr) {
        this.f9236a = abstractC2136bArr;
    }

    /* renamed from: C */
    public C2134a m19647C(C2134a c2134a) {
        return c2134a == null ? this : m19644n(c2134a.f9236a);
    }

    /* renamed from: D */
    public AbstractC2136b m19646D(int i) {
        return this.f9236a[i];
    }

    /* renamed from: E */
    public int m19645E() {
        return this.f9236a.length;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2134a.class == obj.getClass()) {
            return Arrays.equals(this.f9236a, ((C2134a) obj).f9236a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f9236a);
    }

    /* renamed from: n */
    public C2134a m19644n(AbstractC2136b... abstractC2136bArr) {
        return abstractC2136bArr.length == 0 ? this : new C2134a((AbstractC2136b[]) C2500p0.m18461A0(this.f9236a, abstractC2136bArr));
    }

    public String toString() {
        String valueOf = String.valueOf(Arrays.toString(this.f9236a));
        return valueOf.length() != 0 ? "entries=".concat(valueOf) : new String("entries=");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9236a.length);
        for (AbstractC2136b abstractC2136b : this.f9236a) {
            parcel.writeParcelable(abstractC2136b, 0);
        }
    }
}
