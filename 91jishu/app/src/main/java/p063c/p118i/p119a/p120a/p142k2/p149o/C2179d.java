package p063c.p118i.p119a.p120a.p142k2.p149o;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;

/* renamed from: c.i.a.a.k2.o.d */
/* loaded from: classes.dex */
public final class C2179d extends AbstractC2177b {
    public static final Parcelable.Creator<C2179d> CREATOR = new C2180a();

    /* renamed from: a */
    public final long f9323a;

    /* renamed from: b */
    public final boolean f9324b;

    /* renamed from: c */
    public final boolean f9325c;

    /* renamed from: d */
    public final boolean f9326d;

    /* renamed from: e */
    public final boolean f9327e;

    /* renamed from: f */
    public final long f9328f;

    /* renamed from: g */
    public final long f9329g;

    /* renamed from: h */
    public final List<C2181b> f9330h;

    /* renamed from: i */
    public final boolean f9331i;

    /* renamed from: j */
    public final long f9332j;

    /* renamed from: k */
    public final int f9333k;

    /* renamed from: l */
    public final int f9334l;

    /* renamed from: m */
    public final int f9335m;

    /* renamed from: c.i.a.a.k2.o.d$a */
    /* loaded from: classes.dex */
    class C2180a implements Parcelable.Creator<C2179d> {
        C2180a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2179d createFromParcel(Parcel parcel) {
            return new C2179d(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2179d[] newArray(int i) {
            return new C2179d[i];
        }
    }

    /* renamed from: c.i.a.a.k2.o.d$b */
    /* loaded from: classes.dex */
    public static final class C2181b {

        /* renamed from: a */
        public final int f9336a;

        /* renamed from: b */
        public final long f9337b;

        /* renamed from: c */
        public final long f9338c;

        private C2181b(int i, long j, long j2) {
            this.f9336a = i;
            this.f9337b = j;
            this.f9338c = j2;
        }

        /* synthetic */ C2181b(int i, long j, long j2, C2180a c2180a) {
            this(i, j, j2);
        }

        /* renamed from: a */
        public static C2181b m18536a(Parcel parcel) {
            return new C2181b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        /* renamed from: b */
        public void m18535b(Parcel parcel) {
            parcel.writeInt(this.f9336a);
            parcel.writeLong(this.f9337b);
            parcel.writeLong(this.f9338c);
        }
    }

    private C2179d(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<C2181b> list, boolean z5, long j4, int i, int i2, int i3) {
        this.f9323a = j;
        this.f9324b = z;
        this.f9325c = z2;
        this.f9326d = z3;
        this.f9327e = z4;
        this.f9328f = j2;
        this.f9329g = j3;
        this.f9330h = Collections.unmodifiableList(list);
        this.f9331i = z5;
        this.f9332j = j4;
        this.f9333k = i;
        this.f9334l = i2;
        this.f9335m = i3;
    }

    private C2179d(Parcel parcel) {
        this.f9323a = parcel.readLong();
        boolean z = false;
        this.f9324b = parcel.readByte() == 1;
        this.f9325c = parcel.readByte() == 1;
        this.f9326d = parcel.readByte() == 1;
        this.f9327e = parcel.readByte() == 1;
        this.f9328f = parcel.readLong();
        this.f9329g = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(C2181b.m18536a(parcel));
        }
        this.f9330h = Collections.unmodifiableList(arrayList);
        this.f9331i = parcel.readByte() == 1 ? true : z;
        this.f9332j = parcel.readLong();
        this.f9333k = parcel.readInt();
        this.f9334l = parcel.readInt();
        this.f9335m = parcel.readInt();
    }

    /* synthetic */ C2179d(Parcel parcel, C2180a c2180a) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static C2179d m18539l(C2437b0 c2437b0, long j, C2467m0 c2467m0) {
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
        long m17619F = c2437b0.m17619F();
        boolean z6 = (c2437b0.m17621D() & 128) != 0;
        List emptyList = Collections.emptyList();
        if (!z6) {
            int m17621D = c2437b0.m17621D();
            boolean z7 = (m17621D & 128) != 0;
            boolean z8 = (m17621D & 64) != 0;
            boolean z9 = (m17621D & 32) != 0;
            boolean z10 = (m17621D & 16) != 0;
            long m18519C = (!z8 || z10) ? -9223372036854775807L : C2188g.m18519C(c2437b0, j);
            if (!z8) {
                int m17621D2 = c2437b0.m17621D();
                ArrayList arrayList = new ArrayList(m17621D2);
                for (int i4 = 0; i4 < m17621D2; i4++) {
                    int m17621D3 = c2437b0.m17621D();
                    long m18519C2 = !z10 ? C2188g.m18519C(c2437b0, j) : -9223372036854775807L;
                    arrayList.add(new C2181b(m17621D3, m18519C2, c2467m0.m17487b(m18519C2), null));
                }
                emptyList = arrayList;
            }
            if (z9) {
                long m17621D4 = c2437b0.m17621D();
                boolean z11 = (128 & m17621D4) != 0;
                j4 = ((((m17621D4 & 1) << 32) | c2437b0.m17619F()) * 1000) / 90;
                z5 = z11;
            } else {
                z5 = false;
                j4 = -9223372036854775807L;
            }
            i = c2437b0.m17615J();
            z4 = z8;
            i2 = c2437b0.m17621D();
            i3 = c2437b0.m17621D();
            list = emptyList;
            long j5 = m18519C;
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
        return new C2179d(m17619F, z6, z, z4, z2, j2, c2467m0.m17487b(j2), list, z3, j3, i, i2, i3);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f9323a);
        parcel.writeByte(this.f9324b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9325c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9326d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9327e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f9328f);
        parcel.writeLong(this.f9329g);
        int size = this.f9330h.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.f9330h.get(i2).m18535b(parcel);
        }
        parcel.writeByte(this.f9331i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f9332j);
        parcel.writeInt(this.f9333k);
        parcel.writeInt(this.f9334l);
        parcel.writeInt(this.f9335m);
    }
}
