package com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KSTabResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.api.model.response.KSTab */
/* loaded from: classes2.dex */
public final class KSTab implements Parcelable {
    @NotNull
    public static final CREATOR CREATOR = new CREATOR(null);
    @Nullable
    public String api;
    @NotNull
    public final String name;
    @NotNull
    public final String params;
    @NotNull
    public final String type;

    /* compiled from: KSTabResponse.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ks.api.model.response.KSTab$CREATOR */
    /* loaded from: classes2.dex */
    public static final class CREATOR implements Parcelable.Creator<KSTab> {
        public CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public KSTab createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m3923c(parcel, "parcel");
            return new KSTab(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public KSTab[] newArray(int i) {
            return new KSTab[i];
        }
    }

    public KSTab(@NotNull String name, @NotNull String type, @Nullable String str, @NotNull String params) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(type, "type");
        Intrinsics.m3923c(params, "params");
        this.name = name;
        this.type = type;
        this.api = str;
        this.params = params;
    }

    public static /* synthetic */ KSTab copy$default(KSTab kSTab, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kSTab.name;
        }
        if ((i & 2) != 0) {
            str2 = kSTab.type;
        }
        if ((i & 4) != 0) {
            str3 = kSTab.api;
        }
        if ((i & 8) != 0) {
            str4 = kSTab.params;
        }
        return kSTab.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.type;
    }

    @Nullable
    public final String component3() {
        return this.api;
    }

    @NotNull
    public final String component4() {
        return this.params;
    }

    @NotNull
    public final KSTab copy(@NotNull String name, @NotNull String type, @Nullable String str, @NotNull String params) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(type, "type");
        Intrinsics.m3923c(params, "params");
        return new KSTab(name, type, str, params);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KSTab)) {
            return false;
        }
        KSTab kSTab = (KSTab) obj;
        return Intrinsics.m3933a((Object) this.name, (Object) kSTab.name) && Intrinsics.m3933a((Object) this.type, (Object) kSTab.type) && Intrinsics.m3933a((Object) this.api, (Object) kSTab.api) && Intrinsics.m3933a((Object) this.params, (Object) kSTab.params);
    }

    @Nullable
    public final String getApi() {
        return this.api;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getParams() {
        return this.params;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = ((this.name.hashCode() * 31) + this.type.hashCode()) * 31;
        String str = this.api;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.params.hashCode();
    }

    public final void setApi(@Nullable String str) {
        this.api = str;
    }

    @NotNull
    public String toString() {
        return "KSTab(name=" + this.name + ", type=" + this.type + ", api=" + ((Object) this.api) + ", params=" + this.params + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.m3923c(parcel, "parcel");
        parcel.writeString(this.name);
        parcel.writeString(this.type);
        parcel.writeString(this.api);
        parcel.writeString(this.params);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public KSTab(@org.jetbrains.annotations.NotNull android.os.Parcel r5) {
        /*
            r4 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.m3923c(r5, r0)
            java.lang.String r0 = r5.readString()
            kotlin.jvm.internal.Intrinsics.m3934a(r0)
            java.lang.String r1 = "parcel.readString()!!"
            kotlin.jvm.internal.Intrinsics.m3926b(r0, r1)
            java.lang.String r2 = r5.readString()
            kotlin.jvm.internal.Intrinsics.m3934a(r2)
            kotlin.jvm.internal.Intrinsics.m3926b(r2, r1)
            java.lang.String r3 = r5.readString()
            if (r3 != 0) goto L23
            java.lang.String r3 = ""
        L23:
            java.lang.String r5 = r5.readString()
            kotlin.jvm.internal.Intrinsics.m3934a(r5)
            kotlin.jvm.internal.Intrinsics.m3926b(r5, r1)
            r4.<init>(r0, r2, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.p361ks.api.model.response.KSTab.<init>(android.os.Parcel):void");
    }
}
