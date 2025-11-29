package com.google.android.exoplayer2.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.C2493ab;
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
    public final String f15410a;

    /* renamed from: b */
    public final String f15411b;

    /* renamed from: c */
    public final long f15412c;

    /* renamed from: d */
    public final long f15413d;

    /* renamed from: e */
    public final long f15414e;

    /* renamed from: f */
    public final byte[] f15415f;

    /* renamed from: g */
    private int f15416g;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public EventMessage(String str, String str2, long j, long j2, byte[] bArr, long j3) {
        this.f15410a = str;
        this.f15411b = str2;
        this.f15412c = j;
        this.f15414e = j2;
        this.f15415f = bArr;
        this.f15413d = j3;
    }

    EventMessage(Parcel parcel) {
        this.f15410a = parcel.readString();
        this.f15411b = parcel.readString();
        this.f15413d = parcel.readLong();
        this.f15412c = parcel.readLong();
        this.f15414e = parcel.readLong();
        this.f15415f = parcel.createByteArray();
    }

    public int hashCode() {
        if (this.f15416g == 0) {
            String str = this.f15410a;
            int i = 0;
            int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f15411b;
            if (str2 != null) {
                i = str2.hashCode();
            }
            long j = this.f15413d;
            long j2 = this.f15412c;
            long j3 = this.f15414e;
            this.f15416g = ((((((((hashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + Arrays.hashCode(this.f15415f);
        }
        return this.f15416g;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EventMessage eventMessage = (EventMessage) obj;
        return this.f15413d == eventMessage.f15413d && this.f15412c == eventMessage.f15412c && this.f15414e == eventMessage.f15414e && C2493ab.m20370a((Object) this.f15410a, (Object) eventMessage.f15410a) && C2493ab.m20370a((Object) this.f15411b, (Object) eventMessage.f15411b) && Arrays.equals(this.f15415f, eventMessage.f15415f);
    }

    public String toString() {
        return "EMSG: scheme=" + this.f15410a + ", id=" + this.f15414e + ", value=" + this.f15411b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f15410a);
        parcel.writeString(this.f15411b);
        parcel.writeLong(this.f15413d);
        parcel.writeLong(this.f15412c);
        parcel.writeLong(this.f15414e);
        parcel.writeByteArray(this.f15415f);
    }
}
