package com.google.android.exoplayer2.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.C2855ab;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class EventMessage implements Metadata.Entry {
    public static final Parcelable.Creator<EventMessage> CREATOR = new Parcelable.Creator<EventMessage>() { // from class: com.google.android.exoplayer2.metadata.emsg.EventMessage.1
        /* renamed from: a */
        public EventMessage createFromParcel(Parcel parcel) {
            return new EventMessage(parcel);
        }

        /* renamed from: a */
        public EventMessage[] newArray(int i) {
            return new EventMessage[i];
        }
    };

    /* renamed from: a */
    public final String f17436a;

    /* renamed from: b */
    public final String f17437b;

    /* renamed from: c */
    public final long f17438c;

    /* renamed from: d */
    public final long f17439d;

    /* renamed from: e */
    public final long f17440e;

    /* renamed from: f */
    public final byte[] f17441f;

    /* renamed from: g */
    private int f17442g;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public EventMessage(String str, String str2, long j, long j2, byte[] bArr, long j3) {
        this.f17436a = str;
        this.f17437b = str2;
        this.f17438c = j;
        this.f17440e = j2;
        this.f17441f = bArr;
        this.f17439d = j3;
    }

    EventMessage(Parcel parcel) {
        this.f17436a = parcel.readString();
        this.f17437b = parcel.readString();
        this.f17439d = parcel.readLong();
        this.f17438c = parcel.readLong();
        this.f17440e = parcel.readLong();
        this.f17441f = parcel.createByteArray();
    }

    public int hashCode() {
        if (this.f17442g == 0) {
            String str = this.f17436a;
            int i = 0;
            int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f17437b;
            if (str2 != null) {
                i = str2.hashCode();
            }
            long j = this.f17439d;
            long j2 = this.f17438c;
            long j3 = this.f17440e;
            this.f17442g = ((((((((hashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + Arrays.hashCode(this.f17441f);
        }
        return this.f17442g;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EventMessage eventMessage = (EventMessage) obj;
        return this.f17439d == eventMessage.f17439d && this.f17438c == eventMessage.f17438c && this.f17440e == eventMessage.f17440e && C2855ab.m22955a((Object) this.f17436a, (Object) eventMessage.f17436a) && C2855ab.m22955a((Object) this.f17437b, (Object) eventMessage.f17437b) && Arrays.equals(this.f17441f, eventMessage.f17441f);
    }

    public String toString() {
        return "EMSG: scheme=" + this.f17436a + ", id=" + this.f17440e + ", value=" + this.f17437b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f17436a);
        parcel.writeString(this.f17437b);
        parcel.writeLong(this.f17439d);
        parcel.writeLong(this.f17438c);
        parcel.writeLong(this.f17440e);
        parcel.writeByteArray(this.f17441f);
    }
}
