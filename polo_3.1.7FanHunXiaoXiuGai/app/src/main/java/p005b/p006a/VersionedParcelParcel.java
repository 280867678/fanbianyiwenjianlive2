package p005b.p006a;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.RestrictTo;
import android.util.SparseIntArray;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: b.a.a */
/* loaded from: classes.dex */
public class VersionedParcelParcel extends VersionedParcel {

    /* renamed from: a */
    public final SparseIntArray f68a;

    /* renamed from: b */
    public final Parcel f69b;

    /* renamed from: c */
    public final int f70c;

    /* renamed from: d */
    public final int f71d;

    /* renamed from: e */
    public final String f72e;

    /* renamed from: f */
    public int f73f;

    /* renamed from: g */
    public int f74g;

    public VersionedParcelParcel(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "");
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public boolean mo21557a(int i) {
        int d = m21549d(i);
        if (d == -1) {
            return false;
        }
        this.f69b.setDataPosition(d);
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public void mo21552b(int i) {
        mo21558a();
        this.f73f = i;
        this.f68a.put(i, this.f69b.dataPosition());
        mo21551c(0);
        mo21551c(i);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    public void mo21551c(int i) {
        this.f69b.writeInt(i);
    }

    /* renamed from: d */
    public final int m21549d(int i) {
        int readInt;
        do {
            int i2 = this.f74g;
            if (i2 >= this.f71d) {
                return -1;
            }
            this.f69b.setDataPosition(i2);
            int readInt2 = this.f69b.readInt();
            readInt = this.f69b.readInt();
            this.f74g += readInt2;
        } while (readInt != i);
        return this.f69b.dataPosition();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: e */
    public int mo21548e() {
        return this.f69b.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: f */
    public <T extends Parcelable> T mo21547f() {
        return (T) this.f69b.readParcelable(VersionedParcelParcel.class.getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: g */
    public String mo21546g() {
        return this.f69b.readString();
    }

    public VersionedParcelParcel(Parcel parcel, int i, int i2, String str) {
        this.f68a = new SparseIntArray();
        this.f73f = -1;
        this.f74g = 0;
        this.f69b = parcel;
        this.f70c = i;
        this.f71d = i2;
        this.f74g = this.f70c;
        this.f72e = str;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo21558a() {
        int i = this.f73f;
        if (i >= 0) {
            int i2 = this.f68a.get(i);
            int dataPosition = this.f69b.dataPosition();
            this.f69b.setDataPosition(i2);
            this.f69b.writeInt(dataPosition - i2);
            this.f69b.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public VersionedParcel mo21553b() {
        Parcel parcel = this.f69b;
        int dataPosition = parcel.dataPosition();
        int i = this.f74g;
        if (i == this.f70c) {
            i = this.f71d;
        }
        return new VersionedParcelParcel(parcel, dataPosition, i, this.f72e + "  ");
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: d */
    public byte[] mo21550d() {
        int readInt = this.f69b.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f69b.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo21554a(byte[] bArr) {
        if (bArr != null) {
            this.f69b.writeInt(bArr.length);
            this.f69b.writeByteArray(bArr);
            return;
        }
        this.f69b.writeInt(-1);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo21555a(String str) {
        this.f69b.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo21556a(Parcelable parcelable) {
        this.f69b.writeParcelable(parcelable, 0);
    }
}
