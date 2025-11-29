package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;
import p006b.p020d.C0926a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.versionedparcelable.c */
/* loaded from: classes.dex */
public class C0813c extends AbstractC0812b {

    /* renamed from: d */
    private final SparseIntArray f4020d;

    /* renamed from: e */
    private final Parcel f4021e;

    /* renamed from: f */
    private final int f4022f;

    /* renamed from: g */
    private final int f4023g;

    /* renamed from: h */
    private final String f4024h;

    /* renamed from: i */
    private int f4025i;

    /* renamed from: j */
    private int f4026j;

    /* renamed from: k */
    private int f4027k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0813c(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0926a(), new C0926a(), new C0926a());
    }

    private C0813c(Parcel parcel, int i, int i2, String str, C0926a<String, Method> c0926a, C0926a<String, Method> c0926a2, C0926a<String, Class> c0926a3) {
        super(c0926a, c0926a2, c0926a3);
        this.f4020d = new SparseIntArray();
        this.f4025i = -1;
        this.f4026j = 0;
        this.f4027k = -1;
        this.f4021e = parcel;
        this.f4022f = i;
        this.f4023g = i2;
        this.f4026j = i;
        this.f4024h = str;
    }

    @Override // androidx.versionedparcelable.AbstractC0812b
    /* renamed from: A */
    public void mo22911A(byte[] bArr) {
        if (bArr == null) {
            this.f4021e.writeInt(-1);
            return;
        }
        this.f4021e.writeInt(bArr.length);
        this.f4021e.writeByteArray(bArr);
    }

    @Override // androidx.versionedparcelable.AbstractC0812b
    /* renamed from: C */
    protected void mo22910C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f4021e, 0);
    }

    @Override // androidx.versionedparcelable.AbstractC0812b
    /* renamed from: E */
    public void mo22909E(int i) {
        this.f4021e.writeInt(i);
    }

    @Override // androidx.versionedparcelable.AbstractC0812b
    /* renamed from: G */
    public void mo22908G(Parcelable parcelable) {
        this.f4021e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.AbstractC0812b
    /* renamed from: I */
    public void mo22907I(String str) {
        this.f4021e.writeString(str);
    }

    @Override // androidx.versionedparcelable.AbstractC0812b
    /* renamed from: a */
    public void mo22906a() {
        int i = this.f4025i;
        if (i >= 0) {
            int i2 = this.f4020d.get(i);
            int dataPosition = this.f4021e.dataPosition();
            this.f4021e.setDataPosition(i2);
            this.f4021e.writeInt(dataPosition - i2);
            this.f4021e.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.AbstractC0812b
    /* renamed from: b */
    protected AbstractC0812b mo22905b() {
        Parcel parcel = this.f4021e;
        int dataPosition = parcel.dataPosition();
        int i = this.f4026j;
        if (i == this.f4022f) {
            i = this.f4023g;
        }
        int i2 = i;
        return new C0813c(parcel, dataPosition, i2, this.f4024h + "  ", this.f4017a, this.f4018b, this.f4019c);
    }

    @Override // androidx.versionedparcelable.AbstractC0812b
    /* renamed from: g */
    public boolean mo22904g() {
        return this.f4021e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.AbstractC0812b
    /* renamed from: i */
    public byte[] mo22903i() {
        int readInt = this.f4021e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f4021e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.AbstractC0812b
    /* renamed from: k */
    protected CharSequence mo22902k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f4021e);
    }

    @Override // androidx.versionedparcelable.AbstractC0812b
    /* renamed from: m */
    public boolean mo22901m(int i) {
        while (this.f4026j < this.f4023g) {
            int i2 = this.f4027k;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.f4021e.setDataPosition(this.f4026j);
            int readInt = this.f4021e.readInt();
            this.f4027k = this.f4021e.readInt();
            this.f4026j += readInt;
        }
        return this.f4027k == i;
    }

    @Override // androidx.versionedparcelable.AbstractC0812b
    /* renamed from: o */
    public int mo22900o() {
        return this.f4021e.readInt();
    }

    @Override // androidx.versionedparcelable.AbstractC0812b
    /* renamed from: q */
    public <T extends Parcelable> T mo22899q() {
        return (T) this.f4021e.readParcelable(C0813c.class.getClassLoader());
    }

    @Override // androidx.versionedparcelable.AbstractC0812b
    /* renamed from: s */
    public String mo22898s() {
        return this.f4021e.readString();
    }

    @Override // androidx.versionedparcelable.AbstractC0812b
    /* renamed from: w */
    public void mo22897w(int i) {
        mo22906a();
        this.f4025i = i;
        this.f4020d.put(i, this.f4021e.dataPosition());
        mo22909E(0);
        mo22909E(i);
    }

    @Override // androidx.versionedparcelable.AbstractC0812b
    /* renamed from: y */
    public void mo22896y(boolean z) {
        this.f4021e.writeInt(z ? 1 : 0);
    }
}
