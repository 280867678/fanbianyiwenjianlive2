package com.hex.wanshiwu.v2.nidongde.madou.api.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MDCategory.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDCategory */
/* loaded from: classes2.dex */
public final class MDCategory implements Parcelable {
    @NotNull
    public static final CREATOR CREATOR = new CREATOR(null);
    @NotNull
    public final String nav_title;

    /* compiled from: MDCategory.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDCategory$CREATOR */
    /* loaded from: classes2.dex */
    public static final class CREATOR implements Parcelable.Creator<MDCategory> {
        public CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public MDCategory createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m3923c(parcel, "parcel");
            return new MDCategory(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public MDCategory[] newArray(int i) {
            return new MDCategory[i];
        }
    }

    public MDCategory(@NotNull String nav_title) {
        Intrinsics.m3923c(nav_title, "nav_title");
        this.nav_title = nav_title;
    }

    public static /* synthetic */ MDCategory copy$default(MDCategory mDCategory, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mDCategory.nav_title;
        }
        return mDCategory.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.nav_title;
    }

    @NotNull
    public final MDCategory copy(@NotNull String nav_title) {
        Intrinsics.m3923c(nav_title, "nav_title");
        return new MDCategory(nav_title);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MDCategory) && Intrinsics.m3933a((Object) this.nav_title, (Object) ((MDCategory) obj).nav_title);
    }

    @NotNull
    public final String getNav_title() {
        return this.nav_title;
    }

    public int hashCode() {
        return this.nav_title.hashCode();
    }

    @NotNull
    public String toString() {
        return "MDCategory(nav_title=" + this.nav_title + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.m3923c(parcel, "parcel");
        parcel.writeString(this.nav_title);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MDCategory(@org.jetbrains.annotations.NotNull android.os.Parcel r2) {
        /*
            r1 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.m3923c(r2, r0)
            java.lang.String r2 = r2.readString()
            kotlin.jvm.internal.Intrinsics.m3934a(r2)
            java.lang.String r0 = "parcel.readString()!!"
            kotlin.jvm.internal.Intrinsics.m3926b(r2, r0)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.madou.api.model.response.MDCategory.<init>(android.os.Parcel):void");
    }
}
