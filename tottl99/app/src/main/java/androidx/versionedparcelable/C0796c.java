package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;
import p006b.p020d.C0908a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.versionedparcelable.c */
/* loaded from: classes.dex */
public class C0796c extends AbstractC0795b {

    /* renamed from: d */
    private final SparseIntArray f4014d;

    /* renamed from: e */
    private final Parcel f4015e;

    /* renamed from: f */
    private final int f4016f;

    /* renamed from: g */
    private final int f4017g;

    /* renamed from: h */
    private final String f4018h;

    /* renamed from: i */
    private int f4019i;

    /* renamed from: j */
    private int f4020j;

    /* renamed from: k */
    private int f4021k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0796c(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0908a(), new C0908a(), new C0908a());
    }

    private C0796c(Parcel parcel, int i, int i2, String str, C0908a<String, Method> c0908a, C0908a<String, Method> c0908a2, C0908a<String, Class> c0908a3) {
        super(c0908a, c0908a2, c0908a3);
        this.f4014d = new SparseIntArray();
        this.f4019i = -1;
        this.f4020j = 0;
        this.f4021k = -1;
        this.f4015e = parcel;
        this.f4016f = i;
        this.f4017g = i2;
        this.f4020j = i;
        this.f4018h = str;
    }

    @Override // androidx.versionedparcelable.AbstractC0795b
    /* renamed from: A */
    public void mo4780A(byte[] bArr) {
        if (bArr == null) {
            this.f4015e.writeInt(-1);
            return;
        }
        this.f4015e.writeInt(bArr.length);
        this.f4015e.writeByteArray(bArr);
    }

    @Override // androidx.versionedparcelable.AbstractC0795b
    /* renamed from: C */
    protected void mo4782C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f4015e, 0);
    }

    @Override // androidx.versionedparcelable.AbstractC0795b
    /* renamed from: E */
    public void mo4784E(int i) {
        this.f4015e.writeInt(i);
    }

    @Override // androidx.versionedparcelable.AbstractC0795b
    /* renamed from: G */
    public void mo4786G(Parcelable parcelable) {
        this.f4015e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.AbstractC0795b
    /* renamed from: I */
    public void mo4788I(String str) {
        this.f4015e.writeString(str);
    }

    @Override // androidx.versionedparcelable.AbstractC0795b
    /* renamed from: a */
    public void mo4793a() {
        int i = this.f4019i;
        if (i >= 0) {
            int i2 = this.f4014d.get(i);
            int dataPosition = this.f4015e.dataPosition();
            this.f4015e.setDataPosition(i2);
            this.f4015e.writeInt(dataPosition - i2);
            this.f4015e.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.AbstractC0795b
    /* renamed from: b */
    protected AbstractC0795b mo4794b() {
        Parcel parcel = this.f4015e;
        int dataPosition = parcel.dataPosition();
        int i = this.f4020j;
        if (i == this.f4016f) {
            i = this.f4017g;
        }
        int i2 = i;
        return new C0796c(parcel, dataPosition, i2, this.f4018h + "  ", this.f4011a, this.f4012b, this.f4013c);
    }

    @Override // androidx.versionedparcelable.AbstractC0795b
    /* renamed from: g */
    public boolean mo4796g() {
        return this.f4015e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.AbstractC0795b
    /* renamed from: i */
    public byte[] mo4798i() {
        int readInt = this.f4015e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f4015e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.AbstractC0795b
    /* renamed from: k */
    protected CharSequence mo4800k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f4015e);
    }

    @Override // androidx.versionedparcelable.AbstractC0795b
    /* renamed from: m */
    public boolean mo4802m(int i) {
        while (this.f4020j < this.f4017g) {
            int i2 = this.f4021k;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.f4015e.setDataPosition(this.f4020j);
            int readInt = this.f4015e.readInt();
            this.f4021k = this.f4015e.readInt();
            this.f4020j += readInt;
        }
        return this.f4021k == i;
    }

    @Override // androidx.versionedparcelable.AbstractC0795b
    /* renamed from: o */
    public int mo4804o() {
        return this.f4015e.readInt();
    }

    @Override // androidx.versionedparcelable.AbstractC0795b
    /* renamed from: q */
    public <T extends Parcelable> T mo4806q() {
        return (T) this.f4015e.readParcelable(C0796c.class.getClassLoader());
    }

    @Override // androidx.versionedparcelable.AbstractC0795b
    /* renamed from: s */
    public String mo4808s() {
        return this.f4015e.readString();
    }

    @Override // androidx.versionedparcelable.AbstractC0795b
    /* renamed from: w */
    public void mo4812w(int i) {
        mo4793a();
        this.f4019i = i;
        this.f4014d.put(i, this.f4015e.dataPosition());
        mo4784E(0);
        mo4784E(i);
    }

    @Override // androidx.versionedparcelable.AbstractC0795b
    /* renamed from: y */
    public void mo4814y(boolean z) {
        this.f4015e.writeInt(z ? 1 : 0);
    }
}
