package tencent.p680v5;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v5.f */
/* loaded from: classes.dex */
public final class CommentFrame extends Id3Frame {
    public static final Parcelable.Creator<CommentFrame> CREATOR = new C5797a();

    /* renamed from: b */
    public final String f22307b;

    /* renamed from: c */
    public final String f22308c;

    /* renamed from: d */
    public final String f22309d;

    /* compiled from: CommentFrame.java */
    /* renamed from: tencent.v5.f$a */
    /* loaded from: classes.dex */
    public class C5797a implements Parcelable.Creator<CommentFrame> {
        @Override // android.os.Parcelable.Creator
        public CommentFrame createFromParcel(Parcel parcel) {
            return new CommentFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public CommentFrame[] newArray(int i) {
            return new CommentFrame[i];
        }
    }

    public CommentFrame(String str, String str2, String str3) {
        super("COMM");
        this.f22307b = str;
        this.f22308c = str2;
        this.f22309d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CommentFrame.class != obj.getClass()) {
            return false;
        }
        CommentFrame fVar = (CommentFrame) obj;
        return C6958m0.m628a(this.f22308c, fVar.f22308c) && C6958m0.m628a(this.f22307b, fVar.f22307b) && C6958m0.m628a(this.f22309d, fVar.f22309d);
    }

    public int hashCode() {
        String str = this.f22307b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f22308c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f22309d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // tencent.p680v5.Id3Frame
    public String toString() {
        String str = this.f22319a;
        String str2 = this.f22307b;
        String str3 = this.f22308c;
        StringBuilder R = outline.m3648R(outline.m3657I(str3, outline.m3657I(str2, outline.m3657I(str, 25))), str, ": language=", str2, ", description=");
        R.append(str3);
        return R.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f22319a);
        parcel.writeString(this.f22307b);
        parcel.writeString(this.f22309d);
    }

    public CommentFrame(Parcel parcel) {
        super("COMM");
        String readString = parcel.readString();
        int i = C6958m0.f26345a;
        this.f22307b = readString;
        this.f22308c = parcel.readString();
        this.f22309d = parcel.readString();
    }
}
