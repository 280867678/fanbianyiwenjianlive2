package com.hex.wanshiwu.v2.nidongde.p357hg.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HGChannelModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.api.model.HGChannelModel */
/* loaded from: classes2.dex */
public final class HGChannelModel implements Parcelable {
    @NotNull
    public static final CREATOR CREATOR = new CREATOR(null);
    @Nullable
    public final Boolean hasSelection;

    /* renamed from: id */
    public final int f29862id;
    @NotNull
    public final String name;
    public final int showType;

    /* compiled from: HGChannelModel.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.hg.api.model.HGChannelModel$CREATOR */
    /* loaded from: classes2.dex */
    public static final class CREATOR implements Parcelable.Creator<HGChannelModel> {
        public CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public HGChannelModel createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m3923c(parcel, "parcel");
            return new HGChannelModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public HGChannelModel[] newArray(int i) {
            return new HGChannelModel[i];
        }
    }

    public HGChannelModel(@Nullable Boolean bool, int i, @NotNull String name, int i2) {
        Intrinsics.m3923c(name, "name");
        this.hasSelection = bool;
        this.f29862id = i;
        this.name = name;
        this.showType = i2;
    }

    public static /* synthetic */ HGChannelModel copy$default(HGChannelModel hGChannelModel, Boolean bool, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            bool = hGChannelModel.hasSelection;
        }
        if ((i3 & 2) != 0) {
            i = hGChannelModel.f29862id;
        }
        if ((i3 & 4) != 0) {
            str = hGChannelModel.name;
        }
        if ((i3 & 8) != 0) {
            i2 = hGChannelModel.showType;
        }
        return hGChannelModel.copy(bool, i, str, i2);
    }

    @Nullable
    public final Boolean component1() {
        return this.hasSelection;
    }

    public final int component2() {
        return this.f29862id;
    }

    @NotNull
    public final String component3() {
        return this.name;
    }

    public final int component4() {
        return this.showType;
    }

    @NotNull
    public final HGChannelModel copy(@Nullable Boolean bool, int i, @NotNull String name, int i2) {
        Intrinsics.m3923c(name, "name");
        return new HGChannelModel(bool, i, name, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HGChannelModel)) {
            return false;
        }
        HGChannelModel hGChannelModel = (HGChannelModel) obj;
        return Intrinsics.m3933a(this.hasSelection, hGChannelModel.hasSelection) && this.f29862id == hGChannelModel.f29862id && Intrinsics.m3933a((Object) this.name, (Object) hGChannelModel.name) && this.showType == hGChannelModel.showType;
    }

    @Nullable
    public final Boolean getHasSelection() {
        return this.hasSelection;
    }

    public final int getId() {
        return this.f29862id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getShowType() {
        return this.showType;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        Boolean bool = this.hasSelection;
        int hashCode3 = bool == null ? 0 : bool.hashCode();
        hashCode = Integer.valueOf(this.f29862id).hashCode();
        hashCode2 = Integer.valueOf(this.showType).hashCode();
        return (((((hashCode3 * 31) + hashCode) * 31) + this.name.hashCode()) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "HGChannelModel(hasSelection=" + this.hasSelection + ", id=" + this.f29862id + ", name=" + this.name + ", showType=" + this.showType + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.m3923c(parcel, "parcel");
        parcel.writeValue(this.hasSelection);
        parcel.writeInt(this.f29862id);
        parcel.writeString(this.name);
        parcel.writeInt(this.showType);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public HGChannelModel(@org.jetbrains.annotations.NotNull android.os.Parcel r5) {
        /*
            r4 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.m3923c(r5, r0)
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
            kotlin.jvm.internal.Intrinsics.m3934a(r2)
            java.lang.String r3 = "parcel.readString()!!"
            kotlin.jvm.internal.Intrinsics.m3926b(r2, r3)
            int r5 = r5.readInt()
            r4.<init>(r0, r1, r2, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.p357hg.api.model.HGChannelModel.<init>(android.os.Parcel):void");
    }
}
