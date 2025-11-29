package tencent.p680v5;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v5.j */
/* loaded from: classes.dex */
public final class InternalFrame extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = new C5801a();

    /* renamed from: b */
    public final String f22320b;

    /* renamed from: c */
    public final String f22321c;

    /* renamed from: d */
    public final String f22322d;

    /* compiled from: InternalFrame.java */
    /* renamed from: tencent.v5.j$a */
    /* loaded from: classes.dex */
    public class C5801a implements Parcelable.Creator<InternalFrame> {
        @Override // android.os.Parcelable.Creator
        public InternalFrame createFromParcel(Parcel parcel) {
            return new InternalFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public InternalFrame[] newArray(int i) {
            return new InternalFrame[i];
        }
    }

    public InternalFrame(String str, String str2, String str3) {
        super("----");
        this.f22320b = str;
        this.f22321c = str2;
        this.f22322d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || InternalFrame.class != obj.getClass()) {
            return false;
        }
        InternalFrame jVar = (InternalFrame) obj;
        return C6958m0.m628a(this.f22321c, jVar.f22321c) && C6958m0.m628a(this.f22320b, jVar.f22320b) && C6958m0.m628a(this.f22322d, jVar.f22322d);
    }

    public int hashCode() {
        String str = this.f22320b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f22321c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f22322d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // tencent.p680v5.Id3Frame
    public String toString() {
        String str = this.f22319a;
        String str2 = this.f22320b;
        String str3 = this.f22321c;
        StringBuilder R = outline.m3648R(outline.m3657I(str3, outline.m3657I(str2, outline.m3657I(str, 23))), str, ": domain=", str2, ", description=");
        R.append(str3);
        return R.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f22319a);
        parcel.writeString(this.f22320b);
        parcel.writeString(this.f22322d);
    }

    public InternalFrame(Parcel parcel) {
        super("----");
        String readString = parcel.readString();
        int i = C6958m0.f26345a;
        this.f22320b = readString;
        this.f22321c = parcel.readString();
        this.f22322d = parcel.readString();
    }
}
