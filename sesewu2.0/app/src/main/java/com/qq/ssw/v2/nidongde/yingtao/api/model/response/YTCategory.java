package com.qq.ssw.v2.nidongde.yingtao.api.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: YTCategory.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTCategory */
/* loaded from: classes.dex */
public final class YTCategory implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);

    /* renamed from: id */
    private final int f3087id;
    private final String name;

    /* compiled from: YTCategory.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTCategory$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<YTCategory> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public YTCategory createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new YTCategory(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public YTCategory[] newArray(int i) {
            return new YTCategory[i];
        }
    }

    public YTCategory(int i, String str) {
        C5964j.m2153e(str, "name");
        this.f3087id = i;
        this.name = str;
    }

    public static /* synthetic */ YTCategory copy$default(YTCategory yTCategory, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = yTCategory.f3087id;
        }
        if ((i2 & 2) != 0) {
            str = yTCategory.name;
        }
        return yTCategory.copy(i, str);
    }

    public final int component1() {
        return this.f3087id;
    }

    public final String component2() {
        return this.name;
    }

    public final YTCategory copy(int i, String str) {
        C5964j.m2153e(str, "name");
        return new YTCategory(i, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YTCategory)) {
            return false;
        }
        YTCategory yTCategory = (YTCategory) obj;
        return this.f3087id == yTCategory.f3087id && C5964j.m2157a(this.name, yTCategory.name);
    }

    public final int getId() {
        return this.f3087id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + (Integer.hashCode(this.f3087id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YTCategory(id=");
        T.append(this.f3087id);
        T.append(", name=");
        return outline.m3654L(T, this.name, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeInt(this.f3087id);
        parcel.writeString(this.name);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public YTCategory(android.os.Parcel r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.yingtao.api.model.response.YTCategory.<init>(android.os.Parcel):void");
    }
}
