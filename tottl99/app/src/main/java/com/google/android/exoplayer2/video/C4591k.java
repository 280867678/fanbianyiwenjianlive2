package com.google.android.exoplayer2.video;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.video.k */
/* loaded from: classes.dex */
public final class C4591k implements Parcelable {
    public static final Parcelable.Creator<C4591k> CREATOR = new C4592a();

    /* renamed from: a */
    public final int f17685a;

    /* renamed from: b */
    public final int f17686b;

    /* renamed from: c */
    public final int f17687c;

    /* renamed from: d */
    public final byte[] f17688d;

    /* renamed from: e */
    private int f17689e;

    /* renamed from: com.google.android.exoplayer2.video.k$a */
    /* loaded from: classes.dex */
    class C4592a implements Parcelable.Creator<C4591k> {
        C4592a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C4591k createFromParcel(Parcel parcel) {
            return new C4591k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C4591k[] newArray(int i) {
            return new C4591k[i];
        }
    }

    public C4591k(int i, int i2, int i3, byte[] bArr) {
        this.f17685a = i;
        this.f17686b = i2;
        this.f17687c = i3;
        this.f17688d = bArr;
    }

    C4591k(Parcel parcel) {
        this.f17685a = parcel.readInt();
        this.f17686b = parcel.readInt();
        this.f17687c = parcel.readInt();
        this.f17688d = C2458p0.m11907G0(parcel) ? parcel.createByteArray() : null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4591k.class != obj.getClass()) {
            return false;
        }
        C4591k c4591k = (C4591k) obj;
        return this.f17685a == c4591k.f17685a && this.f17686b == c4591k.f17686b && this.f17687c == c4591k.f17687c && Arrays.equals(this.f17688d, c4591k.f17688d);
    }

    public int hashCode() {
        if (this.f17689e == 0) {
            this.f17689e = ((((((527 + this.f17685a) * 31) + this.f17686b) * 31) + this.f17687c) * 31) + Arrays.hashCode(this.f17688d);
        }
        return this.f17689e;
    }

    public String toString() {
        int i = this.f17685a;
        int i2 = this.f17686b;
        int i3 = this.f17687c;
        boolean z = this.f17688d != null;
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
        parcel.writeInt(this.f17685a);
        parcel.writeInt(this.f17686b);
        parcel.writeInt(this.f17687c);
        C2458p0.m11945Z0(parcel, this.f17688d != null);
        byte[] bArr = this.f17688d;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }
}
