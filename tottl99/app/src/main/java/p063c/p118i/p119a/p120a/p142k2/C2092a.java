package p063c.p118i.p119a.p120a.p142k2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.a */
/* loaded from: classes.dex */
public final class C2092a implements Parcelable {
    public static final Parcelable.Creator<C2092a> CREATOR = new C2093a();

    /* renamed from: a */
    private final AbstractC2094b[] f9202a;

    /* renamed from: c.i.a.a.k2.a$a */
    /* loaded from: classes.dex */
    class C2093a implements Parcelable.Creator<C2092a> {
        C2093a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2092a createFromParcel(Parcel parcel) {
            return new C2092a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2092a[] newArray(int i) {
            return new C2092a[i];
        }
    }

    /* renamed from: c.i.a.a.k2.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC2094b extends Parcelable {
        /* renamed from: f */
        C2503v0 mo7981f();

        /* renamed from: z */
        byte[] mo7982z();
    }

    C2092a(Parcel parcel) {
        this.f9202a = new AbstractC2094b[parcel.readInt()];
        int i = 0;
        while (true) {
            AbstractC2094b[] abstractC2094bArr = this.f9202a;
            if (i < abstractC2094bArr.length) {
                abstractC2094bArr[i] = (AbstractC2094b) parcel.readParcelable(AbstractC2094b.class.getClassLoader());
                i++;
            } else {
                return;
            }
        }
    }

    public C2092a(List<? extends AbstractC2094b> list) {
        this.f9202a = (AbstractC2094b[]) list.toArray(new AbstractC2094b[0]);
    }

    public C2092a(AbstractC2094b... abstractC2094bArr) {
        this.f9202a = abstractC2094bArr;
    }

    /* renamed from: C */
    public C2092a mo7968C(C2092a c2092a) {
        return c2092a == null ? this : mo7974l(c2092a.f9202a);
    }

    /* renamed from: D */
    public AbstractC2094b mo7969D(int i) {
        return this.f9202a[i];
    }

    /* renamed from: E */
    public int mo7970E() {
        return this.f9202a.length;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2092a.class == obj.getClass()) {
            return Arrays.equals(this.f9202a, ((C2092a) obj).f9202a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f9202a);
    }

    /* renamed from: l */
    public C2092a mo7974l(AbstractC2094b... abstractC2094bArr) {
        return abstractC2094bArr.length == 0 ? this : new C2092a((AbstractC2094b[]) C2458p0.m11895A0(this.f9202a, abstractC2094bArr));
    }

    public String toString() {
        String valueOf = String.valueOf(Arrays.toString(this.f9202a));
        return valueOf.length() != 0 ? "entries=".concat(valueOf) : new String("entries=");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9202a.length);
        for (AbstractC2094b abstractC2094b : this.f9202a) {
            parcel.writeParcelable(abstractC2094b, 0);
        }
    }
}
