package com.google.android.exoplayer2.source.hls;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.C2095b;

/* renamed from: com.google.android.exoplayer2.source.hls.r */
/* loaded from: classes.dex */
public final class C4311r implements C2092a.AbstractC2094b {
    public static final Parcelable.Creator<C4311r> CREATOR = new C4312a();

    /* renamed from: a */
    public final String f16318a;

    /* renamed from: b */
    public final String f16319b;

    /* renamed from: c */
    public final List<C4313b> f16320c;

    /* renamed from: com.google.android.exoplayer2.source.hls.r$a */
    /* loaded from: classes.dex */
    class C4312a implements Parcelable.Creator<C4311r> {
        C4312a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C4311r createFromParcel(Parcel parcel) {
            return new C4311r(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C4311r[] newArray(int i) {
            return new C4311r[i];
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.r$b */
    /* loaded from: classes.dex */
    public static final class C4313b implements Parcelable {
        public static final Parcelable.Creator<C4313b> CREATOR = new C4314a();

        /* renamed from: a */
        public final int f16321a;

        /* renamed from: b */
        public final int f16322b;

        /* renamed from: c */
        public final String f16323c;

        /* renamed from: d */
        public final String f16324d;

        /* renamed from: e */
        public final String f16325e;

        /* renamed from: f */
        public final String f16326f;

        /* renamed from: com.google.android.exoplayer2.source.hls.r$b$a */
        /* loaded from: classes.dex */
        class C4314a implements Parcelable.Creator<C4313b> {
            C4314a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4313b createFromParcel(Parcel parcel) {
                return new C4313b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C4313b[] newArray(int i) {
                return new C4313b[i];
            }
        }

        public C4313b(int i, int i2, String str, String str2, String str3, String str4) {
            this.f16321a = i;
            this.f16322b = i2;
            this.f16323c = str;
            this.f16324d = str2;
            this.f16325e = str3;
            this.f16326f = str4;
        }

        C4313b(Parcel parcel) {
            this.f16321a = parcel.readInt();
            this.f16322b = parcel.readInt();
            this.f16323c = parcel.readString();
            this.f16324d = parcel.readString();
            this.f16325e = parcel.readString();
            this.f16326f = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C4313b.class != obj.getClass()) {
                return false;
            }
            C4313b c4313b = (C4313b) obj;
            return this.f16321a == c4313b.f16321a && this.f16322b == c4313b.f16322b && TextUtils.equals(this.f16323c, c4313b.f16323c) && TextUtils.equals(this.f16324d, c4313b.f16324d) && TextUtils.equals(this.f16325e, c4313b.f16325e) && TextUtils.equals(this.f16326f, c4313b.f16326f);
        }

        public int hashCode() {
            int i = ((this.f16321a * 31) + this.f16322b) * 31;
            String str = this.f16323c;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f16324d;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f16325e;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f16326f;
            if (str4 != null) {
                i2 = str4.hashCode();
            }
            return hashCode3 + i2;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f16321a);
            parcel.writeInt(this.f16322b);
            parcel.writeString(this.f16323c);
            parcel.writeString(this.f16324d);
            parcel.writeString(this.f16325e);
            parcel.writeString(this.f16326f);
        }
    }

    C4311r(Parcel parcel) {
        this.f16318a = parcel.readString();
        this.f16319b = parcel.readString();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add((C4313b) parcel.readParcelable(C4313b.class.getClassLoader()));
        }
        this.f16320c = Collections.unmodifiableList(arrayList);
    }

    public C4311r(String str, String str2, List<C4313b> list) {
        this.f16318a = str;
        this.f16319b = str2;
        this.f16320c = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4311r.class != obj.getClass()) {
            return false;
        }
        C4311r c4311r = (C4311r) obj;
        return TextUtils.equals(this.f16318a, c4311r.f16318a) && TextUtils.equals(this.f16319b, c4311r.f16319b) && this.f16320c.equals(c4311r.f16320c);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: f */
    public /* synthetic */ C2503v0 mo7981f() {
        return C2095b.m10204b(this);
    }

    public int hashCode() {
        String str = this.f16318a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f16319b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return ((hashCode + i) * 31) + this.f16320c.hashCode();
    }

    public String toString() {
        String str;
        String str2 = this.f16318a;
        if (str2 != null) {
            String str3 = this.f16319b;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 5 + String.valueOf(str3).length());
            sb.append(" [");
            sb.append(str2);
            sb.append(", ");
            sb.append(str3);
            sb.append("]");
            str = sb.toString();
        } else {
            str = "";
        }
        String valueOf = String.valueOf(str);
        return valueOf.length() != 0 ? "HlsTrackMetadataEntry".concat(valueOf) : new String("HlsTrackMetadataEntry");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f16318a);
        parcel.writeString(this.f16319b);
        int size = this.f16320c.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeParcelable(this.f16320c.get(i2), 0);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: z */
    public /* synthetic */ byte[] mo7982z() {
        return C2095b.m10203a(this);
    }
}
