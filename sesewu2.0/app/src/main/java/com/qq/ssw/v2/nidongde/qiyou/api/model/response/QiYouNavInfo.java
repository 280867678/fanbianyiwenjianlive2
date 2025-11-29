package com.qq.ssw.v2.nidongde.qiyou.api.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: QiYouNavInfo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouNavInfo */
/* loaded from: classes.dex */
public final class QiYouNavInfo implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);

    /* renamed from: id */
    private final int f2917id;
    private final String name;

    /* compiled from: QiYouNavInfo.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouNavInfo$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<QiYouNavInfo> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QiYouNavInfo createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new QiYouNavInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QiYouNavInfo[] newArray(int i) {
            return new QiYouNavInfo[i];
        }
    }

    public QiYouNavInfo(int i, String str) {
        C5964j.m2153e(str, "name");
        this.f2917id = i;
        this.name = str;
    }

    public static /* synthetic */ QiYouNavInfo copy$default(QiYouNavInfo qiYouNavInfo, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = qiYouNavInfo.f2917id;
        }
        if ((i2 & 2) != 0) {
            str = qiYouNavInfo.name;
        }
        return qiYouNavInfo.copy(i, str);
    }

    public final int component1() {
        return this.f2917id;
    }

    public final String component2() {
        return this.name;
    }

    public final QiYouNavInfo copy(int i, String str) {
        C5964j.m2153e(str, "name");
        return new QiYouNavInfo(i, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QiYouNavInfo)) {
            return false;
        }
        QiYouNavInfo qiYouNavInfo = (QiYouNavInfo) obj;
        return this.f2917id == qiYouNavInfo.f2917id && C5964j.m2157a(this.name, qiYouNavInfo.name);
    }

    public final int getId() {
        return this.f2917id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + (Integer.hashCode(this.f2917id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("QiYouNavInfo(id=");
        T.append(this.f2917id);
        T.append(", name=");
        return outline.m3654L(T, this.name, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeInt(this.f2917id);
        parcel.writeString(this.name);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public QiYouNavInfo(android.os.Parcel r3) {
        /*
            r2 = this;
            java.lang.String r0 = "parcel"
            tencent.p703vs.C5964j.m2153e(r3, r0)
            int r0 = r3.readInt()
            java.lang.String r3 = r3.readString()
            tencent.p703vs.C5964j.m2155c(r3)
            java.lang.String r1 = "parcel.readString()!!"
            tencent.p703vs.C5964j.m2154d(r3, r1)
            r2.<init>(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.qiyou.api.model.response.QiYouNavInfo.<init>(android.os.Parcel):void");
    }
}
