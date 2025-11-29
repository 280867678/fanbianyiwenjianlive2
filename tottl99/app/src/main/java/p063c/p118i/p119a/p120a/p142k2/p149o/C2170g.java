package p063c.p118i.p119a.p120a.p142k2.p149o;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;

/* renamed from: c.i.a.a.k2.o.g */
/* loaded from: classes.dex */
public final class C2170g extends AbstractC2159b {
    public static final Parcelable.Creator<C2170g> CREATOR = new C2171a();

    /* renamed from: a */
    public final long f9347a;

    /* renamed from: b */
    public final long f9348b;

    /* renamed from: c.i.a.a.k2.o.g$a */
    /* loaded from: classes.dex */
    class C2171a implements Parcelable.Creator<C2170g> {
        C2171a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2170g createFromParcel(Parcel parcel) {
            return new C2170g(parcel.readLong(), parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2170g[] newArray(int i) {
            return new C2170g[i];
        }
    }

    private C2170g(long j, long j2) {
        this.f9347a = j;
        this.f9348b = j2;
    }

    /* synthetic */ C2170g(long j, long j2, C2171a c2171a) {
        this(j, j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: C */
    public static long m10357C(C2419b0 c2419b0, long j) {
        long mo8853D = c2419b0.mo8853D();
        if ((128 & mo8853D) != 0) {
            return 8589934591L & ((((mo8853D & 1) << 32) | c2419b0.mo8855F()) + j);
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static C2170g m10358l(C2419b0 c2419b0, long j, C2449m0 c2449m0) {
        long m10357C = m10357C(c2419b0, j);
        return new C2170g(m10357C, c2449m0.mo8956b(m10357C));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f9347a);
        parcel.writeLong(this.f9348b);
    }
}
