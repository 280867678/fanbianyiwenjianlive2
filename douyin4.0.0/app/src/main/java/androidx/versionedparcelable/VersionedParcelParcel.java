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
    private static final boolean f9123d = false;

    /* renamed from: e */
    private static final String f9124e = "VersionedParcelParcel";

    /* renamed from: f */
    private final SparseIntArray f9125f;

    /* renamed from: g */
    private final Parcel f9126g;

    /* renamed from: h */
    private final int f9127h;

    /* renamed from: i */
    private final int f9128i;

    /* renamed from: j */
    private final String f9129j;

    /* renamed from: k */
    private int f9130k;

    /* renamed from: l */
    private int f9131l;

    /* renamed from: m */
    private int f9132m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public VersionedParcelParcel(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new ArrayMap(), new ArrayMap(), new ArrayMap());
    }

    private VersionedParcelParcel(Parcel parcel, int i, int i2, String str, ArrayMap<String, Method> aVar, ArrayMap<String, Method> aVar2, ArrayMap<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f9125f = new SparseIntArray();
        this.f9130k = -1;
        this.f9131l = 0;
        this.f9132m = -1;
        this.f9126g = parcel;
        this.f9127h = i;
        this.f9128i = i2;
        this.f9131l = this.f9127h;
        this.f9129j = str;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public boolean mo35167b(int i) {
        while (this.f9131l < this.f9128i) {
            int i2 = this.f9132m;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.f9126g.setDataPosition(this.f9131l);
            int readInt = this.f9126g.readInt();
            this.f9132m = this.f9126g.readInt();
            this.f9131l += readInt;
        }
        return this.f9132m == i;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    public void mo35165c(int i) {
        mo35168b();
        this.f9130k = i;
        this.f9125f.put(i, this.f9126g.dataPosition());
        mo35182a(0);
        mo35182a(i);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public void mo35168b() {
        int i = this.f9130k;
        if (i >= 0) {
            int i2 = this.f9125f.get(i);
            int dataPosition = this.f9126g.dataPosition();
            this.f9126g.setDataPosition(i2);
            this.f9126g.writeInt(dataPosition - i2);
            this.f9126g.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    protected VersionedParcel mo35166c() {
        Parcel parcel = this.f9126g;
        int dataPosition = parcel.dataPosition();
        int i = this.f9131l;
        if (i == this.f9127h) {
            i = this.f9128i;
        }
        return new VersionedParcelParcel(parcel, dataPosition, i, this.f9129j + "  ", this.f9118a, this.f9119b, this.f9120c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35170a(byte[] bArr) {
        if (bArr != null) {
            this.f9126g.writeInt(bArr.length);
            this.f9126g.writeByteArray(bArr);
            return;
        }
        this.f9126g.writeInt(-1);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35169a(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            this.f9126g.writeInt(bArr.length);
            this.f9126g.writeByteArray(bArr, i, i2);
            return;
        }
        this.f9126g.writeInt(-1);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35182a(int i) {
        this.f9126g.writeInt(i);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35180a(long j) {
        this.f9126g.writeLong(j);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35183a(float f) {
        this.f9126g.writeFloat(f);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35184a(double d) {
        this.f9126g.writeDouble(d);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35173a(String str) {
        this.f9126g.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35178a(IBinder iBinder) {
        this.f9126g.writeStrongBinder(iBinder);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35176a(Parcelable parcelable) {
        this.f9126g.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35172a(boolean z) {
        this.f9126g.writeInt(z ? 1 : 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35177a(IInterface iInterface) {
        this.f9126g.writeStrongInterface(iInterface);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35179a(Bundle bundle) {
        this.f9126g.writeBundle(bundle);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    protected void mo35175a(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f9126g, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: k */
    protected CharSequence mo35157k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f9126g);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: d */
    public int mo35164d() {
        return this.f9126g.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: e */
    public long mo35163e() {
        return this.f9126g.readLong();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: f */
    public float mo35162f() {
        return this.f9126g.readFloat();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: g */
    public double mo35161g() {
        return this.f9126g.readDouble();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: h */
    public String mo35160h() {
        return this.f9126g.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: i */
    public IBinder mo35159i() {
        return this.f9126g.readStrongBinder();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: j */
    public byte[] mo35158j() {
        int readInt = this.f9126g.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f9126g.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: l */
    public <T extends Parcelable> T mo35156l() {
        return (T) this.f9126g.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: m */
    public Bundle mo35155m() {
        return this.f9126g.readBundle(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: n */
    public boolean mo35154n() {
        return this.f9126g.readInt() != 0;
    }
}
