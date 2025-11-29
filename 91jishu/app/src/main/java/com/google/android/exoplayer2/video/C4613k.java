package com.google.android.exoplayer2.video;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.video.k */
/* loaded from: classes.dex */
public final class C4613k implements Parcelable {
    public static final Parcelable.Creator<C4613k> CREATOR = new C4614a();

    /* renamed from: a */
    public final int f17698a;

    /* renamed from: b */
    public final int f17699b;

    /* renamed from: c */
    public final int f17700c;

    /* renamed from: d */
    public final byte[] f17701d;

    /* renamed from: e */
    private int f17702e;

    /* renamed from: com.google.android.exoplayer2.video.k$a */
    /* loaded from: classes.dex */
    class C4614a implements Parcelable.Creator<C4613k> {
        C4614a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C4613k createFromParcel(Parcel parcel) {
            return new C4613k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C4613k[] newArray(int i) {
            return new C4613k[i];
        }
    }

    public C4613k(int i, int i2, int i3, byte[] bArr) {
        this.f17698a = i;
        this.f17699b = i2;
        this.f17700c = i3;
        this.f17701d = bArr;
    }

    C4613k(Parcel parcel) {
        this.f17698a = parcel.readInt();
        this.f17699b = parcel.readInt();
        this.f17700c = parcel.readInt();
        this.f17701d = C2476p0.m17442G0(parcel) ? parcel.createByteArray() : null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4613k.class != obj.getClass()) {
            return false;
        }
        C4613k c4613k = (C4613k) obj;
        return this.f17698a == c4613k.f17698a && this.f17699b == c4613k.f17699b && this.f17700c == c4613k.f17700c && Arrays.equals(this.f17701d, c4613k.f17701d);
    }

    public int hashCode() {
        if (this.f17702e == 0) {
            this.f17702e = ((((((527 + this.f17698a) * 31) + this.f17699b) * 31) + this.f17700c) * 31) + Arrays.hashCode(this.f17701d);
        }
        return this.f17702e;
    }

    public String toString() {
        int i = this.f17698a;
        int i2 = this.f17699b;
        int i3 = this.f17700c;
        boolean z = this.f17701d != null;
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
        parcel.writeInt(this.f17698a);
        parcel.writeInt(this.f17699b);
        parcel.writeInt(this.f17700c);
        C2476p0.m17404Z0(parcel, this.f17701d != null);
        byte[] bArr = this.f17701d;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }
}
