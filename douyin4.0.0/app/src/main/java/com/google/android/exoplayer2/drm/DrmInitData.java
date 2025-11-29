package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class DrmInitData implements Parcelable, Comparator<SchemeData> {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new Parcelable.Creator<DrmInitData>() { // from class: com.google.android.exoplayer2.drm.DrmInitData.1
        /* renamed from: a */
        public DrmInitData createFromParcel(Parcel parcel) {
            return new DrmInitData(parcel);
        }

        /* renamed from: a */
        public DrmInitData[] newArray(int i) {
            return new DrmInitData[i];
        }
    };
    @Nullable

    /* renamed from: a */
    public final String f15760a;

    /* renamed from: b */
    public final int f15761b;

    /* renamed from: c */
    private final SchemeData[] f15762c;

    /* renamed from: d */
    private int f15763d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    /* renamed from: a */
    public static DrmInitData m25950a(@Nullable DrmInitData drmInitData, @Nullable DrmInitData drmInitData2) {
        String str;
        SchemeData[] schemeDataArr;
        SchemeData[] schemeDataArr2;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str = drmInitData.f15760a;
            for (SchemeData schemeData : drmInitData.f15762c) {
                if (schemeData.m25944a()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f15760a;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f15762c) {
                if (schemeData2.m25944a() && !m25948a(arrayList, size, schemeData2.f15769f)) {
                    arrayList.add(schemeData2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new DrmInitData(str, arrayList);
    }

    public DrmInitData(List<SchemeData> list) {
        this(null, false, (SchemeData[]) list.toArray(new SchemeData[list.size()]));
    }

    public DrmInitData(String str, List<SchemeData> list) {
        this(str, false, (SchemeData[]) list.toArray(new SchemeData[list.size()]));
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this((String) null, schemeDataArr);
    }

    public DrmInitData(@Nullable String str, SchemeData... schemeDataArr) {
        this(str, true, schemeDataArr);
    }

    private DrmInitData(@Nullable String str, boolean z, SchemeData... schemeDataArr) {
        this.f15760a = str;
        schemeDataArr = z ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        Arrays.sort(schemeDataArr, this);
        this.f15762c = schemeDataArr;
        this.f15761b = schemeDataArr.length;
    }

    DrmInitData(Parcel parcel) {
        this.f15760a = parcel.readString();
        this.f15762c = (SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR);
        this.f15761b = this.f15762c.length;
    }

    @Deprecated
    /* renamed from: a */
    public SchemeData m25947a(UUID uuid) {
        SchemeData[] schemeDataArr;
        for (SchemeData schemeData : this.f15762c) {
            if (schemeData.m25942a(uuid)) {
                return schemeData;
            }
        }
        return null;
    }

    /* renamed from: a */
    public SchemeData m25952a(int i) {
        return this.f15762c[i];
    }

    /* renamed from: a */
    public DrmInitData m25949a(@Nullable String str) {
        return C2855ab.m22955a((Object) this.f15760a, (Object) str) ? this : new DrmInitData(str, false, this.f15762c);
    }

    public int hashCode() {
        if (this.f15763d == 0) {
            String str = this.f15760a;
            this.f15763d = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f15762c);
        }
        return this.f15763d;
    }

    @Override // java.util.Comparator
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DrmInitData drmInitData = (DrmInitData) obj;
        return C2855ab.m22955a((Object) this.f15760a, (Object) drmInitData.f15760a) && Arrays.equals(this.f15762c, drmInitData.f15762c);
    }

    /* renamed from: a */
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        if (C2423C.f15150bh.equals(schemeData.f15769f)) {
            return C2423C.f15150bh.equals(schemeData2.f15769f) ? 0 : 1;
        }
        return schemeData.f15769f.compareTo(schemeData2.f15769f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f15760a);
        parcel.writeTypedArray(this.f15762c, 0);
    }

    /* renamed from: a */
    private static boolean m25948a(ArrayList<SchemeData> arrayList, int i, UUID uuid) {
        for (int i2 = 0; i2 < i; i2++) {
            if (arrayList.get(i2).f15769f.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    /* loaded from: classes.dex */
    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new Parcelable.Creator<SchemeData>() { // from class: com.google.android.exoplayer2.drm.DrmInitData.SchemeData.1
            /* renamed from: a */
            public SchemeData createFromParcel(Parcel parcel) {
                return new SchemeData(parcel);
            }

            /* renamed from: a */
            public SchemeData[] newArray(int i) {
                return new SchemeData[i];
            }
        };
        @Nullable

        /* renamed from: a */
        public final String f15764a;

        /* renamed from: b */
        public final String f15765b;

        /* renamed from: c */
        public final byte[] f15766c;

        /* renamed from: d */
        public final boolean f15767d;

        /* renamed from: e */
        private int f15768e;

        /* renamed from: f */
        private final UUID f15769f;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SchemeData(UUID uuid, String str, byte[] bArr) {
            this(uuid, str, bArr, false);
        }

        public SchemeData(UUID uuid, String str, byte[] bArr, boolean z) {
            this(uuid, null, str, bArr, z);
        }

        public SchemeData(UUID uuid, @Nullable String str, String str2, byte[] bArr, boolean z) {
            this.f15769f = (UUID) Assertions.m22991a(uuid);
            this.f15764a = str;
            this.f15765b = (String) Assertions.m22991a(str2);
            this.f15766c = bArr;
            this.f15767d = z;
        }

        SchemeData(Parcel parcel) {
            this.f15769f = new UUID(parcel.readLong(), parcel.readLong());
            this.f15764a = parcel.readString();
            this.f15765b = parcel.readString();
            this.f15766c = parcel.createByteArray();
            this.f15767d = parcel.readByte() != 0;
        }

        /* renamed from: a */
        public boolean m25942a(UUID uuid) {
            return C2423C.f15150bh.equals(this.f15769f) || uuid.equals(this.f15769f);
        }

        /* renamed from: a */
        public boolean m25943a(SchemeData schemeData) {
            return m25944a() && !schemeData.m25944a() && m25942a(schemeData.f15769f);
        }

        /* renamed from: a */
        public boolean m25944a() {
            return this.f15766c != null;
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return C2855ab.m22955a((Object) this.f15764a, (Object) schemeData.f15764a) && C2855ab.m22955a((Object) this.f15765b, (Object) schemeData.f15765b) && C2855ab.m22955a(this.f15769f, schemeData.f15769f) && Arrays.equals(this.f15766c, schemeData.f15766c);
        }

        public int hashCode() {
            if (this.f15768e == 0) {
                int hashCode = this.f15769f.hashCode() * 31;
                String str = this.f15764a;
                this.f15768e = ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f15765b.hashCode()) * 31) + Arrays.hashCode(this.f15766c);
            }
            return this.f15768e;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f15769f.getMostSignificantBits());
            parcel.writeLong(this.f15769f.getLeastSignificantBits());
            parcel.writeString(this.f15764a);
            parcel.writeString(this.f15765b);
            parcel.writeByteArray(this.f15766c);
            parcel.writeByte(this.f15767d ? (byte) 1 : (byte) 0);
        }
    }
}
