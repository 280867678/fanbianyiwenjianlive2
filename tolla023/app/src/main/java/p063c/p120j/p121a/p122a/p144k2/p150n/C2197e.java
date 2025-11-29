package p063c.p120j.p121a.p122a.p144k2.p150n;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.C2137b;
import p063c.p120j.p184b.p188d.C2787b;

/* renamed from: c.j.a.a.k2.n.e */
/* loaded from: classes.dex */
public final class C2197e implements C2134a.AbstractC2136b {
    public static final Parcelable.Creator<C2197e> CREATOR = new C2198a();

    /* renamed from: a */
    public final float f9343a;

    /* renamed from: b */
    public final int f9344b;

    /* renamed from: c.j.a.a.k2.n.e$a */
    /* loaded from: classes.dex */
    class C2198a implements Parcelable.Creator<C2197e> {
        C2198a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2197e createFromParcel(Parcel parcel) {
            return new C2197e(parcel, (C2198a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2197e[] newArray(int i) {
            return new C2197e[i];
        }
    }

    public C2197e(float f, int i) {
        this.f9343a = f;
        this.f9344b = i;
    }

    private C2197e(Parcel parcel) {
        this.f9343a = parcel.readFloat();
        this.f9344b = parcel.readInt();
    }

    /* synthetic */ C2197e(Parcel parcel, C2198a c2198a) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2197e.class != obj.getClass()) {
            return false;
        }
        C2197e c2197e = (C2197e) obj;
        return this.f9343a == c2197e.f9343a && this.f9344b == c2197e.f9344b;
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: f */
    public /* synthetic */ C2545v0 mo12780f() {
        return C2137b.m19640b(this);
    }

    public int hashCode() {
        return ((527 + C2787b.m17116a(this.f9343a)) * 31) + this.f9344b;
    }

    public String toString() {
        float f = this.f9343a;
        int i = this.f9344b;
        StringBuilder sb = new StringBuilder(73);
        sb.append("smta: captureFrameRate=");
        sb.append(f);
        sb.append(", svcTemporalLayerCount=");
        sb.append(i);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.f9343a);
        parcel.writeInt(this.f9344b);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: z */
    public /* synthetic */ byte[] mo12779z() {
        return C2137b.m19641a(this);
    }
}
