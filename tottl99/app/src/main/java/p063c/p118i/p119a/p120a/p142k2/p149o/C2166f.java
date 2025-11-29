package p063c.p118i.p119a.p120a.p142k2.p149o;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;

/* renamed from: c.i.a.a.k2.o.f */
/* loaded from: classes.dex */
public final class C2166f extends AbstractC2159b {
    public static final Parcelable.Creator<C2166f> CREATOR = new C2167a();

    /* renamed from: a */
    public final List<C2169c> f9333a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.a.k2.o.f$a */
    /* loaded from: classes.dex */
    public class C2167a implements Parcelable.Creator<C2166f> {
        C2167a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2166f createFromParcel(Parcel parcel) {
            return new C2166f(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2166f[] newArray(int i) {
            return new C2166f[i];
        }
    }

    /* renamed from: c.i.a.a.k2.o.f$b */
    /* loaded from: classes.dex */
    public static final class C2168b {

        /* renamed from: a */
        public final int f9334a;

        /* renamed from: b */
        public final long f9335b;

        private C2168b(int i, long j) {
            this.f9334a = i;
            this.f9335b = j;
        }

        /* synthetic */ C2168b(int i, long j, C2167a c2167a) {
            this(i, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static C2168b m10349c(Parcel parcel) {
            return new C2168b(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public void m10350d(Parcel parcel) {
            parcel.writeInt(this.f9334a);
            parcel.writeLong(this.f9335b);
        }
    }

    /* renamed from: c.i.a.a.k2.o.f$c */
    /* loaded from: classes.dex */
    public static final class C2169c {

        /* renamed from: a */
        public final long f9336a;

        /* renamed from: b */
        public final boolean f9337b;

        /* renamed from: c */
        public final boolean f9338c;

        /* renamed from: d */
        public final boolean f9339d;

        /* renamed from: e */
        public final long f9340e;

        /* renamed from: f */
        public final List<C2168b> f9341f;

        /* renamed from: g */
        public final boolean f9342g;

        /* renamed from: h */
        public final long f9343h;

        /* renamed from: i */
        public final int f9344i;

        /* renamed from: j */
        public final int f9345j;

        /* renamed from: k */
        public final int f9346k;

        private C2169c(long j, boolean z, boolean z2, boolean z3, List<C2168b> list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.f9336a = j;
            this.f9337b = z;
            this.f9338c = z2;
            this.f9339d = z3;
            this.f9341f = Collections.unmodifiableList(list);
            this.f9340e = j2;
            this.f9342g = z4;
            this.f9343h = j3;
            this.f9344i = i;
            this.f9345j = i2;
            this.f9346k = i3;
        }

        private C2169c(Parcel parcel) {
            this.f9336a = parcel.readLong();
            boolean z = false;
            this.f9337b = parcel.readByte() == 1;
            this.f9338c = parcel.readByte() == 1;
            this.f9339d = parcel.readByte() == 1;
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i = 0; i < readInt; i++) {
                arrayList.add(C2168b.m10349c(parcel));
            }
            this.f9341f = Collections.unmodifiableList(arrayList);
            this.f9340e = parcel.readLong();
            this.f9342g = parcel.readByte() == 1 ? true : z;
            this.f9343h = parcel.readLong();
            this.f9344i = parcel.readInt();
            this.f9345j = parcel.readInt();
            this.f9346k = parcel.readInt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public static C2169c m10354d(Parcel parcel) {
            return new C2169c(parcel);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public static C2169c m10355e(C2419b0 c2419b0) {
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
            long mo8855F = c2419b0.mo8855F();
            boolean z5 = (c2419b0.mo8853D() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (!z5) {
                int mo8853D = c2419b0.mo8853D();
                boolean z6 = (mo8853D & 128) != 0;
                boolean z7 = (mo8853D & 64) != 0;
                boolean z8 = (mo8853D & 32) != 0;
                long mo8855F2 = z7 ? c2419b0.mo8855F() : -9223372036854775807L;
                if (!z7) {
                    int mo8853D2 = c2419b0.mo8853D();
                    ArrayList arrayList3 = new ArrayList(mo8853D2);
                    for (int i4 = 0; i4 < mo8853D2; i4++) {
                        arrayList3.add(new C2168b(c2419b0.mo8853D(), c2419b0.mo8855F(), null));
                    }
                    arrayList2 = arrayList3;
                }
                if (z8) {
                    long mo8853D3 = c2419b0.mo8853D();
                    boolean z9 = (128 & mo8853D3) != 0;
                    j3 = ((((mo8853D3 & 1) << 32) | c2419b0.mo8855F()) * 1000) / 90;
                    z4 = z9;
                } else {
                    z4 = false;
                    j3 = -9223372036854775807L;
                }
                int mo8859J = c2419b0.mo8859J();
                int mo8853D4 = c2419b0.mo8853D();
                z3 = z7;
                i3 = c2419b0.mo8853D();
                j2 = j3;
                arrayList = arrayList2;
                long j4 = mo8855F2;
                i = mo8859J;
                i2 = mo8853D4;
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
            return new C2169c(mo8855F, z5, z, z3, arrayList, j, z2, j2, i, i2, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public void m10356f(Parcel parcel) {
            parcel.writeLong(this.f9336a);
            parcel.writeByte(this.f9337b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f9338c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f9339d ? (byte) 1 : (byte) 0);
            int size = this.f9341f.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                this.f9341f.get(i).m10350d(parcel);
            }
            parcel.writeLong(this.f9340e);
            parcel.writeByte(this.f9342g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f9343h);
            parcel.writeInt(this.f9344i);
            parcel.writeInt(this.f9345j);
            parcel.writeInt(this.f9346k);
        }
    }

    private C2166f(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(C2169c.m10354d(parcel));
        }
        this.f9333a = Collections.unmodifiableList(arrayList);
    }

    /* synthetic */ C2166f(Parcel parcel, C2167a c2167a) {
        this(parcel);
    }

    private C2166f(List<C2169c> list) {
        this.f9333a = Collections.unmodifiableList(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static C2166f m10344l(C2419b0 c2419b0) {
        int mo8853D = c2419b0.mo8853D();
        ArrayList arrayList = new ArrayList(mo8853D);
        for (int i = 0; i < mo8853D; i++) {
            arrayList.add(C2169c.m10355e(c2419b0));
        }
        return new C2166f(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int size = this.f9333a.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.f9333a.get(i2).m10356f(parcel);
        }
    }
}
