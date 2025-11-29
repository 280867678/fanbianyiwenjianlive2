package p063c.p118i.p119a.p120a.p142k2.p149o;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;

/* renamed from: c.i.a.a.k2.o.f */
/* loaded from: classes.dex */
public final class C2184f extends AbstractC2177b {
    public static final Parcelable.Creator<C2184f> CREATOR = new C2185a();

    /* renamed from: a */
    public final List<C2187c> f9339a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.a.k2.o.f$a */
    /* loaded from: classes.dex */
    public class C2185a implements Parcelable.Creator<C2184f> {
        C2185a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2184f createFromParcel(Parcel parcel) {
            return new C2184f(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2184f[] newArray(int i) {
            return new C2184f[i];
        }
    }

    /* renamed from: c.i.a.a.k2.o.f$b */
    /* loaded from: classes.dex */
    public static final class C2186b {

        /* renamed from: a */
        public final int f9340a;

        /* renamed from: b */
        public final long f9341b;

        private C2186b(int i, long j) {
            this.f9340a = i;
            this.f9341b = j;
        }

        /* synthetic */ C2186b(int i, long j, C2185a c2185a) {
            this(i, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static C2186b m18527c(Parcel parcel) {
            return new C2186b(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public void m18526d(Parcel parcel) {
            parcel.writeInt(this.f9340a);
            parcel.writeLong(this.f9341b);
        }
    }

    /* renamed from: c.i.a.a.k2.o.f$c */
    /* loaded from: classes.dex */
    public static final class C2187c {

        /* renamed from: a */
        public final long f9342a;

        /* renamed from: b */
        public final boolean f9343b;

        /* renamed from: c */
        public final boolean f9344c;

        /* renamed from: d */
        public final boolean f9345d;

        /* renamed from: e */
        public final long f9346e;

        /* renamed from: f */
        public final List<C2186b> f9347f;

        /* renamed from: g */
        public final boolean f9348g;

        /* renamed from: h */
        public final long f9349h;

        /* renamed from: i */
        public final int f9350i;

        /* renamed from: j */
        public final int f9351j;

        /* renamed from: k */
        public final int f9352k;

        private C2187c(long j, boolean z, boolean z2, boolean z3, List<C2186b> list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.f9342a = j;
            this.f9343b = z;
            this.f9344c = z2;
            this.f9345d = z3;
            this.f9347f = Collections.unmodifiableList(list);
            this.f9346e = j2;
            this.f9348g = z4;
            this.f9349h = j3;
            this.f9350i = i;
            this.f9351j = i2;
            this.f9352k = i3;
        }

        private C2187c(Parcel parcel) {
            this.f9342a = parcel.readLong();
            boolean z = false;
            this.f9343b = parcel.readByte() == 1;
            this.f9344c = parcel.readByte() == 1;
            this.f9345d = parcel.readByte() == 1;
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i = 0; i < readInt; i++) {
                arrayList.add(C2186b.m18527c(parcel));
            }
            this.f9347f = Collections.unmodifiableList(arrayList);
            this.f9346e = parcel.readLong();
            this.f9348g = parcel.readByte() == 1 ? true : z;
            this.f9349h = parcel.readLong();
            this.f9350i = parcel.readInt();
            this.f9351j = parcel.readInt();
            this.f9352k = parcel.readInt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public static C2187c m18522d(Parcel parcel) {
            return new C2187c(parcel);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public static C2187c m18521e(C2437b0 c2437b0) {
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
            long m17619F = c2437b0.m17619F();
            boolean z5 = (c2437b0.m17621D() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (!z5) {
                int m17621D = c2437b0.m17621D();
                boolean z6 = (m17621D & 128) != 0;
                boolean z7 = (m17621D & 64) != 0;
                boolean z8 = (m17621D & 32) != 0;
                long m17619F2 = z7 ? c2437b0.m17619F() : -9223372036854775807L;
                if (!z7) {
                    int m17621D2 = c2437b0.m17621D();
                    ArrayList arrayList3 = new ArrayList(m17621D2);
                    for (int i4 = 0; i4 < m17621D2; i4++) {
                        arrayList3.add(new C2186b(c2437b0.m17621D(), c2437b0.m17619F(), null));
                    }
                    arrayList2 = arrayList3;
                }
                if (z8) {
                    long m17621D3 = c2437b0.m17621D();
                    boolean z9 = (128 & m17621D3) != 0;
                    j3 = ((((m17621D3 & 1) << 32) | c2437b0.m17619F()) * 1000) / 90;
                    z4 = z9;
                } else {
                    z4 = false;
                    j3 = -9223372036854775807L;
                }
                int m17615J = c2437b0.m17615J();
                int m17621D4 = c2437b0.m17621D();
                z3 = z7;
                i3 = c2437b0.m17621D();
                j2 = j3;
                arrayList = arrayList2;
                long j4 = m17619F2;
                i = m17615J;
                i2 = m17621D4;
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
            return new C2187c(m17619F, z5, z, z3, arrayList, j, z2, j2, i, i2, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public void m18520f(Parcel parcel) {
            parcel.writeLong(this.f9342a);
            parcel.writeByte(this.f9343b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f9344c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f9345d ? (byte) 1 : (byte) 0);
            int size = this.f9347f.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                this.f9347f.get(i).m18526d(parcel);
            }
            parcel.writeLong(this.f9346e);
            parcel.writeByte(this.f9348g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f9349h);
            parcel.writeInt(this.f9350i);
            parcel.writeInt(this.f9351j);
            parcel.writeInt(this.f9352k);
        }
    }

    private C2184f(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(C2187c.m18522d(parcel));
        }
        this.f9339a = Collections.unmodifiableList(arrayList);
    }

    /* synthetic */ C2184f(Parcel parcel, C2185a c2185a) {
        this(parcel);
    }

    private C2184f(List<C2187c> list) {
        this.f9339a = Collections.unmodifiableList(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static C2184f m18532l(C2437b0 c2437b0) {
        int m17621D = c2437b0.m17621D();
        ArrayList arrayList = new ArrayList(m17621D);
        for (int i = 0; i < m17621D; i++) {
            arrayList.add(C2187c.m18521e(c2437b0));
        }
        return new C2184f(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int size = this.f9339a.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.f9339a.get(i2).m18520f(parcel);
        }
    }
}
