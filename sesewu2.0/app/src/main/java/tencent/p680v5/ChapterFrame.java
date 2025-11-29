package tencent.p680v5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v5.d */
/* loaded from: classes.dex */
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new C5795a();

    /* renamed from: b */
    public final String f22296b;

    /* renamed from: c */
    public final int f22297c;

    /* renamed from: d */
    public final int f22298d;

    /* renamed from: e */
    public final long f22299e;

    /* renamed from: f */
    public final long f22300f;

    /* renamed from: g */
    public final Id3Frame[] f22301g;

    /* compiled from: ChapterFrame.java */
    /* renamed from: tencent.v5.d$a */
    /* loaded from: classes.dex */
    public class C5795a implements Parcelable.Creator<ChapterFrame> {
        @Override // android.os.Parcelable.Creator
        public ChapterFrame createFromParcel(Parcel parcel) {
            return new ChapterFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ChapterFrame[] newArray(int i) {
            return new ChapterFrame[i];
        }
    }

    public ChapterFrame(String str, int i, int i2, long j, long j2, Id3Frame[] iVarArr) {
        super("CHAP");
        this.f22296b = str;
        this.f22297c = i;
        this.f22298d = i2;
        this.f22299e = j;
        this.f22300f = j2;
        this.f22301g = iVarArr;
    }

    @Override // tencent.p680v5.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterFrame.class != obj.getClass()) {
            return false;
        }
        ChapterFrame dVar = (ChapterFrame) obj;
        return this.f22297c == dVar.f22297c && this.f22298d == dVar.f22298d && this.f22299e == dVar.f22299e && this.f22300f == dVar.f22300f && C6958m0.m628a(this.f22296b, dVar.f22296b) && Arrays.equals(this.f22301g, dVar.f22301g);
    }

    public int hashCode() {
        int i = (((((((527 + this.f22297c) * 31) + this.f22298d) * 31) + ((int) this.f22299e)) * 31) + ((int) this.f22300f)) * 31;
        String str = this.f22296b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f22296b);
        parcel.writeInt(this.f22297c);
        parcel.writeInt(this.f22298d);
        parcel.writeLong(this.f22299e);
        parcel.writeLong(this.f22300f);
        parcel.writeInt(this.f22301g.length);
        for (Id3Frame iVar : this.f22301g) {
            parcel.writeParcelable(iVar, 0);
        }
    }

    public ChapterFrame(Parcel parcel) {
        super("CHAP");
        String readString = parcel.readString();
        int i = C6958m0.f26345a;
        this.f22296b = readString;
        this.f22297c = parcel.readInt();
        this.f22298d = parcel.readInt();
        this.f22299e = parcel.readLong();
        this.f22300f = parcel.readLong();
        int readInt = parcel.readInt();
        this.f22301g = new Id3Frame[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            this.f22301g[i2] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
