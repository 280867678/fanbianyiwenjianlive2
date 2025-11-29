package com.google.android.exoplayer2.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import e.j.a.a.w0.i0;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class EventMessage implements Metadata.Entry {
    public static final Parcelable.Creator<EventMessage> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    public final String f2435b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2436c;

    /* renamed from: d  reason: collision with root package name */
    public final long f2437d;

    /* renamed from: e  reason: collision with root package name */
    public final long f2438e;

    /* renamed from: f  reason: collision with root package name */
    public final long f2439f;

    /* renamed from: g  reason: collision with root package name */
    public final byte[] f2440g;

    /* renamed from: h  reason: collision with root package name */
    public int f2441h;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<EventMessage> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EventMessage createFromParcel(Parcel parcel) {
            return new EventMessage(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EventMessage[] newArray(int i2) {
            return new EventMessage[i2];
        }
    }

    public EventMessage(String str, String str2, long j, long j2, byte[] bArr, long j3) {
        this.f2435b = str;
        this.f2436c = str2;
        this.f2437d = j;
        this.f2439f = j2;
        this.f2440g = bArr;
        this.f2438e = j3;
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
        return this.f2438e == eventMessage.f2438e && this.f2437d == eventMessage.f2437d && this.f2439f == eventMessage.f2439f && i0.a((Object) this.f2435b, (Object) eventMessage.f2435b) && i0.a((Object) this.f2436c, (Object) eventMessage.f2436c) && Arrays.equals(this.f2440g, eventMessage.f2440g);
    }

    public int hashCode() {
        if (this.f2441h == 0) {
            String str = this.f2435b;
            int i2 = 0;
            int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f2436c;
            if (str2 != null) {
                i2 = str2.hashCode();
            }
            long j = this.f2438e;
            long j2 = this.f2437d;
            long j3 = this.f2439f;
            this.f2441h = ((((((((hashCode + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + Arrays.hashCode(this.f2440g);
        }
        return this.f2441h;
    }

    public String toString() {
        return "EMSG: scheme=" + this.f2435b + ", id=" + this.f2439f + ", value=" + this.f2436c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2435b);
        parcel.writeString(this.f2436c);
        parcel.writeLong(this.f2438e);
        parcel.writeLong(this.f2437d);
        parcel.writeLong(this.f2439f);
        parcel.writeByteArray(this.f2440g);
    }

    public EventMessage(Parcel parcel) {
        String readString = parcel.readString();
        i0.a(readString);
        this.f2435b = readString;
        String readString2 = parcel.readString();
        i0.a(readString2);
        this.f2436c = readString2;
        this.f2438e = parcel.readLong();
        this.f2437d = parcel.readLong();
        this.f2439f = parcel.readLong();
        byte[] createByteArray = parcel.createByteArray();
        i0.a(createByteArray);
        this.f2440g = createByteArray;
    }
}
