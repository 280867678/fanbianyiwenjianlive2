package tencent.p679v4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import tencent.p056b5.DrmInitData;
import tencent.p056b5.ExoMediaCrypto;
import tencent.p056b5.UnsupportedMediaCrypto;
import tencent.p525q5.Metadata;
import tencent.p583s1.outline;
import tencent.p774y6.C6958m0;
import tencent.p774y6.MimeTypes;
import tencent.p805z6.ColorInfo;

/* renamed from: tencent.v4.y0 */
/* loaded from: classes.dex */
public final class Format implements Parcelable {
    public static final Parcelable.Creator<Format> CREATOR = new C5783a();

    /* renamed from: A */
    public final int f22188A;

    /* renamed from: B */
    public final int f22189B;

    /* renamed from: C */
    public final int f22190C;

    /* renamed from: D */
    public final int f22191D;

    /* renamed from: O */
    public final Class<? extends ExoMediaCrypto> f22192O;

    /* renamed from: P */
    public int f22193P;

    /* renamed from: a */
    public final String f22194a;

    /* renamed from: b */
    public final String f22195b;

    /* renamed from: c */
    public final String f22196c;

    /* renamed from: d */
    public final int f22197d;

    /* renamed from: e */
    public final int f22198e;

    /* renamed from: f */
    public final int f22199f;

    /* renamed from: g */
    public final int f22200g;

    /* renamed from: h */
    public final int f22201h;

    /* renamed from: i */
    public final String f22202i;

    /* renamed from: j */
    public final Metadata f22203j;

    /* renamed from: k */
    public final String f22204k;

    /* renamed from: l */
    public final String f22205l;

    /* renamed from: m */
    public final int f22206m;

    /* renamed from: n */
    public final List<byte[]> f22207n;

    /* renamed from: o */
    public final DrmInitData f22208o;

    /* renamed from: p */
    public final long f22209p;

    /* renamed from: q */
    public final int f22210q;

    /* renamed from: r */
    public final int f22211r;

    /* renamed from: s */
    public final float f22212s;

    /* renamed from: t */
    public final int f22213t;

    /* renamed from: u */
    public final float f22214u;

    /* renamed from: v */
    public final byte[] f22215v;

    /* renamed from: w */
    public final int f22216w;

    /* renamed from: x */
    public final ColorInfo f22217x;

    /* renamed from: y */
    public final int f22218y;

    /* renamed from: z */
    public final int f22219z;

    /* compiled from: Format.java */
    /* renamed from: tencent.v4.y0$a */
    /* loaded from: classes.dex */
    public class C5783a implements Parcelable.Creator<Format> {
        @Override // android.os.Parcelable.Creator
        public Format createFromParcel(Parcel parcel) {
            return new Format(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public Format[] newArray(int i) {
            return new Format[i];
        }
    }

    public Format(C5784b bVar, C5783a aVar) {
        this.f22194a = bVar.f22224a;
        this.f22195b = bVar.f22225b;
        this.f22196c = C6958m0.m642K(bVar.f22226c);
        this.f22197d = bVar.f22227d;
        this.f22198e = bVar.f22228e;
        int i = bVar.f22229f;
        this.f22199f = i;
        int i2 = bVar.f22230g;
        this.f22200g = i2;
        this.f22201h = i2 != -1 ? i2 : i;
        this.f22202i = bVar.f22231h;
        this.f22203j = bVar.f22232i;
        this.f22204k = bVar.f22233j;
        this.f22205l = bVar.f22234k;
        this.f22206m = bVar.f22235l;
        List<byte[]> list = bVar.f22236m;
        this.f22207n = list == null ? Collections.emptyList() : list;
        DrmInitData uVar = bVar.f22237n;
        this.f22208o = uVar;
        this.f22209p = bVar.f22238o;
        this.f22210q = bVar.f22239p;
        this.f22211r = bVar.f22240q;
        this.f22212s = bVar.f22241r;
        int i3 = bVar.f22242s;
        int i4 = 0;
        this.f22213t = i3 == -1 ? 0 : i3;
        float f = bVar.f22243t;
        this.f22214u = f == -1.0f ? 1.0f : f;
        this.f22215v = bVar.f22244u;
        this.f22216w = bVar.f22245v;
        this.f22217x = bVar.f22246w;
        this.f22218y = bVar.f22247x;
        this.f22219z = bVar.f22248y;
        this.f22188A = bVar.f22249z;
        int i5 = bVar.f22220A;
        this.f22189B = i5 == -1 ? 0 : i5;
        int i6 = bVar.f22221B;
        this.f22190C = i6 != -1 ? i6 : i4;
        this.f22191D = bVar.f22222C;
        Class<? extends ExoMediaCrypto> cls = bVar.f22223D;
        if (cls != null || uVar == null) {
            this.f22192O = cls;
        } else {
            this.f22192O = UnsupportedMediaCrypto.class;
        }
    }

    /* renamed from: d */
    public static String m2581d(Format y0Var) {
        if (y0Var == null) {
            return "null";
        }
        StringBuilder T = outline.m3646T("id=");
        T.append(y0Var.f22194a);
        T.append(", mimeType=");
        T.append(y0Var.f22205l);
        if (y0Var.f22201h != -1) {
            T.append(", bitrate=");
            T.append(y0Var.f22201h);
        }
        if (y0Var.f22202i != null) {
            T.append(", codecs=");
            T.append(y0Var.f22202i);
        }
        if (y0Var.f22208o != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (true) {
                DrmInitData uVar = y0Var.f22208o;
                if (i >= uVar.f5844d) {
                    break;
                }
                UUID uuid = uVar.f5841a[i].f5846b;
                if (uuid.equals(C.f21913b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(C.f21914c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(C.f21916e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(C.f21915d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(C.f21912a)) {
                    linkedHashSet.add("universal");
                } else {
                    String valueOf = String.valueOf(uuid);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 10);
                    sb.append("unknown (");
                    sb.append(valueOf);
                    sb.append(")");
                    linkedHashSet.add(sb.toString());
                }
                i++;
            }
            T.append(", drm=[");
            String valueOf2 = String.valueOf(',');
            Objects.requireNonNull(valueOf2);
            Iterator it = linkedHashSet.iterator();
            StringBuilder sb2 = new StringBuilder();
            try {
                Objects.requireNonNull(sb2);
                if (it.hasNext()) {
                    Object next = it.next();
                    Objects.requireNonNull(next);
                    sb2.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                    while (it.hasNext()) {
                        sb2.append((CharSequence) valueOf2);
                        Object next2 = it.next();
                        Objects.requireNonNull(next2);
                        sb2.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                    }
                }
                T.append(sb2.toString());
                T.append(']');
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
        if (!(y0Var.f22210q == -1 || y0Var.f22211r == -1)) {
            T.append(", res=");
            T.append(y0Var.f22210q);
            T.append("x");
            T.append(y0Var.f22211r);
        }
        if (y0Var.f22212s != -1.0f) {
            T.append(", fps=");
            T.append(y0Var.f22212s);
        }
        if (y0Var.f22218y != -1) {
            T.append(", channels=");
            T.append(y0Var.f22218y);
        }
        if (y0Var.f22219z != -1) {
            T.append(", sample_rate=");
            T.append(y0Var.f22219z);
        }
        if (y0Var.f22196c != null) {
            T.append(", language=");
            T.append(y0Var.f22196c);
        }
        if (y0Var.f22195b != null) {
            T.append(", label=");
            T.append(y0Var.f22195b);
        }
        if ((y0Var.f22198e & 16384) != 0) {
            T.append(", trick-play-track");
        }
        return T.toString();
    }

    /* renamed from: a */
    public C5784b m2584a() {
        return new C5784b(this, null);
    }

    /* renamed from: b */
    public Format m2583b(Class<? extends ExoMediaCrypto> cls) {
        C5784b a = m2584a();
        a.f22223D = cls;
        return a.m2579a();
    }

    /* renamed from: c */
    public boolean m2582c(Format y0Var) {
        if (this.f22207n.size() != y0Var.f22207n.size()) {
            return false;
        }
        for (int i = 0; i < this.f22207n.size(); i++) {
            if (!Arrays.equals(this.f22207n.get(i), y0Var.f22207n.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public Format m2580e(Format y0Var) {
        Metadata aVar;
        String str;
        int i;
        String str2;
        DrmInitData.C1027b[] bVarArr;
        boolean z;
        String str3;
        if (this == y0Var) {
            return this;
        }
        int i2 = MimeTypes.m569i(this.f22205l);
        String str4 = y0Var.f22194a;
        String str5 = y0Var.f22195b;
        if (str5 == null) {
            str5 = this.f22195b;
        }
        String str6 = this.f22196c;
        if ((i2 == 3 || i2 == 1) && (str3 = y0Var.f22196c) != null) {
            str6 = str3;
        }
        int i3 = this.f22199f;
        if (i3 == -1) {
            i3 = y0Var.f22199f;
        }
        int i4 = this.f22200g;
        if (i4 == -1) {
            i4 = y0Var.f22200g;
        }
        String str7 = this.f22202i;
        if (str7 == null) {
            String s = C6958m0.m610s(y0Var.f22202i, i2);
            if (C6958m0.m633T(s).length == 1) {
                str7 = s;
            }
        }
        Metadata aVar2 = this.f22203j;
        if (aVar2 == null) {
            aVar = y0Var.f22203j;
        } else {
            aVar = aVar2.m4719b(y0Var.f22203j);
        }
        float f = this.f22212s;
        if (f == -1.0f && i2 == 2) {
            f = y0Var.f22212s;
        }
        int i5 = this.f22197d | y0Var.f22197d;
        int i6 = this.f22198e | y0Var.f22198e;
        DrmInitData uVar = y0Var.f22208o;
        DrmInitData uVar2 = this.f22208o;
        ArrayList arrayList = new ArrayList();
        if (uVar != null) {
            str = uVar.f5843c;
            DrmInitData.C1027b[] bVarArr2 = uVar.f5841a;
            int length = bVarArr2.length;
            for (int i7 = 0; i7 < length; i7++) {
                length = length;
                DrmInitData.C1027b bVar = bVarArr2[i7];
                if (bVar.m9766b()) {
                    arrayList.add(bVar);
                }
            }
        } else {
            str = null;
        }
        if (uVar2 != null) {
            if (str == null) {
                str = uVar2.f5843c;
            }
            int size = arrayList.size();
            DrmInitData.C1027b[] bVarArr3 = uVar2.f5841a;
            int length2 = bVarArr3.length;
            int i8 = 0;
            while (i8 < length2) {
                length2 = length2;
                DrmInitData.C1027b bVar2 = bVarArr3[i8];
                if (bVar2.m9766b()) {
                    bVarArr = bVarArr3;
                    UUID uuid = bVar2.f5846b;
                    str2 = str;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size) {
                            i = size;
                            z = false;
                            break;
                        }
                        i = size;
                        if (((DrmInitData.C1027b) arrayList.get(i9)).f5846b.equals(uuid)) {
                            z = true;
                            break;
                        }
                        i9++;
                        size = i;
                    }
                    if (!z) {
                        arrayList.add(bVar2);
                    }
                } else {
                    i = size;
                    bVarArr = bVarArr3;
                    str2 = str;
                }
                i8++;
                bVarArr3 = bVarArr;
                str = str2;
                size = i;
            }
        }
        DrmInitData uVar3 = arrayList.isEmpty() ? null : new DrmInitData(str, false, (DrmInitData.C1027b[]) arrayList.toArray(new DrmInitData.C1027b[0]));
        C5784b a = m2584a();
        a.f22224a = str4;
        a.f22225b = str5;
        a.f22226c = str6;
        a.f22227d = i5;
        a.f22228e = i6;
        a.f22229f = i3;
        a.f22230g = i4;
        a.f22231h = str7;
        a.f22232i = aVar;
        a.f22237n = uVar3;
        a.f22241r = f;
        return a.m2579a();
    }

    public boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || Format.class != obj.getClass()) {
            return false;
        }
        Format y0Var = (Format) obj;
        int i2 = this.f22193P;
        if (i2 == 0 || (i = y0Var.f22193P) == 0 || i2 == i) {
            return this.f22197d == y0Var.f22197d && this.f22198e == y0Var.f22198e && this.f22199f == y0Var.f22199f && this.f22200g == y0Var.f22200g && this.f22206m == y0Var.f22206m && this.f22209p == y0Var.f22209p && this.f22210q == y0Var.f22210q && this.f22211r == y0Var.f22211r && this.f22213t == y0Var.f22213t && this.f22216w == y0Var.f22216w && this.f22218y == y0Var.f22218y && this.f22219z == y0Var.f22219z && this.f22188A == y0Var.f22188A && this.f22189B == y0Var.f22189B && this.f22190C == y0Var.f22190C && this.f22191D == y0Var.f22191D && Float.compare(this.f22212s, y0Var.f22212s) == 0 && Float.compare(this.f22214u, y0Var.f22214u) == 0 && C6958m0.m628a(this.f22192O, y0Var.f22192O) && C6958m0.m628a(this.f22194a, y0Var.f22194a) && C6958m0.m628a(this.f22195b, y0Var.f22195b) && C6958m0.m628a(this.f22202i, y0Var.f22202i) && C6958m0.m628a(this.f22204k, y0Var.f22204k) && C6958m0.m628a(this.f22205l, y0Var.f22205l) && C6958m0.m628a(this.f22196c, y0Var.f22196c) && Arrays.equals(this.f22215v, y0Var.f22215v) && C6958m0.m628a(this.f22203j, y0Var.f22203j) && C6958m0.m628a(this.f22217x, y0Var.f22217x) && C6958m0.m628a(this.f22208o, y0Var.f22208o) && m2582c(y0Var);
        }
        return false;
    }

    public int hashCode() {
        if (this.f22193P == 0) {
            String str = this.f22194a;
            int i = 0;
            int hashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f22195b;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f22196c;
            int hashCode3 = (((((((((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f22197d) * 31) + this.f22198e) * 31) + this.f22199f) * 31) + this.f22200g) * 31;
            String str4 = this.f22202i;
            int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Metadata aVar = this.f22203j;
            int hashCode5 = (hashCode4 + (aVar == null ? 0 : aVar.hashCode())) * 31;
            String str5 = this.f22204k;
            int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f22205l;
            int hashCode7 = str6 == null ? 0 : str6.hashCode();
            int floatToIntBits = (((((((((((((((Float.floatToIntBits(this.f22214u) + ((((Float.floatToIntBits(this.f22212s) + ((((((((((hashCode6 + hashCode7) * 31) + this.f22206m) * 31) + ((int) this.f22209p)) * 31) + this.f22210q) * 31) + this.f22211r) * 31)) * 31) + this.f22213t) * 31)) * 31) + this.f22216w) * 31) + this.f22218y) * 31) + this.f22219z) * 31) + this.f22188A) * 31) + this.f22189B) * 31) + this.f22190C) * 31) + this.f22191D) * 31;
            Class<? extends ExoMediaCrypto> cls = this.f22192O;
            if (cls != null) {
                i = cls.hashCode();
            }
            this.f22193P = floatToIntBits + i;
        }
        return this.f22193P;
    }

    public String toString() {
        String str = this.f22194a;
        String str2 = this.f22195b;
        String str3 = this.f22204k;
        String str4 = this.f22205l;
        String str5 = this.f22202i;
        int i = this.f22201h;
        String str6 = this.f22196c;
        int i2 = this.f22210q;
        int i3 = this.f22211r;
        float f = this.f22212s;
        int i4 = this.f22218y;
        int i5 = this.f22219z;
        StringBuilder R = outline.m3648R(outline.m3657I(str6, outline.m3657I(str5, outline.m3657I(str4, outline.m3657I(str3, outline.m3657I(str2, outline.m3657I(str, 104)))))), "Format(", str, ", ", str2);
        outline.m3602s0(R, ", ", str3, ", ", str4);
        R.append(", ");
        R.append(str5);
        R.append(", ");
        R.append(i);
        R.append(", ");
        R.append(str6);
        R.append(", [");
        R.append(i2);
        R.append(", ");
        R.append(i3);
        R.append(", ");
        R.append(f);
        R.append("], [");
        R.append(i4);
        R.append(", ");
        R.append(i5);
        R.append("])");
        return R.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f22194a);
        parcel.writeString(this.f22195b);
        parcel.writeString(this.f22196c);
        parcel.writeInt(this.f22197d);
        parcel.writeInt(this.f22198e);
        parcel.writeInt(this.f22199f);
        parcel.writeInt(this.f22200g);
        parcel.writeString(this.f22202i);
        int i2 = 0;
        parcel.writeParcelable(this.f22203j, 0);
        parcel.writeString(this.f22204k);
        parcel.writeString(this.f22205l);
        parcel.writeInt(this.f22206m);
        int size = this.f22207n.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            parcel.writeByteArray(this.f22207n.get(i3));
        }
        parcel.writeParcelable(this.f22208o, 0);
        parcel.writeLong(this.f22209p);
        parcel.writeInt(this.f22210q);
        parcel.writeInt(this.f22211r);
        parcel.writeFloat(this.f22212s);
        parcel.writeInt(this.f22213t);
        parcel.writeFloat(this.f22214u);
        if (this.f22215v != null) {
            i2 = 1;
        }
        int i4 = C6958m0.f26345a;
        parcel.writeInt(i2);
        byte[] bArr = this.f22215v;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.f22216w);
        parcel.writeParcelable(this.f22217x, i);
        parcel.writeInt(this.f22218y);
        parcel.writeInt(this.f22219z);
        parcel.writeInt(this.f22188A);
        parcel.writeInt(this.f22189B);
        parcel.writeInt(this.f22190C);
        parcel.writeInt(this.f22191D);
    }

    /* compiled from: Format.java */
    /* renamed from: tencent.v4.y0$b */
    /* loaded from: classes.dex */
    public static final class C5784b {

        /* renamed from: A */
        public int f22220A;

        /* renamed from: B */
        public int f22221B;

        /* renamed from: C */
        public int f22222C;

        /* renamed from: D */
        public Class<? extends ExoMediaCrypto> f22223D;

        /* renamed from: a */
        public String f22224a;

        /* renamed from: b */
        public String f22225b;

        /* renamed from: c */
        public String f22226c;

        /* renamed from: d */
        public int f22227d;

        /* renamed from: e */
        public int f22228e;

        /* renamed from: f */
        public int f22229f;

        /* renamed from: g */
        public int f22230g;

        /* renamed from: h */
        public String f22231h;

        /* renamed from: i */
        public Metadata f22232i;

        /* renamed from: j */
        public String f22233j;

        /* renamed from: k */
        public String f22234k;

        /* renamed from: l */
        public int f22235l;

        /* renamed from: m */
        public List<byte[]> f22236m;

        /* renamed from: n */
        public DrmInitData f22237n;

        /* renamed from: o */
        public long f22238o;

        /* renamed from: p */
        public int f22239p;

        /* renamed from: q */
        public int f22240q;

        /* renamed from: r */
        public float f22241r;

        /* renamed from: s */
        public int f22242s;

        /* renamed from: t */
        public float f22243t;

        /* renamed from: u */
        public byte[] f22244u;

        /* renamed from: v */
        public int f22245v;

        /* renamed from: w */
        public ColorInfo f22246w;

        /* renamed from: x */
        public int f22247x;

        /* renamed from: y */
        public int f22248y;

        /* renamed from: z */
        public int f22249z;

        public C5784b() {
            this.f22229f = -1;
            this.f22230g = -1;
            this.f22235l = -1;
            this.f22238o = RecyclerView.FOREVER_NS;
            this.f22239p = -1;
            this.f22240q = -1;
            this.f22241r = -1.0f;
            this.f22243t = 1.0f;
            this.f22245v = -1;
            this.f22247x = -1;
            this.f22248y = -1;
            this.f22249z = -1;
            this.f22222C = -1;
        }

        /* renamed from: a */
        public Format m2579a() {
            return new Format(this, null);
        }

        /* renamed from: b */
        public C5784b m2578b(int i) {
            this.f22224a = Integer.toString(i);
            return this;
        }

        public C5784b(Format y0Var, C5783a aVar) {
            this.f22224a = y0Var.f22194a;
            this.f22225b = y0Var.f22195b;
            this.f22226c = y0Var.f22196c;
            this.f22227d = y0Var.f22197d;
            this.f22228e = y0Var.f22198e;
            this.f22229f = y0Var.f22199f;
            this.f22230g = y0Var.f22200g;
            this.f22231h = y0Var.f22202i;
            this.f22232i = y0Var.f22203j;
            this.f22233j = y0Var.f22204k;
            this.f22234k = y0Var.f22205l;
            this.f22235l = y0Var.f22206m;
            this.f22236m = y0Var.f22207n;
            this.f22237n = y0Var.f22208o;
            this.f22238o = y0Var.f22209p;
            this.f22239p = y0Var.f22210q;
            this.f22240q = y0Var.f22211r;
            this.f22241r = y0Var.f22212s;
            this.f22242s = y0Var.f22213t;
            this.f22243t = y0Var.f22214u;
            this.f22244u = y0Var.f22215v;
            this.f22245v = y0Var.f22216w;
            this.f22246w = y0Var.f22217x;
            this.f22247x = y0Var.f22218y;
            this.f22248y = y0Var.f22219z;
            this.f22249z = y0Var.f22188A;
            this.f22220A = y0Var.f22189B;
            this.f22221B = y0Var.f22190C;
            this.f22222C = y0Var.f22191D;
            this.f22223D = y0Var.f22192O;
        }
    }

    public Format(Parcel parcel) {
        this.f22194a = parcel.readString();
        this.f22195b = parcel.readString();
        this.f22196c = parcel.readString();
        this.f22197d = parcel.readInt();
        this.f22198e = parcel.readInt();
        int readInt = parcel.readInt();
        this.f22199f = readInt;
        int readInt2 = parcel.readInt();
        this.f22200g = readInt2;
        this.f22201h = readInt2 != -1 ? readInt2 : readInt;
        this.f22202i = parcel.readString();
        this.f22203j = (Metadata) parcel.readParcelable(Metadata.class.getClassLoader());
        this.f22204k = parcel.readString();
        this.f22205l = parcel.readString();
        this.f22206m = parcel.readInt();
        int readInt3 = parcel.readInt();
        this.f22207n = new ArrayList(readInt3);
        boolean z = false;
        for (int i = 0; i < readInt3; i++) {
            List<byte[]> list = this.f22207n;
            byte[] createByteArray = parcel.createByteArray();
            Objects.requireNonNull(createByteArray);
            list.add(createByteArray);
        }
        DrmInitData uVar = (DrmInitData) parcel.readParcelable(DrmInitData.class.getClassLoader());
        this.f22208o = uVar;
        this.f22209p = parcel.readLong();
        this.f22210q = parcel.readInt();
        this.f22211r = parcel.readInt();
        this.f22212s = parcel.readFloat();
        this.f22213t = parcel.readInt();
        this.f22214u = parcel.readFloat();
        int i2 = C6958m0.f26345a;
        Class cls = null;
        this.f22215v = parcel.readInt() != 0 ? true : z ? parcel.createByteArray() : null;
        this.f22216w = parcel.readInt();
        this.f22217x = (ColorInfo) parcel.readParcelable(ColorInfo.class.getClassLoader());
        this.f22218y = parcel.readInt();
        this.f22219z = parcel.readInt();
        this.f22188A = parcel.readInt();
        this.f22189B = parcel.readInt();
        this.f22190C = parcel.readInt();
        this.f22191D = parcel.readInt();
        this.f22192O = uVar != null ? UnsupportedMediaCrypto.class : cls;
    }
}
