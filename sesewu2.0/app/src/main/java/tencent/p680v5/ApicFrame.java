package tencent.p680v5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import tencent.p583s1.outline;
import tencent.p679v4.MediaMetadata;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v5.b */
/* loaded from: classes.dex */
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new C5793a();

    /* renamed from: b */
    public final String f22291b;

    /* renamed from: c */
    public final String f22292c;

    /* renamed from: d */
    public final int f22293d;

    /* renamed from: e */
    public final byte[] f22294e;

    /* compiled from: ApicFrame.java */
    /* renamed from: tencent.v5.b$a */
    /* loaded from: classes.dex */
    public class C5793a implements Parcelable.Creator<ApicFrame> {
        @Override // android.os.Parcelable.Creator
        public ApicFrame createFromParcel(Parcel parcel) {
            return new ApicFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ApicFrame[] newArray(int i) {
            return new ApicFrame[i];
        }
    }

    public ApicFrame(String str, String str2, int i, byte[] bArr) {
        super("APIC");
        this.f22291b = str;
        this.f22292c = str2;
        this.f22293d = i;
        this.f22294e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ApicFrame.class != obj.getClass()) {
            return false;
        }
        ApicFrame bVar = (ApicFrame) obj;
        return this.f22293d == bVar.f22293d && C6958m0.m628a(this.f22291b, bVar.f22291b) && C6958m0.m628a(this.f22292c, bVar.f22292c) && Arrays.equals(this.f22294e, bVar.f22294e);
    }

    @Override // tencent.p525q5.Metadata.AbstractC4477b
    /* renamed from: f */
    public void mo2532f(MediaMetadata.C5728b bVar) {
        byte[] bArr = this.f22294e;
        bVar.f21813k = bArr == null ? null : (byte[]) bArr.clone();
    }

    public int hashCode() {
        int i = (527 + this.f22293d) * 31;
        String str = this.f22291b;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f22292c;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return Arrays.hashCode(this.f22294e) + ((hashCode + i2) * 31);
    }

    @Override // tencent.p680v5.Id3Frame
    public String toString() {
        String str = this.f22319a;
        String str2 = this.f22291b;
        String str3 = this.f22292c;
        StringBuilder R = outline.m3648R(outline.m3657I(str3, outline.m3657I(str2, outline.m3657I(str, 25))), str, ": mimeType=", str2, ", description=");
        R.append(str3);
        return R.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f22291b);
        parcel.writeString(this.f22292c);
        parcel.writeInt(this.f22293d);
        parcel.writeByteArray(this.f22294e);
    }

    public ApicFrame(Parcel parcel) {
        super("APIC");
        String readString = parcel.readString();
        int i = C6958m0.f26345a;
        this.f22291b = readString;
        this.f22292c = parcel.readString();
        this.f22293d = parcel.readInt();
        this.f22294e = parcel.createByteArray();
    }
}
