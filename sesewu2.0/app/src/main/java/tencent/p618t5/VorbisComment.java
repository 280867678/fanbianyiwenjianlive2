package tencent.p618t5;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p525q5.Metadata;
import tencent.p583s1.outline;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.t5.b */
/* loaded from: classes.dex */
public final class VorbisComment implements Metadata.AbstractC4477b {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new C5395a();

    /* renamed from: a */
    public final String f20462a;

    /* renamed from: b */
    public final String f20463b;

    /* compiled from: VorbisComment.java */
    /* renamed from: tencent.t5.b$a */
    /* loaded from: classes.dex */
    public class C5395a implements Parcelable.Creator<VorbisComment> {
        @Override // android.os.Parcelable.Creator
        public VorbisComment createFromParcel(Parcel parcel) {
            return new VorbisComment(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public VorbisComment[] newArray(int i) {
            return new VorbisComment[i];
        }
    }

    public VorbisComment(String str, String str2) {
        this.f20462a = str;
        this.f20463b = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || VorbisComment.class != obj.getClass()) {
            return false;
        }
        VorbisComment bVar = (VorbisComment) obj;
        return this.f20462a.equals(bVar.f20462a) && this.f20463b.equals(bVar.f20463b);
    }

    public int hashCode() {
        return this.f20463b.hashCode() + outline.m3647S(this.f20462a, 527, 31);
    }

    public String toString() {
        String str = this.f20462a;
        String str2 = this.f20463b;
        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + String.valueOf(str).length() + 5);
        sb.append("VC: ");
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f20462a);
        parcel.writeString(this.f20463b);
    }

    public VorbisComment(Parcel parcel) {
        String readString = parcel.readString();
        int i = C6958m0.f26345a;
        this.f20462a = readString;
        this.f20463b = parcel.readString();
    }
}
