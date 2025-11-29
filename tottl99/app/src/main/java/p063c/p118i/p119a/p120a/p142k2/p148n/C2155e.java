package p063c.p118i.p119a.p120a.p142k2.p148n;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.C2095b;
import p063c.p118i.p182b.p186d.C2745b;

/* renamed from: c.i.a.a.k2.n.e */
/* loaded from: classes.dex */
public final class C2155e implements C2092a.AbstractC2094b {
    public static final Parcelable.Creator<C2155e> CREATOR = new C2156a();

    /* renamed from: a */
    public final float f9309a;

    /* renamed from: b */
    public final int f9310b;

    /* renamed from: c.i.a.a.k2.n.e$a */
    /* loaded from: classes.dex */
    class C2156a implements Parcelable.Creator<C2155e> {
        C2156a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2155e createFromParcel(Parcel parcel) {
            return new C2155e(parcel, (C2156a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2155e[] newArray(int i) {
            return new C2155e[i];
        }
    }

    public C2155e(float f, int i) {
        this.f9309a = f;
        this.f9310b = i;
    }

    private C2155e(Parcel parcel) {
        this.f9309a = parcel.readFloat();
        this.f9310b = parcel.readInt();
    }

    /* synthetic */ C2155e(Parcel parcel, C2156a c2156a) {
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
        if (obj == null || C2155e.class != obj.getClass()) {
            return false;
        }
        C2155e c2155e = (C2155e) obj;
        return this.f9309a == c2155e.f9309a && this.f9310b == c2155e.f9310b;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: f */
    public /* synthetic */ C2503v0 mo7981f() {
        return C2095b.m10204b(this);
    }

    public int hashCode() {
        return ((527 + C2745b.m13431a(this.f9309a)) * 31) + this.f9310b;
    }

    public String toString() {
        float f = this.f9309a;
        int i = this.f9310b;
        StringBuilder sb = new StringBuilder(73);
        sb.append("smta: captureFrameRate=");
        sb.append(f);
        sb.append(", svcTemporalLayerCount=");
        sb.append(i);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.f9309a);
        parcel.writeInt(this.f9310b);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: z */
    public /* synthetic */ byte[] mo7982z() {
        return C2095b.m10203a(this);
    }
}
