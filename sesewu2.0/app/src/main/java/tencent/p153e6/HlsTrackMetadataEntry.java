package tencent.p153e6;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tencent.p525q5.Metadata;
import tencent.p583s1.outline;

/* renamed from: tencent.e6.r */
/* loaded from: classes.dex */
public final class HlsTrackMetadataEntry implements Metadata.AbstractC4477b {
    public static final Parcelable.Creator<HlsTrackMetadataEntry> CREATOR = new C1722a();

    /* renamed from: a */
    public final String f8415a;

    /* renamed from: b */
    public final String f8416b;

    /* renamed from: c */
    public final List<C1723b> f8417c;

    /* compiled from: HlsTrackMetadataEntry.java */
    /* renamed from: tencent.e6.r$a */
    /* loaded from: classes.dex */
    public class C1722a implements Parcelable.Creator<HlsTrackMetadataEntry> {
        @Override // android.os.Parcelable.Creator
        public HlsTrackMetadataEntry createFromParcel(Parcel parcel) {
            return new HlsTrackMetadataEntry(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public HlsTrackMetadataEntry[] newArray(int i) {
            return new HlsTrackMetadataEntry[i];
        }
    }

    public HlsTrackMetadataEntry(String str, String str2, List<C1723b> list) {
        this.f8415a = str;
        this.f8416b = str2;
        this.f8417c = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || HlsTrackMetadataEntry.class != obj.getClass()) {
            return false;
        }
        HlsTrackMetadataEntry rVar = (HlsTrackMetadataEntry) obj;
        return TextUtils.equals(this.f8415a, rVar.f8415a) && TextUtils.equals(this.f8416b, rVar.f8416b) && this.f8417c.equals(rVar.f8417c);
    }

    public int hashCode() {
        String str = this.f8415a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f8416b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return this.f8417c.hashCode() + ((hashCode + i) * 31);
    }

    public String toString() {
        String str;
        String str2 = this.f8415a;
        if (str2 != null) {
            String str3 = this.f8416b;
            StringBuilder R = outline.m3648R(outline.m3657I(str3, outline.m3657I(str2, 5)), " [", str2, ", ", str3);
            R.append("]");
            str = R.toString();
        } else {
            str = "";
        }
        String valueOf = String.valueOf(str);
        return valueOf.length() != 0 ? "HlsTrackMetadataEntry".concat(valueOf) : new String("HlsTrackMetadataEntry");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f8415a);
        parcel.writeString(this.f8416b);
        int size = this.f8417c.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeParcelable(this.f8417c.get(i2), 0);
        }
    }

    public HlsTrackMetadataEntry(Parcel parcel) {
        this.f8415a = parcel.readString();
        this.f8416b = parcel.readString();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add((C1723b) parcel.readParcelable(C1723b.class.getClassLoader()));
        }
        this.f8417c = Collections.unmodifiableList(arrayList);
    }

    /* compiled from: HlsTrackMetadataEntry.java */
    /* renamed from: tencent.e6.r$b */
    /* loaded from: classes.dex */
    public static final class C1723b implements Parcelable {
        public static final Parcelable.Creator<C1723b> CREATOR = new C1724a();

        /* renamed from: a */
        public final int f8418a;

        /* renamed from: b */
        public final int f8419b;

        /* renamed from: c */
        public final String f8420c;

        /* renamed from: d */
        public final String f8421d;

        /* renamed from: e */
        public final String f8422e;

        /* renamed from: f */
        public final String f8423f;

        /* compiled from: HlsTrackMetadataEntry.java */
        /* renamed from: tencent.e6.r$b$a */
        /* loaded from: classes.dex */
        public class C1724a implements Parcelable.Creator<C1723b> {
            @Override // android.os.Parcelable.Creator
            public C1723b createFromParcel(Parcel parcel) {
                return new C1723b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C1723b[] newArray(int i) {
                return new C1723b[i];
            }
        }

        public C1723b(int i, int i2, String str, String str2, String str3, String str4) {
            this.f8418a = i;
            this.f8419b = i2;
            this.f8420c = str;
            this.f8421d = str2;
            this.f8422e = str3;
            this.f8423f = str4;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C1723b.class != obj.getClass()) {
                return false;
            }
            C1723b bVar = (C1723b) obj;
            return this.f8418a == bVar.f8418a && this.f8419b == bVar.f8419b && TextUtils.equals(this.f8420c, bVar.f8420c) && TextUtils.equals(this.f8421d, bVar.f8421d) && TextUtils.equals(this.f8422e, bVar.f8422e) && TextUtils.equals(this.f8423f, bVar.f8423f);
        }

        public int hashCode() {
            int i = ((this.f8418a * 31) + this.f8419b) * 31;
            String str = this.f8420c;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f8421d;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f8422e;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f8423f;
            if (str4 != null) {
                i2 = str4.hashCode();
            }
            return hashCode3 + i2;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f8418a);
            parcel.writeInt(this.f8419b);
            parcel.writeString(this.f8420c);
            parcel.writeString(this.f8421d);
            parcel.writeString(this.f8422e);
            parcel.writeString(this.f8423f);
        }

        public C1723b(Parcel parcel) {
            this.f8418a = parcel.readInt();
            this.f8419b = parcel.readInt();
            this.f8420c = parcel.readString();
            this.f8421d = parcel.readString();
            this.f8422e = parcel.readString();
            this.f8423f = parcel.readString();
        }
    }
}
