package com.hex.wanshiwu.v2.nidongde.madou.api.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MDNavInfoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDNavInfo */
/* loaded from: classes2.dex */
public final class MDNavInfo implements Parcelable {
    @NotNull
    public static final CREATOR CREATOR = new CREATOR(null);
    @NotNull
    public final List<MDCategory> fnav;
    public final int nav_cid;
    public final int nav_id;
    public final int nav_random;
    public final int nav_state;
    @NotNull
    public final String nav_title;

    /* compiled from: MDNavInfoResponse.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDNavInfo$CREATOR */
    /* loaded from: classes2.dex */
    public static final class CREATOR implements Parcelable.Creator<MDNavInfo> {
        public CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public MDNavInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m3923c(parcel, "parcel");
            return new MDNavInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public MDNavInfo[] newArray(int i) {
            return new MDNavInfo[i];
        }
    }

    public MDNavInfo(int i, int i2, @NotNull String nav_title, int i3, int i4, @NotNull List<MDCategory> fnav) {
        Intrinsics.m3923c(nav_title, "nav_title");
        Intrinsics.m3923c(fnav, "fnav");
        this.nav_id = i;
        this.nav_random = i2;
        this.nav_title = nav_title;
        this.nav_cid = i3;
        this.nav_state = i4;
        this.fnav = fnav;
    }

    public static /* synthetic */ MDNavInfo copy$default(MDNavInfo mDNavInfo, int i, int i2, String str, int i3, int i4, List list, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = mDNavInfo.nav_id;
        }
        if ((i5 & 2) != 0) {
            i2 = mDNavInfo.nav_random;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            str = mDNavInfo.nav_title;
        }
        String str2 = str;
        if ((i5 & 8) != 0) {
            i3 = mDNavInfo.nav_cid;
        }
        int i7 = i3;
        if ((i5 & 16) != 0) {
            i4 = mDNavInfo.nav_state;
        }
        int i8 = i4;
        List<MDCategory> list2 = list;
        if ((i5 & 32) != 0) {
            list2 = mDNavInfo.fnav;
        }
        return mDNavInfo.copy(i, i6, str2, i7, i8, list2);
    }

    public final int component1() {
        return this.nav_id;
    }

    public final int component2() {
        return this.nav_random;
    }

    @NotNull
    public final String component3() {
        return this.nav_title;
    }

    public final int component4() {
        return this.nav_cid;
    }

    public final int component5() {
        return this.nav_state;
    }

    @NotNull
    public final List<MDCategory> component6() {
        return this.fnav;
    }

    @NotNull
    public final MDNavInfo copy(int i, int i2, @NotNull String nav_title, int i3, int i4, @NotNull List<MDCategory> fnav) {
        Intrinsics.m3923c(nav_title, "nav_title");
        Intrinsics.m3923c(fnav, "fnav");
        return new MDNavInfo(i, i2, nav_title, i3, i4, fnav);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDNavInfo)) {
            return false;
        }
        MDNavInfo mDNavInfo = (MDNavInfo) obj;
        return this.nav_id == mDNavInfo.nav_id && this.nav_random == mDNavInfo.nav_random && Intrinsics.m3933a((Object) this.nav_title, (Object) mDNavInfo.nav_title) && this.nav_cid == mDNavInfo.nav_cid && this.nav_state == mDNavInfo.nav_state && Intrinsics.m3933a(this.fnav, mDNavInfo.fnav);
    }

    @NotNull
    public final List<MDCategory> getFnav() {
        return this.fnav;
    }

    public final int getNav_cid() {
        return this.nav_cid;
    }

    public final int getNav_id() {
        return this.nav_id;
    }

    public final int getNav_random() {
        return this.nav_random;
    }

    public final int getNav_state() {
        return this.nav_state;
    }

    @NotNull
    public final String getNav_title() {
        return this.nav_title;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        hashCode = Integer.valueOf(this.nav_id).hashCode();
        hashCode2 = Integer.valueOf(this.nav_random).hashCode();
        hashCode3 = Integer.valueOf(this.nav_cid).hashCode();
        hashCode4 = Integer.valueOf(this.nav_state).hashCode();
        return (((((((((hashCode * 31) + hashCode2) * 31) + this.nav_title.hashCode()) * 31) + hashCode3) * 31) + hashCode4) * 31) + this.fnav.hashCode();
    }

    @NotNull
    public String toString() {
        return "MDNavInfo(nav_id=" + this.nav_id + ", nav_random=" + this.nav_random + ", nav_title=" + this.nav_title + ", nav_cid=" + this.nav_cid + ", nav_state=" + this.nav_state + ", fnav=" + this.fnav + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.m3923c(parcel, "parcel");
        parcel.writeInt(this.nav_id);
        parcel.writeInt(this.nav_random);
        parcel.writeString(this.nav_title);
        parcel.writeInt(this.nav_cid);
        parcel.writeInt(this.nav_state);
        parcel.writeTypedList(this.fnav);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MDNavInfo(@org.jetbrains.annotations.NotNull android.os.Parcel r9) {
        /*
            r8 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.m3923c(r9, r0)
            int r2 = r9.readInt()
            int r3 = r9.readInt()
            java.lang.String r4 = r9.readString()
            kotlin.jvm.internal.Intrinsics.m3934a(r4)
            java.lang.String r0 = "parcel.readString()!!"
            kotlin.jvm.internal.Intrinsics.m3926b(r4, r0)
            int r5 = r9.readInt()
            int r6 = r9.readInt()
            com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDCategory$CREATOR r0 = com.hex.wanshiwu.p345v2.nidongde.madou.api.model.response.MDCategory.CREATOR
            java.util.ArrayList r7 = r9.createTypedArrayList(r0)
            kotlin.jvm.internal.Intrinsics.m3934a(r7)
            java.lang.String r9 = "parcel.createTypedArrayList(MDCategory)!!"
            kotlin.jvm.internal.Intrinsics.m3926b(r7, r9)
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.madou.api.model.response.MDNavInfo.<init>(android.os.Parcel):void");
    }
}
