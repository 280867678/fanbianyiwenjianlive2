package com.qq.ssw.v2.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: AppUpdateInfo.kt */
/* renamed from: com.qq.ssw.v2.api.model.AppUpdateInfo */
/* loaded from: classes.dex */
public final class AppUpdateInfo implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private final String content;
    private final String downloadUrl;
    private final String fileHash;
    private final boolean forced;
    private final String href;
    private final String lastVer;
    private final String navigateUrl;
    private final int size;

    /* compiled from: AppUpdateInfo.kt */
    /* renamed from: com.qq.ssw.v2.api.model.AppUpdateInfo$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<AppUpdateInfo> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AppUpdateInfo createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new AppUpdateInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AppUpdateInfo[] newArray(int i) {
            return new AppUpdateInfo[i];
        }
    }

    public AppUpdateInfo(String str, String str2, String str3, int i, boolean z, String str4, String str5, String str6) {
        C5964j.m2153e(str, "lastVer");
        C5964j.m2153e(str2, "content");
        C5964j.m2153e(str3, "href");
        C5964j.m2153e(str4, "navigateUrl");
        C5964j.m2153e(str5, "downloadUrl");
        C5964j.m2153e(str6, "fileHash");
        this.lastVer = str;
        this.content = str2;
        this.href = str3;
        this.size = i;
        this.forced = z;
        this.navigateUrl = str4;
        this.downloadUrl = str5;
        this.fileHash = str6;
    }

    public final String component1() {
        return this.lastVer;
    }

    public final String component2() {
        return this.content;
    }

    public final String component3() {
        return this.href;
    }

    public final int component4() {
        return this.size;
    }

    public final boolean component5() {
        return this.forced;
    }

    public final String component6() {
        return this.navigateUrl;
    }

    public final String component7() {
        return this.downloadUrl;
    }

    public final String component8() {
        return this.fileHash;
    }

    public final AppUpdateInfo copy(String str, String str2, String str3, int i, boolean z, String str4, String str5, String str6) {
        C5964j.m2153e(str, "lastVer");
        C5964j.m2153e(str2, "content");
        C5964j.m2153e(str3, "href");
        C5964j.m2153e(str4, "navigateUrl");
        C5964j.m2153e(str5, "downloadUrl");
        C5964j.m2153e(str6, "fileHash");
        return new AppUpdateInfo(str, str2, str3, i, z, str4, str5, str6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppUpdateInfo)) {
            return false;
        }
        AppUpdateInfo appUpdateInfo = (AppUpdateInfo) obj;
        return C5964j.m2157a(this.lastVer, appUpdateInfo.lastVer) && C5964j.m2157a(this.content, appUpdateInfo.content) && C5964j.m2157a(this.href, appUpdateInfo.href) && this.size == appUpdateInfo.size && this.forced == appUpdateInfo.forced && C5964j.m2157a(this.navigateUrl, appUpdateInfo.navigateUrl) && C5964j.m2157a(this.downloadUrl, appUpdateInfo.downloadUrl) && C5964j.m2157a(this.fileHash, appUpdateInfo.fileHash);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final String getFileHash() {
        return this.fileHash;
    }

    public final boolean getForced() {
        return this.forced;
    }

    public final String getHref() {
        return this.href;
    }

    public final String getLastVer() {
        return this.lastVer;
    }

    public final String getNavigateUrl() {
        return this.navigateUrl;
    }

    public final int getSize() {
        return this.size;
    }

    public int hashCode() {
        int b = outline.m3637b(this.size, outline.m3647S(this.href, outline.m3647S(this.content, this.lastVer.hashCode() * 31, 31), 31), 31);
        boolean z = this.forced;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return this.fileHash.hashCode() + outline.m3647S(this.downloadUrl, outline.m3647S(this.navigateUrl, (b + i) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AppUpdateInfo(lastVer=");
        T.append(this.lastVer);
        T.append(", content=");
        T.append(this.content);
        T.append(", href=");
        T.append(this.href);
        T.append(", size=");
        T.append(this.size);
        T.append(", forced=");
        T.append(this.forced);
        T.append(", navigateUrl=");
        T.append(this.navigateUrl);
        T.append(", downloadUrl=");
        T.append(this.downloadUrl);
        T.append(", fileHash=");
        return outline.m3654L(T, this.fileHash, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeString(this.lastVer);
        parcel.writeString(this.content);
        parcel.writeString(this.href);
        parcel.writeInt(this.size);
        parcel.writeByte(this.forced ? (byte) 1 : (byte) 0);
        parcel.writeString(this.navigateUrl);
        parcel.writeString(this.downloadUrl);
        parcel.writeString(this.fileHash);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AppUpdateInfo(android.os.Parcel r11) {
        /*
            r10 = this;
            java.lang.String r0 = "parcel"
            tencent.p703vs.C5964j.m2153e(r11, r0)
            java.lang.String r2 = r11.readString()
            tencent.p703vs.C5964j.m2155c(r2)
            java.lang.String r0 = "parcel.readString()!!"
            tencent.p703vs.C5964j.m2154d(r2, r0)
            java.lang.String r3 = r11.readString()
            tencent.p703vs.C5964j.m2155c(r3)
            tencent.p703vs.C5964j.m2154d(r3, r0)
            java.lang.String r4 = r11.readString()
            tencent.p703vs.C5964j.m2155c(r4)
            tencent.p703vs.C5964j.m2154d(r4, r0)
            int r5 = r11.readInt()
            byte r1 = r11.readByte()
            if (r1 == 0) goto L31
            r1 = 1
            goto L32
        L31:
            r1 = 0
        L32:
            r6 = r1
            java.lang.String r7 = r11.readString()
            tencent.p703vs.C5964j.m2155c(r7)
            tencent.p703vs.C5964j.m2154d(r7, r0)
            java.lang.String r8 = r11.readString()
            tencent.p703vs.C5964j.m2155c(r8)
            tencent.p703vs.C5964j.m2154d(r8, r0)
            java.lang.String r9 = r11.readString()
            tencent.p703vs.C5964j.m2155c(r9)
            tencent.p703vs.C5964j.m2154d(r9, r0)
            r1 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.api.model.AppUpdateInfo.<init>(android.os.Parcel):void");
    }
}
