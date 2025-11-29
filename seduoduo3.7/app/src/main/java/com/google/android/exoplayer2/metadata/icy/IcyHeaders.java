package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class IcyHeaders implements Metadata.Entry {
    public static final Parcelable.Creator<IcyHeaders> CREATOR = new Parcelable.Creator<IcyHeaders>() { // from class: com.google.android.exoplayer2.metadata.icy.IcyHeaders.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IcyHeaders createFromParcel(Parcel parcel) {
            return new IcyHeaders(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IcyHeaders[] newArray(int i) {
            return new IcyHeaders[i];
        }
    };

    /* renamed from: a */
    public final int f16235a;
    @Nullable

    /* renamed from: b */
    public final String f16236b;
    @Nullable

    /* renamed from: c */
    public final String f16237c;
    @Nullable

    /* renamed from: d */
    public final String f16238d;

    /* renamed from: e */
    public final boolean f16239e;

    /* renamed from: f */
    public final int f16240f;

    public IcyHeaders(int i, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z, int i2) {
        Assertions.m25714a(i2 == -1 || i2 > 0);
        this.f16235a = i;
        this.f16236b = str;
        this.f16237c = str2;
        this.f16238d = str3;
        this.f16239e = z;
        this.f16240f = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010f  */
    @androidx.annotation.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.metadata.icy.IcyHeaders m28487a(java.util.Map<java.lang.String, java.util.List<java.lang.String>> r13) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.metadata.icy.IcyHeaders.m28487a(java.util.Map):com.google.android.exoplayer2.metadata.icy.IcyHeaders");
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* renamed from: a */
    public /* synthetic */ void mo27481a(MediaMetadata.Builder builder) {
        p013c.p017b.p018a.p019a.p035g.Metadata.m35955a(this, builder);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    /* renamed from: c */
    public /* synthetic */ Format mo27480c() {
        return p013c.p017b.p018a.p019a.p035g.Metadata.m35954b(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    /* renamed from: d */
    public /* synthetic */ byte[] mo27479d() {
        return p013c.p017b.p018a.p019a.p035g.Metadata.m35956a(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyHeaders.class != obj.getClass()) {
            return false;
        }
        IcyHeaders icyHeaders = (IcyHeaders) obj;
        return this.f16235a == icyHeaders.f16235a && Util.m25334a((Object) this.f16236b, (Object) icyHeaders.f16236b) && Util.m25334a((Object) this.f16237c, (Object) icyHeaders.f16237c) && Util.m25334a((Object) this.f16238d, (Object) icyHeaders.f16238d) && this.f16239e == icyHeaders.f16239e && this.f16240f == icyHeaders.f16240f;
    }

    public int hashCode() {
        int i = (527 + this.f16235a) * 31;
        String str = this.f16236b;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f16237c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f16238d;
        if (str3 != null) {
            i2 = str3.hashCode();
        }
        return ((((hashCode2 + i2) * 31) + (this.f16239e ? 1 : 0)) * 31) + this.f16240f;
    }

    public String toString() {
        String str = this.f16237c;
        String str2 = this.f16236b;
        int i = this.f16235a;
        int i2 = this.f16240f;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 80 + String.valueOf(str2).length());
        sb.append("IcyHeaders: name=\"");
        sb.append(str);
        sb.append("\", genre=\"");
        sb.append(str2);
        sb.append("\", bitrate=");
        sb.append(i);
        sb.append(", metadataInterval=");
        sb.append(i2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f16235a);
        parcel.writeString(this.f16236b);
        parcel.writeString(this.f16237c);
        parcel.writeString(this.f16238d);
        Util.m25344a(parcel, this.f16239e);
        parcel.writeInt(this.f16240f);
    }

    public IcyHeaders(Parcel parcel) {
        this.f16235a = parcel.readInt();
        this.f16236b = parcel.readString();
        this.f16237c = parcel.readString();
        this.f16238d = parcel.readString();
        this.f16239e = Util.m25345a(parcel);
        this.f16240f = parcel.readInt();
    }
}
