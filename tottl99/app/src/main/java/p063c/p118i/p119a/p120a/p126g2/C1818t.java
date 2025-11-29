package p063c.p118i.p119a.p120a.p126g2;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.g2.t */
/* loaded from: classes.dex */
public final class C1818t implements Comparator<C1820b>, Parcelable {
    public static final Parcelable.Creator<C1818t> CREATOR = new C1819a();

    /* renamed from: a */
    private final C1820b[] f7910a;

    /* renamed from: b */
    private int f7911b;

    /* renamed from: c */
    public final String f7912c;

    /* renamed from: d */
    public final int f7913d;

    /* renamed from: c.i.a.a.g2.t$a */
    /* loaded from: classes.dex */
    class C1819a implements Parcelable.Creator<C1818t> {
        C1819a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C1818t createFromParcel(Parcel parcel) {
            return new C1818t(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C1818t[] newArray(int i) {
            return new C1818t[i];
        }
    }

    /* renamed from: c.i.a.a.g2.t$b */
    /* loaded from: classes.dex */
    public static final class C1820b implements Parcelable {
        public static final Parcelable.Creator<C1820b> CREATOR = new C1821a();

        /* renamed from: a */
        private int f7914a;

        /* renamed from: b */
        public final UUID f7915b;

        /* renamed from: c */
        public final String f7916c;

        /* renamed from: d */
        public final String f7917d;

        /* renamed from: e */
        public final byte[] f7918e;

        /* renamed from: c.i.a.a.g2.t$b$a */
        /* loaded from: classes.dex */
        class C1821a implements Parcelable.Creator<C1820b> {
            C1821a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C1820b createFromParcel(Parcel parcel) {
                return new C1820b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C1820b[] newArray(int i) {
                return new C1820b[i];
            }
        }

        C1820b(Parcel parcel) {
            this.f7915b = new UUID(parcel.readLong(), parcel.readLong());
            this.f7916c = parcel.readString();
            this.f7917d = (String) C2458p0.m11962i(parcel.readString());
            this.f7918e = parcel.createByteArray();
        }

        public C1820b(UUID uuid, String str, String str2, byte[] bArr) {
            this.f7915b = (UUID) C2427f.m11766e(uuid);
            this.f7916c = str;
            this.f7917d = (String) C2427f.m11766e(str2);
            this.f7918e = bArr;
        }

        public C1820b(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        /* renamed from: C */
        public C1820b mo7533C(byte[] bArr) {
            return new C1820b(this.f7915b, this.f7916c, this.f7917d, bArr);
        }

        /* renamed from: D */
        public boolean mo7534D() {
            return this.f7918e != null;
        }

        /* renamed from: E */
        public boolean mo7535E(UUID uuid) {
            return C1838i0.f7943a.equals(this.f7915b) || uuid.equals(this.f7915b);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C1820b)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            C1820b c1820b = (C1820b) obj;
            return C2458p0.m11948b(this.f7916c, c1820b.f7916c) && C2458p0.m11948b(this.f7917d, c1820b.f7917d) && C2458p0.m11948b(this.f7915b, c1820b.f7915b) && Arrays.equals(this.f7918e, c1820b.f7918e);
        }

        public int hashCode() {
            if (this.f7914a == 0) {
                int hashCode = this.f7915b.hashCode() * 31;
                String str = this.f7916c;
                this.f7914a = ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f7917d.hashCode()) * 31) + Arrays.hashCode(this.f7918e);
            }
            return this.f7914a;
        }

        /* renamed from: l */
        public boolean mo7539l(C1820b c1820b) {
            return mo7534D() && !c1820b.mo7534D() && mo7535E(c1820b.f7915b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f7915b.getMostSignificantBits());
            parcel.writeLong(this.f7915b.getLeastSignificantBits());
            parcel.writeString(this.f7916c);
            parcel.writeString(this.f7917d);
            parcel.writeByteArray(this.f7918e);
        }
    }

    C1818t(Parcel parcel) {
        this.f7912c = parcel.readString();
        C1820b[] c1820bArr = (C1820b[]) C2458p0.m11962i((C1820b[]) parcel.createTypedArray(C1820b.CREATOR));
        this.f7910a = c1820bArr;
        this.f7913d = c1820bArr.length;
    }

    public C1818t(String str, List<C1820b> list) {
        this(str, false, (C1820b[]) list.toArray(new C1820b[0]));
    }

    private C1818t(String str, boolean z, C1820b... c1820bArr) {
        this.f7912c = str;
        c1820bArr = z ? (C1820b[]) c1820bArr.clone() : c1820bArr;
        this.f7910a = c1820bArr;
        this.f7913d = c1820bArr.length;
        Arrays.sort(c1820bArr, this);
    }

    public C1818t(String str, C1820b... c1820bArr) {
        this(str, true, c1820bArr);
    }

    public C1818t(List<C1820b> list) {
        this(null, false, (C1820b[]) list.toArray(new C1820b[0]));
    }

    public C1818t(C1820b... c1820bArr) {
        this((String) null, c1820bArr);
    }

    /* renamed from: C */
    private static boolean m8721C(ArrayList<C1820b> arrayList, int i, UUID uuid) {
        for (int i2 = 0; i2 < i; i2++) {
            if (arrayList.get(i2).f7915b.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: E */
    public static C1818t m8722E(C1818t c1818t, C1818t c1818t2) {
        String str;
        C1820b[] c1820bArr;
        C1820b[] c1820bArr2;
        ArrayList arrayList = new ArrayList();
        if (c1818t != null) {
            str = c1818t.f7912c;
            for (C1820b c1820b : c1818t.f7910a) {
                if (c1820b.mo7534D()) {
                    arrayList.add(c1820b);
                }
            }
        } else {
            str = null;
        }
        if (c1818t2 != null) {
            if (str == null) {
                str = c1818t2.f7912c;
            }
            int size = arrayList.size();
            for (C1820b c1820b2 : c1818t2.f7910a) {
                if (c1820b2.mo7534D() && !m8721C(arrayList, size, c1820b2.f7915b)) {
                    arrayList.add(c1820b2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C1818t(str, arrayList);
    }

    /* renamed from: D */
    public C1818t mo7520D(String str) {
        return C2458p0.m11948b(this.f7912c, str) ? this : new C1818t(str, false, this.f7910a);
    }

    /* renamed from: F */
    public C1820b mo7521F(int i) {
        return this.f7910a[i];
    }

    /* renamed from: G */
    public C1818t mo7522G(C1818t c1818t) {
        String str;
        String str2 = this.f7912c;
        C2427f.m11767f(str2 == null || (str = c1818t.f7912c) == null || TextUtils.equals(str2, str));
        String str3 = this.f7912c;
        if (str3 == null) {
            str3 = c1818t.f7912c;
        }
        return new C1818t(str3, (C1820b[]) C2458p0.m11895A0(this.f7910a, c1818t.f7910a));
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
        if (obj == null || C1818t.class != obj.getClass()) {
            return false;
        }
        C1818t c1818t = (C1818t) obj;
        return C2458p0.m11948b(this.f7912c, c1818t.f7912c) && Arrays.equals(this.f7910a, c1818t.f7910a);
    }

    public int hashCode() {
        if (this.f7911b == 0) {
            String str = this.f7912c;
            this.f7911b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f7910a);
        }
        return this.f7911b;
    }

    @Override // java.util.Comparator
    /* renamed from: l */
    public int compare(C1820b c1820b, C1820b c1820b2) {
        UUID uuid = C1838i0.f7943a;
        return uuid.equals(c1820b.f7915b) ? uuid.equals(c1820b2.f7915b) ? 0 : 1 : c1820b.f7915b.compareTo(c1820b2.f7915b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f7912c);
        parcel.writeTypedArray(this.f7910a, 0);
    }
}
