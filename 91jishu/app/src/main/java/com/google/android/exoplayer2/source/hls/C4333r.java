package com.google.android.exoplayer2.source.hls;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.C2113b;

/* renamed from: com.google.android.exoplayer2.source.hls.r */
/* loaded from: classes.dex */
public final class C4333r implements C2110a.AbstractC2112b {
    public static final Parcelable.Creator<C4333r> CREATOR = new C4334a();

    /* renamed from: a */
    public final String f16331a;

    /* renamed from: b */
    public final String f16332b;

    /* renamed from: c */
    public final List<C4335b> f16333c;

    /* renamed from: com.google.android.exoplayer2.source.hls.r$a */
    /* loaded from: classes.dex */
    class C4334a implements Parcelable.Creator<C4333r> {
        C4334a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C4333r createFromParcel(Parcel parcel) {
            return new C4333r(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C4333r[] newArray(int i) {
            return new C4333r[i];
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.r$b */
    /* loaded from: classes.dex */
    public static final class C4335b implements Parcelable {
        public static final Parcelable.Creator<C4335b> CREATOR = new C4336a();

        /* renamed from: a */
        public final int f16334a;

        /* renamed from: b */
        public final int f16335b;

        /* renamed from: c */
        public final String f16336c;

        /* renamed from: d */
        public final String f16337d;

        /* renamed from: e */
        public final String f16338e;

        /* renamed from: f */
        public final String f16339f;

        /* renamed from: com.google.android.exoplayer2.source.hls.r$b$a */
        /* loaded from: classes.dex */
        class C4336a implements Parcelable.Creator<C4335b> {
            C4336a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4335b createFromParcel(Parcel parcel) {
                return new C4335b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C4335b[] newArray(int i) {
                return new C4335b[i];
            }
        }

        public C4335b(int i, int i2, String str, String str2, String str3, String str4) {
            this.f16334a = i;
            this.f16335b = i2;
            this.f16336c = str;
            this.f16337d = str2;
            this.f16338e = str3;
            this.f16339f = str4;
        }

        C4335b(Parcel parcel) {
            this.f16334a = parcel.readInt();
            this.f16335b = parcel.readInt();
            this.f16336c = parcel.readString();
            this.f16337d = parcel.readString();
            this.f16338e = parcel.readString();
            this.f16339f = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C4335b.class != obj.getClass()) {
                return false;
            }
            C4335b c4335b = (C4335b) obj;
            return this.f16334a == c4335b.f16334a && this.f16335b == c4335b.f16335b && TextUtils.equals(this.f16336c, c4335b.f16336c) && TextUtils.equals(this.f16337d, c4335b.f16337d) && TextUtils.equals(this.f16338e, c4335b.f16338e) && TextUtils.equals(this.f16339f, c4335b.f16339f);
        }

        public int hashCode() {
            int i = ((this.f16334a * 31) + this.f16335b) * 31;
            String str = this.f16336c;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f16337d;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f16338e;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f16339f;
            if (str4 != null) {
                i2 = str4.hashCode();
            }
            return hashCode3 + i2;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f16334a);
            parcel.writeInt(this.f16335b);
            parcel.writeString(this.f16336c);
            parcel.writeString(this.f16337d);
            parcel.writeString(this.f16338e);
            parcel.writeString(this.f16339f);
        }
    }

    C4333r(Parcel parcel) {
        this.f16331a = parcel.readString();
        this.f16332b = parcel.readString();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add((C4335b) parcel.readParcelable(C4335b.class.getClassLoader()));
        }
        this.f16333c = Collections.unmodifiableList(arrayList);
    }

    public C4333r(String str, String str2, List<C4335b> list) {
        this.f16331a = str;
        this.f16332b = str2;
        this.f16333c = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4333r.class != obj.getClass()) {
            return false;
        }
        C4333r c4333r = (C4333r) obj;
        return TextUtils.equals(this.f16331a, c4333r.f16331a) && TextUtils.equals(this.f16332b, c4333r.f16332b) && this.f16333c.equals(c4333r.f16333c);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: f */
    public /* synthetic */ C2521v0 mo11870f() {
        return C2113b.m18633b(this);
    }

    public int hashCode() {
        String str = this.f16331a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f16332b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return ((hashCode + i) * 31) + this.f16333c.hashCode();
    }

    public String toString() {
        String str;
        String str2 = this.f16331a;
        if (str2 != null) {
            String str3 = this.f16332b;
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
        parcel.writeString(this.f16331a);
        parcel.writeString(this.f16332b);
        int size = this.f16333c.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeParcelable(this.f16333c.get(i2), 0);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: z */
    public /* synthetic */ byte[] mo11869z() {
        return C2113b.m18634a(this);
    }
}
