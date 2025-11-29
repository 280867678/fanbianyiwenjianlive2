package tencent.p680v5;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v5.n */
/* loaded from: classes.dex */
public final class UrlLinkFrame extends Id3Frame {
    public static final Parcelable.Creator<UrlLinkFrame> CREATOR = new C5805a();

    /* renamed from: b */
    public final String f22332b;

    /* renamed from: c */
    public final String f22333c;

    /* compiled from: UrlLinkFrame.java */
    /* renamed from: tencent.v5.n$a */
    /* loaded from: classes.dex */
    public class C5805a implements Parcelable.Creator<UrlLinkFrame> {
        @Override // android.os.Parcelable.Creator
        public UrlLinkFrame createFromParcel(Parcel parcel) {
            return new UrlLinkFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public UrlLinkFrame[] newArray(int i) {
            return new UrlLinkFrame[i];
        }
    }

    public UrlLinkFrame(String str, String str2, String str3) {
        super(str);
        this.f22332b = str2;
        this.f22333c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || UrlLinkFrame.class != obj.getClass()) {
            return false;
        }
        UrlLinkFrame nVar = (UrlLinkFrame) obj;
        return this.f22319a.equals(nVar.f22319a) && C6958m0.m628a(this.f22332b, nVar.f22332b) && C6958m0.m628a(this.f22333c, nVar.f22333c);
    }

    public int hashCode() {
        int S = outline.m3647S(this.f22319a, 527, 31);
        String str = this.f22332b;
        int i = 0;
        int hashCode = (S + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f22333c;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    @Override // tencent.p680v5.Id3Frame
    public String toString() {
        String str = this.f22319a;
        String str2 = this.f22333c;
        return outline.m3603s(outline.m3657I(str2, outline.m3657I(str, 6)), str, ": url=", str2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f22319a);
        parcel.writeString(this.f22332b);
        parcel.writeString(this.f22333c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public UrlLinkFrame(android.os.Parcel r3) {
        /*
            r2 = this;
            java.lang.String r0 = r3.readString()
            int r1 = tencent.p774y6.C6958m0.f26345a
            r2.<init>(r0)
            java.lang.String r0 = r3.readString()
            r2.f22332b = r0
            java.lang.String r3 = r3.readString()
            r2.f22333c = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p680v5.UrlLinkFrame.<init>(android.os.Parcel):void");
    }
}
