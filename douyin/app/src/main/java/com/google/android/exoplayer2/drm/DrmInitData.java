package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.b0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new a();
    private final SchemeData[] o0;
    private int p0;
    @Nullable
    public final String q0;
    public final int r0;

    /* loaded from: classes.dex */
    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new a();
        private int o0;
        private final UUID p0;
        @Nullable
        public final String q0;
        public final String r0;
        public final byte[] s0;
        public final boolean t0;

        /* loaded from: classes.dex */
        static class a implements Parcelable.Creator<SchemeData> {
            a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SchemeData createFromParcel(Parcel parcel) {
                return new SchemeData(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SchemeData[] newArray(int i) {
                return new SchemeData[i];
            }
        }

        public SchemeData(UUID uuid, String str, byte[] bArr) {
            this(uuid, str, bArr, false);
        }

        public boolean a(UUID uuid) {
            return C.h1.equals(this.p0) || uuid.equals(this.p0);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return b0.a((Object) this.q0, (Object) schemeData.q0) && b0.a((Object) this.r0, (Object) schemeData.r0) && b0.a(this.p0, schemeData.p0) && Arrays.equals(this.s0, schemeData.s0);
        }

        public int hashCode() {
            if (this.o0 == 0) {
                int hashCode = this.p0.hashCode() * 31;
                String str = this.q0;
                this.o0 = ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.r0.hashCode()) * 31) + Arrays.hashCode(this.s0);
            }
            return this.o0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.p0.getMostSignificantBits());
            parcel.writeLong(this.p0.getLeastSignificantBits());
            parcel.writeString(this.q0);
            parcel.writeString(this.r0);
            parcel.writeByteArray(this.s0);
            parcel.writeByte(this.t0 ? (byte) 1 : (byte) 0);
        }

        public SchemeData(UUID uuid, String str, byte[] bArr, boolean z) {
            this(uuid, null, str, bArr, z);
        }

        public boolean a(SchemeData schemeData) {
            return a() && !schemeData.a() && a(schemeData.p0);
        }

        public SchemeData(UUID uuid, @Nullable String str, String str2, byte[] bArr, boolean z) {
            this.p0 = (UUID) com.google.android.exoplayer2.util.a.a(uuid);
            this.q0 = str;
            this.r0 = (String) com.google.android.exoplayer2.util.a.a(str2);
            this.s0 = bArr;
            this.t0 = z;
        }

        public boolean a() {
            return this.s0 != null;
        }

        SchemeData(Parcel parcel) {
            this.p0 = new UUID(parcel.readLong(), parcel.readLong());
            this.q0 = parcel.readString();
            this.r0 = parcel.readString();
            this.s0 = parcel.createByteArray();
            this.t0 = parcel.readByte() != 0;
        }
    }

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<DrmInitData> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DrmInitData createFromParcel(Parcel parcel) {
            return new DrmInitData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DrmInitData[] newArray(int i) {
            return new DrmInitData[i];
        }
    }

    public DrmInitData(List<SchemeData> list) {
        this(null, false, (SchemeData[]) list.toArray(new SchemeData[list.size()]));
    }

    @Nullable
    public static DrmInitData a(@Nullable DrmInitData drmInitData, @Nullable DrmInitData drmInitData2) {
        String str;
        SchemeData[] schemeDataArr;
        SchemeData[] schemeDataArr2;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str = drmInitData.q0;
            for (SchemeData schemeData : drmInitData.o0) {
                if (schemeData.a()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.q0;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.o0) {
                if (schemeData2.a() && !a(arrayList, size, schemeData2.p0)) {
                    arrayList.add(schemeData2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new DrmInitData(str, arrayList);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DrmInitData.class != obj.getClass()) {
            return false;
        }
        DrmInitData drmInitData = (DrmInitData) obj;
        return b0.a((Object) this.q0, (Object) drmInitData.q0) && Arrays.equals(this.o0, drmInitData.o0);
    }

    public int hashCode() {
        if (this.p0 == 0) {
            String str = this.q0;
            this.p0 = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.o0);
        }
        return this.p0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.q0);
        parcel.writeTypedArray(this.o0, 0);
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
        this.q0 = str;
        schemeDataArr = z ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        Arrays.sort(schemeDataArr, this);
        this.o0 = schemeDataArr;
        this.r0 = schemeDataArr.length;
    }

    DrmInitData(Parcel parcel) {
        this.q0 = parcel.readString();
        this.o0 = (SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR);
        this.r0 = this.o0.length;
    }

    @Deprecated
    public SchemeData a(UUID uuid) {
        SchemeData[] schemeDataArr;
        for (SchemeData schemeData : this.o0) {
            if (schemeData.a(uuid)) {
                return schemeData;
            }
        }
        return null;
    }

    public SchemeData a(int i) {
        return this.o0[i];
    }

    public DrmInitData a(@Nullable String str) {
        return b0.a((Object) this.q0, (Object) str) ? this : new DrmInitData(str, false, this.o0);
    }

    /* renamed from: a */
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        if (C.h1.equals(schemeData.p0)) {
            return C.h1.equals(schemeData2.p0) ? 0 : 1;
        }
        return schemeData.p0.compareTo(schemeData2.p0);
    }

    private static boolean a(ArrayList<SchemeData> arrayList, int i, UUID uuid) {
        for (int i2 = 0; i2 < i; i2++) {
            if (arrayList.get(i2).p0.equals(uuid)) {
                return true;
            }
        }
        return false;
    }
}
