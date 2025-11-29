package com.google.android.exoplayer2.source.hls;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.C2137b;

/* renamed from: com.google.android.exoplayer2.source.hls.r */
/* loaded from: classes.dex */
public final class C4406r implements C2134a.AbstractC2136b {
    public static final Parcelable.Creator<C4406r> CREATOR = new C4407a();

    /* renamed from: a */
    public final String f16504a;

    /* renamed from: b */
    public final String f16505b;

    /* renamed from: c */
    public final List<C4408b> f16506c;

    /* renamed from: com.google.android.exoplayer2.source.hls.r$a */
    /* loaded from: classes.dex */
    class C4407a implements Parcelable.Creator<C4406r> {
        C4407a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C4406r createFromParcel(Parcel parcel) {
            return new C4406r(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C4406r[] newArray(int i) {
            return new C4406r[i];
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.r$b */
    /* loaded from: classes.dex */
    public static final class C4408b implements Parcelable {
        public static final Parcelable.Creator<C4408b> CREATOR = new C4409a();

        /* renamed from: a */
        public final int f16507a;

        /* renamed from: b */
        public final int f16508b;

        /* renamed from: c */
        public final String f16509c;

        /* renamed from: d */
        public final String f16510d;

        /* renamed from: e */
        public final String f16511e;

        /* renamed from: f */
        public final String f16512f;

        /* renamed from: com.google.android.exoplayer2.source.hls.r$b$a */
        /* loaded from: classes.dex */
        class C4409a implements Parcelable.Creator<C4408b> {
            C4409a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4408b createFromParcel(Parcel parcel) {
                return new C4408b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C4408b[] newArray(int i) {
                return new C4408b[i];
            }
        }

        public C4408b(int i, int i2, String str, String str2, String str3, String str4) {
            this.f16507a = i;
            this.f16508b = i2;
            this.f16509c = str;
            this.f16510d = str2;
            this.f16511e = str3;
            this.f16512f = str4;
        }

        C4408b(Parcel parcel) {
            this.f16507a = parcel.readInt();
            this.f16508b = parcel.readInt();
            this.f16509c = parcel.readString();
            this.f16510d = parcel.readString();
            this.f16511e = parcel.readString();
            this.f16512f = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C4408b.class != obj.getClass()) {
                return false;
            }
            C4408b c4408b = (C4408b) obj;
            return this.f16507a == c4408b.f16507a && this.f16508b == c4408b.f16508b && TextUtils.equals(this.f16509c, c4408b.f16509c) && TextUtils.equals(this.f16510d, c4408b.f16510d) && TextUtils.equals(this.f16511e, c4408b.f16511e) && TextUtils.equals(this.f16512f, c4408b.f16512f);
        }

        public int hashCode() {
            int i = ((this.f16507a * 31) + this.f16508b) * 31;
            String str = this.f16509c;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f16510d;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f16511e;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f16512f;
            if (str4 != null) {
                i2 = str4.hashCode();
            }
            return hashCode3 + i2;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f16507a);
            parcel.writeInt(this.f16508b);
            parcel.writeString(this.f16509c);
            parcel.writeString(this.f16510d);
            parcel.writeString(this.f16511e);
            parcel.writeString(this.f16512f);
        }
    }

    C4406r(Parcel parcel) {
        this.f16504a = parcel.readString();
        this.f16505b = parcel.readString();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add((C4408b) parcel.readParcelable(C4408b.class.getClassLoader()));
        }
        this.f16506c = Collections.unmodifiableList(arrayList);
    }

    public C4406r(String str, String str2, List<C4408b> list) {
        this.f16504a = str;
        this.f16505b = str2;
        this.f16506c = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4406r.class != obj.getClass()) {
            return false;
        }
        C4406r c4406r = (C4406r) obj;
        return TextUtils.equals(this.f16504a, c4406r.f16504a) && TextUtils.equals(this.f16505b, c4406r.f16505b) && this.f16506c.equals(c4406r.f16506c);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: f */
    public /* synthetic */ C2545v0 mo12780f() {
        return C2137b.m19640b(this);
    }

    public int hashCode() {
        String str = this.f16504a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f16505b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return ((hashCode + i) * 31) + this.f16506c.hashCode();
    }

    public String toString() {
        String str;
        String str2 = this.f16504a;
        if (str2 != null) {
            String str3 = this.f16505b;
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
        parcel.writeString(this.f16504a);
        parcel.writeString(this.f16505b);
        int size = this.f16506c.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeParcelable(this.f16506c.get(i2), 0);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: z */
    public /* synthetic */ byte[] mo12779z() {
        return C2137b.m19641a(this);
    }
}
