package p063c.p118i.p119a.p120a.p142k2.p149o;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;

/* renamed from: c.i.a.a.k2.o.g */
/* loaded from: classes.dex */
public final class C2188g extends AbstractC2177b {
    public static final Parcelable.Creator<C2188g> CREATOR = new C2189a();

    /* renamed from: a */
    public final long f9353a;

    /* renamed from: b */
    public final long f9354b;

    /* renamed from: c.i.a.a.k2.o.g$a */
    /* loaded from: classes.dex */
    class C2189a implements Parcelable.Creator<C2188g> {
        C2189a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2188g createFromParcel(Parcel parcel) {
            return new C2188g(parcel.readLong(), parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2188g[] newArray(int i) {
            return new C2188g[i];
        }
    }

    private C2188g(long j, long j2) {
        this.f9353a = j;
        this.f9354b = j2;
    }

    /* synthetic */ C2188g(long j, long j2, C2189a c2189a) {
        this(j, j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: C */
    public static long m18519C(C2437b0 c2437b0, long j) {
        long m17621D = c2437b0.m17621D();
        if ((128 & m17621D) != 0) {
            return 8589934591L & ((((m17621D & 1) << 32) | c2437b0.m17619F()) + j);
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static C2188g m18518l(C2437b0 c2437b0, long j, C2467m0 c2467m0) {
        long m18519C = m18519C(c2437b0, j);
        return new C2188g(m18519C, c2467m0.m17487b(m18519C));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f9353a);
        parcel.writeLong(this.f9354b);
    }
}
