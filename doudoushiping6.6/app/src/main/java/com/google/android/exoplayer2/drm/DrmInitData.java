package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes4.dex */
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
    @AbstractC0209ag

    /* renamed from: a */
    public final String f17878a;

    /* renamed from: b */
    public final int f17879b;

    /* renamed from: c */
    private final SchemeData[] f17880c;

    /* renamed from: d */
    private int f17881d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @AbstractC0209ag
    /* renamed from: a */
    public static DrmInitData m50728a(@AbstractC0209ag DrmInitData drmInitData, @AbstractC0209ag DrmInitData drmInitData2) {
        String str;
        SchemeData[] schemeDataArr;
        SchemeData[] schemeDataArr2;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str = drmInitData.f17878a;
            for (SchemeData schemeData : drmInitData.f17880c) {
                if (schemeData.m50722a()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f17878a;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f17880c) {
                if (schemeData2.m50722a() && !m50726a(arrayList, size, schemeData2.f17887f)) {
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

    public DrmInitData(@AbstractC0209ag String str, SchemeData... schemeDataArr) {
        this(str, true, schemeDataArr);
    }

    private DrmInitData(@AbstractC0209ag String str, boolean z, SchemeData... schemeDataArr) {
        this.f17878a = str;
        schemeDataArr = z ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        Arrays.sort(schemeDataArr, this);
        this.f17880c = schemeDataArr;
        this.f17879b = schemeDataArr.length;
    }

    DrmInitData(Parcel parcel) {
        this.f17878a = parcel.readString();
        this.f17880c = (SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR);
        this.f17879b = this.f17880c.length;
    }

    @Deprecated
    /* renamed from: a */
    public SchemeData m50725a(UUID uuid) {
        SchemeData[] schemeDataArr;
        for (SchemeData schemeData : this.f17880c) {
            if (schemeData.m50720a(uuid)) {
                return schemeData;
            }
        }
        return null;
    }

    /* renamed from: a */
    public SchemeData m50730a(int i) {
        return this.f17880c[i];
    }

    /* renamed from: a */
    public DrmInitData m50727a(@AbstractC0209ag String str) {
        return C6812ad.m47778a((Object) this.f17878a, (Object) str) ? this : new DrmInitData(str, false, this.f17880c);
    }

    public int hashCode() {
        if (this.f17881d == 0) {
            String str = this.f17878a;
            this.f17881d = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f17880c);
        }
        return this.f17881d;
    }

    @Override // java.util.Comparator
    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DrmInitData drmInitData = (DrmInitData) obj;
        return C6812ad.m47778a((Object) this.f17878a, (Object) drmInitData.f17878a) && Arrays.equals(this.f17880c, drmInitData.f17880c);
    }

    /* renamed from: a */
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        if (C6011c.f17756bh.equals(schemeData.f17887f)) {
            return C6011c.f17756bh.equals(schemeData2.f17887f) ? 0 : 1;
        }
        return schemeData.f17887f.compareTo(schemeData2.f17887f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f17878a);
        parcel.writeTypedArray(this.f17880c, 0);
    }

    /* renamed from: a */
    private static boolean m50726a(ArrayList<SchemeData> arrayList, int i, UUID uuid) {
        for (int i2 = 0; i2 < i; i2++) {
            if (arrayList.get(i2).f17887f.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    /* loaded from: classes4.dex */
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
        @AbstractC0209ag

        /* renamed from: a */
        public final String f17882a;

        /* renamed from: b */
        public final String f17883b;

        /* renamed from: c */
        public final byte[] f17884c;

        /* renamed from: d */
        public final boolean f17885d;

        /* renamed from: e */
        private int f17886e;

        /* renamed from: f */
        private final UUID f17887f;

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

        public SchemeData(UUID uuid, @AbstractC0209ag String str, String str2, byte[] bArr, boolean z) {
            this.f17887f = (UUID) C6808a.m47828a(uuid);
            this.f17882a = str;
            this.f17883b = (String) C6808a.m47828a(str2);
            this.f17884c = bArr;
            this.f17885d = z;
        }

        SchemeData(Parcel parcel) {
            this.f17887f = new UUID(parcel.readLong(), parcel.readLong());
            this.f17882a = parcel.readString();
            this.f17883b = parcel.readString();
            this.f17884c = parcel.createByteArray();
            this.f17885d = parcel.readByte() != 0;
        }

        /* renamed from: a */
        public boolean m50720a(UUID uuid) {
            return C6011c.f17756bh.equals(this.f17887f) || uuid.equals(this.f17887f);
        }

        /* renamed from: a */
        public boolean m50721a(SchemeData schemeData) {
            return m50722a() && !schemeData.m50722a() && m50720a(schemeData.f17887f);
        }

        /* renamed from: a */
        public boolean m50722a() {
            return this.f17884c != null;
        }

        public boolean equals(@AbstractC0209ag Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return C6812ad.m47778a((Object) this.f17882a, (Object) schemeData.f17882a) && C6812ad.m47778a((Object) this.f17883b, (Object) schemeData.f17883b) && C6812ad.m47778a(this.f17887f, schemeData.f17887f) && Arrays.equals(this.f17884c, schemeData.f17884c);
        }

        public int hashCode() {
            if (this.f17886e == 0) {
                int hashCode = this.f17887f.hashCode() * 31;
                String str = this.f17882a;
                this.f17886e = ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f17883b.hashCode()) * 31) + Arrays.hashCode(this.f17884c);
            }
            return this.f17886e;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f17887f.getMostSignificantBits());
            parcel.writeLong(this.f17887f.getLeastSignificantBits());
            parcel.writeString(this.f17882a);
            parcel.writeString(this.f17883b);
            parcel.writeByteArray(this.f17884c);
            parcel.writeByte(this.f17885d ? (byte) 1 : (byte) 0);
        }
    }
}
