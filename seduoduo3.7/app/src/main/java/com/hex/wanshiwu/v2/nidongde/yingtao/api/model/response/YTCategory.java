package com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YTCategory.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTCategory */
/* loaded from: classes2.dex */
public final class YTCategory implements Parcelable {
    @NotNull
    public static final CREATOR CREATOR = new CREATOR(null);

    /* renamed from: id */
    public final int f32050id;
    @NotNull
    public final String name;

    /* compiled from: YTCategory.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTCategory$CREATOR */
    /* loaded from: classes2.dex */
    public static final class CREATOR implements Parcelable.Creator<YTCategory> {
        public CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public YTCategory createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m3923c(parcel, "parcel");
            return new YTCategory(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public YTCategory[] newArray(int i) {
            return new YTCategory[i];
        }
    }

    public YTCategory(int i, @NotNull String name) {
        Intrinsics.m3923c(name, "name");
        this.f32050id = i;
        this.name = name;
    }

    public static /* synthetic */ YTCategory copy$default(YTCategory yTCategory, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = yTCategory.f32050id;
        }
        if ((i2 & 2) != 0) {
            str = yTCategory.name;
        }
        return yTCategory.copy(i, str);
    }

    public final int component1() {
        return this.f32050id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final YTCategory copy(int i, @NotNull String name) {
        Intrinsics.m3923c(name, "name");
        return new YTCategory(i, name);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YTCategory)) {
            return false;
        }
        YTCategory yTCategory = (YTCategory) obj;
        return this.f32050id == yTCategory.f32050id && Intrinsics.m3933a((Object) this.name, (Object) yTCategory.name);
    }

    public final int getId() {
        return this.f32050id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f32050id).hashCode();
        return (hashCode * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "YTCategory(id=" + this.f32050id + ", name=" + this.name + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.m3923c(parcel, "parcel");
        parcel.writeInt(this.f32050id);
        parcel.writeString(this.name);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public YTCategory(@org.jetbrains.annotations.NotNull android.os.Parcel r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.yingtao.api.model.response.YTCategory.<init>(android.os.Parcel):void");
    }
}
