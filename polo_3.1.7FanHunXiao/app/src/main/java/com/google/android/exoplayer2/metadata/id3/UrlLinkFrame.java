package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* loaded from: classes.dex */
public final class UrlLinkFrame extends Id3Frame {
    public static final Parcelable.Creator<UrlLinkFrame> CREATOR = new C1463a();
    @Nullable

    /* renamed from: c */
    public final String f3465c;

    /* renamed from: d */
    public final String f3466d;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.UrlLinkFrame$a */
    /* loaded from: classes.dex */
    public static class C1463a implements Parcelable.Creator<UrlLinkFrame> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UrlLinkFrame createFromParcel(Parcel parcel) {
            return new UrlLinkFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UrlLinkFrame[] newArray(int i) {
            return new UrlLinkFrame[i];
        }
    }

    public UrlLinkFrame(String str, @Nullable String str2, String str3) {
        super(str);
        this.f3465c = str2;
        this.f3466d = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || UrlLinkFrame.class != obj.getClass()) {
            return false;
        }
        UrlLinkFrame urlLinkFrame = (UrlLinkFrame) obj;
        return this.f3452b.equals(urlLinkFrame.f3452b) && C4643i0.m6264a((Object) this.f3465c, (Object) urlLinkFrame.f3465c) && C4643i0.m6264a((Object) this.f3466d, (Object) urlLinkFrame.f3466d);
    }

    public int hashCode() {
        int hashCode = (527 + this.f3452b.hashCode()) * 31;
        String str = this.f3465c;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f3466d;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f3452b + ": url=" + this.f3466d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3452b);
        parcel.writeString(this.f3465c);
        parcel.writeString(this.f3466d);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public UrlLinkFrame(android.os.Parcel r2) {
        /*
            r1 = this;
            java.lang.String r0 = r2.readString()
            p067e.p170j.p171a.p172a.p219w0.C4643i0.m6265a(r0)
            java.lang.String r0 = (java.lang.String) r0
            r1.<init>(r0)
            java.lang.String r0 = r2.readString()
            r1.f3465c = r0
            java.lang.String r2 = r2.readString()
            p067e.p170j.p171a.p172a.p219w0.C4643i0.m6265a(r2)
            java.lang.String r2 = (java.lang.String) r2
            r1.f3466d = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.metadata.id3.UrlLinkFrame.<init>(android.os.Parcel):void");
    }
}
