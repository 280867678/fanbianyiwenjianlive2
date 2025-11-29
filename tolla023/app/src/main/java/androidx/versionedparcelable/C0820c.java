package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;
import p006b.p020d.C0934a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.versionedparcelable.c */
/* loaded from: classes.dex */
public class C0820c extends AbstractC0819b {

    /* renamed from: d */
    private final SparseIntArray f4065d;

    /* renamed from: e */
    private final Parcel f4066e;

    /* renamed from: f */
    private final int f4067f;

    /* renamed from: g */
    private final int f4068g;

    /* renamed from: h */
    private final String f4069h;

    /* renamed from: i */
    private int f4070i;

    /* renamed from: j */
    private int f4071j;

    /* renamed from: k */
    private int f4072k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0820c(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0934a(), new C0934a(), new C0934a());
    }

    private C0820c(Parcel parcel, int i, int i2, String str, C0934a<String, Method> c0934a, C0934a<String, Method> c0934a2, C0934a<String, Class> c0934a3) {
        super(c0934a, c0934a2, c0934a3);
        this.f4065d = new SparseIntArray();
        this.f4070i = -1;
        this.f4071j = 0;
        this.f4072k = -1;
        this.f4066e = parcel;
        this.f4067f = i;
        this.f4068g = i2;
        this.f4071j = i;
        this.f4069h = str;
    }

    @Override // androidx.versionedparcelable.AbstractC0819b
    /* renamed from: A */
    public void mo23914A(byte[] bArr) {
        if (bArr == null) {
            this.f4066e.writeInt(-1);
            return;
        }
        this.f4066e.writeInt(bArr.length);
        this.f4066e.writeByteArray(bArr);
    }

    @Override // androidx.versionedparcelable.AbstractC0819b
    /* renamed from: C */
    protected void mo23913C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f4066e, 0);
    }

    @Override // androidx.versionedparcelable.AbstractC0819b
    /* renamed from: E */
    public void mo23912E(int i) {
        this.f4066e.writeInt(i);
    }

    @Override // androidx.versionedparcelable.AbstractC0819b
    /* renamed from: G */
    public void mo23911G(Parcelable parcelable) {
        this.f4066e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.AbstractC0819b
    /* renamed from: I */
    public void mo23910I(String str) {
        this.f4066e.writeString(str);
    }

    @Override // androidx.versionedparcelable.AbstractC0819b
    /* renamed from: a */
    public void mo23909a() {
        int i = this.f4070i;
        if (i >= 0) {
            int i2 = this.f4065d.get(i);
            int dataPosition = this.f4066e.dataPosition();
            this.f4066e.setDataPosition(i2);
            this.f4066e.writeInt(dataPosition - i2);
            this.f4066e.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.AbstractC0819b
    /* renamed from: b */
    protected AbstractC0819b mo23908b() {
        Parcel parcel = this.f4066e;
        int dataPosition = parcel.dataPosition();
        int i = this.f4071j;
        if (i == this.f4067f) {
            i = this.f4068g;
        }
        int i2 = i;
        return new C0820c(parcel, dataPosition, i2, this.f4069h + "  ", this.f4062a, this.f4063b, this.f4064c);
    }

    @Override // androidx.versionedparcelable.AbstractC0819b
    /* renamed from: g */
    public boolean mo23907g() {
        return this.f4066e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.AbstractC0819b
    /* renamed from: i */
    public byte[] mo23906i() {
        int readInt = this.f4066e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f4066e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.AbstractC0819b
    /* renamed from: k */
    protected CharSequence mo23905k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f4066e);
    }

    @Override // androidx.versionedparcelable.AbstractC0819b
    /* renamed from: m */
    public boolean mo23904m(int i) {
        while (this.f4071j < this.f4068g) {
            int i2 = this.f4072k;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.f4066e.setDataPosition(this.f4071j);
            int readInt = this.f4066e.readInt();
            this.f4072k = this.f4066e.readInt();
            this.f4071j += readInt;
        }
        return this.f4072k == i;
    }

    @Override // androidx.versionedparcelable.AbstractC0819b
    /* renamed from: o */
    public int mo23903o() {
        return this.f4066e.readInt();
    }

    @Override // androidx.versionedparcelable.AbstractC0819b
    /* renamed from: q */
    public <T extends Parcelable> T mo23902q() {
        return (T) this.f4066e.readParcelable(C0820c.class.getClassLoader());
    }

    @Override // androidx.versionedparcelable.AbstractC0819b
    /* renamed from: s */
    public String mo23901s() {
        return this.f4066e.readString();
    }

    @Override // androidx.versionedparcelable.AbstractC0819b
    /* renamed from: w */
    public void mo23900w(int i) {
        mo23909a();
        this.f4070i = i;
        this.f4065d.put(i, this.f4066e.dataPosition());
        mo23912E(0);
        mo23912E(i);
    }

    @Override // androidx.versionedparcelable.AbstractC0819b
    /* renamed from: y */
    public void mo23899y(boolean z) {
        this.f4066e.writeInt(z ? 1 : 0);
    }
}
