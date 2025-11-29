package p063c.p120j.p121a.p122a.p144k2.p151o;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.o.a */
/* loaded from: classes.dex */
public final class C2199a extends AbstractC2201b {
    public static final Parcelable.Creator<C2199a> CREATOR = new C2200a();

    /* renamed from: a */
    public final long f9345a;

    /* renamed from: b */
    public final long f9346b;

    /* renamed from: c */
    public final byte[] f9347c;

    /* renamed from: c.j.a.a.k2.o.a$a */
    /* loaded from: classes.dex */
    class C2200a implements Parcelable.Creator<C2199a> {
        C2200a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2199a createFromParcel(Parcel parcel) {
            return new C2199a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2199a[] newArray(int i) {
            return new C2199a[i];
        }
    }

    private C2199a(long j, byte[] bArr, long j2) {
        this.f9345a = j2;
        this.f9346b = j;
        this.f9347c = bArr;
    }

    private C2199a(Parcel parcel) {
        this.f9345a = parcel.readLong();
        this.f9346b = parcel.readLong();
        this.f9347c = (byte[]) C2500p0.m18394i(parcel.createByteArray());
    }

    /* synthetic */ C2199a(Parcel parcel, C2200a c2200a) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public static C2199a m19550n(C2461b0 c2461b0, int i, long j) {
        long m18626F = c2461b0.m18626F();
        int i2 = i - 4;
        byte[] bArr = new byte[i2];
        c2461b0.m18605j(bArr, 0, i2);
        return new C2199a(m18626F, bArr, j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f9345a);
        parcel.writeLong(this.f9346b);
        parcel.writeByteArray(this.f9347c);
    }
}
