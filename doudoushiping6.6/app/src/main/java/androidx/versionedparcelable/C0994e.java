package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.RestrictTo;
import android.util.SparseIntArray;
import com.tomatolive.library.utils.ConstantUtils;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: androidx.versionedparcelable.e */
/* loaded from: classes2.dex */
class C0994e extends VersionedParcel {

    /* renamed from: a */
    private static final boolean f2773a = false;

    /* renamed from: b */
    private static final String f2774b = "VersionedParcelParcel";

    /* renamed from: c */
    private final SparseIntArray f2775c;

    /* renamed from: d */
    private final Parcel f2776d;

    /* renamed from: e */
    private final int f2777e;

    /* renamed from: f */
    private final int f2778f;

    /* renamed from: g */
    private final String f2779g;

    /* renamed from: h */
    private int f2780h;

    /* renamed from: i */
    private int f2781i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0994e(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "");
    }

    C0994e(Parcel parcel, int i, int i2, String str) {
        this.f2775c = new SparseIntArray();
        this.f2780h = -1;
        this.f2781i = 0;
        this.f2776d = parcel;
        this.f2777e = i;
        this.f2778f = i2;
        this.f2781i = this.f2777e;
        this.f2779g = str;
    }

    /* renamed from: d */
    private int m70433d(int i) {
        int readInt;
        do {
            int i2 = this.f2781i;
            if (i2 >= this.f2778f) {
                return -1;
            }
            this.f2776d.setDataPosition(i2);
            int readInt2 = this.f2776d.readInt();
            readInt = this.f2776d.readInt();
            this.f2781i += readInt2;
        } while (readInt != i);
        return this.f2776d.dataPosition();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public boolean mo70415b(int i) {
        int d = m70433d(i);
        if (d == -1) {
            return false;
        }
        this.f2776d.setDataPosition(d);
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    public void mo70413c(int i) {
        mo70416b();
        this.f2780h = i;
        this.f2775c.put(i, this.f2776d.dataPosition());
        mo70429a(0);
        mo70429a(i);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public void mo70416b() {
        int i = this.f2780h;
        if (i >= 0) {
            int i2 = this.f2775c.get(i);
            int dataPosition = this.f2776d.dataPosition();
            this.f2776d.setDataPosition(i2);
            this.f2776d.writeInt(dataPosition - i2);
            this.f2776d.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    protected VersionedParcel mo70414c() {
        Parcel parcel = this.f2776d;
        int dataPosition = parcel.dataPosition();
        int i = this.f2781i;
        if (i == this.f2777e) {
            i = this.f2778f;
        }
        return new C0994e(parcel, dataPosition, i, this.f2779g + ConstantUtils.PLACEHOLDER_STR_TWO);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70418a(byte[] bArr) {
        if (bArr != null) {
            this.f2776d.writeInt(bArr.length);
            this.f2776d.writeByteArray(bArr);
            return;
        }
        this.f2776d.writeInt(-1);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70417a(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            this.f2776d.writeInt(bArr.length);
            this.f2776d.writeByteArray(bArr, i, i2);
            return;
        }
        this.f2776d.writeInt(-1);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70429a(int i) {
        this.f2776d.writeInt(i);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70427a(long j) {
        this.f2776d.writeLong(j);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70430a(float f) {
        this.f2776d.writeFloat(f);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70431a(double d) {
        this.f2776d.writeDouble(d);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70421a(String str) {
        this.f2776d.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70425a(IBinder iBinder) {
        this.f2776d.writeStrongBinder(iBinder);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70423a(Parcelable parcelable) {
        this.f2776d.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70420a(boolean z) {
        this.f2776d.writeInt(z ? 1 : 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70424a(IInterface iInterface) {
        this.f2776d.writeStrongInterface(iInterface);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70426a(Bundle bundle) {
        this.f2776d.writeBundle(bundle);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: d */
    public int mo70412d() {
        return this.f2776d.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: e */
    public long mo70411e() {
        return this.f2776d.readLong();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: f */
    public float mo70410f() {
        return this.f2776d.readFloat();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: g */
    public double mo70409g() {
        return this.f2776d.readDouble();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: h */
    public String mo70408h() {
        return this.f2776d.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: i */
    public IBinder mo70407i() {
        return this.f2776d.readStrongBinder();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: j */
    public byte[] mo70406j() {
        int readInt = this.f2776d.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f2776d.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: k */
    public <T extends Parcelable> T mo70405k() {
        return (T) this.f2776d.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: l */
    public Bundle mo70404l() {
        return this.f2776d.readBundle(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: m */
    public boolean mo70403m() {
        return this.f2776d.readInt() != 0;
    }
}
