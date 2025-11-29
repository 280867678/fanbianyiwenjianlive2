package com.google.android.exoplayer2.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.Arrays;

/* loaded from: classes4.dex */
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
    public final String f19563a;

    /* renamed from: b */
    public final String f19564b;

    /* renamed from: c */
    public final long f19565c;

    /* renamed from: d */
    public final long f19566d;

    /* renamed from: e */
    public final long f19567e;

    /* renamed from: f */
    public final byte[] f19568f;

    /* renamed from: g */
    private int f19569g;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public EventMessage(String str, String str2, long j, long j2, byte[] bArr, long j3) {
        this.f19563a = str;
        this.f19564b = str2;
        this.f19565c = j;
        this.f19567e = j2;
        this.f19568f = bArr;
        this.f19566d = j3;
    }

    EventMessage(Parcel parcel) {
        this.f19563a = parcel.readString();
        this.f19564b = parcel.readString();
        this.f19566d = parcel.readLong();
        this.f19565c = parcel.readLong();
        this.f19567e = parcel.readLong();
        this.f19568f = parcel.createByteArray();
    }

    public int hashCode() {
        if (this.f19569g == 0) {
            String str = this.f19563a;
            int i = 0;
            int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f19564b;
            if (str2 != null) {
                i = str2.hashCode();
            }
            long j = this.f19566d;
            long j2 = this.f19565c;
            long j3 = this.f19567e;
            this.f19569g = ((((((((hashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + Arrays.hashCode(this.f19568f);
        }
        return this.f19569g;
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EventMessage eventMessage = (EventMessage) obj;
        return this.f19566d == eventMessage.f19566d && this.f19565c == eventMessage.f19565c && this.f19567e == eventMessage.f19567e && C6812ad.m47778a((Object) this.f19563a, (Object) eventMessage.f19563a) && C6812ad.m47778a((Object) this.f19564b, (Object) eventMessage.f19564b) && Arrays.equals(this.f19568f, eventMessage.f19568f);
    }

    public String toString() {
        return "EMSG: scheme=" + this.f19563a + ", id=" + this.f19567e + ", value=" + this.f19564b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f19563a);
        parcel.writeString(this.f19564b);
        parcel.writeLong(this.f19566d);
        parcel.writeLong(this.f19565c);
        parcel.writeLong(this.f19567e);
        parcel.writeByteArray(this.f19568f);
    }
}
