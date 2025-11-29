package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import e.j.a.a.d;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    public final SchemeData[] f2411b;

    /* renamed from: c  reason: collision with root package name */
    public int f2412c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final String f2413d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2414e;

    /* loaded from: classes.dex */
    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new a();

        /* renamed from: b  reason: collision with root package name */
        public int f2415b;

        /* renamed from: c  reason: collision with root package name */
        public final UUID f2416c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        public final String f2417d;

        /* renamed from: e  reason: collision with root package name */
        public final String f2418e;

        /* renamed from: f  reason: collision with root package name */
        public final byte[] f2419f;

        /* renamed from: g  reason: collision with root package name */
        public final boolean f2420g;

        /* loaded from: classes.dex */
        public static class a implements Parcelable.Creator<SchemeData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SchemeData createFromParcel(Parcel parcel) {
                return new SchemeData(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SchemeData[] newArray(int i2) {
                return new SchemeData[i2];
            }
        }

        public SchemeData(UUID uuid, String str, byte[] bArr) {
            this(uuid, str, bArr, false);
        }

        public boolean a(UUID uuid) {
            return d.f8878a.equals(this.f2416c) || uuid.equals(this.f2416c);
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
            return i0.a((Object) this.f2417d, (Object) schemeData.f2417d) && i0.a((Object) this.f2418e, (Object) schemeData.f2418e) && i0.a(this.f2416c, schemeData.f2416c) && Arrays.equals(this.f2419f, schemeData.f2419f);
        }

        public int hashCode() {
            if (this.f2415b == 0) {
                int hashCode = this.f2416c.hashCode() * 31;
                String str = this.f2417d;
                this.f2415b = ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f2418e.hashCode()) * 31) + Arrays.hashCode(this.f2419f);
            }
            return this.f2415b;
        }

        public boolean n() {
            return this.f2419f != null;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeLong(this.f2416c.getMostSignificantBits());
            parcel.writeLong(this.f2416c.getLeastSignificantBits());
            parcel.writeString(this.f2417d);
            parcel.writeString(this.f2418e);
            parcel.writeByteArray(this.f2419f);
            parcel.writeByte(this.f2420g ? (byte) 1 : (byte) 0);
        }

        public SchemeData(UUID uuid, String str, byte[] bArr, boolean z) {
            this(uuid, null, str, bArr, z);
        }

        public boolean a(SchemeData schemeData) {
            return n() && !schemeData.n() && a(schemeData.f2416c);
        }

        public SchemeData(UUID uuid, @Nullable String str, String str2, byte[] bArr, boolean z) {
            e.a(uuid);
            this.f2416c = uuid;
            this.f2417d = str;
            e.a(str2);
            this.f2418e = str2;
            this.f2419f = bArr;
            this.f2420g = z;
        }

        public SchemeData a(@Nullable byte[] bArr) {
            return new SchemeData(this.f2416c, this.f2417d, this.f2418e, bArr, this.f2420g);
        }

        public SchemeData(Parcel parcel) {
            this.f2416c = new UUID(parcel.readLong(), parcel.readLong());
            this.f2417d = parcel.readString();
            this.f2418e = parcel.readString();
            this.f2419f = parcel.createByteArray();
            this.f2420g = parcel.readByte() != 0;
        }
    }

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<DrmInitData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DrmInitData createFromParcel(Parcel parcel) {
            return new DrmInitData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DrmInitData[] newArray(int i2) {
            return new DrmInitData[i2];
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
            str = drmInitData.f2413d;
            for (SchemeData schemeData : drmInitData.f2411b) {
                if (schemeData.n()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f2413d;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f2411b) {
                if (schemeData2.n() && !a(arrayList, size, schemeData2.f2416c)) {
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
        return i0.a((Object) this.f2413d, (Object) drmInitData.f2413d) && Arrays.equals(this.f2411b, drmInitData.f2411b);
    }

    public int hashCode() {
        if (this.f2412c == 0) {
            String str = this.f2413d;
            this.f2412c = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f2411b);
        }
        return this.f2412c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2413d);
        parcel.writeTypedArray(this.f2411b, 0);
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
        this.f2413d = str;
        schemeDataArr = z ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        Arrays.sort(schemeDataArr, this);
        this.f2411b = schemeDataArr;
        this.f2414e = schemeDataArr.length;
    }

    public DrmInitData(Parcel parcel) {
        this.f2413d = parcel.readString();
        this.f2411b = (SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR);
        this.f2414e = this.f2411b.length;
    }

    public SchemeData a(int i2) {
        return this.f2411b[i2];
    }

    public DrmInitData a(@Nullable String str) {
        return i0.a((Object) this.f2413d, (Object) str) ? this : new DrmInitData(str, false, this.f2411b);
    }

    /* renamed from: a */
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        if (d.f8878a.equals(schemeData.f2416c)) {
            return d.f8878a.equals(schemeData2.f2416c) ? 0 : 1;
        }
        return schemeData.f2416c.compareTo(schemeData2.f2416c);
    }

    public static boolean a(ArrayList<SchemeData> arrayList, int i2, UUID uuid) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (arrayList.get(i3).f2416c.equals(uuid)) {
                return true;
            }
        }
        return false;
    }
}
