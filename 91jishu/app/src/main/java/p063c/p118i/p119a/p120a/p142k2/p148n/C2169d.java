package p063c.p118i.p119a.p120a.p142k2.p148n;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.C2113b;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p183a.C2644f;

/* renamed from: c.i.a.a.k2.n.d */
/* loaded from: classes.dex */
public final class C2169d implements C2110a.AbstractC2112b {
    public static final Parcelable.Creator<C2169d> CREATOR = new C2170a();

    /* renamed from: a */
    public final List<C2171b> f9310a;

    /* renamed from: c.i.a.a.k2.n.d$a */
    /* loaded from: classes.dex */
    class C2170a implements Parcelable.Creator<C2169d> {
        C2170a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2169d createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, C2171b.class.getClassLoader());
            return new C2169d(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2169d[] newArray(int i) {
            return new C2169d[i];
        }
    }

    /* renamed from: c.i.a.a.k2.n.d$b */
    /* loaded from: classes.dex */
    public static final class C2171b implements Parcelable {

        /* renamed from: b */
        public final long f9312b;

        /* renamed from: c */
        public final long f9313c;

        /* renamed from: d */
        public final int f9314d;

        /* renamed from: a */
        public static final Comparator<C2171b> f9311a = C2164a.f9300a;
        public static final Parcelable.Creator<C2171b> CREATOR = new C2172a();

        /* renamed from: c.i.a.a.k2.n.d$b$a */
        /* loaded from: classes.dex */
        class C2172a implements Parcelable.Creator<C2171b> {
            C2172a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C2171b createFromParcel(Parcel parcel) {
                return new C2171b(parcel.readLong(), parcel.readLong(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C2171b[] newArray(int i) {
                return new C2171b[i];
            }
        }

        public C2171b(long j, long j2, int i) {
            C2445f.m17564a(j < j2);
            this.f9312b = j;
            this.f9313c = j2;
            this.f9314d = i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2171b.class != obj.getClass()) {
                return false;
            }
            C2171b c2171b = (C2171b) obj;
            return this.f9312b == c2171b.f9312b && this.f9313c == c2171b.f9313c && this.f9314d == c2171b.f9314d;
        }

        public int hashCode() {
            return C2644f.m16395b(Long.valueOf(this.f9312b), Long.valueOf(this.f9313c), Integer.valueOf(this.f9314d));
        }

        public String toString() {
            return C2476p0.m17451C("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f9312b), Long.valueOf(this.f9313c), Integer.valueOf(this.f9314d));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f9312b);
            parcel.writeLong(this.f9313c);
            parcel.writeInt(this.f9314d);
        }
    }

    public C2169d(List<C2171b> list) {
        this.f9310a = list;
        C2445f.m17564a(!m18551l(list));
    }

    /* renamed from: l */
    private static boolean m18551l(List<C2171b> list) {
        if (list.isEmpty()) {
            return false;
        }
        long j = list.get(0).f9313c;
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).f9312b < j) {
                return true;
            }
            j = list.get(i).f9313c;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2169d.class == obj.getClass()) {
            return this.f9310a.equals(((C2169d) obj).f9310a);
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: f */
    public /* synthetic */ C2521v0 mo11870f() {
        return C2113b.m18633b(this);
    }

    public int hashCode() {
        return this.f9310a.hashCode();
    }

    public String toString() {
        String valueOf = String.valueOf(this.f9310a);
        StringBuilder sb = new StringBuilder(valueOf.length() + 21);
        sb.append("SlowMotion: segments=");
        sb.append(valueOf);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f9310a);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: z */
    public /* synthetic */ byte[] mo11869z() {
        return C2113b.m18634a(this);
    }
}
