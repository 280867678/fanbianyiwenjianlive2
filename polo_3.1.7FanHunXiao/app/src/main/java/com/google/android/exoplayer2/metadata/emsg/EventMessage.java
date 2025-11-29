package com.google.android.exoplayer2.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* loaded from: classes.dex */
public final class EventMessage implements Metadata.Entry {
    public static final Parcelable.Creator<EventMessage> CREATOR = new C1452a();

    /* renamed from: b */
    public final String f3422b;

    /* renamed from: c */
    public final String f3423c;

    /* renamed from: d */
    public final long f3424d;

    /* renamed from: e */
    public final long f3425e;

    /* renamed from: f */
    public final long f3426f;

    /* renamed from: g */
    public final byte[] f3427g;

    /* renamed from: h */
    public int f3428h;

    /* renamed from: com.google.android.exoplayer2.metadata.emsg.EventMessage$a */
    /* loaded from: classes.dex */
    public static class C1452a implements Parcelable.Creator<EventMessage> {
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
        this.f3422b = str;
        this.f3423c = str2;
        this.f3424d = j;
        this.f3426f = j2;
        this.f3427g = bArr;
        this.f3425e = j3;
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
        return this.f3425e == eventMessage.f3425e && this.f3424d == eventMessage.f3424d && this.f3426f == eventMessage.f3426f && C4643i0.m6264a((Object) this.f3422b, (Object) eventMessage.f3422b) && C4643i0.m6264a((Object) this.f3423c, (Object) eventMessage.f3423c) && Arrays.equals(this.f3427g, eventMessage.f3427g);
    }

    public int hashCode() {
        if (this.f3428h == 0) {
            String str = this.f3422b;
            int i = 0;
            int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f3423c;
            if (str2 != null) {
                i = str2.hashCode();
            }
            long j = this.f3425e;
            long j2 = this.f3424d;
            long j3 = this.f3426f;
            this.f3428h = ((((((((hashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + Arrays.hashCode(this.f3427g);
        }
        return this.f3428h;
    }

    public String toString() {
        return "EMSG: scheme=" + this.f3422b + ", id=" + this.f3426f + ", value=" + this.f3423c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3422b);
        parcel.writeString(this.f3423c);
        parcel.writeLong(this.f3425e);
        parcel.writeLong(this.f3424d);
        parcel.writeLong(this.f3426f);
        parcel.writeByteArray(this.f3427g);
    }

    public EventMessage(Parcel parcel) {
        String readString = parcel.readString();
        C4643i0.m6265a(readString);
        this.f3422b = readString;
        String readString2 = parcel.readString();
        C4643i0.m6265a(readString2);
        this.f3423c = readString2;
        this.f3425e = parcel.readLong();
        this.f3424d = parcel.readLong();
        this.f3426f = parcel.readLong();
        byte[] createByteArray = parcel.createByteArray();
        C4643i0.m6265a(createByteArray);
        this.f3427g = createByteArray;
    }
}
