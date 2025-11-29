package com.google.android.exoplayer2.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class EventMessage implements Metadata.Entry {

    /* renamed from: c */
    public final String f16214c;

    /* renamed from: d */
    public final String f16215d;

    /* renamed from: e */
    public final long f16216e;

    /* renamed from: f */
    public final long f16217f;

    /* renamed from: g */
    public final byte[] f16218g;

    /* renamed from: h */
    public int f16219h;

    /* renamed from: a */
    public static final Format f16212a = new Format.Builder().m30504f("application/id3").m30531a();

    /* renamed from: b */
    public static final Format f16213b = new Format.Builder().m30504f("application/x-scte35").m30531a();
    public static final Parcelable.Creator<EventMessage> CREATOR = new Parcelable.Creator<EventMessage>() { // from class: com.google.android.exoplayer2.metadata.emsg.EventMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EventMessage createFromParcel(Parcel parcel) {
            return new EventMessage(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EventMessage[] newArray(int i) {
            return new EventMessage[i];
        }
    };

    public EventMessage(String str, String str2, long j, long j2, byte[] bArr) {
        this.f16214c = str;
        this.f16215d = str2;
        this.f16216e = j;
        this.f16217f = j2;
        this.f16218g = bArr;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* renamed from: a */
    public /* synthetic */ void mo27481a(MediaMetadata.Builder builder) {
        p013c.p017b.p018a.p019a.p035g.Metadata.m35955a(this, builder);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    /* renamed from: c */
    public Format mo27480c() {
        char c;
        String str = this.f16214c;
        int hashCode = str.hashCode();
        if (hashCode == -1468477611) {
            if (str.equals("urn:scte:scte35:2014:bin")) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != -795945609) {
            if (hashCode == 1303648457 && str.equals("https://developer.apple.com/streaming/emsg-id3")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals("https://aomedia.org/emsg/ID3")) {
                c = 0;
            }
            c = 65535;
        }
        if (c == 0 || c == 1) {
            return f16212a;
        }
        if (c != 2) {
            return null;
        }
        return f16213b;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    /* renamed from: d */
    public byte[] mo27479d() {
        if (mo27480c() != null) {
            return this.f16218g;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || EventMessage.class != obj.getClass()) {
            return false;
        }
        EventMessage eventMessage = (EventMessage) obj;
        return this.f16216e == eventMessage.f16216e && this.f16217f == eventMessage.f16217f && Util.m25334a((Object) this.f16214c, (Object) eventMessage.f16214c) && Util.m25334a((Object) this.f16215d, (Object) eventMessage.f16215d) && Arrays.equals(this.f16218g, eventMessage.f16218g);
    }

    public int hashCode() {
        if (this.f16219h == 0) {
            String str = this.f16214c;
            int i = 0;
            int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f16215d;
            if (str2 != null) {
                i = str2.hashCode();
            }
            long j = this.f16216e;
            long j2 = this.f16217f;
            this.f16219h = ((((((hashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Arrays.hashCode(this.f16218g);
        }
        return this.f16219h;
    }

    public String toString() {
        String str = this.f16214c;
        long j = this.f16217f;
        long j2 = this.f16216e;
        String str2 = this.f16215d;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 79 + String.valueOf(str2).length());
        sb.append("EMSG: scheme=");
        sb.append(str);
        sb.append(", id=");
        sb.append(j);
        sb.append(", durationMs=");
        sb.append(j2);
        sb.append(", value=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f16214c);
        parcel.writeString(this.f16215d);
        parcel.writeLong(this.f16216e);
        parcel.writeLong(this.f16217f);
        parcel.writeByteArray(this.f16218g);
    }

    public EventMessage(Parcel parcel) {
        String readString = parcel.readString();
        Util.m25335a(readString);
        this.f16214c = readString;
        String readString2 = parcel.readString();
        Util.m25335a(readString2);
        this.f16215d = readString2;
        this.f16216e = parcel.readLong();
        this.f16217f = parcel.readLong();
        byte[] createByteArray = parcel.createByteArray();
        Util.m25335a(createByteArray);
        this.f16218g = createByteArray;
    }
}
