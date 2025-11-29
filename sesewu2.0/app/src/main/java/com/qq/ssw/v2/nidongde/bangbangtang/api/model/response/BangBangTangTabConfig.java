package com.qq.ssw.v2.nidongde.bangbangtang.api.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: BangBangTangTabConfig.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangTangTabConfig */
/* loaded from: classes.dex */
public final class BangBangTangTabConfig implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);

    /* renamed from: id */
    private final int f2717id;
    private final String name;
    private final int requestType;

    /* compiled from: BangBangTangTabConfig.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangTangTabConfig$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<BangBangTangTabConfig> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BangBangTangTabConfig createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new BangBangTangTabConfig(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BangBangTangTabConfig[] newArray(int i) {
            return new BangBangTangTabConfig[i];
        }
    }

    public BangBangTangTabConfig(int i, int i2, String str) {
        C5964j.m2153e(str, "name");
        this.requestType = i;
        this.f2717id = i2;
        this.name = str;
    }

    public static /* synthetic */ BangBangTangTabConfig copy$default(BangBangTangTabConfig bangBangTangTabConfig, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = bangBangTangTabConfig.requestType;
        }
        if ((i3 & 2) != 0) {
            i2 = bangBangTangTabConfig.f2717id;
        }
        if ((i3 & 4) != 0) {
            str = bangBangTangTabConfig.name;
        }
        return bangBangTangTabConfig.copy(i, i2, str);
    }

    public final int component1() {
        return this.requestType;
    }

    public final int component2() {
        return this.f2717id;
    }

    public final String component3() {
        return this.name;
    }

    public final BangBangTangTabConfig copy(int i, int i2, String str) {
        C5964j.m2153e(str, "name");
        return new BangBangTangTabConfig(i, i2, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BangBangTangTabConfig)) {
            return false;
        }
        BangBangTangTabConfig bangBangTangTabConfig = (BangBangTangTabConfig) obj;
        return this.requestType == bangBangTangTabConfig.requestType && this.f2717id == bangBangTangTabConfig.f2717id && C5964j.m2157a(this.name, bangBangTangTabConfig.name);
    }

    public final int getId() {
        return this.f2717id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getRequestType() {
        return this.requestType;
    }

    public int hashCode() {
        return this.name.hashCode() + outline.m3637b(this.f2717id, Integer.hashCode(this.requestType) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("BangBangTangTabConfig(requestType=");
        T.append(this.requestType);
        T.append(", id=");
        T.append(this.f2717id);
        T.append(", name=");
        return outline.m3654L(T, this.name, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeInt(this.requestType);
        parcel.writeInt(this.f2717id);
        parcel.writeString(this.name);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public BangBangTangTabConfig(android.os.Parcel r4) {
        /*
            r3 = this;
            java.lang.String r0 = "parcel"
            tencent.p703vs.C5964j.m2153e(r4, r0)
            int r0 = r4.readInt()
            int r1 = r4.readInt()
            java.lang.String r4 = r4.readString()
            tencent.p703vs.C5964j.m2155c(r4)
            java.lang.String r2 = "parcel.readString()!!"
            tencent.p703vs.C5964j.m2154d(r4, r2)
            r3.<init>(r0, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.bangbangtang.api.model.response.BangBangTangTabConfig.<init>(android.os.Parcel):void");
    }
}
