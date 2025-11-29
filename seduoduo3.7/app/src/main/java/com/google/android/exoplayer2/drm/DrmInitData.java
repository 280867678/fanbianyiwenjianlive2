package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new Parcelable.Creator<DrmInitData>() { // from class: com.google.android.exoplayer2.drm.DrmInitData.1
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
    };

    /* renamed from: a */
    public final SchemeData[] f14956a;

    /* renamed from: b */
    public int f14957b;
    @Nullable

    /* renamed from: c */
    public final String f14958c;

    /* renamed from: d */
    public final int f14959d;

    /* loaded from: classes.dex */
    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new Parcelable.Creator<SchemeData>() { // from class: com.google.android.exoplayer2.drm.DrmInitData.SchemeData.1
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
        };

        /* renamed from: a */
        public int f14960a;

        /* renamed from: b */
        public final UUID f14961b;
        @Nullable

        /* renamed from: c */
        public final String f14962c;

        /* renamed from: d */
        public final String f14963d;
        @Nullable

        /* renamed from: e */
        public final byte[] f14964e;

        public SchemeData(UUID uuid, String str, @Nullable byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        /* renamed from: a */
        public boolean m29485a(UUID uuid) {
            return C2980C.f13728a.equals(this.f14961b) || uuid.equals(this.f14961b);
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
            return Util.m25334a((Object) this.f14962c, (Object) schemeData.f14962c) && Util.m25334a((Object) this.f14963d, (Object) schemeData.f14963d) && Util.m25334a(this.f14961b, schemeData.f14961b) && Arrays.equals(this.f14964e, schemeData.f14964e);
        }

        public int hashCode() {
            if (this.f14960a == 0) {
                int hashCode = this.f14961b.hashCode() * 31;
                String str = this.f14962c;
                this.f14960a = ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f14963d.hashCode()) * 31) + Arrays.hashCode(this.f14964e);
            }
            return this.f14960a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f14961b.getMostSignificantBits());
            parcel.writeLong(this.f14961b.getLeastSignificantBits());
            parcel.writeString(this.f14962c);
            parcel.writeString(this.f14963d);
            parcel.writeByteArray(this.f14964e);
        }

        public SchemeData(UUID uuid, @Nullable String str, String str2, @Nullable byte[] bArr) {
            Assertions.m25717a(uuid);
            this.f14961b = uuid;
            this.f14962c = str;
            Assertions.m25717a(str2);
            this.f14963d = str2;
            this.f14964e = bArr;
        }

        /* renamed from: a */
        public boolean m29486a(SchemeData schemeData) {
            return m29487a() && !schemeData.m29487a() && m29485a(schemeData.f14961b);
        }

        /* renamed from: a */
        public boolean m29487a() {
            return this.f14964e != null;
        }

        /* renamed from: a */
        public SchemeData m29484a(@Nullable byte[] bArr) {
            return new SchemeData(this.f14961b, this.f14962c, this.f14963d, bArr);
        }

        public SchemeData(Parcel parcel) {
            this.f14961b = new UUID(parcel.readLong(), parcel.readLong());
            this.f14962c = parcel.readString();
            String readString = parcel.readString();
            Util.m25335a(readString);
            this.f14963d = readString;
            this.f14964e = parcel.createByteArray();
        }
    }

    public DrmInitData(List<SchemeData> list) {
        this(null, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    @Nullable
    /* renamed from: a */
    public static DrmInitData m29490a(@Nullable DrmInitData drmInitData, @Nullable DrmInitData drmInitData2) {
        String str;
        SchemeData[] schemeDataArr;
        SchemeData[] schemeDataArr2;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str = drmInitData.f14958c;
            for (SchemeData schemeData : drmInitData.f14956a) {
                if (schemeData.m29487a()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f14958c;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f14956a) {
                if (schemeData2.m29487a() && !m29488a(arrayList, size, schemeData2.f14961b)) {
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
        return Util.m25334a((Object) this.f14958c, (Object) drmInitData.f14958c) && Arrays.equals(this.f14956a, drmInitData.f14956a);
    }

    public int hashCode() {
        if (this.f14957b == 0) {
            String str = this.f14958c;
            this.f14957b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f14956a);
        }
        return this.f14957b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f14958c);
        parcel.writeTypedArray(this.f14956a, 0);
    }

    public DrmInitData(@Nullable String str, List<SchemeData> list) {
        this(str, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this((String) null, schemeDataArr);
    }

    public DrmInitData(@Nullable String str, SchemeData... schemeDataArr) {
        this(str, true, schemeDataArr);
    }

    public DrmInitData(@Nullable String str, boolean z, SchemeData... schemeDataArr) {
        this.f14958c = str;
        schemeDataArr = z ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        this.f14956a = schemeDataArr;
        this.f14959d = schemeDataArr.length;
        Arrays.sort(this.f14956a, this);
    }

    public DrmInitData(Parcel parcel) {
        this.f14958c = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR);
        Util.m25335a(schemeDataArr);
        this.f14956a = schemeDataArr;
        this.f14959d = this.f14956a.length;
    }

    /* renamed from: a */
    public SchemeData m29493a(int i) {
        return this.f14956a[i];
    }

    /* renamed from: a */
    public DrmInitData m29489a(@Nullable String str) {
        return Util.m25334a((Object) this.f14958c, (Object) str) ? this : new DrmInitData(str, false, this.f14956a);
    }

    /* renamed from: a */
    public DrmInitData m29491a(DrmInitData drmInitData) {
        String str;
        String str2 = this.f14958c;
        Assertions.m25710b(str2 == null || (str = drmInitData.f14958c) == null || TextUtils.equals(str2, str));
        String str3 = this.f14958c;
        if (str3 == null) {
            str3 = drmInitData.f14958c;
        }
        return new DrmInitData(str3, (SchemeData[]) Util.m25309a((Object[]) this.f14956a, (Object[]) drmInitData.f14956a));
    }

    /* renamed from: a */
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        if (C2980C.f13728a.equals(schemeData.f14961b)) {
            return C2980C.f13728a.equals(schemeData2.f14961b) ? 0 : 1;
        }
        return schemeData.f14961b.compareTo(schemeData2.f14961b);
    }

    /* renamed from: a */
    public static boolean m29488a(ArrayList<SchemeData> arrayList, int i, UUID uuid) {
        for (int i2 = 0; i2 < i; i2++) {
            if (arrayList.get(i2).f14961b.equals(uuid)) {
                return true;
            }
        }
        return false;
    }
}
