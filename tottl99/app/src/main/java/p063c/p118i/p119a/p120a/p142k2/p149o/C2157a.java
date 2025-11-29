package p063c.p118i.p119a.p120a.p142k2.p149o;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.o.a */
/* loaded from: classes.dex */
public final class C2157a extends AbstractC2159b {
    public static final Parcelable.Creator<C2157a> CREATOR = new C2158a();

    /* renamed from: a */
    public final long f9311a;

    /* renamed from: b */
    public final long f9312b;

    /* renamed from: c */
    public final byte[] f9313c;

    /* renamed from: c.i.a.a.k2.o.a$a */
    /* loaded from: classes.dex */
    class C2158a implements Parcelable.Creator<C2157a> {
        C2158a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2157a createFromParcel(Parcel parcel) {
            return new C2157a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2157a[] newArray(int i) {
            return new C2157a[i];
        }
    }

    private C2157a(long j, byte[] bArr, long j2) {
        this.f9311a = j2;
        this.f9312b = j;
        this.f9313c = bArr;
    }

    private C2157a(Parcel parcel) {
        this.f9311a = parcel.readLong();
        this.f9312b = parcel.readLong();
        this.f9313c = (byte[]) C2458p0.m11962i(parcel.createByteArray());
    }

    /* synthetic */ C2157a(Parcel parcel, C2158a c2158a) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static C2157a m10331l(C2419b0 c2419b0, int i, long j) {
        long mo8855F = c2419b0.mo8855F();
        int i2 = i - 4;
        byte[] bArr = new byte[i2];
        c2419b0.mo8876j(bArr, 0, i2);
        return new C2157a(mo8855F, bArr, j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f9311a);
        parcel.writeLong(this.f9312b);
        parcel.writeByteArray(this.f9313c);
    }
}
