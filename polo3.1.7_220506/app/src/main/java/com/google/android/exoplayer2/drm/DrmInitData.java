package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* loaded from: classes.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new C1444a();

    /* renamed from: b */
    public final SchemeData[] f3348b;

    /* renamed from: c */
    public int f3349c;
    @Nullable

    /* renamed from: d */
    public final String f3350d;

    /* renamed from: e */
    public final int f3351e;

    /* loaded from: classes.dex */
    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new C1443a();

        /* renamed from: b */
        public int f3352b;

        /* renamed from: c */
        public final UUID f3353c;
        @Nullable

        /* renamed from: d */
        public final String f3354d;

        /* renamed from: e */
        public final String f3355e;

        /* renamed from: f */
        public final byte[] f3356f;

        /* renamed from: g */
        public final boolean f3357g;

        /* renamed from: com.google.android.exoplayer2.drm.DrmInitData$SchemeData$a */
        /* loaded from: classes.dex */
        public static class C1443a implements Parcelable.Creator<SchemeData> {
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

        /* renamed from: a */
        public boolean m19181a(UUID uuid) {
            return C.f13360a.equals(this.f3353c) || uuid.equals(this.f3353c);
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
            return C4643i0.m6264a((Object) this.f3354d, (Object) schemeData.f3354d) && C4643i0.m6264a((Object) this.f3355e, (Object) schemeData.f3355e) && C4643i0.m6264a(this.f3353c, schemeData.f3353c) && Arrays.equals(this.f3356f, schemeData.f3356f);
        }

        public int hashCode() {
            if (this.f3352b == 0) {
                int hashCode = this.f3353c.hashCode() * 31;
                String str = this.f3354d;
                this.f3352b = ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f3355e.hashCode()) * 31) + Arrays.hashCode(this.f3356f);
            }
            return this.f3352b;
        }

        /* renamed from: n */
        public boolean m19178n() {
            return this.f3356f != null;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f3353c.getMostSignificantBits());
            parcel.writeLong(this.f3353c.getLeastSignificantBits());
            parcel.writeString(this.f3354d);
            parcel.writeString(this.f3355e);
            parcel.writeByteArray(this.f3356f);
            parcel.writeByte(this.f3357g ? (byte) 1 : (byte) 0);
        }

        public SchemeData(UUID uuid, String str, byte[] bArr, boolean z) {
            this(uuid, null, str, bArr, z);
        }

        /* renamed from: a */
        public boolean m19182a(SchemeData schemeData) {
            return m19178n() && !schemeData.m19178n() && m19181a(schemeData.f3353c);
        }

        public SchemeData(UUID uuid, @Nullable String str, String str2, byte[] bArr, boolean z) {
            Assertions.m6345a(uuid);
            this.f3353c = uuid;
            this.f3354d = str;
            Assertions.m6345a(str2);
            this.f3355e = str2;
            this.f3356f = bArr;
            this.f3357g = z;
        }

        /* renamed from: a */
        public SchemeData m19180a(@Nullable byte[] bArr) {
            return new SchemeData(this.f3353c, this.f3354d, this.f3355e, bArr, this.f3357g);
        }

        public SchemeData(Parcel parcel) {
            this.f3353c = new UUID(parcel.readLong(), parcel.readLong());
            this.f3354d = parcel.readString();
            this.f3355e = parcel.readString();
            this.f3356f = parcel.createByteArray();
            this.f3357g = parcel.readByte() != 0;
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.DrmInitData$a */
    /* loaded from: classes.dex */
    public static class C1444a implements Parcelable.Creator<DrmInitData> {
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
    /* renamed from: a */
    public static DrmInitData m19185a(@Nullable DrmInitData drmInitData, @Nullable DrmInitData drmInitData2) {
        String str;
        SchemeData[] schemeDataArr;
        SchemeData[] schemeDataArr2;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str = drmInitData.f3350d;
            for (SchemeData schemeData : drmInitData.f3348b) {
                if (schemeData.m19178n()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f3350d;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f3348b) {
                if (schemeData2.m19178n() && !m19183a(arrayList, size, schemeData2.f3353c)) {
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
        return C4643i0.m6264a((Object) this.f3350d, (Object) drmInitData.f3350d) && Arrays.equals(this.f3348b, drmInitData.f3348b);
    }

    public int hashCode() {
        if (this.f3349c == 0) {
            String str = this.f3350d;
            this.f3349c = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f3348b);
        }
        return this.f3349c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3350d);
        parcel.writeTypedArray(this.f3348b, 0);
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

    public DrmInitData(@Nullable String str, boolean z, SchemeData... schemeDataArr) {
        this.f3350d = str;
        schemeDataArr = z ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        Arrays.sort(schemeDataArr, this);
        this.f3348b = schemeDataArr;
        this.f3351e = schemeDataArr.length;
    }

    public DrmInitData(Parcel parcel) {
        this.f3350d = parcel.readString();
        this.f3348b = (SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR);
        this.f3351e = this.f3348b.length;
    }

    /* renamed from: a */
    public SchemeData m19187a(int i) {
        return this.f3348b[i];
    }

    /* renamed from: a */
    public DrmInitData m19184a(@Nullable String str) {
        return C4643i0.m6264a((Object) this.f3350d, (Object) str) ? this : new DrmInitData(str, false, this.f3348b);
    }

    /* renamed from: a */
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        if (C.f13360a.equals(schemeData.f3353c)) {
            return C.f13360a.equals(schemeData2.f3353c) ? 0 : 1;
        }
        return schemeData.f3353c.compareTo(schemeData2.f3353c);
    }

    /* renamed from: a */
    public static boolean m19183a(ArrayList<SchemeData> arrayList, int i, UUID uuid) {
        for (int i2 = 0; i2 < i; i2++) {
            if (arrayList.get(i2).f3353c.equals(uuid)) {
                return true;
            }
        }
        return false;
    }
}
