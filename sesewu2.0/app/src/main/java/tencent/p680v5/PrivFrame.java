package tencent.p680v5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import tencent.p583s1.outline;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v5.l */
/* loaded from: classes.dex */
public final class PrivFrame extends Id3Frame {
    public static final Parcelable.Creator<PrivFrame> CREATOR = new C5803a();

    /* renamed from: b */
    public final String f22328b;

    /* renamed from: c */
    public final byte[] f22329c;

    /* compiled from: PrivFrame.java */
    /* renamed from: tencent.v5.l$a */
    /* loaded from: classes.dex */
    public class C5803a implements Parcelable.Creator<PrivFrame> {
        @Override // android.os.Parcelable.Creator
        public PrivFrame createFromParcel(Parcel parcel) {
            return new PrivFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public PrivFrame[] newArray(int i) {
            return new PrivFrame[i];
        }
    }

    public PrivFrame(String str, byte[] bArr) {
        super("PRIV");
        this.f22328b = str;
        this.f22329c = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PrivFrame.class != obj.getClass()) {
            return false;
        }
        PrivFrame lVar = (PrivFrame) obj;
        return C6958m0.m628a(this.f22328b, lVar.f22328b) && Arrays.equals(this.f22329c, lVar.f22329c);
    }

    public int hashCode() {
        String str = this.f22328b;
        return Arrays.hashCode(this.f22329c) + ((527 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // tencent.p680v5.Id3Frame
    public String toString() {
        String str = this.f22319a;
        String str2 = this.f22328b;
        return outline.m3603s(outline.m3657I(str2, outline.m3657I(str, 8)), str, ": owner=", str2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f22328b);
        parcel.writeByteArray(this.f22329c);
    }

    public PrivFrame(Parcel parcel) {
        super("PRIV");
        String readString = parcel.readString();
        int i = C6958m0.f26345a;
        this.f22328b = readString;
        this.f22329c = parcel.createByteArray();
    }
}
