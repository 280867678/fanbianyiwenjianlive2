package tencent.p418mm;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* renamed from: tencent.mm.a */
/* loaded from: classes.dex */
public final class TomCategoryWrapper implements Parcelable {
    public static final C3279a CREATOR = new C3279a(null);

    /* renamed from: a */
    public final int f13912a;

    /* renamed from: b */
    public final String f13913b;

    /* renamed from: c */
    public final boolean f13914c;

    /* compiled from: TomCategoryWrapper.kt */
    /* renamed from: tencent.mm.a$a */
    /* loaded from: classes.dex */
    public static final class C3279a implements Parcelable.Creator<TomCategoryWrapper> {
        public C3279a(DefaultConstructorMarker fVar) {
        }

        @Override // android.os.Parcelable.Creator
        public TomCategoryWrapper createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            C5964j.m2153e(parcel, "parcel");
            int readInt = parcel.readInt();
            String readString = parcel.readString();
            C5964j.m2155c(readString);
            C5964j.m2154d(readString, "parcel.readString()!!");
            return new TomCategoryWrapper(readInt, readString, parcel.readByte() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public TomCategoryWrapper[] newArray(int i) {
            return new TomCategoryWrapper[i];
        }
    }

    public TomCategoryWrapper(int i, String str, boolean z) {
        C5964j.m2153e(str, "title");
        this.f13912a = i;
        this.f13913b = str;
        this.f13914c = z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TomCategoryWrapper)) {
            return false;
        }
        TomCategoryWrapper aVar = (TomCategoryWrapper) obj;
        return this.f13912a == aVar.f13912a && C5964j.m2157a(this.f13913b, aVar.f13913b) && this.f13914c == aVar.f13914c;
    }

    public int hashCode() {
        int S = outline.m3647S(this.f13913b, Integer.hashCode(this.f13912a) * 31, 31);
        boolean z = this.f13914c;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return S + i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("TomCategoryWrapper(id=");
        T.append(this.f13912a);
        T.append(", title=");
        T.append(this.f13913b);
        T.append(", isCategory=");
        T.append(this.f13914c);
        T.append(')');
        return T.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeInt(this.f13912a);
        parcel.writeString(this.f13913b);
        parcel.writeByte(this.f13914c ? (byte) 1 : (byte) 0);
    }
}
