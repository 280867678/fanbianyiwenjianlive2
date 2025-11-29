package b.a;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.RestrictTo;
import android.util.SparseIntArray;
import androidx.versionedparcelable.VersionedParcel;

/* compiled from: VersionedParcelParcel.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class a extends VersionedParcel {

    /* renamed from: a  reason: collision with root package name */
    public final SparseIntArray f9a;

    /* renamed from: b  reason: collision with root package name */
    public final Parcel f10b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11c;

    /* renamed from: d  reason: collision with root package name */
    public final int f12d;

    /* renamed from: e  reason: collision with root package name */
    public final String f13e;

    /* renamed from: f  reason: collision with root package name */
    public int f14f;

    /* renamed from: g  reason: collision with root package name */
    public int f15g;

    public a(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "");
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean a(int i2) {
        int d2 = d(i2);
        if (d2 == -1) {
            return false;
        }
        this.f10b.setDataPosition(d2);
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void b(int i2) {
        a();
        this.f14f = i2;
        this.f9a.put(i2, this.f10b.dataPosition());
        c(0);
        c(i2);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void c(int i2) {
        this.f10b.writeInt(i2);
    }

    public final int d(int i2) {
        int readInt;
        do {
            int i3 = this.f15g;
            if (i3 >= this.f12d) {
                return -1;
            }
            this.f10b.setDataPosition(i3);
            int readInt2 = this.f10b.readInt();
            readInt = this.f10b.readInt();
            this.f15g += readInt2;
        } while (readInt != i2);
        return this.f10b.dataPosition();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public int e() {
        return this.f10b.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public <T extends Parcelable> T f() {
        return (T) this.f10b.readParcelable(a.class.getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public String g() {
        return this.f10b.readString();
    }

    public a(Parcel parcel, int i2, int i3, String str) {
        this.f9a = new SparseIntArray();
        this.f14f = -1;
        this.f15g = 0;
        this.f10b = parcel;
        this.f11c = i2;
        this.f12d = i3;
        this.f15g = this.f11c;
        this.f13e = str;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a() {
        int i2 = this.f14f;
        if (i2 >= 0) {
            int i3 = this.f9a.get(i2);
            int dataPosition = this.f10b.dataPosition();
            this.f10b.setDataPosition(i3);
            this.f10b.writeInt(dataPosition - i3);
            this.f10b.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public VersionedParcel b() {
        Parcel parcel = this.f10b;
        int dataPosition = parcel.dataPosition();
        int i2 = this.f15g;
        if (i2 == this.f11c) {
            i2 = this.f12d;
        }
        return new a(parcel, dataPosition, i2, this.f13e + "  ");
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public byte[] d() {
        int readInt = this.f10b.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f10b.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a(byte[] bArr) {
        if (bArr != null) {
            this.f10b.writeInt(bArr.length);
            this.f10b.writeByteArray(bArr);
            return;
        }
        this.f10b.writeInt(-1);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a(String str) {
        this.f10b.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a(Parcelable parcelable) {
        this.f10b.writeParcelable(parcelable, 0);
    }
}
