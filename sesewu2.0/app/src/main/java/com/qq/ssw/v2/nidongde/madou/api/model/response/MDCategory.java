package com.qq.ssw.v2.nidongde.madou.api.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: MDCategory.kt */
/* renamed from: com.qq.ssw.v2.nidongde.madou.api.model.response.MDCategory */
/* loaded from: classes.dex */
public final class MDCategory implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private final String nav_title;

    /* compiled from: MDCategory.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.madou.api.model.response.MDCategory$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<MDCategory> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MDCategory createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new MDCategory(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MDCategory[] newArray(int i) {
            return new MDCategory[i];
        }
    }

    public MDCategory(String str) {
        C5964j.m2153e(str, "nav_title");
        this.nav_title = str;
    }

    public static /* synthetic */ MDCategory copy$default(MDCategory mDCategory, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mDCategory.nav_title;
        }
        return mDCategory.copy(str);
    }

    public final String component1() {
        return this.nav_title;
    }

    public final MDCategory copy(String str) {
        C5964j.m2153e(str, "nav_title");
        return new MDCategory(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MDCategory) && C5964j.m2157a(this.nav_title, ((MDCategory) obj).nav_title);
    }

    public final String getNav_title() {
        return this.nav_title;
    }

    public int hashCode() {
        return this.nav_title.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("MDCategory(nav_title="), this.nav_title, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeString(this.nav_title);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MDCategory(android.os.Parcel r2) {
        /*
            r1 = this;
            java.lang.String r0 = "parcel"
            tencent.p703vs.C5964j.m2153e(r2, r0)
            java.lang.String r2 = r2.readString()
            tencent.p703vs.C5964j.m2155c(r2)
            java.lang.String r0 = "parcel.readString()!!"
            tencent.p703vs.C5964j.m2154d(r2, r0)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.madou.api.model.response.MDCategory.<init>(android.os.Parcel):void");
    }
}
