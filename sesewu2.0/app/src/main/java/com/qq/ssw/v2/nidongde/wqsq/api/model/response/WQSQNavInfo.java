package com.qq.ssw.v2.nidongde.wqsq.api.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: WQSQNavInfo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQNavInfo */
/* loaded from: classes.dex */
public final class WQSQNavInfo implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);

    /* renamed from: id */
    private final int f3018id;
    private final String title;
    private final int type;

    /* compiled from: WQSQNavInfo.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQNavInfo$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<WQSQNavInfo> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WQSQNavInfo createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new WQSQNavInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WQSQNavInfo[] newArray(int i) {
            return new WQSQNavInfo[i];
        }
    }

    public WQSQNavInfo(int i, String str, int i2) {
        C5964j.m2153e(str, "title");
        this.f3018id = i;
        this.title = str;
        this.type = i2;
    }

    public static /* synthetic */ WQSQNavInfo copy$default(WQSQNavInfo wQSQNavInfo, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = wQSQNavInfo.f3018id;
        }
        if ((i3 & 2) != 0) {
            str = wQSQNavInfo.title;
        }
        if ((i3 & 4) != 0) {
            i2 = wQSQNavInfo.type;
        }
        return wQSQNavInfo.copy(i, str, i2);
    }

    public final int component1() {
        return this.f3018id;
    }

    public final String component2() {
        return this.title;
    }

    public final int component3() {
        return this.type;
    }

    public final WQSQNavInfo copy(int i, String str, int i2) {
        C5964j.m2153e(str, "title");
        return new WQSQNavInfo(i, str, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQSQNavInfo)) {
            return false;
        }
        WQSQNavInfo wQSQNavInfo = (WQSQNavInfo) obj;
        return this.f3018id == wQSQNavInfo.f3018id && C5964j.m2157a(this.title, wQSQNavInfo.title) && this.type == wQSQNavInfo.type;
    }

    public final int getId() {
        return this.f3018id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return Integer.hashCode(this.type) + outline.m3647S(this.title, Integer.hashCode(this.f3018id) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("WQSQNavInfo(id=");
        T.append(this.f3018id);
        T.append(", title=");
        T.append(this.title);
        T.append(", type=");
        return outline.m3658H(T, this.type, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeInt(this.f3018id);
        parcel.writeString(this.title);
        parcel.writeInt(this.type);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public WQSQNavInfo(android.os.Parcel r4) {
        /*
            r3 = this;
            java.lang.String r0 = "parcel"
            tencent.p703vs.C5964j.m2153e(r4, r0)
            int r0 = r4.readInt()
            java.lang.String r1 = r4.readString()
            tencent.p703vs.C5964j.m2155c(r1)
            java.lang.String r2 = "parcel.readString()!!"
            tencent.p703vs.C5964j.m2154d(r1, r2)
            int r4 = r4.readInt()
            r3.<init>(r0, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.wqsq.api.model.response.WQSQNavInfo.<init>(android.os.Parcel):void");
    }
}
