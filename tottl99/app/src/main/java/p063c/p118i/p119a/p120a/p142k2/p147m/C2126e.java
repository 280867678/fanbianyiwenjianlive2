package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.m.e */
/* loaded from: classes.dex */
public final class C2126e extends AbstractC2135i {
    public static final Parcelable.Creator<C2126e> CREATOR = new C2127a();

    /* renamed from: b */
    public final String f9262b;

    /* renamed from: c */
    public final boolean f9263c;

    /* renamed from: d */
    public final boolean f9264d;

    /* renamed from: e */
    public final String[] f9265e;

    /* renamed from: f */
    private final AbstractC2135i[] f9266f;

    /* renamed from: c.i.a.a.k2.m.e$a */
    /* loaded from: classes.dex */
    class C2127a implements Parcelable.Creator<C2126e> {
        C2127a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2126e createFromParcel(Parcel parcel) {
            return new C2126e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2126e[] newArray(int i) {
            return new C2126e[i];
        }
    }

    C2126e(Parcel parcel) {
        super("CTOC");
        this.f9262b = (String) C2458p0.m11962i(parcel.readString());
        boolean z = true;
        this.f9263c = parcel.readByte() != 0;
        this.f9264d = parcel.readByte() == 0 ? false : z;
        this.f9265e = (String[]) C2458p0.m11962i(parcel.createStringArray());
        int readInt = parcel.readInt();
        this.f9266f = new AbstractC2135i[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f9266f[i] = (AbstractC2135i) parcel.readParcelable(AbstractC2135i.class.getClassLoader());
        }
    }

    public C2126e(String str, boolean z, boolean z2, String[] strArr, AbstractC2135i[] abstractC2135iArr) {
        super("CTOC");
        this.f9262b = str;
        this.f9263c = z;
        this.f9264d = z2;
        this.f9265e = strArr;
        this.f9266f = abstractC2135iArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2126e.class != obj.getClass()) {
            return false;
        }
        C2126e c2126e = (C2126e) obj;
        return this.f9263c == c2126e.f9263c && this.f9264d == c2126e.f9264d && C2458p0.m11948b(this.f9262b, c2126e.f9262b) && Arrays.equals(this.f9265e, c2126e.f9265e) && Arrays.equals(this.f9266f, c2126e.f9266f);
    }

    public int hashCode() {
        int i = (((527 + (this.f9263c ? 1 : 0)) * 31) + (this.f9264d ? 1 : 0)) * 31;
        String str = this.f9262b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9262b);
        parcel.writeByte(this.f9263c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9264d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f9265e);
        parcel.writeInt(this.f9266f.length);
        for (AbstractC2135i abstractC2135i : this.f9266f) {
            parcel.writeParcelable(abstractC2135i, 0);
        }
    }
}
