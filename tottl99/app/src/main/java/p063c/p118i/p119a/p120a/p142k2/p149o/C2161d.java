package p063c.p118i.p119a.p120a.p142k2.p149o;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;

/* renamed from: c.i.a.a.k2.o.d */
/* loaded from: classes.dex */
public final class C2161d extends AbstractC2159b {
    public static final Parcelable.Creator<C2161d> CREATOR = new C2162a();

    /* renamed from: a */
    public final long f9317a;

    /* renamed from: b */
    public final boolean f9318b;

    /* renamed from: c */
    public final boolean f9319c;

    /* renamed from: d */
    public final boolean f9320d;

    /* renamed from: e */
    public final boolean f9321e;

    /* renamed from: f */
    public final long f9322f;

    /* renamed from: g */
    public final long f9323g;

    /* renamed from: h */
    public final List<C2163b> f9324h;

    /* renamed from: i */
    public final boolean f9325i;

    /* renamed from: j */
    public final long f9326j;

    /* renamed from: k */
    public final int f9327k;

    /* renamed from: l */
    public final int f9328l;

    /* renamed from: m */
    public final int f9329m;

    /* renamed from: c.i.a.a.k2.o.d$a */
    /* loaded from: classes.dex */
    class C2162a implements Parcelable.Creator<C2161d> {
        C2162a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2161d createFromParcel(Parcel parcel) {
            return new C2161d(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2161d[] newArray(int i) {
            return new C2161d[i];
        }
    }

    /* renamed from: c.i.a.a.k2.o.d$b */
    /* loaded from: classes.dex */
    public static final class C2163b {

        /* renamed from: a */
        public final int f9330a;

        /* renamed from: b */
        public final long f9331b;

        /* renamed from: c */
        public final long f9332c;

        private C2163b(int i, long j, long j2) {
            this.f9330a = i;
            this.f9331b = j;
            this.f9332c = j2;
        }

        /* synthetic */ C2163b(int i, long j, long j2, C2162a c2162a) {
            this(i, j, j2);
        }

        /* renamed from: a */
        public static C2163b m10340a(Parcel parcel) {
            return new C2163b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        /* renamed from: b */
        public void mo8181b(Parcel parcel) {
            parcel.writeInt(this.f9330a);
            parcel.writeLong(this.f9331b);
            parcel.writeLong(this.f9332c);
        }
    }

    private C2161d(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<C2163b> list, boolean z5, long j4, int i, int i2, int i3) {
        this.f9317a = j;
        this.f9318b = z;
        this.f9319c = z2;
        this.f9320d = z3;
        this.f9321e = z4;
        this.f9322f = j2;
        this.f9323g = j3;
        this.f9324h = Collections.unmodifiableList(list);
        this.f9325i = z5;
        this.f9326j = j4;
        this.f9327k = i;
        this.f9328l = i2;
        this.f9329m = i3;
    }

    private C2161d(Parcel parcel) {
        this.f9317a = parcel.readLong();
        boolean z = false;
        this.f9318b = parcel.readByte() == 1;
        this.f9319c = parcel.readByte() == 1;
        this.f9320d = parcel.readByte() == 1;
        this.f9321e = parcel.readByte() == 1;
        this.f9322f = parcel.readLong();
        this.f9323g = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(C2163b.m10340a(parcel));
        }
        this.f9324h = Collections.unmodifiableList(arrayList);
        this.f9325i = parcel.readByte() == 1 ? true : z;
        this.f9326j = parcel.readLong();
        this.f9327k = parcel.readInt();
        this.f9328l = parcel.readInt();
        this.f9329m = parcel.readInt();
    }

    /* synthetic */ C2161d(Parcel parcel, C2162a c2162a) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static C2161d m10337l(C2419b0 c2419b0, long j, C2449m0 c2449m0) {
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
        long mo8855F = c2419b0.mo8855F();
        boolean z6 = (c2419b0.mo8853D() & 128) != 0;
        List emptyList = Collections.emptyList();
        if (!z6) {
            int mo8853D = c2419b0.mo8853D();
            boolean z7 = (mo8853D & 128) != 0;
            boolean z8 = (mo8853D & 64) != 0;
            boolean z9 = (mo8853D & 32) != 0;
            boolean z10 = (mo8853D & 16) != 0;
            long m10357C = (!z8 || z10) ? -9223372036854775807L : C2170g.m10357C(c2419b0, j);
            if (!z8) {
                int mo8853D2 = c2419b0.mo8853D();
                ArrayList arrayList = new ArrayList(mo8853D2);
                for (int i4 = 0; i4 < mo8853D2; i4++) {
                    int mo8853D3 = c2419b0.mo8853D();
                    long m10357C2 = !z10 ? C2170g.m10357C(c2419b0, j) : -9223372036854775807L;
                    arrayList.add(new C2163b(mo8853D3, m10357C2, c2449m0.mo8956b(m10357C2), null));
                }
                emptyList = arrayList;
            }
            if (z9) {
                long mo8853D4 = c2419b0.mo8853D();
                boolean z11 = (128 & mo8853D4) != 0;
                j4 = ((((mo8853D4 & 1) << 32) | c2419b0.mo8855F()) * 1000) / 90;
                z5 = z11;
            } else {
                z5 = false;
                j4 = -9223372036854775807L;
            }
            i = c2419b0.mo8859J();
            z4 = z8;
            i2 = c2419b0.mo8853D();
            i3 = c2419b0.mo8853D();
            list = emptyList;
            long j5 = m10357C;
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
        return new C2161d(mo8855F, z6, z, z4, z2, j2, c2449m0.mo8956b(j2), list, z3, j3, i, i2, i3);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f9317a);
        parcel.writeByte(this.f9318b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9319c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9320d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9321e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f9322f);
        parcel.writeLong(this.f9323g);
        int size = this.f9324h.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.f9324h.get(i2).mo8181b(parcel);
        }
        parcel.writeByte(this.f9325i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f9326j);
        parcel.writeInt(this.f9327k);
        parcel.writeInt(this.f9328l);
        parcel.writeInt(this.f9329m);
    }
}
