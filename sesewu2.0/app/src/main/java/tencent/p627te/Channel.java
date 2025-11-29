package tencent.p627te;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* renamed from: tencent.te.a */
/* loaded from: classes.dex */
public final class Channel implements Parcelable {
    public static final C5459a CREATOR = new C5459a(null);

    /* renamed from: a */
    public final String f20630a;

    /* renamed from: b */
    public final String f20631b;

    /* compiled from: Channel.kt */
    /* renamed from: tencent.te.a$a */
    /* loaded from: classes.dex */
    public static final class C5459a implements Parcelable.Creator<Channel> {
        public C5459a(DefaultConstructorMarker fVar) {
        }

        @Override // android.os.Parcelable.Creator
        public Channel createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            C5964j.m2153e(parcel, "parcel");
            String readString = parcel.readString();
            C5964j.m2155c(readString);
            C5964j.m2154d(readString, "parcel.readString()!!");
            String readString2 = parcel.readString();
            C5964j.m2155c(readString2);
            C5964j.m2154d(readString2, "parcel.readString()!!");
            return new Channel(readString, readString2);
        }

        @Override // android.os.Parcelable.Creator
        public Channel[] newArray(int i) {
            return new Channel[i];
        }
    }

    public Channel(String str, String str2) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "path");
        this.f20630a = str;
        this.f20631b = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Channel)) {
            return false;
        }
        Channel aVar = (Channel) obj;
        return C5964j.m2157a(this.f20630a, aVar.f20630a) && C5964j.m2157a(this.f20631b, aVar.f20631b);
    }

    public int hashCode() {
        return this.f20631b.hashCode() + (this.f20630a.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Channel(title=");
        T.append(this.f20630a);
        T.append(", path=");
        return outline.m3654L(T, this.f20631b, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeString(this.f20630a);
        parcel.writeString(this.f20631b);
    }
}
