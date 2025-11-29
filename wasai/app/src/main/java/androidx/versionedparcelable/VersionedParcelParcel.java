package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;

/* renamed from: androidx.versionedparcelable.b */
/* loaded from: classes.dex */
class VersionedParcelParcel extends VersionedParcel {

    /* renamed from: a */
    private final SparseIntArray f4354a;

    /* renamed from: b */
    private final Parcel f4355b;

    /* renamed from: c */
    private final int f4356c;

    /* renamed from: d */
    private final int f4357d;

    /* renamed from: e */
    private final String f4358e;

    /* renamed from: f */
    private int f4359f;

    /* renamed from: g */
    private int f4360g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public VersionedParcelParcel(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "");
    }

    VersionedParcelParcel(Parcel parcel, int i, int i2, String str) {
        this.f4354a = new SparseIntArray();
        this.f4359f = -1;
        this.f4360g = 0;
        this.f4355b = parcel;
        this.f4356c = i;
        this.f4357d = i2;
        this.f4360g = this.f4356c;
        this.f4358e = str;
    }

    /* renamed from: d */
    private int m21658d(int i) {
        int readInt;
        do {
            int i2 = this.f4360g;
            if (i2 >= this.f4357d) {
                return -1;
            }
            this.f4355b.setDataPosition(i2);
            int readInt2 = this.f4355b.readInt();
            readInt = this.f4355b.readInt();
            this.f4360g += readInt2;
        } while (readInt != i);
        return this.f4355b.dataPosition();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public boolean mo21662b(int i) {
        int d = m21658d(i);
        if (d == -1) {
            return false;
        }
        this.f4355b.setDataPosition(d);
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    public void mo21660c(int i) {
        mo21663b();
        this.f4359f = i;
        this.f4354a.put(i, this.f4355b.dataPosition());
        mo21667a(0);
        mo21667a(i);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public void mo21663b() {
        int i = this.f4359f;
        if (i >= 0) {
            int i2 = this.f4354a.get(i);
            int dataPosition = this.f4355b.dataPosition();
            this.f4355b.setDataPosition(i2);
            this.f4355b.writeInt(dataPosition - i2);
            this.f4355b.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    protected VersionedParcel mo21661c() {
        Parcel parcel = this.f4355b;
        int dataPosition = parcel.dataPosition();
        int i = this.f4360g;
        if (i == this.f4356c) {
            i = this.f4357d;
        }
        return new VersionedParcelParcel(parcel, dataPosition, i, this.f4358e + "  ");
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo21664a(byte[] bArr) {
        if (bArr != null) {
            this.f4355b.writeInt(bArr.length);
            this.f4355b.writeByteArray(bArr);
            return;
        }
        this.f4355b.writeInt(-1);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo21667a(int i) {
        this.f4355b.writeInt(i);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo21665a(String str) {
        this.f4355b.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo21666a(Parcelable parcelable) {
        this.f4355b.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: d */
    public int mo21659d() {
        return this.f4355b.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: e */
    public String mo21657e() {
        return this.f4355b.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: f */
    public byte[] mo21656f() {
        int readInt = this.f4355b.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f4355b.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: g */
    public <T extends Parcelable> T mo21655g() {
        return (T) this.f4355b.readParcelable(getClass().getClassLoader());
    }
}
