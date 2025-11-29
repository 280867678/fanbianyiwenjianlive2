package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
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
    public final String f13734a;

    /* renamed from: b */
    public final int f13735b;

    /* renamed from: c */
    private final SchemeData[] f13736c;

    /* renamed from: d */
    private int f13737d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    /* renamed from: a */
    public static DrmInitData m23365a(@Nullable DrmInitData drmInitData, @Nullable DrmInitData drmInitData2) {
        String str;
        SchemeData[] schemeDataArr;
        SchemeData[] schemeDataArr2;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str = drmInitData.f13734a;
            for (SchemeData schemeData : drmInitData.f13736c) {
                if (schemeData.m23359a()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f13734a;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f13736c) {
                if (schemeData2.m23359a() && !m23363a(arrayList, size, schemeData2.f13743f)) {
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
        this.f13734a = str;
        schemeDataArr = z ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        Arrays.sort(schemeDataArr, this);
        this.f13736c = schemeDataArr;
        this.f13735b = schemeDataArr.length;
    }

    DrmInitData(Parcel parcel) {
        this.f13734a = parcel.readString();
        this.f13736c = (SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR);
        this.f13735b = this.f13736c.length;
    }

    @Deprecated
    /* renamed from: a */
    public SchemeData m23362a(UUID uuid) {
        SchemeData[] schemeDataArr;
        for (SchemeData schemeData : this.f13736c) {
            if (schemeData.m23357a(uuid)) {
                return schemeData;
            }
        }
        return null;
    }

    /* renamed from: a */
    public SchemeData m23367a(int i) {
        return this.f13736c[i];
    }

    /* renamed from: a */
    public DrmInitData m23364a(@Nullable String str) {
        return C2493ab.m20370a((Object) this.f13734a, (Object) str) ? this : new DrmInitData(str, false, this.f13736c);
    }

    public int hashCode() {
        if (this.f13737d == 0) {
            String str = this.f13734a;
            this.f13737d = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f13736c);
        }
        return this.f13737d;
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
        return C2493ab.m20370a((Object) this.f13734a, (Object) drmInitData.f13734a) && Arrays.equals(this.f13736c, drmInitData.f13736c);
    }

    /* renamed from: a */
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        if (C2061C.f13124bh.equals(schemeData.f13743f)) {
            return C2061C.f13124bh.equals(schemeData2.f13743f) ? 0 : 1;
        }
        return schemeData.f13743f.compareTo(schemeData2.f13743f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f13734a);
        parcel.writeTypedArray(this.f13736c, 0);
    }

    /* renamed from: a */
    private static boolean m23363a(ArrayList<SchemeData> arrayList, int i, UUID uuid) {
        for (int i2 = 0; i2 < i; i2++) {
            if (arrayList.get(i2).f13743f.equals(uuid)) {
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
        public final String f13738a;

        /* renamed from: b */
        public final String f13739b;

        /* renamed from: c */
        public final byte[] f13740c;

        /* renamed from: d */
        public final boolean f13741d;

        /* renamed from: e */
        private int f13742e;

        /* renamed from: f */
        private final UUID f13743f;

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
            this.f13743f = (UUID) Assertions.m20406a(uuid);
            this.f13738a = str;
            this.f13739b = (String) Assertions.m20406a(str2);
            this.f13740c = bArr;
            this.f13741d = z;
        }

        SchemeData(Parcel parcel) {
            this.f13743f = new UUID(parcel.readLong(), parcel.readLong());
            this.f13738a = parcel.readString();
            this.f13739b = parcel.readString();
            this.f13740c = parcel.createByteArray();
            this.f13741d = parcel.readByte() != 0;
        }

        /* renamed from: a */
        public boolean m23357a(UUID uuid) {
            return C2061C.f13124bh.equals(this.f13743f) || uuid.equals(this.f13743f);
        }

        /* renamed from: a */
        public boolean m23358a(SchemeData schemeData) {
            return m23359a() && !schemeData.m23359a() && m23357a(schemeData.f13743f);
        }

        /* renamed from: a */
        public boolean m23359a() {
            return this.f13740c != null;
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return C2493ab.m20370a((Object) this.f13738a, (Object) schemeData.f13738a) && C2493ab.m20370a((Object) this.f13739b, (Object) schemeData.f13739b) && C2493ab.m20370a(this.f13743f, schemeData.f13743f) && Arrays.equals(this.f13740c, schemeData.f13740c);
        }

        public int hashCode() {
            if (this.f13742e == 0) {
                int hashCode = this.f13743f.hashCode() * 31;
                String str = this.f13738a;
                this.f13742e = ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f13739b.hashCode()) * 31) + Arrays.hashCode(this.f13740c);
            }
            return this.f13742e;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f13743f.getMostSignificantBits());
            parcel.writeLong(this.f13743f.getLeastSignificantBits());
            parcel.writeString(this.f13738a);
            parcel.writeString(this.f13739b);
            parcel.writeByteArray(this.f13740c);
            parcel.writeByte(this.f13741d ? (byte) 1 : (byte) 0);
        }
    }
}
