package com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NingMengStyle.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengLabel */
/* loaded from: classes2.dex */
public final class NingMengLabel implements Parcelable {
    @NotNull
    public static final CREATOR CREATOR = new CREATOR(null);
    public final int vlId;
    @NotNull
    public final String vlName;

    /* compiled from: NingMengStyle.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengLabel$CREATOR */
    /* loaded from: classes2.dex */
    public static final class CREATOR implements Parcelable.Creator<NingMengLabel> {
        public CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public NingMengLabel createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m3923c(parcel, "parcel");
            return new NingMengLabel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public NingMengLabel[] newArray(int i) {
            return new NingMengLabel[i];
        }
    }

    public NingMengLabel(int i, @NotNull String vlName) {
        Intrinsics.m3923c(vlName, "vlName");
        this.vlId = i;
        this.vlName = vlName;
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

    @NotNull
    public final String component2() {
        return this.vlName;
    }

    @NotNull
    public final NingMengLabel copy(int i, @NotNull String vlName) {
        Intrinsics.m3923c(vlName, "vlName");
        return new NingMengLabel(i, vlName);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NingMengLabel)) {
            return false;
        }
        NingMengLabel ningMengLabel = (NingMengLabel) obj;
        return this.vlId == ningMengLabel.vlId && Intrinsics.m3933a((Object) this.vlName, (Object) ningMengLabel.vlName);
    }

    public final int getVlId() {
        return this.vlId;
    }

    @NotNull
    public final String getVlName() {
        return this.vlName;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.vlId).hashCode();
        return (hashCode * 31) + this.vlName.hashCode();
    }

    @NotNull
    public String toString() {
        return "NingMengLabel(vlId=" + this.vlId + ", vlName=" + this.vlName + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.m3923c(parcel, "parcel");
        parcel.writeInt(this.vlId);
        parcel.writeString(this.vlName);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public NingMengLabel(@org.jetbrains.annotations.NotNull android.os.Parcel r3) {
        /*
            r2 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.m3923c(r3, r0)
            int r0 = r3.readInt()
            java.lang.String r3 = r3.readString()
            kotlin.jvm.internal.Intrinsics.m3934a(r3)
            java.lang.String r1 = "parcel.readString()!!"
            kotlin.jvm.internal.Intrinsics.m3926b(r3, r1)
            r2.<init>(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.ningmeng.api.model.response.NingMengLabel.<init>(android.os.Parcel):void");
    }
}
