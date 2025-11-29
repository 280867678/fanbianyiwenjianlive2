package p063c.p120j.p121a.p122a.p144k2.p151o;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;

/* renamed from: c.j.a.a.k2.o.g */
/* loaded from: classes.dex */
public final class C2212g extends AbstractC2201b {
    public static final Parcelable.Creator<C2212g> CREATOR = new C2213a();

    /* renamed from: a */
    public final long f9381a;

    /* renamed from: b */
    public final long f9382b;

    /* renamed from: c.j.a.a.k2.o.g$a */
    /* loaded from: classes.dex */
    class C2213a implements Parcelable.Creator<C2212g> {
        C2213a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2212g createFromParcel(Parcel parcel) {
            return new C2212g(parcel.readLong(), parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2212g[] newArray(int i) {
            return new C2212g[i];
        }
    }

    private C2212g(long j, long j2) {
        this.f9381a = j;
        this.f9382b = j2;
    }

    /* synthetic */ C2212g(long j, long j2, C2213a c2213a) {
        this(j, j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: C */
    public static long m19526C(C2461b0 c2461b0, long j) {
        long m18628D = c2461b0.m18628D();
        if ((128 & m18628D) != 0) {
            return 8589934591L & ((((m18628D & 1) << 32) | c2461b0.m18626F()) + j);
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public static C2212g m19525n(C2461b0 c2461b0, long j, C2491m0 c2491m0) {
        long m19526C = m19526C(c2461b0, j);
        return new C2212g(m19526C, c2491m0.m18494b(m19526C));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f9381a);
        parcel.writeLong(this.f9382b);
    }
}
