package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.collection.ArrayMap;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class VersionedParcelParcel extends VersionedParcel {

    /* renamed from: d */
    public final SparseIntArray f6304d;

    /* renamed from: e */
    public final Parcel f6305e;

    /* renamed from: f */
    public final int f6306f;

    /* renamed from: g */
    public final int f6307g;

    /* renamed from: h */
    public final String f6308h;

    /* renamed from: i */
    public int f6309i;

    /* renamed from: j */
    public int f6310j;

    /* renamed from: k */
    public int f6311k;

    public VersionedParcelParcel(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new ArrayMap(), new ArrayMap(), new ArrayMap());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public boolean mo36301a(int i) {
        while (this.f6310j < this.f6307g) {
            int i2 = this.f6311k;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.f6305e.setDataPosition(this.f6310j);
            int readInt = this.f6305e.readInt();
            this.f6311k = this.f6305e.readInt();
            this.f6310j += readInt;
        }
        return this.f6311k == i;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public void mo36294b(int i) {
        mo36302a();
        this.f6309i = i;
        this.f6304d.put(i, this.f6305e.dataPosition());
        mo36291c(0);
        mo36291c(i);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    public void mo36291c(int i) {
        this.f6305e.writeInt(i);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: d */
    public boolean mo36290d() {
        return this.f6305e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: e */
    public byte[] mo36289e() {
        int readInt = this.f6305e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f6305e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: f */
    public CharSequence mo36288f() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f6305e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: g */
    public int mo36287g() {
        return this.f6305e.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: h */
    public <T extends Parcelable> T mo36286h() {
        return (T) this.f6305e.readParcelable(VersionedParcelParcel.class.getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: i */
    public String mo36285i() {
        return this.f6305e.readString();
    }

    public VersionedParcelParcel(Parcel parcel, int i, int i2, String str, ArrayMap<String, Method> arrayMap, ArrayMap<String, Method> arrayMap2, ArrayMap<String, Class> arrayMap3) {
        super(arrayMap, arrayMap2, arrayMap3);
        this.f6304d = new SparseIntArray();
        this.f6309i = -1;
        this.f6310j = 0;
        this.f6311k = -1;
        this.f6305e = parcel;
        this.f6306f = i;
        this.f6307g = i2;
        this.f6310j = this.f6306f;
        this.f6308h = str;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public VersionedParcel mo36295b() {
        Parcel parcel = this.f6305e;
        int dataPosition = parcel.dataPosition();
        int i = this.f6310j;
        if (i == this.f6306f) {
            i = this.f6307g;
        }
        int i2 = i;
        return new VersionedParcelParcel(parcel, dataPosition, i2, this.f6308h + "  ", this.f6301a, this.f6302b, this.f6303c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public void mo36293b(String str) {
        this.f6305e.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo36302a() {
        int i = this.f6309i;
        if (i >= 0) {
            int i2 = this.f6304d.get(i);
            int dataPosition = this.f6305e.dataPosition();
            this.f6305e.setDataPosition(i2);
            this.f6305e.writeInt(dataPosition - i2);
            this.f6305e.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo36296a(byte[] bArr) {
        if (bArr != null) {
            this.f6305e.writeInt(bArr.length);
            this.f6305e.writeByteArray(bArr);
            return;
        }
        this.f6305e.writeInt(-1);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo36300a(Parcelable parcelable) {
        this.f6305e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo36298a(boolean z) {
        this.f6305e.writeInt(z ? 1 : 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo36299a(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f6305e, 0);
    }
}
