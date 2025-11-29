package com.google.android.exoplayer2.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.b0;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class EventMessage implements Metadata.Entry {
    public static final Parcelable.Creator<EventMessage> CREATOR = new a();
    public final String o0;
    public final String p0;
    public final long q0;
    public final long r0;
    public final long s0;
    public final byte[] t0;
    private int u0;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<EventMessage> {
        a() {
        }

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
    }

    public EventMessage(String str, String str2, long j, long j2, byte[] bArr, long j3) {
        this.o0 = str;
        this.p0 = str2;
        this.q0 = j;
        this.s0 = j2;
        this.t0 = bArr;
        this.r0 = j3;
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
        return this.r0 == eventMessage.r0 && this.q0 == eventMessage.q0 && this.s0 == eventMessage.s0 && b0.a((Object) this.o0, (Object) eventMessage.o0) && b0.a((Object) this.p0, (Object) eventMessage.p0) && Arrays.equals(this.t0, eventMessage.t0);
    }

    public int hashCode() {
        if (this.u0 == 0) {
            String str = this.o0;
            int i = 0;
            int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.p0;
            if (str2 != null) {
                i = str2.hashCode();
            }
            long j = this.r0;
            long j2 = this.q0;
            long j3 = this.s0;
            this.u0 = ((((((((hashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + Arrays.hashCode(this.t0);
        }
        return this.u0;
    }

    public String toString() {
        return "EMSG: scheme=" + this.o0 + ", id=" + this.s0 + ", value=" + this.p0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0);
        parcel.writeString(this.p0);
        parcel.writeLong(this.r0);
        parcel.writeLong(this.q0);
        parcel.writeLong(this.s0);
        parcel.writeByteArray(this.t0);
    }

    EventMessage(Parcel parcel) {
        this.o0 = parcel.readString();
        this.p0 = parcel.readString();
        this.r0 = parcel.readLong();
        this.q0 = parcel.readLong();
        this.s0 = parcel.readLong();
        this.t0 = parcel.createByteArray();
    }
}
