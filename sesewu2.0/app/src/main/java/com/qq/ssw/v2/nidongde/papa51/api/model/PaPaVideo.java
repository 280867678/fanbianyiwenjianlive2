package com.qq.ssw.v2.nidongde.papa51.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: PaPaMainTabVideoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideo */
/* loaded from: classes.dex */
public final class PaPaVideo implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private final String v_cover;
    private final String v_duration;
    private final int v_id;
    private final String v_title;

    /* compiled from: PaPaMainTabVideoResponse.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideo$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<PaPaVideo> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PaPaVideo createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new PaPaVideo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PaPaVideo[] newArray(int i) {
            return new PaPaVideo[i];
        }
    }

    public PaPaVideo(int i, String str, String str2, String str3) {
        outline.m3612n0(str, "v_title", str2, "v_cover", str3, "v_duration");
        this.v_id = i;
        this.v_title = str;
        this.v_cover = str2;
        this.v_duration = str3;
    }

    public static /* synthetic */ PaPaVideo copy$default(PaPaVideo paPaVideo, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = paPaVideo.v_id;
        }
        if ((i2 & 2) != 0) {
            str = paPaVideo.v_title;
        }
        if ((i2 & 4) != 0) {
            str2 = paPaVideo.v_cover;
        }
        if ((i2 & 8) != 0) {
            str3 = paPaVideo.v_duration;
        }
        return paPaVideo.copy(i, str, str2, str3);
    }

    public final int component1() {
        return this.v_id;
    }

    public final String component2() {
        return this.v_title;
    }

    public final String component3() {
        return this.v_cover;
    }

    public final String component4() {
        return this.v_duration;
    }

    public final PaPaVideo copy(int i, String str, String str2, String str3) {
        C5964j.m2153e(str, "v_title");
        C5964j.m2153e(str2, "v_cover");
        C5964j.m2153e(str3, "v_duration");
        return new PaPaVideo(i, str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaPaVideo)) {
            return false;
        }
        PaPaVideo paPaVideo = (PaPaVideo) obj;
        return this.v_id == paPaVideo.v_id && C5964j.m2157a(this.v_title, paPaVideo.v_title) && C5964j.m2157a(this.v_cover, paPaVideo.v_cover) && C5964j.m2157a(this.v_duration, paPaVideo.v_duration);
    }

    public final String getV_cover() {
        return this.v_cover;
    }

    public final String getV_duration() {
        return this.v_duration;
    }

    public final int getV_id() {
        return this.v_id;
    }

    public final String getV_title() {
        return this.v_title;
    }

    public int hashCode() {
        return this.v_duration.hashCode() + outline.m3647S(this.v_cover, outline.m3647S(this.v_title, Integer.hashCode(this.v_id) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("PaPaVideo(v_id=");
        T.append(this.v_id);
        T.append(", v_title=");
        T.append(this.v_title);
        T.append(", v_cover=");
        T.append(this.v_cover);
        T.append(", v_duration=");
        return outline.m3654L(T, this.v_duration, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeInt(this.v_id);
        parcel.writeString(this.v_title);
        parcel.writeString(this.v_cover);
        parcel.writeString(this.v_duration);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public PaPaVideo(android.os.Parcel r5) {
        /*
            r4 = this;
            java.lang.String r0 = "parcel"
            tencent.p703vs.C5964j.m2153e(r5, r0)
            int r0 = r5.readInt()
            java.lang.String r1 = r5.readString()
            tencent.p703vs.C5964j.m2155c(r1)
            java.lang.String r2 = "parcel.readString()!!"
            tencent.p703vs.C5964j.m2154d(r1, r2)
            java.lang.String r3 = r5.readString()
            tencent.p703vs.C5964j.m2155c(r3)
            tencent.p703vs.C5964j.m2154d(r3, r2)
            java.lang.String r5 = r5.readString()
            tencent.p703vs.C5964j.m2155c(r5)
            tencent.p703vs.C5964j.m2154d(r5, r2)
            r4.<init>(r0, r1, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.papa51.api.model.PaPaVideo.<init>(android.os.Parcel):void");
    }
}
