package p063c.p120j.p121a.p122a.p128g2;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.g2.t */
/* loaded from: classes.dex */
public final class C1860t implements Comparator<C1862b>, Parcelable {
    public static final Parcelable.Creator<C1860t> CREATOR = new C1861a();

    /* renamed from: a */
    private final C1862b[] f7944a;

    /* renamed from: b */
    private int f7945b;

    /* renamed from: c */
    public final String f7946c;

    /* renamed from: d */
    public final int f7947d;

    /* renamed from: c.j.a.a.g2.t$a */
    /* loaded from: classes.dex */
    class C1861a implements Parcelable.Creator<C1860t> {
        C1861a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C1860t createFromParcel(Parcel parcel) {
            return new C1860t(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C1860t[] newArray(int i) {
            return new C1860t[i];
        }
    }

    /* renamed from: c.j.a.a.g2.t$b */
    /* loaded from: classes.dex */
    public static final class C1862b implements Parcelable {
        public static final Parcelable.Creator<C1862b> CREATOR = new C1863a();

        /* renamed from: a */
        private int f7948a;

        /* renamed from: b */
        public final UUID f7949b;

        /* renamed from: c */
        public final String f7950c;

        /* renamed from: d */
        public final String f7951d;

        /* renamed from: e */
        public final byte[] f7952e;

        /* renamed from: c.j.a.a.g2.t$b$a */
        /* loaded from: classes.dex */
        class C1863a implements Parcelable.Creator<C1862b> {
            C1863a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C1862b createFromParcel(Parcel parcel) {
                return new C1862b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C1862b[] newArray(int i) {
                return new C1862b[i];
            }
        }

        C1862b(Parcel parcel) {
            this.f7949b = new UUID(parcel.readLong(), parcel.readLong());
            this.f7950c = parcel.readString();
            this.f7951d = (String) C2500p0.m18394i(parcel.readString());
            this.f7952e = parcel.createByteArray();
        }

        public C1862b(UUID uuid, String str, String str2, byte[] bArr) {
            this.f7949b = (UUID) C2469f.m18567e(uuid);
            this.f7950c = str;
            this.f7951d = (String) C2469f.m18567e(str2);
            this.f7952e = bArr;
        }

        public C1862b(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        /* renamed from: C */
        public C1862b m20658C(byte[] bArr) {
            return new C1862b(this.f7949b, this.f7950c, this.f7951d, bArr);
        }

        /* renamed from: D */
        public boolean m20657D() {
            return this.f7952e != null;
        }

        /* renamed from: E */
        public boolean m20656E(UUID uuid) {
            return C1880i0.f7977a.equals(this.f7949b) || uuid.equals(this.f7949b);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C1862b)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            C1862b c1862b = (C1862b) obj;
            return C2500p0.m18408b(this.f7950c, c1862b.f7950c) && C2500p0.m18408b(this.f7951d, c1862b.f7951d) && C2500p0.m18408b(this.f7949b, c1862b.f7949b) && Arrays.equals(this.f7952e, c1862b.f7952e);
        }

        public int hashCode() {
            if (this.f7948a == 0) {
                int hashCode = this.f7949b.hashCode() * 31;
                String str = this.f7950c;
                this.f7948a = ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f7951d.hashCode()) * 31) + Arrays.hashCode(this.f7952e);
            }
            return this.f7948a;
        }

        /* renamed from: n */
        public boolean m20655n(C1862b c1862b) {
            return m20657D() && !c1862b.m20657D() && m20656E(c1862b.f7949b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f7949b.getMostSignificantBits());
            parcel.writeLong(this.f7949b.getLeastSignificantBits());
            parcel.writeString(this.f7950c);
            parcel.writeString(this.f7951d);
            parcel.writeByteArray(this.f7952e);
        }
    }

    C1860t(Parcel parcel) {
        this.f7946c = parcel.readString();
        C1862b[] c1862bArr = (C1862b[]) C2500p0.m18394i((C1862b[]) parcel.createTypedArray(C1862b.CREATOR));
        this.f7944a = c1862bArr;
        this.f7947d = c1862bArr.length;
    }

    public C1860t(String str, List<C1862b> list) {
        this(str, false, (C1862b[]) list.toArray(new C1862b[0]));
    }

    private C1860t(String str, boolean z, C1862b... c1862bArr) {
        this.f7946c = str;
        c1862bArr = z ? (C1862b[]) c1862bArr.clone() : c1862bArr;
        this.f7944a = c1862bArr;
        this.f7947d = c1862bArr.length;
        Arrays.sort(c1862bArr, this);
    }

    public C1860t(String str, C1862b... c1862bArr) {
        this(str, true, c1862bArr);
    }

    public C1860t(List<C1862b> list) {
        this(null, false, (C1862b[]) list.toArray(new C1862b[0]));
    }

    public C1860t(C1862b... c1862bArr) {
        this((String) null, c1862bArr);
    }

    /* renamed from: C */
    private static boolean m20666C(ArrayList<C1862b> arrayList, int i, UUID uuid) {
        for (int i2 = 0; i2 < i; i2++) {
            if (arrayList.get(i2).f7949b.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: E */
    public static C1860t m20664E(C1860t c1860t, C1860t c1860t2) {
        String str;
        C1862b[] c1862bArr;
        C1862b[] c1862bArr2;
        ArrayList arrayList = new ArrayList();
        if (c1860t != null) {
            str = c1860t.f7946c;
            for (C1862b c1862b : c1860t.f7944a) {
                if (c1862b.m20657D()) {
                    arrayList.add(c1862b);
                }
            }
        } else {
            str = null;
        }
        if (c1860t2 != null) {
            if (str == null) {
                str = c1860t2.f7946c;
            }
            int size = arrayList.size();
            for (C1862b c1862b2 : c1860t2.f7944a) {
                if (c1862b2.m20657D() && !m20666C(arrayList, size, c1862b2.f7949b)) {
                    arrayList.add(c1862b2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C1860t(str, arrayList);
    }

    /* renamed from: D */
    public C1860t m20665D(String str) {
        return C2500p0.m18408b(this.f7946c, str) ? this : new C1860t(str, false, this.f7944a);
    }

    /* renamed from: F */
    public C1862b m20663F(int i) {
        return this.f7944a[i];
    }

    /* renamed from: G */
    public C1860t m20662G(C1860t c1860t) {
        String str;
        String str2 = this.f7946c;
        C2469f.m18566f(str2 == null || (str = c1860t.f7946c) == null || TextUtils.equals(str2, str));
        String str3 = this.f7946c;
        if (str3 == null) {
            str3 = c1860t.f7946c;
        }
        return new C1860t(str3, (C1862b[]) C2500p0.m18461A0(this.f7944a, c1860t.f7944a));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1860t.class != obj.getClass()) {
            return false;
        }
        C1860t c1860t = (C1860t) obj;
        return C2500p0.m18408b(this.f7946c, c1860t.f7946c) && Arrays.equals(this.f7944a, c1860t.f7944a);
    }

    public int hashCode() {
        if (this.f7945b == 0) {
            String str = this.f7946c;
            this.f7945b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f7944a);
        }
        return this.f7945b;
    }

    @Override // java.util.Comparator
    /* renamed from: n */
    public int compare(C1862b c1862b, C1862b c1862b2) {
        UUID uuid = C1880i0.f7977a;
        return uuid.equals(c1862b.f7949b) ? uuid.equals(c1862b2.f7949b) ? 0 : 1 : c1862b.f7949b.compareTo(c1862b2.f7949b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f7946c);
        parcel.writeTypedArray(this.f7944a, 0);
    }
}
