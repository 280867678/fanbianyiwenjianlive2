package com.qq.ssw.v2.nidongde.kuai_gou.api.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: KuaiGouConfig.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouStyle */
/* loaded from: classes.dex */
public final class KuaiGouStyle implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private final String name;
    private final String url;

    /* compiled from: KuaiGouConfig.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouStyle$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<KuaiGouStyle> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public KuaiGouStyle createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new KuaiGouStyle(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public KuaiGouStyle[] newArray(int i) {
            return new KuaiGouStyle[i];
        }
    }

    public KuaiGouStyle(String str, String str2) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.name = str;
        this.url = str2;
    }

    public static /* synthetic */ KuaiGouStyle copy$default(KuaiGouStyle kuaiGouStyle, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kuaiGouStyle.name;
        }
        if ((i & 2) != 0) {
            str2 = kuaiGouStyle.url;
        }
        return kuaiGouStyle.copy(str, str2);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.url;
    }

    public final KuaiGouStyle copy(String str, String str2) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new KuaiGouStyle(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KuaiGouStyle)) {
            return false;
        }
        KuaiGouStyle kuaiGouStyle = (KuaiGouStyle) obj;
        return C5964j.m2157a(this.name, kuaiGouStyle.name) && C5964j.m2157a(this.url, kuaiGouStyle.url);
    }

    public final String getName() {
        return this.name;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.url.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KuaiGouStyle(name=");
        T.append(this.name);
        T.append(", url=");
        return outline.m3654L(T, this.url, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeString(this.name);
        parcel.writeString(this.url);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public KuaiGouStyle(android.os.Parcel r3) {
        /*
            r2 = this;
            java.lang.String r0 = "parcel"
            tencent.p703vs.C5964j.m2153e(r3, r0)
            java.lang.String r0 = r3.readString()
            tencent.p703vs.C5964j.m2155c(r0)
            java.lang.String r1 = "parcel.readString()!!"
            tencent.p703vs.C5964j.m2154d(r0, r1)
            java.lang.String r3 = r3.readString()
            tencent.p703vs.C5964j.m2155c(r3)
            tencent.p703vs.C5964j.m2154d(r3, r1)
            r2.<init>(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.kuai_gou.api.model.response.KuaiGouStyle.<init>(android.os.Parcel):void");
    }
}
