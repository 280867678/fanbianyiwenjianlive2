package com.qq.ssw.v2.nidongde.p009hg.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: HGChannelModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hg.api.model.HGChannelModel */
/* loaded from: classes.dex */
public final class HGChannelModel implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private final Boolean hasSelection;

    /* renamed from: id */
    private final int f2752id;
    private final String name;
    private final int showType;

    /* compiled from: HGChannelModel.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.hg.api.model.HGChannelModel$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<HGChannelModel> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HGChannelModel createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new HGChannelModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HGChannelModel[] newArray(int i) {
            return new HGChannelModel[i];
        }
    }

    public HGChannelModel(Boolean bool, int i, String str, int i2) {
        C5964j.m2153e(str, "name");
        this.hasSelection = bool;
        this.f2752id = i;
        this.name = str;
        this.showType = i2;
    }

    public static /* synthetic */ HGChannelModel copy$default(HGChannelModel hGChannelModel, Boolean bool, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            bool = hGChannelModel.hasSelection;
        }
        if ((i3 & 2) != 0) {
            i = hGChannelModel.f2752id;
        }
        if ((i3 & 4) != 0) {
            str = hGChannelModel.name;
        }
        if ((i3 & 8) != 0) {
            i2 = hGChannelModel.showType;
        }
        return hGChannelModel.copy(bool, i, str, i2);
    }

    public final Boolean component1() {
        return this.hasSelection;
    }

    public final int component2() {
        return this.f2752id;
    }

    public final String component3() {
        return this.name;
    }

    public final int component4() {
        return this.showType;
    }

    public final HGChannelModel copy(Boolean bool, int i, String str, int i2) {
        C5964j.m2153e(str, "name");
        return new HGChannelModel(bool, i, str, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HGChannelModel)) {
            return false;
        }
        HGChannelModel hGChannelModel = (HGChannelModel) obj;
        return C5964j.m2157a(this.hasSelection, hGChannelModel.hasSelection) && this.f2752id == hGChannelModel.f2752id && C5964j.m2157a(this.name, hGChannelModel.name) && this.showType == hGChannelModel.showType;
    }

    public final Boolean getHasSelection() {
        return this.hasSelection;
    }

    public final int getId() {
        return this.f2752id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getShowType() {
        return this.showType;
    }

    public int hashCode() {
        Boolean bool = this.hasSelection;
        return Integer.hashCode(this.showType) + outline.m3647S(this.name, outline.m3637b(this.f2752id, (bool == null ? 0 : bool.hashCode()) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HGChannelModel(hasSelection=");
        T.append(this.hasSelection);
        T.append(", id=");
        T.append(this.f2752id);
        T.append(", name=");
        T.append(this.name);
        T.append(", showType=");
        return outline.m3658H(T, this.showType, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeValue(this.hasSelection);
        parcel.writeInt(this.f2752id);
        parcel.writeString(this.name);
        parcel.writeInt(this.showType);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public HGChannelModel(android.os.Parcel r5) {
        /*
            r4 = this;
            java.lang.String r0 = "parcel"
            tencent.p703vs.C5964j.m2153e(r5, r0)
            java.lang.Class r0 = java.lang.Boolean.TYPE
            java.lang.ClassLoader r0 = r0.getClassLoader()
            java.lang.Object r0 = r5.readValue(r0)
            boolean r1 = r0 instanceof java.lang.Boolean
            if (r1 == 0) goto L16
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            goto L17
        L16:
            r0 = 0
        L17:
            int r1 = r5.readInt()
            java.lang.String r2 = r5.readString()
            tencent.p703vs.C5964j.m2155c(r2)
            java.lang.String r3 = "parcel.readString()!!"
            tencent.p703vs.C5964j.m2154d(r2, r3)
            int r5 = r5.readInt()
            r4.<init>(r0, r1, r2, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.p009hg.api.model.HGChannelModel.<init>(android.os.Parcel):void");
    }
}
