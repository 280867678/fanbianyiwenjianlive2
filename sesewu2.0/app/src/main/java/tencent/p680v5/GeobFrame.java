package tencent.p680v5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import tencent.p583s1.outline;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v5.g */
/* loaded from: classes.dex */
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new C5798a();

    /* renamed from: b */
    public final String f22310b;

    /* renamed from: c */
    public final String f22311c;

    /* renamed from: d */
    public final String f22312d;

    /* renamed from: e */
    public final byte[] f22313e;

    /* compiled from: GeobFrame.java */
    /* renamed from: tencent.v5.g$a */
    /* loaded from: classes.dex */
    public class C5798a implements Parcelable.Creator<GeobFrame> {
        @Override // android.os.Parcelable.Creator
        public GeobFrame createFromParcel(Parcel parcel) {
            return new GeobFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public GeobFrame[] newArray(int i) {
            return new GeobFrame[i];
        }
    }

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f22310b = str;
        this.f22311c = str2;
        this.f22312d = str3;
        this.f22313e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GeobFrame.class != obj.getClass()) {
            return false;
        }
        GeobFrame gVar = (GeobFrame) obj;
        return C6958m0.m628a(this.f22310b, gVar.f22310b) && C6958m0.m628a(this.f22311c, gVar.f22311c) && C6958m0.m628a(this.f22312d, gVar.f22312d) && Arrays.equals(this.f22313e, gVar.f22313e);
    }

    public int hashCode() {
        String str = this.f22310b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f22311c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f22312d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return Arrays.hashCode(this.f22313e) + ((hashCode2 + i) * 31);
    }

    @Override // tencent.p680v5.Id3Frame
    public String toString() {
        String str = this.f22319a;
        String str2 = this.f22310b;
        String str3 = this.f22311c;
        String str4 = this.f22312d;
        return outline.m3652N(outline.m3648R(outline.m3657I(str4, outline.m3657I(str3, outline.m3657I(str2, outline.m3657I(str, 36)))), str, ": mimeType=", str2, ", filename="), str3, ", description=", str4);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f22310b);
        parcel.writeString(this.f22311c);
        parcel.writeString(this.f22312d);
        parcel.writeByteArray(this.f22313e);
    }

    public GeobFrame(Parcel parcel) {
        super("GEOB");
        String readString = parcel.readString();
        int i = C6958m0.f26345a;
        this.f22310b = readString;
        this.f22311c = parcel.readString();
        this.f22312d = parcel.readString();
        this.f22313e = parcel.createByteArray();
    }
}
