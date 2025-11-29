package tencent.p680v5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v5.k */
/* loaded from: classes.dex */
public final class MlltFrame extends Id3Frame {
    public static final Parcelable.Creator<MlltFrame> CREATOR = new C5802a();

    /* renamed from: b */
    public final int f22323b;

    /* renamed from: c */
    public final int f22324c;

    /* renamed from: d */
    public final int f22325d;

    /* renamed from: e */
    public final int[] f22326e;

    /* renamed from: f */
    public final int[] f22327f;

    /* compiled from: MlltFrame.java */
    /* renamed from: tencent.v5.k$a */
    /* loaded from: classes.dex */
    public class C5802a implements Parcelable.Creator<MlltFrame> {
        @Override // android.os.Parcelable.Creator
        public MlltFrame createFromParcel(Parcel parcel) {
            return new MlltFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public MlltFrame[] newArray(int i) {
            return new MlltFrame[i];
        }
    }

    public MlltFrame(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f22323b = i;
        this.f22324c = i2;
        this.f22325d = i3;
        this.f22326e = iArr;
        this.f22327f = iArr2;
    }

    @Override // tencent.p680v5.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MlltFrame.class != obj.getClass()) {
            return false;
        }
        MlltFrame kVar = (MlltFrame) obj;
        return this.f22323b == kVar.f22323b && this.f22324c == kVar.f22324c && this.f22325d == kVar.f22325d && Arrays.equals(this.f22326e, kVar.f22326e) && Arrays.equals(this.f22327f, kVar.f22327f);
    }

    public int hashCode() {
        int hashCode = Arrays.hashCode(this.f22326e);
        return Arrays.hashCode(this.f22327f) + ((hashCode + ((((((527 + this.f22323b) * 31) + this.f22324c) * 31) + this.f22325d) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f22323b);
        parcel.writeInt(this.f22324c);
        parcel.writeInt(this.f22325d);
        parcel.writeIntArray(this.f22326e);
        parcel.writeIntArray(this.f22327f);
    }

    public MlltFrame(Parcel parcel) {
        super("MLLT");
        this.f22323b = parcel.readInt();
        this.f22324c = parcel.readInt();
        this.f22325d = parcel.readInt();
        int[] createIntArray = parcel.createIntArray();
        int i = C6958m0.f26345a;
        this.f22326e = createIntArray;
        this.f22327f = parcel.createIntArray();
    }
}
