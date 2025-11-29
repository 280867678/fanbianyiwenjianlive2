package p063c.p120j.p121a.p122a.p144k2.p151o;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;

/* renamed from: c.j.a.a.k2.o.f */
/* loaded from: classes.dex */
public final class C2208f extends AbstractC2201b {
    public static final Parcelable.Creator<C2208f> CREATOR = new C2209a();

    /* renamed from: a */
    public final List<C2211c> f9367a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.a.k2.o.f$a */
    /* loaded from: classes.dex */
    public class C2209a implements Parcelable.Creator<C2208f> {
        C2209a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2208f createFromParcel(Parcel parcel) {
            return new C2208f(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2208f[] newArray(int i) {
            return new C2208f[i];
        }
    }

    /* renamed from: c.j.a.a.k2.o.f$b */
    /* loaded from: classes.dex */
    public static final class C2210b {

        /* renamed from: a */
        public final int f9368a;

        /* renamed from: b */
        public final long f9369b;

        private C2210b(int i, long j) {
            this.f9368a = i;
            this.f9369b = j;
        }

        /* synthetic */ C2210b(int i, long j, C2209a c2209a) {
            this(i, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static C2210b m19534c(Parcel parcel) {
            return new C2210b(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public void m19533d(Parcel parcel) {
            parcel.writeInt(this.f9368a);
            parcel.writeLong(this.f9369b);
        }
    }

    /* renamed from: c.j.a.a.k2.o.f$c */
    /* loaded from: classes.dex */
    public static final class C2211c {

        /* renamed from: a */
        public final long f9370a;

        /* renamed from: b */
        public final boolean f9371b;

        /* renamed from: c */
        public final boolean f9372c;

        /* renamed from: d */
        public final boolean f9373d;

        /* renamed from: e */
        public final long f9374e;

        /* renamed from: f */
        public final List<C2210b> f9375f;

        /* renamed from: g */
        public final boolean f9376g;

        /* renamed from: h */
        public final long f9377h;

        /* renamed from: i */
        public final int f9378i;

        /* renamed from: j */
        public final int f9379j;

        /* renamed from: k */
        public final int f9380k;

        private C2211c(long j, boolean z, boolean z2, boolean z3, List<C2210b> list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.f9370a = j;
            this.f9371b = z;
            this.f9372c = z2;
            this.f9373d = z3;
            this.f9375f = Collections.unmodifiableList(list);
            this.f9374e = j2;
            this.f9376g = z4;
            this.f9377h = j3;
            this.f9378i = i;
            this.f9379j = i2;
            this.f9380k = i3;
        }

        private C2211c(Parcel parcel) {
            this.f9370a = parcel.readLong();
            boolean z = false;
            this.f9371b = parcel.readByte() == 1;
            this.f9372c = parcel.readByte() == 1;
            this.f9373d = parcel.readByte() == 1;
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i = 0; i < readInt; i++) {
                arrayList.add(C2210b.m19534c(parcel));
            }
            this.f9375f = Collections.unmodifiableList(arrayList);
            this.f9374e = parcel.readLong();
            this.f9376g = parcel.readByte() == 1 ? true : z;
            this.f9377h = parcel.readLong();
            this.f9378i = parcel.readInt();
            this.f9379j = parcel.readInt();
            this.f9380k = parcel.readInt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public static C2211c m19529d(Parcel parcel) {
            return new C2211c(parcel);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public static C2211c m19528e(C2461b0 c2461b0) {
            ArrayList arrayList;
            boolean z;
            long j;
            boolean z2;
            long j2;
            int i;
            int i2;
            int i3;
            boolean z3;
            boolean z4;
            long j3;
            long m18626F = c2461b0.m18626F();
            boolean z5 = (c2461b0.m18628D() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (!z5) {
                int m18628D = c2461b0.m18628D();
                boolean z6 = (m18628D & 128) != 0;
                boolean z7 = (m18628D & 64) != 0;
                boolean z8 = (m18628D & 32) != 0;
                long m18626F2 = z7 ? c2461b0.m18626F() : -9223372036854775807L;
                if (!z7) {
                    int m18628D2 = c2461b0.m18628D();
                    ArrayList arrayList3 = new ArrayList(m18628D2);
                    for (int i4 = 0; i4 < m18628D2; i4++) {
                        arrayList3.add(new C2210b(c2461b0.m18628D(), c2461b0.m18626F(), null));
                    }
                    arrayList2 = arrayList3;
                }
                if (z8) {
                    long m18628D3 = c2461b0.m18628D();
                    boolean z9 = (128 & m18628D3) != 0;
                    j3 = ((((m18628D3 & 1) << 32) | c2461b0.m18626F()) * 1000) / 90;
                    z4 = z9;
                } else {
                    z4 = false;
                    j3 = -9223372036854775807L;
                }
                int m18622J = c2461b0.m18622J();
                int m18628D4 = c2461b0.m18628D();
                z3 = z7;
                i3 = c2461b0.m18628D();
                j2 = j3;
                arrayList = arrayList2;
                long j4 = m18626F2;
                i = m18622J;
                i2 = m18628D4;
                j = j4;
                boolean z10 = z6;
                z2 = z4;
                z = z10;
            } else {
                arrayList = arrayList2;
                z = false;
                j = -9223372036854775807L;
                z2 = false;
                j2 = -9223372036854775807L;
                i = 0;
                i2 = 0;
                i3 = 0;
                z3 = false;
            }
            return new C2211c(m18626F, z5, z, z3, arrayList, j, z2, j2, i, i2, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public void m19527f(Parcel parcel) {
            parcel.writeLong(this.f9370a);
            parcel.writeByte(this.f9371b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f9372c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f9373d ? (byte) 1 : (byte) 0);
            int size = this.f9375f.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                this.f9375f.get(i).m19533d(parcel);
            }
            parcel.writeLong(this.f9374e);
            parcel.writeByte(this.f9376g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f9377h);
            parcel.writeInt(this.f9378i);
            parcel.writeInt(this.f9379j);
            parcel.writeInt(this.f9380k);
        }
    }

    private C2208f(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(C2211c.m19529d(parcel));
        }
        this.f9367a = Collections.unmodifiableList(arrayList);
    }

    /* synthetic */ C2208f(Parcel parcel, C2209a c2209a) {
        this(parcel);
    }

    private C2208f(List<C2211c> list) {
        this.f9367a = Collections.unmodifiableList(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public static C2208f m19539n(C2461b0 c2461b0) {
        int m18628D = c2461b0.m18628D();
        ArrayList arrayList = new ArrayList(m18628D);
        for (int i = 0; i < m18628D; i++) {
            arrayList.add(C2211c.m19528e(c2461b0));
        }
        return new C2208f(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int size = this.f9367a.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.f9367a.get(i2).m19527f(parcel);
        }
    }
}
