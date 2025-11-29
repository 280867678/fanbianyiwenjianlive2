package p063c.p120j.p121a.p122a.p144k2.p150n;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.C2137b;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p184b.p185a.C2668f;

/* renamed from: c.j.a.a.k2.n.d */
/* loaded from: classes.dex */
public final class C2193d implements C2134a.AbstractC2136b {
    public static final Parcelable.Creator<C2193d> CREATOR = new C2194a();

    /* renamed from: a */
    public final List<C2195b> f9338a;

    /* renamed from: c.j.a.a.k2.n.d$a */
    /* loaded from: classes.dex */
    class C2194a implements Parcelable.Creator<C2193d> {
        C2194a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2193d createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, C2195b.class.getClassLoader());
            return new C2193d(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2193d[] newArray(int i) {
            return new C2193d[i];
        }
    }

    /* renamed from: c.j.a.a.k2.n.d$b */
    /* loaded from: classes.dex */
    public static final class C2195b implements Parcelable {

        /* renamed from: b */
        public final long f9340b;

        /* renamed from: c */
        public final long f9341c;

        /* renamed from: d */
        public final int f9342d;

        /* renamed from: a */
        public static final Comparator<C2195b> f9339a = C2188a.f9328a;
        public static final Parcelable.Creator<C2195b> CREATOR = new C2196a();

        /* renamed from: c.j.a.a.k2.n.d$b$a */
        /* loaded from: classes.dex */
        class C2196a implements Parcelable.Creator<C2195b> {
            C2196a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C2195b createFromParcel(Parcel parcel) {
                return new C2195b(parcel.readLong(), parcel.readLong(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C2195b[] newArray(int i) {
                return new C2195b[i];
            }
        }

        public C2195b(long j, long j2, int i) {
            C2469f.m18571a(j < j2);
            this.f9340b = j;
            this.f9341c = j2;
            this.f9342d = i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2195b.class != obj.getClass()) {
                return false;
            }
            C2195b c2195b = (C2195b) obj;
            return this.f9340b == c2195b.f9340b && this.f9341c == c2195b.f9341c && this.f9342d == c2195b.f9342d;
        }

        public int hashCode() {
            return C2668f.m17402b(Long.valueOf(this.f9340b), Long.valueOf(this.f9341c), Integer.valueOf(this.f9342d));
        }

        public String toString() {
            return C2500p0.m18458C("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f9340b), Long.valueOf(this.f9341c), Integer.valueOf(this.f9342d));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f9340b);
            parcel.writeLong(this.f9341c);
            parcel.writeInt(this.f9342d);
        }
    }

    public C2193d(List<C2195b> list) {
        this.f9338a = list;
        C2469f.m18571a(!m19558n(list));
    }

    /* renamed from: n */
    private static boolean m19558n(List<C2195b> list) {
        if (list.isEmpty()) {
            return false;
        }
        long j = list.get(0).f9341c;
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).f9340b < j) {
                return true;
            }
            j = list.get(i).f9341c;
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
        if (obj != null && C2193d.class == obj.getClass()) {
            return this.f9338a.equals(((C2193d) obj).f9338a);
        }
        return false;
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: f */
    public /* synthetic */ C2545v0 mo12780f() {
        return C2137b.m19640b(this);
    }

    public int hashCode() {
        return this.f9338a.hashCode();
    }

    public String toString() {
        String valueOf = String.valueOf(this.f9338a);
        StringBuilder sb = new StringBuilder(valueOf.length() + 21);
        sb.append("SlowMotion: segments=");
        sb.append(valueOf);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f9338a);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: z */
    public /* synthetic */ byte[] mo12779z() {
        return C2137b.m19641a(this);
    }
}
