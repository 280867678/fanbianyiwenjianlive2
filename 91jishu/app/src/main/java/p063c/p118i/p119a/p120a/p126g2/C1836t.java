package p063c.p118i.p119a.p120a.p126g2;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.g2.t */
/* loaded from: classes.dex */
public final class C1836t implements Comparator<C1838b>, Parcelable {
    public static final Parcelable.Creator<C1836t> CREATOR = new C1837a();

    /* renamed from: a */
    private final C1838b[] f7916a;

    /* renamed from: b */
    private int f7917b;

    /* renamed from: c */
    public final String f7918c;

    /* renamed from: d */
    public final int f7919d;

    /* renamed from: c.i.a.a.g2.t$a */
    /* loaded from: classes.dex */
    class C1837a implements Parcelable.Creator<C1836t> {
        C1837a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C1836t createFromParcel(Parcel parcel) {
            return new C1836t(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C1836t[] newArray(int i) {
            return new C1836t[i];
        }
    }

    /* renamed from: c.i.a.a.g2.t$b */
    /* loaded from: classes.dex */
    public static final class C1838b implements Parcelable {
        public static final Parcelable.Creator<C1838b> CREATOR = new C1839a();

        /* renamed from: a */
        private int f7920a;

        /* renamed from: b */
        public final UUID f7921b;

        /* renamed from: c */
        public final String f7922c;

        /* renamed from: d */
        public final String f7923d;

        /* renamed from: e */
        public final byte[] f7924e;

        /* renamed from: c.i.a.a.g2.t$b$a */
        /* loaded from: classes.dex */
        class C1839a implements Parcelable.Creator<C1838b> {
            C1839a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C1838b createFromParcel(Parcel parcel) {
                return new C1838b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C1838b[] newArray(int i) {
                return new C1838b[i];
            }
        }

        C1838b(Parcel parcel) {
            this.f7921b = new UUID(parcel.readLong(), parcel.readLong());
            this.f7922c = parcel.readString();
            this.f7923d = (String) C2476p0.m17387i(parcel.readString());
            this.f7924e = parcel.createByteArray();
        }

        public C1838b(UUID uuid, String str, String str2, byte[] bArr) {
            this.f7921b = (UUID) C2445f.m17560e(uuid);
            this.f7922c = str;
            this.f7923d = (String) C2445f.m17560e(str2);
            this.f7924e = bArr;
        }

        public C1838b(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        /* renamed from: C */
        public C1838b m19651C(byte[] bArr) {
            return new C1838b(this.f7921b, this.f7922c, this.f7923d, bArr);
        }

        /* renamed from: D */
        public boolean m19650D() {
            return this.f7924e != null;
        }

        /* renamed from: E */
        public boolean m19649E(UUID uuid) {
            return C1856i0.f7949a.equals(this.f7921b) || uuid.equals(this.f7921b);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C1838b)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            C1838b c1838b = (C1838b) obj;
            return C2476p0.m17401b(this.f7922c, c1838b.f7922c) && C2476p0.m17401b(this.f7923d, c1838b.f7923d) && C2476p0.m17401b(this.f7921b, c1838b.f7921b) && Arrays.equals(this.f7924e, c1838b.f7924e);
        }

        public int hashCode() {
            if (this.f7920a == 0) {
                int hashCode = this.f7921b.hashCode() * 31;
                String str = this.f7922c;
                this.f7920a = ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f7923d.hashCode()) * 31) + Arrays.hashCode(this.f7924e);
            }
            return this.f7920a;
        }

        /* renamed from: l */
        public boolean m19648l(C1838b c1838b) {
            return m19650D() && !c1838b.m19650D() && m19649E(c1838b.f7921b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f7921b.getMostSignificantBits());
            parcel.writeLong(this.f7921b.getLeastSignificantBits());
            parcel.writeString(this.f7922c);
            parcel.writeString(this.f7923d);
            parcel.writeByteArray(this.f7924e);
        }
    }

    C1836t(Parcel parcel) {
        this.f7918c = parcel.readString();
        C1838b[] c1838bArr = (C1838b[]) C2476p0.m17387i((C1838b[]) parcel.createTypedArray(C1838b.CREATOR));
        this.f7916a = c1838bArr;
        this.f7919d = c1838bArr.length;
    }

    public C1836t(String str, List<C1838b> list) {
        this(str, false, (C1838b[]) list.toArray(new C1838b[0]));
    }

    private C1836t(String str, boolean z, C1838b... c1838bArr) {
        this.f7918c = str;
        c1838bArr = z ? (C1838b[]) c1838bArr.clone() : c1838bArr;
        this.f7916a = c1838bArr;
        this.f7919d = c1838bArr.length;
        Arrays.sort(c1838bArr, this);
    }

    public C1836t(String str, C1838b... c1838bArr) {
        this(str, true, c1838bArr);
    }

    public C1836t(List<C1838b> list) {
        this(null, false, (C1838b[]) list.toArray(new C1838b[0]));
    }

    public C1836t(C1838b... c1838bArr) {
        this((String) null, c1838bArr);
    }

    /* renamed from: C */
    private static boolean m19659C(ArrayList<C1838b> arrayList, int i, UUID uuid) {
        for (int i2 = 0; i2 < i; i2++) {
            if (arrayList.get(i2).f7921b.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: E */
    public static C1836t m19657E(C1836t c1836t, C1836t c1836t2) {
        String str;
        C1838b[] c1838bArr;
        C1838b[] c1838bArr2;
        ArrayList arrayList = new ArrayList();
        if (c1836t != null) {
            str = c1836t.f7918c;
            for (C1838b c1838b : c1836t.f7916a) {
                if (c1838b.m19650D()) {
                    arrayList.add(c1838b);
                }
            }
        } else {
            str = null;
        }
        if (c1836t2 != null) {
            if (str == null) {
                str = c1836t2.f7918c;
            }
            int size = arrayList.size();
            for (C1838b c1838b2 : c1836t2.f7916a) {
                if (c1838b2.m19650D() && !m19659C(arrayList, size, c1838b2.f7921b)) {
                    arrayList.add(c1838b2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C1836t(str, arrayList);
    }

    /* renamed from: D */
    public C1836t m19658D(String str) {
        return C2476p0.m17401b(this.f7918c, str) ? this : new C1836t(str, false, this.f7916a);
    }

    /* renamed from: F */
    public C1838b m19656F(int i) {
        return this.f7916a[i];
    }

    /* renamed from: G */
    public C1836t m19655G(C1836t c1836t) {
        String str;
        String str2 = this.f7918c;
        C2445f.m17559f(str2 == null || (str = c1836t.f7918c) == null || TextUtils.equals(str2, str));
        String str3 = this.f7918c;
        if (str3 == null) {
            str3 = c1836t.f7918c;
        }
        return new C1836t(str3, (C1838b[]) C2476p0.m17454A0(this.f7916a, c1836t.f7916a));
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
        if (obj == null || C1836t.class != obj.getClass()) {
            return false;
        }
        C1836t c1836t = (C1836t) obj;
        return C2476p0.m17401b(this.f7918c, c1836t.f7918c) && Arrays.equals(this.f7916a, c1836t.f7916a);
    }

    public int hashCode() {
        if (this.f7917b == 0) {
            String str = this.f7918c;
            this.f7917b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f7916a);
        }
        return this.f7917b;
    }

    @Override // java.util.Comparator
    /* renamed from: l */
    public int compare(C1838b c1838b, C1838b c1838b2) {
        UUID uuid = C1856i0.f7949a;
        return uuid.equals(c1838b.f7921b) ? uuid.equals(c1838b2.f7921b) ? 0 : 1 : c1838b.f7921b.compareTo(c1838b2.f7921b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f7918c);
        parcel.writeTypedArray(this.f7916a, 0);
    }
}
