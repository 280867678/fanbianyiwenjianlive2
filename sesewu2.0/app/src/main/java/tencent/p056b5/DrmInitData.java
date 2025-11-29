package tencent.p056b5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.UUID;
import tencent.p583s1.outline;
import tencent.p679v4.C;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.b5.u */
/* loaded from: classes.dex */
public final class DrmInitData implements Comparator<C1027b>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new C1026a();

    /* renamed from: a */
    public final C1027b[] f5841a;

    /* renamed from: b */
    public int f5842b;

    /* renamed from: c */
    public final String f5843c;

    /* renamed from: d */
    public final int f5844d;

    /* compiled from: DrmInitData.java */
    /* renamed from: tencent.b5.u$a */
    /* loaded from: classes.dex */
    public class C1026a implements Parcelable.Creator<DrmInitData> {
        @Override // android.os.Parcelable.Creator
        public DrmInitData createFromParcel(Parcel parcel) {
            return new DrmInitData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public DrmInitData[] newArray(int i) {
            return new DrmInitData[i];
        }
    }

    public DrmInitData(String str, boolean z, C1027b... bVarArr) {
        this.f5843c = str;
        bVarArr = z ? (C1027b[]) bVarArr.clone() : bVarArr;
        this.f5841a = bVarArr;
        this.f5844d = bVarArr.length;
        Arrays.sort(bVarArr, this);
    }

    /* renamed from: a */
    public DrmInitData m9768a(String str) {
        return C6958m0.m628a(this.f5843c, str) ? this : new DrmInitData(str, false, this.f5841a);
    }

    @Override // java.util.Comparator
    public int compare(C1027b bVar, C1027b bVar2) {
        C1027b bVar3 = bVar;
        C1027b bVar4 = bVar2;
        UUID uuid = C.f21912a;
        if (uuid.equals(bVar3.f5846b)) {
            return uuid.equals(bVar4.f5846b) ? 0 : 1;
        }
        return bVar3.f5846b.compareTo(bVar4.f5846b);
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
        if (obj == null || DrmInitData.class != obj.getClass()) {
            return false;
        }
        DrmInitData uVar = (DrmInitData) obj;
        return C6958m0.m628a(this.f5843c, uVar.f5843c) && Arrays.equals(this.f5841a, uVar.f5841a);
    }

    public int hashCode() {
        if (this.f5842b == 0) {
            String str = this.f5843c;
            this.f5842b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f5841a);
        }
        return this.f5842b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f5843c);
        parcel.writeTypedArray(this.f5841a, 0);
    }

    /* compiled from: DrmInitData.java */
    /* renamed from: tencent.b5.u$b */
    /* loaded from: classes.dex */
    public static final class C1027b implements Parcelable {
        public static final Parcelable.Creator<C1027b> CREATOR = new C1028a();

        /* renamed from: a */
        public int f5845a;

        /* renamed from: b */
        public final UUID f5846b;

        /* renamed from: c */
        public final String f5847c;

        /* renamed from: d */
        public final String f5848d;

        /* renamed from: e */
        public final byte[] f5849e;

        /* compiled from: DrmInitData.java */
        /* renamed from: tencent.b5.u$b$a */
        /* loaded from: classes.dex */
        public class C1028a implements Parcelable.Creator<C1027b> {
            @Override // android.os.Parcelable.Creator
            public C1027b createFromParcel(Parcel parcel) {
                return new C1027b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C1027b[] newArray(int i) {
                return new C1027b[i];
            }
        }

        public C1027b(UUID uuid, String str, String str2, byte[] bArr) {
            Objects.requireNonNull(uuid);
            this.f5846b = uuid;
            this.f5847c = str;
            Objects.requireNonNull(str2);
            this.f5848d = str2;
            this.f5849e = bArr;
        }

        /* renamed from: a */
        public C1027b m9767a(byte[] bArr) {
            return new C1027b(this.f5846b, this.f5847c, this.f5848d, null);
        }

        /* renamed from: b */
        public boolean m9766b() {
            return this.f5849e != null;
        }

        /* renamed from: c */
        public boolean m9765c(UUID uuid) {
            return C.f21912a.equals(this.f5846b) || uuid.equals(this.f5846b);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C1027b)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            C1027b bVar = (C1027b) obj;
            return C6958m0.m628a(this.f5847c, bVar.f5847c) && C6958m0.m628a(this.f5848d, bVar.f5848d) && C6958m0.m628a(this.f5846b, bVar.f5846b) && Arrays.equals(this.f5849e, bVar.f5849e);
        }

        public int hashCode() {
            if (this.f5845a == 0) {
                int hashCode = this.f5846b.hashCode() * 31;
                String str = this.f5847c;
                this.f5845a = Arrays.hashCode(this.f5849e) + outline.m3647S(this.f5848d, (hashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
            }
            return this.f5845a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f5846b.getMostSignificantBits());
            parcel.writeLong(this.f5846b.getLeastSignificantBits());
            parcel.writeString(this.f5847c);
            parcel.writeString(this.f5848d);
            parcel.writeByteArray(this.f5849e);
        }

        public C1027b(Parcel parcel) {
            this.f5846b = new UUID(parcel.readLong(), parcel.readLong());
            this.f5847c = parcel.readString();
            String readString = parcel.readString();
            int i = C6958m0.f26345a;
            this.f5848d = readString;
            this.f5849e = parcel.createByteArray();
        }
    }

    public DrmInitData(Parcel parcel) {
        this.f5843c = parcel.readString();
        C1027b[] bVarArr = (C1027b[]) parcel.createTypedArray(C1027b.CREATOR);
        int i = C6958m0.f26345a;
        this.f5841a = bVarArr;
        this.f5844d = bVarArr.length;
    }
}
