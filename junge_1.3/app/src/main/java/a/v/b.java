package a.v;

import a.e.a;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: d  reason: collision with root package name */
    public final SparseIntArray f1533d;

    /* renamed from: e  reason: collision with root package name */
    public final Parcel f1534e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1535f;

    /* renamed from: g  reason: collision with root package name */
    public final int f1536g;
    public final String h;
    public int i;
    public int j;
    public int k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new a(), new a(), new a());
    }

    public b(Parcel parcel, int i, int i2, String str, a<String, Method> aVar, a<String, Method> aVar2, a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f1533d = new SparseIntArray();
        this.i = -1;
        this.j = 0;
        this.k = -1;
        this.f1534e = parcel;
        this.f1535f = i;
        this.f1536g = i2;
        this.j = i;
        this.h = str;
    }

    @Override // a.v.a
    public void a() {
        int i = this.i;
        if (i >= 0) {
            int i2 = this.f1533d.get(i);
            int dataPosition = this.f1534e.dataPosition();
            this.f1534e.setDataPosition(i2);
            this.f1534e.writeInt(dataPosition - i2);
            this.f1534e.setDataPosition(dataPosition);
        }
    }

    @Override // a.v.a
    public a b() {
        Parcel parcel = this.f1534e;
        int dataPosition = parcel.dataPosition();
        int i = this.j;
        if (i == this.f1535f) {
            i = this.f1536g;
        }
        return new b(parcel, dataPosition, i, b.a.a.a.a.g(new StringBuilder(), this.h, "  "), this.f1530a, this.f1531b, this.f1532c);
    }

    @Override // a.v.a
    public boolean f() {
        return this.f1534e.readInt() != 0;
    }

    @Override // a.v.a
    public byte[] g() {
        int readInt = this.f1534e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f1534e.readByteArray(bArr);
        return bArr;
    }

    @Override // a.v.a
    public CharSequence h() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f1534e);
    }

    @Override // a.v.a
    public boolean i(int i) {
        while (this.j < this.f1536g) {
            int i2 = this.k;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.f1534e.setDataPosition(this.j);
            int readInt = this.f1534e.readInt();
            this.k = this.f1534e.readInt();
            this.j += readInt;
        }
        return this.k == i;
    }

    @Override // a.v.a
    public int j() {
        return this.f1534e.readInt();
    }

    @Override // a.v.a
    public <T extends Parcelable> T l() {
        return (T) this.f1534e.readParcelable(b.class.getClassLoader());
    }

    @Override // a.v.a
    public String n() {
        return this.f1534e.readString();
    }

    @Override // a.v.a
    public void p(int i) {
        a();
        this.i = i;
        this.f1533d.put(i, this.f1534e.dataPosition());
        this.f1534e.writeInt(0);
        this.f1534e.writeInt(i);
    }

    @Override // a.v.a
    public void q(boolean z) {
        this.f1534e.writeInt(z ? 1 : 0);
    }

    @Override // a.v.a
    public void r(byte[] bArr) {
        if (bArr != null) {
            this.f1534e.writeInt(bArr.length);
            this.f1534e.writeByteArray(bArr);
            return;
        }
        this.f1534e.writeInt(-1);
    }

    @Override // a.v.a
    public void s(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f1534e, 0);
    }

    @Override // a.v.a
    public void t(int i) {
        this.f1534e.writeInt(i);
    }

    @Override // a.v.a
    public void u(Parcelable parcelable) {
        this.f1534e.writeParcelable(parcelable, 0);
    }

    @Override // a.v.a
    public void v(String str) {
        this.f1534e.writeString(str);
    }
}
