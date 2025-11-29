package com.google.android.exoplayer2.video;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.video.k */
/* loaded from: classes.dex */
public final class C4686k implements Parcelable {
    public static final Parcelable.Creator<C4686k> CREATOR = new C4687a();

    /* renamed from: a */
    public final int f17871a;

    /* renamed from: b */
    public final int f17872b;

    /* renamed from: c */
    public final int f17873c;

    /* renamed from: d */
    public final byte[] f17874d;

    /* renamed from: e */
    private int f17875e;

    /* renamed from: com.google.android.exoplayer2.video.k$a */
    /* loaded from: classes.dex */
    class C4687a implements Parcelable.Creator<C4686k> {
        C4687a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C4686k createFromParcel(Parcel parcel) {
            return new C4686k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C4686k[] newArray(int i) {
            return new C4686k[i];
        }
    }

    public C4686k(int i, int i2, int i3, byte[] bArr) {
        this.f17871a = i;
        this.f17872b = i2;
        this.f17873c = i3;
        this.f17874d = bArr;
    }

    C4686k(Parcel parcel) {
        this.f17871a = parcel.readInt();
        this.f17872b = parcel.readInt();
        this.f17873c = parcel.readInt();
        this.f17874d = C2500p0.m18449G0(parcel) ? parcel.createByteArray() : null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4686k.class != obj.getClass()) {
            return false;
        }
        C4686k c4686k = (C4686k) obj;
        return this.f17871a == c4686k.f17871a && this.f17872b == c4686k.f17872b && this.f17873c == c4686k.f17873c && Arrays.equals(this.f17874d, c4686k.f17874d);
    }

    public int hashCode() {
        if (this.f17875e == 0) {
            this.f17875e = ((((((527 + this.f17871a) * 31) + this.f17872b) * 31) + this.f17873c) * 31) + Arrays.hashCode(this.f17874d);
        }
        return this.f17875e;
    }

    public String toString() {
        int i = this.f17871a;
        int i2 = this.f17872b;
        int i3 = this.f17873c;
        boolean z = this.f17874d != null;
        StringBuilder sb = new StringBuilder(55);
        sb.append("ColorInfo(");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(", ");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f17871a);
        parcel.writeInt(this.f17872b);
        parcel.writeInt(this.f17873c);
        C2500p0.m18411Z0(parcel, this.f17874d != null);
        byte[] bArr = this.f17874d;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }
}
