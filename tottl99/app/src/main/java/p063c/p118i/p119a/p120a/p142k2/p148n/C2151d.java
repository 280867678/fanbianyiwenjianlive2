package p063c.p118i.p119a.p120a.p142k2.p148n;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.C2095b;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p183a.C2626f;

/* renamed from: c.i.a.a.k2.n.d */
/* loaded from: classes.dex */
public final class C2151d implements C2092a.AbstractC2094b {
    public static final Parcelable.Creator<C2151d> CREATOR = new C2152a();

    /* renamed from: a */
    public final List<C2153b> f9304a;

    /* renamed from: c.i.a.a.k2.n.d$a */
    /* loaded from: classes.dex */
    class C2152a implements Parcelable.Creator<C2151d> {
        C2152a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2151d createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, C2153b.class.getClassLoader());
            return new C2151d(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2151d[] newArray(int i) {
            return new C2151d[i];
        }
    }

    /* renamed from: c.i.a.a.k2.n.d$b */
    /* loaded from: classes.dex */
    public static final class C2153b implements Parcelable {

        /* renamed from: b */
        public final long f9306b;

        /* renamed from: c */
        public final long f9307c;

        /* renamed from: d */
        public final int f9308d;

        /* renamed from: a */
        public static final Comparator<C2153b> f9305a = C2146a.f9294a;
        public static final Parcelable.Creator<C2153b> CREATOR = new C2154a();

        /* renamed from: c.i.a.a.k2.n.d$b$a */
        /* loaded from: classes.dex */
        class C2154a implements Parcelable.Creator<C2153b> {
            C2154a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C2153b createFromParcel(Parcel parcel) {
                return new C2153b(parcel.readLong(), parcel.readLong(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C2153b[] newArray(int i) {
                return new C2153b[i];
            }
        }

        public C2153b(long j, long j2, int i) {
            C2427f.m11762a(j < j2);
            this.f9306b = j;
            this.f9307c = j2;
            this.f9308d = i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2153b.class != obj.getClass()) {
                return false;
            }
            C2153b c2153b = (C2153b) obj;
            return this.f9306b == c2153b.f9306b && this.f9307c == c2153b.f9307c && this.f9308d == c2153b.f9308d;
        }

        public int hashCode() {
            return C2626f.m13053b(Long.valueOf(this.f9306b), Long.valueOf(this.f9307c), Integer.valueOf(this.f9308d));
        }

        public String toString() {
            return C2458p0.m11898C("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f9306b), Long.valueOf(this.f9307c), Integer.valueOf(this.f9308d));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f9306b);
            parcel.writeLong(this.f9307c);
            parcel.writeInt(this.f9308d);
        }
    }

    public C2151d(List<C2153b> list) {
        this.f9304a = list;
        C2427f.m11762a(!m10319l(list));
    }

    /* renamed from: l */
    private static boolean m10319l(List<C2153b> list) {
        if (list.isEmpty()) {
            return false;
        }
        long j = list.get(0).f9307c;
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).f9306b < j) {
                return true;
            }
            j = list.get(i).f9307c;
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
        if (obj != null && C2151d.class == obj.getClass()) {
            return this.f9304a.equals(((C2151d) obj).f9304a);
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: f */
    public /* synthetic */ C2503v0 mo7981f() {
        return C2095b.m10204b(this);
    }

    public int hashCode() {
        return this.f9304a.hashCode();
    }

    public String toString() {
        String valueOf = String.valueOf(this.f9304a);
        StringBuilder sb = new StringBuilder(valueOf.length() + 21);
        sb.append("SlowMotion: segments=");
        sb.append(valueOf);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f9304a);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: z */
    public /* synthetic */ byte[] mo7982z() {
        return C2095b.m10203a(this);
    }
}
