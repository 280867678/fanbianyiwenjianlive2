package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.annotation.RestrictTo;
import androidx.p013b.ArrayMap;
import java.lang.reflect.Method;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: androidx.versionedparcelable.c */
/* loaded from: classes.dex */
class VersionedParcelParcel extends VersionedParcel {

    /* renamed from: d */
    private static final boolean f7737d = false;

    /* renamed from: e */
    private static final String f7738e = "VersionedParcelParcel";

    /* renamed from: f */
    private final SparseIntArray f7739f;

    /* renamed from: g */
    private final Parcel f7740g;

    /* renamed from: h */
    private final int f7741h;

    /* renamed from: i */
    private final int f7742i;

    /* renamed from: j */
    private final String f7743j;

    /* renamed from: k */
    private int f7744k;

    /* renamed from: l */
    private int f7745l;

    /* renamed from: m */
    private int f7746m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public VersionedParcelParcel(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new ArrayMap(), new ArrayMap(), new ArrayMap());
    }

    private VersionedParcelParcel(Parcel parcel, int i, int i2, String str, ArrayMap<String, Method> aVar, ArrayMap<String, Method> aVar2, ArrayMap<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f7739f = new SparseIntArray();
        this.f7744k = -1;
        this.f7745l = 0;
        this.f7746m = -1;
        this.f7740g = parcel;
        this.f7741h = i;
        this.f7742i = i2;
        this.f7745l = this.f7741h;
        this.f7743j = str;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public boolean mo31181b(int i) {
        while (this.f7745l < this.f7742i) {
            int i2 = this.f7746m;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.f7740g.setDataPosition(this.f7745l);
            int readInt = this.f7740g.readInt();
            this.f7746m = this.f7740g.readInt();
            this.f7745l += readInt;
        }
        return this.f7746m == i;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    public void mo31179c(int i) {
        mo31182b();
        this.f7744k = i;
        this.f7739f.put(i, this.f7740g.dataPosition());
        mo31196a(0);
        mo31196a(i);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public void mo31182b() {
        int i = this.f7744k;
        if (i >= 0) {
            int i2 = this.f7739f.get(i);
            int dataPosition = this.f7740g.dataPosition();
            this.f7740g.setDataPosition(i2);
            this.f7740g.writeInt(dataPosition - i2);
            this.f7740g.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    protected VersionedParcel mo31180c() {
        Parcel parcel = this.f7740g;
        int dataPosition = parcel.dataPosition();
        int i = this.f7745l;
        if (i == this.f7741h) {
            i = this.f7742i;
        }
        return new VersionedParcelParcel(parcel, dataPosition, i, this.f7743j + "  ", this.f7732a, this.f7733b, this.f7734c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31184a(byte[] bArr) {
        if (bArr != null) {
            this.f7740g.writeInt(bArr.length);
            this.f7740g.writeByteArray(bArr);
            return;
        }
        this.f7740g.writeInt(-1);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31183a(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            this.f7740g.writeInt(bArr.length);
            this.f7740g.writeByteArray(bArr, i, i2);
            return;
        }
        this.f7740g.writeInt(-1);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31196a(int i) {
        this.f7740g.writeInt(i);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31194a(long j) {
        this.f7740g.writeLong(j);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31197a(float f) {
        this.f7740g.writeFloat(f);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31198a(double d) {
        this.f7740g.writeDouble(d);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31187a(String str) {
        this.f7740g.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31192a(IBinder iBinder) {
        this.f7740g.writeStrongBinder(iBinder);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31190a(Parcelable parcelable) {
        this.f7740g.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31186a(boolean z) {
        this.f7740g.writeInt(z ? 1 : 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31191a(IInterface iInterface) {
        this.f7740g.writeStrongInterface(iInterface);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31193a(Bundle bundle) {
        this.f7740g.writeBundle(bundle);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    protected void mo31189a(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f7740g, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: k */
    protected CharSequence mo31171k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f7740g);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: d */
    public int mo31178d() {
        return this.f7740g.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: e */
    public long mo31177e() {
        return this.f7740g.readLong();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: f */
    public float mo31176f() {
        return this.f7740g.readFloat();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: g */
    public double mo31175g() {
        return this.f7740g.readDouble();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: h */
    public String mo31174h() {
        return this.f7740g.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: i */
    public IBinder mo31173i() {
        return this.f7740g.readStrongBinder();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: j */
    public byte[] mo31172j() {
        int readInt = this.f7740g.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f7740g.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: l */
    public <T extends Parcelable> T mo31170l() {
        return (T) this.f7740g.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: m */
    public Bundle mo31169m() {
        return this.f7740g.readBundle(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: n */
    public boolean mo31168n() {
        return this.f7740g.readInt() != 0;
    }
}
