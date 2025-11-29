package p063c.p120j.p121a.p122a.p144k2.p151o;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;

/* renamed from: c.j.a.a.k2.o.d */
/* loaded from: classes.dex */
public final class C2203d extends AbstractC2201b {
    public static final Parcelable.Creator<C2203d> CREATOR = new C2204a();

    /* renamed from: a */
    public final long f9351a;

    /* renamed from: b */
    public final boolean f9352b;

    /* renamed from: c */
    public final boolean f9353c;

    /* renamed from: d */
    public final boolean f9354d;

    /* renamed from: e */
    public final boolean f9355e;

    /* renamed from: f */
    public final long f9356f;

    /* renamed from: g */
    public final long f9357g;

    /* renamed from: h */
    public final List<C2205b> f9358h;

    /* renamed from: i */
    public final boolean f9359i;

    /* renamed from: j */
    public final long f9360j;

    /* renamed from: k */
    public final int f9361k;

    /* renamed from: l */
    public final int f9362l;

    /* renamed from: m */
    public final int f9363m;

    /* renamed from: c.j.a.a.k2.o.d$a */
    /* loaded from: classes.dex */
    class C2204a implements Parcelable.Creator<C2203d> {
        C2204a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2203d createFromParcel(Parcel parcel) {
            return new C2203d(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2203d[] newArray(int i) {
            return new C2203d[i];
        }
    }

    /* renamed from: c.j.a.a.k2.o.d$b */
    /* loaded from: classes.dex */
    public static final class C2205b {

        /* renamed from: a */
        public final int f9364a;

        /* renamed from: b */
        public final long f9365b;

        /* renamed from: c */
        public final long f9366c;

        private C2205b(int i, long j, long j2) {
            this.f9364a = i;
            this.f9365b = j;
            this.f9366c = j2;
        }

        /* synthetic */ C2205b(int i, long j, long j2, C2204a c2204a) {
            this(i, j, j2);
        }

        /* renamed from: a */
        public static C2205b m19543a(Parcel parcel) {
            return new C2205b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        /* renamed from: b */
        public void m19542b(Parcel parcel) {
            parcel.writeInt(this.f9364a);
            parcel.writeLong(this.f9365b);
            parcel.writeLong(this.f9366c);
        }
    }

    private C2203d(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<C2205b> list, boolean z5, long j4, int i, int i2, int i3) {
        this.f9351a = j;
        this.f9352b = z;
        this.f9353c = z2;
        this.f9354d = z3;
        this.f9355e = z4;
        this.f9356f = j2;
        this.f9357g = j3;
        this.f9358h = Collections.unmodifiableList(list);
        this.f9359i = z5;
        this.f9360j = j4;
        this.f9361k = i;
        this.f9362l = i2;
        this.f9363m = i3;
    }

    private C2203d(Parcel parcel) {
        this.f9351a = parcel.readLong();
        boolean z = false;
        this.f9352b = parcel.readByte() == 1;
        this.f9353c = parcel.readByte() == 1;
        this.f9354d = parcel.readByte() == 1;
        this.f9355e = parcel.readByte() == 1;
        this.f9356f = parcel.readLong();
        this.f9357g = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(C2205b.m19543a(parcel));
        }
        this.f9358h = Collections.unmodifiableList(arrayList);
        this.f9359i = parcel.readByte() == 1 ? true : z;
        this.f9360j = parcel.readLong();
        this.f9361k = parcel.readInt();
        this.f9362l = parcel.readInt();
        this.f9363m = parcel.readInt();
    }

    /* synthetic */ C2203d(Parcel parcel, C2204a c2204a) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public static C2203d m19546n(C2461b0 c2461b0, long j, C2491m0 c2491m0) {
        List list;
        boolean z;
        boolean z2;
        long j2;
        boolean z3;
        long j3;
        int i;
        int i2;
        int i3;
        boolean z4;
        boolean z5;
        long j4;
        long m18626F = c2461b0.m18626F();
        boolean z6 = (c2461b0.m18628D() & 128) != 0;
        List emptyList = Collections.emptyList();
        if (!z6) {
            int m18628D = c2461b0.m18628D();
            boolean z7 = (m18628D & 128) != 0;
            boolean z8 = (m18628D & 64) != 0;
            boolean z9 = (m18628D & 32) != 0;
            boolean z10 = (m18628D & 16) != 0;
            long m19526C = (!z8 || z10) ? -9223372036854775807L : C2212g.m19526C(c2461b0, j);
            if (!z8) {
                int m18628D2 = c2461b0.m18628D();
                ArrayList arrayList = new ArrayList(m18628D2);
                for (int i4 = 0; i4 < m18628D2; i4++) {
                    int m18628D3 = c2461b0.m18628D();
                    long m19526C2 = !z10 ? C2212g.m19526C(c2461b0, j) : -9223372036854775807L;
                    arrayList.add(new C2205b(m18628D3, m19526C2, c2491m0.m18494b(m19526C2), null));
                }
                emptyList = arrayList;
            }
            if (z9) {
                long m18628D4 = c2461b0.m18628D();
                boolean z11 = (128 & m18628D4) != 0;
                j4 = ((((m18628D4 & 1) << 32) | c2461b0.m18626F()) * 1000) / 90;
                z5 = z11;
            } else {
                z5 = false;
                j4 = -9223372036854775807L;
            }
            i = c2461b0.m18622J();
            z4 = z8;
            i2 = c2461b0.m18628D();
            i3 = c2461b0.m18628D();
            list = emptyList;
            long j5 = m19526C;
            z3 = z5;
            j3 = j4;
            z2 = z10;
            z = z7;
            j2 = j5;
        } else {
            list = emptyList;
            z = false;
            z2 = false;
            j2 = -9223372036854775807L;
            z3 = false;
            j3 = -9223372036854775807L;
            i = 0;
            i2 = 0;
            i3 = 0;
            z4 = false;
        }
        return new C2203d(m18626F, z6, z, z4, z2, j2, c2491m0.m18494b(j2), list, z3, j3, i, i2, i3);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f9351a);
        parcel.writeByte(this.f9352b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9353c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9354d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9355e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f9356f);
        parcel.writeLong(this.f9357g);
        int size = this.f9358h.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.f9358h.get(i2).m19542b(parcel);
        }
        parcel.writeByte(this.f9359i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f9360j);
        parcel.writeInt(this.f9361k);
        parcel.writeInt(this.f9362l);
        parcel.writeInt(this.f9363m);
    }
}
