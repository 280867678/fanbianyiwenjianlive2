package com.qq.ssw.v2.nidongde.ningmeng.api.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: NingMengStyle.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengLabel */
/* loaded from: classes.dex */
public final class NingMengLabel implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private final int vlId;
    private final String vlName;

    /* compiled from: NingMengStyle.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengLabel$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<NingMengLabel> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NingMengLabel createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new NingMengLabel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NingMengLabel[] newArray(int i) {
            return new NingMengLabel[i];
        }
    }

    public NingMengLabel(int i, String str) {
        C5964j.m2153e(str, "vlName");
        this.vlId = i;
        this.vlName = str;
    }

    public static /* synthetic */ NingMengLabel copy$default(NingMengLabel ningMengLabel, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = ningMengLabel.vlId;
        }
        if ((i2 & 2) != 0) {
            str = ningMengLabel.vlName;
        }
        return ningMengLabel.copy(i, str);
    }

    public final int component1() {
        return this.vlId;
    }

    public final String component2() {
        return this.vlName;
    }

    public final NingMengLabel copy(int i, String str) {
        C5964j.m2153e(str, "vlName");
        return new NingMengLabel(i, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NingMengLabel)) {
            return false;
        }
        NingMengLabel ningMengLabel = (NingMengLabel) obj;
        return this.vlId == ningMengLabel.vlId && C5964j.m2157a(this.vlName, ningMengLabel.vlName);
    }

    public final int getVlId() {
        return this.vlId;
    }

    public final String getVlName() {
        return this.vlName;
    }

    public int hashCode() {
        return this.vlName.hashCode() + (Integer.hashCode(this.vlId) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("NingMengLabel(vlId=");
        T.append(this.vlId);
        T.append(", vlName=");
        return outline.m3654L(T, this.vlName, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeInt(this.vlId);
        parcel.writeString(this.vlName);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public NingMengLabel(android.os.Parcel r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.ningmeng.api.model.response.NingMengLabel.<init>(android.os.Parcel):void");
    }
}
