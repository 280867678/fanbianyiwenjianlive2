package tencent.p680v5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import tencent.p583s1.outline;

/* renamed from: tencent.v5.c */
/* loaded from: classes.dex */
public final class BinaryFrame extends Id3Frame {
    public static final Parcelable.Creator<BinaryFrame> CREATOR = new C5794a();

    /* renamed from: b */
    public final byte[] f22295b;

    /* compiled from: BinaryFrame.java */
    /* renamed from: tencent.v5.c$a */
    /* loaded from: classes.dex */
    public class C5794a implements Parcelable.Creator<BinaryFrame> {
        @Override // android.os.Parcelable.Creator
        public BinaryFrame createFromParcel(Parcel parcel) {
            return new BinaryFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public BinaryFrame[] newArray(int i) {
            return new BinaryFrame[i];
        }
    }

    public BinaryFrame(String str, byte[] bArr) {
        super(str);
        this.f22295b = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || BinaryFrame.class != obj.getClass()) {
            return false;
        }
        BinaryFrame cVar = (BinaryFrame) obj;
        return this.f22319a.equals(cVar.f22319a) && Arrays.equals(this.f22295b, cVar.f22295b);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f22295b) + outline.m3647S(this.f22319a, 527, 31);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f22319a);
        parcel.writeByteArray(this.f22295b);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public BinaryFrame(android.os.Parcel r3) {
        /*
            r2 = this;
            java.lang.String r0 = r3.readString()
            int r1 = tencent.p774y6.C6958m0.f26345a
            r2.<init>(r0)
            byte[] r3 = r3.createByteArray()
            r2.f22295b = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p680v5.BinaryFrame.<init>(android.os.Parcel):void");
    }
}
