package p063c.p118i.p119a.p120a.p142k2.p149o;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.o.a */
/* loaded from: classes.dex */
public final class C2175a extends AbstractC2177b {
    public static final Parcelable.Creator<C2175a> CREATOR = new C2176a();

    /* renamed from: a */
    public final long f9317a;

    /* renamed from: b */
    public final long f9318b;

    /* renamed from: c */
    public final byte[] f9319c;

    /* renamed from: c.i.a.a.k2.o.a$a */
    /* loaded from: classes.dex */
    class C2176a implements Parcelable.Creator<C2175a> {
        C2176a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2175a createFromParcel(Parcel parcel) {
            return new C2175a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2175a[] newArray(int i) {
            return new C2175a[i];
        }
    }

    private C2175a(long j, byte[] bArr, long j2) {
        this.f9317a = j2;
        this.f9318b = j;
        this.f9319c = bArr;
    }

    private C2175a(Parcel parcel) {
        this.f9317a = parcel.readLong();
        this.f9318b = parcel.readLong();
        this.f9319c = (byte[]) C2476p0.m17387i(parcel.createByteArray());
    }

    /* synthetic */ C2175a(Parcel parcel, C2176a c2176a) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static C2175a m18543l(C2437b0 c2437b0, int i, long j) {
        long m17619F = c2437b0.m17619F();
        int i2 = i - 4;
        byte[] bArr = new byte[i2];
        c2437b0.m17598j(bArr, 0, i2);
        return new C2175a(m17619F, bArr, j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f9317a);
        parcel.writeLong(this.f9318b);
        parcel.writeByteArray(this.f9319c);
    }
}
