package tencent.p521q1;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;
import tencent.p583s1.outline;
import tencent.p643u.ArrayMap;

/* renamed from: tencent.q1.b */
/* loaded from: classes.dex */
public class VersionedParcelParcel extends VersionedParcel {

    /* renamed from: d */
    public final SparseIntArray f17546d;

    /* renamed from: e */
    public final Parcel f17547e;

    /* renamed from: f */
    public final int f17548f;

    /* renamed from: g */
    public final int f17549g;

    /* renamed from: h */
    public final String f17550h;

    /* renamed from: i */
    public int f17551i;

    /* renamed from: j */
    public int f17552j;

    /* renamed from: k */
    public int f17553k;

    public VersionedParcelParcel(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new ArrayMap(), new ArrayMap(), new ArrayMap());
    }

    @Override // tencent.p521q1.VersionedParcel
    /* renamed from: a */
    public void mo4799a() {
        int i = this.f17551i;
        if (i >= 0) {
            int i2 = this.f17546d.get(i);
            int dataPosition = this.f17547e.dataPosition();
            this.f17547e.setDataPosition(i2);
            this.f17547e.writeInt(dataPosition - i2);
            this.f17547e.setDataPosition(dataPosition);
        }
    }

    @Override // tencent.p521q1.VersionedParcel
    /* renamed from: b */
    public VersionedParcel mo4798b() {
        Parcel parcel = this.f17547e;
        int dataPosition = parcel.dataPosition();
        int i = this.f17552j;
        if (i == this.f17548f) {
            i = this.f17549g;
        }
        return new VersionedParcelParcel(parcel, dataPosition, i, outline.m3653M(new StringBuilder(), this.f17550h, "  "), this.f17543a, this.f17544b, this.f17545c);
    }

    @Override // tencent.p521q1.VersionedParcel
    /* renamed from: f */
    public boolean mo4797f() {
        return this.f17547e.readInt() != 0;
    }

    @Override // tencent.p521q1.VersionedParcel
    /* renamed from: g */
    public byte[] mo4796g() {
        int readInt = this.f17547e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f17547e.readByteArray(bArr);
        return bArr;
    }

    @Override // tencent.p521q1.VersionedParcel
    /* renamed from: h */
    public CharSequence mo4795h() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f17547e);
    }

    @Override // tencent.p521q1.VersionedParcel
    /* renamed from: i */
    public boolean mo4794i(int i) {
        while (this.f17552j < this.f17549g) {
            int i2 = this.f17553k;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.f17547e.setDataPosition(this.f17552j);
            int readInt = this.f17547e.readInt();
            this.f17553k = this.f17547e.readInt();
            this.f17552j += readInt;
        }
        return this.f17553k == i;
    }

    @Override // tencent.p521q1.VersionedParcel
    /* renamed from: j */
    public int mo4793j() {
        return this.f17547e.readInt();
    }

    @Override // tencent.p521q1.VersionedParcel
    /* renamed from: l */
    public <T extends Parcelable> T mo4792l() {
        return (T) this.f17547e.readParcelable(VersionedParcelParcel.class.getClassLoader());
    }

    @Override // tencent.p521q1.VersionedParcel
    /* renamed from: n */
    public String mo4791n() {
        return this.f17547e.readString();
    }

    @Override // tencent.p521q1.VersionedParcel
    /* renamed from: p */
    public void mo4790p(int i) {
        mo4799a();
        this.f17551i = i;
        this.f17546d.put(i, this.f17547e.dataPosition());
        this.f17547e.writeInt(0);
        this.f17547e.writeInt(i);
    }

    @Override // tencent.p521q1.VersionedParcel
    /* renamed from: q */
    public void mo4789q(boolean z) {
        this.f17547e.writeInt(z ? 1 : 0);
    }

    @Override // tencent.p521q1.VersionedParcel
    /* renamed from: r */
    public void mo4788r(byte[] bArr) {
        if (bArr != null) {
            this.f17547e.writeInt(bArr.length);
            this.f17547e.writeByteArray(bArr);
            return;
        }
        this.f17547e.writeInt(-1);
    }

    @Override // tencent.p521q1.VersionedParcel
    /* renamed from: s */
    public void mo4787s(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f17547e, 0);
    }

    @Override // tencent.p521q1.VersionedParcel
    /* renamed from: t */
    public void mo4786t(int i) {
        this.f17547e.writeInt(i);
    }

    @Override // tencent.p521q1.VersionedParcel
    /* renamed from: u */
    public void mo4785u(Parcelable parcelable) {
        this.f17547e.writeParcelable(parcelable, 0);
    }

    @Override // tencent.p521q1.VersionedParcel
    /* renamed from: v */
    public void mo4784v(String str) {
        this.f17547e.writeString(str);
    }

    public VersionedParcelParcel(Parcel parcel, int i, int i2, String str, ArrayMap<String, Method> aVar, ArrayMap<String, Method> aVar2, ArrayMap<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f17546d = new SparseIntArray();
        this.f17551i = -1;
        this.f17552j = 0;
        this.f17553k = -1;
        this.f17547e = parcel;
        this.f17548f = i;
        this.f17549g = i2;
        this.f17552j = i;
        this.f17550h = str;
    }
}
