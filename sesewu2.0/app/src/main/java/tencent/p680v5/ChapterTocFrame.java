package tencent.p680v5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v5.e */
/* loaded from: classes.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new C5796a();

    /* renamed from: b */
    public final String f22302b;

    /* renamed from: c */
    public final boolean f22303c;

    /* renamed from: d */
    public final boolean f22304d;

    /* renamed from: e */
    public final String[] f22305e;

    /* renamed from: f */
    public final Id3Frame[] f22306f;

    /* compiled from: ChapterTocFrame.java */
    /* renamed from: tencent.v5.e$a */
    /* loaded from: classes.dex */
    public class C5796a implements Parcelable.Creator<ChapterTocFrame> {
        @Override // android.os.Parcelable.Creator
        public ChapterTocFrame createFromParcel(Parcel parcel) {
            return new ChapterTocFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ChapterTocFrame[] newArray(int i) {
            return new ChapterTocFrame[i];
        }
    }

    public ChapterTocFrame(String str, boolean z, boolean z2, String[] strArr, Id3Frame[] iVarArr) {
        super("CTOC");
        this.f22302b = str;
        this.f22303c = z;
        this.f22304d = z2;
        this.f22305e = strArr;
        this.f22306f = iVarArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterTocFrame.class != obj.getClass()) {
            return false;
        }
        ChapterTocFrame eVar = (ChapterTocFrame) obj;
        return this.f22303c == eVar.f22303c && this.f22304d == eVar.f22304d && C6958m0.m628a(this.f22302b, eVar.f22302b) && Arrays.equals(this.f22305e, eVar.f22305e) && Arrays.equals(this.f22306f, eVar.f22306f);
    }

    public int hashCode() {
        int i = (((527 + (this.f22303c ? 1 : 0)) * 31) + (this.f22304d ? 1 : 0)) * 31;
        String str = this.f22302b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f22302b);
        parcel.writeByte(this.f22303c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f22304d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f22305e);
        parcel.writeInt(this.f22306f.length);
        for (Id3Frame iVar : this.f22306f) {
            parcel.writeParcelable(iVar, 0);
        }
    }

    public ChapterTocFrame(Parcel parcel) {
        super("CTOC");
        String readString = parcel.readString();
        int i = C6958m0.f26345a;
        this.f22302b = readString;
        boolean z = true;
        this.f22303c = parcel.readByte() != 0;
        this.f22304d = parcel.readByte() == 0 ? false : z;
        this.f22305e = parcel.createStringArray();
        int readInt = parcel.readInt();
        this.f22306f = new Id3Frame[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            this.f22306f[i2] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
