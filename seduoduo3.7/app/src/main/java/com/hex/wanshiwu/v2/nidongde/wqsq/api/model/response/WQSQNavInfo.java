package com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WQSQNavInfo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQNavInfo */
/* loaded from: classes2.dex */
public final class WQSQNavInfo implements Parcelable {
    @NotNull
    public static final CREATOR CREATOR = new CREATOR(null);

    /* renamed from: id */
    public final int f31654id;
    @NotNull
    public final String title;
    public final int type;

    /* compiled from: WQSQNavInfo.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQNavInfo$CREATOR */
    /* loaded from: classes2.dex */
    public static final class CREATOR implements Parcelable.Creator<WQSQNavInfo> {
        public CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public WQSQNavInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m3923c(parcel, "parcel");
            return new WQSQNavInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public WQSQNavInfo[] newArray(int i) {
            return new WQSQNavInfo[i];
        }
    }

    public WQSQNavInfo(int i, @NotNull String title, int i2) {
        Intrinsics.m3923c(title, "title");
        this.f31654id = i;
        this.title = title;
        this.type = i2;
    }

    public static /* synthetic */ WQSQNavInfo copy$default(WQSQNavInfo wQSQNavInfo, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = wQSQNavInfo.f31654id;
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
        return this.f31654id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    public final int component3() {
        return this.type;
    }

    @NotNull
    public final WQSQNavInfo copy(int i, @NotNull String title, int i2) {
        Intrinsics.m3923c(title, "title");
        return new WQSQNavInfo(i, title, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQSQNavInfo)) {
            return false;
        }
        WQSQNavInfo wQSQNavInfo = (WQSQNavInfo) obj;
        return this.f31654id == wQSQNavInfo.f31654id && Intrinsics.m3933a((Object) this.title, (Object) wQSQNavInfo.title) && this.type == wQSQNavInfo.type;
    }

    public final int getId() {
        return this.f31654id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.f31654id).hashCode();
        hashCode2 = Integer.valueOf(this.type).hashCode();
        return (((hashCode * 31) + this.title.hashCode()) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "WQSQNavInfo(id=" + this.f31654id + ", title=" + this.title + ", type=" + this.type + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.m3923c(parcel, "parcel");
        parcel.writeInt(this.f31654id);
        parcel.writeString(this.title);
        parcel.writeInt(this.type);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public WQSQNavInfo(@org.jetbrains.annotations.NotNull android.os.Parcel r4) {
        /*
            r3 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.m3923c(r4, r0)
            int r0 = r4.readInt()
            java.lang.String r1 = r4.readString()
            kotlin.jvm.internal.Intrinsics.m3934a(r1)
            java.lang.String r2 = "parcel.readString()!!"
            kotlin.jvm.internal.Intrinsics.m3926b(r1, r2)
            int r4 = r4.readInt()
            r3.<init>(r0, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.wqsq.api.model.response.WQSQNavInfo.<init>(android.os.Parcel):void");
    }
}
