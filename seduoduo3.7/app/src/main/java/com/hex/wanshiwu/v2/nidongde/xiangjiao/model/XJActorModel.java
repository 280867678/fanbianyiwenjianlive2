package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJFenLeiListModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJActorModel */
/* loaded from: classes2.dex */
public final class XJActorModel {
    @NotNull
    public final String age;
    @NotNull
    public final String avatar;
    @NotNull
    public final String cup;
    @NotNull
    public final String itemcount;
    @NotNull
    public final String spid;
    @NotNull
    public final String spname;

    public XJActorModel(@NotNull String spid, @NotNull String spname, @NotNull String itemcount, @NotNull String avatar, @NotNull String cup, @NotNull String age) {
        Intrinsics.m3923c(spid, "spid");
        Intrinsics.m3923c(spname, "spname");
        Intrinsics.m3923c(itemcount, "itemcount");
        Intrinsics.m3923c(avatar, "avatar");
        Intrinsics.m3923c(cup, "cup");
        Intrinsics.m3923c(age, "age");
        this.spid = spid;
        this.spname = spname;
        this.itemcount = itemcount;
        this.avatar = avatar;
        this.cup = cup;
        this.age = age;
    }

    public static /* synthetic */ XJActorModel copy$default(XJActorModel xJActorModel, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xJActorModel.spid;
        }
        if ((i & 2) != 0) {
            str2 = xJActorModel.spname;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = xJActorModel.itemcount;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = xJActorModel.avatar;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = xJActorModel.cup;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = xJActorModel.age;
        }
        return xJActorModel.copy(str, str7, str8, str9, str10, str6);
    }

    @NotNull
    public final String component1() {
        return this.spid;
    }

    @NotNull
    public final String component2() {
        return this.spname;
    }

    @NotNull
    public final String component3() {
        return this.itemcount;
    }

    @NotNull
    public final String component4() {
        return this.avatar;
    }

    @NotNull
    public final String component5() {
        return this.cup;
    }

    @NotNull
    public final String component6() {
        return this.age;
    }

    @NotNull
    public final XJActorModel copy(@NotNull String spid, @NotNull String spname, @NotNull String itemcount, @NotNull String avatar, @NotNull String cup, @NotNull String age) {
        Intrinsics.m3923c(spid, "spid");
        Intrinsics.m3923c(spname, "spname");
        Intrinsics.m3923c(itemcount, "itemcount");
        Intrinsics.m3923c(avatar, "avatar");
        Intrinsics.m3923c(cup, "cup");
        Intrinsics.m3923c(age, "age");
        return new XJActorModel(spid, spname, itemcount, avatar, cup, age);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJActorModel)) {
            return false;
        }
        XJActorModel xJActorModel = (XJActorModel) obj;
        return Intrinsics.m3933a((Object) this.spid, (Object) xJActorModel.spid) && Intrinsics.m3933a((Object) this.spname, (Object) xJActorModel.spname) && Intrinsics.m3933a((Object) this.itemcount, (Object) xJActorModel.itemcount) && Intrinsics.m3933a((Object) this.avatar, (Object) xJActorModel.avatar) && Intrinsics.m3933a((Object) this.cup, (Object) xJActorModel.cup) && Intrinsics.m3933a((Object) this.age, (Object) xJActorModel.age);
    }

    @NotNull
    public final String getAge() {
        return this.age;
    }

    @NotNull
    public final String getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getCup() {
        return this.cup;
    }

    @NotNull
    public final String getItemcount() {
        return this.itemcount;
    }

    @NotNull
    public final String getSpid() {
        return this.spid;
    }

    @NotNull
    public final String getSpname() {
        return this.spname;
    }

    public int hashCode() {
        return (((((((((this.spid.hashCode() * 31) + this.spname.hashCode()) * 31) + this.itemcount.hashCode()) * 31) + this.avatar.hashCode()) * 31) + this.cup.hashCode()) * 31) + this.age.hashCode();
    }

    @NotNull
    public String toString() {
        return "XJActorModel(spid=" + this.spid + ", spname=" + this.spname + ", itemcount=" + this.itemcount + ", avatar=" + this.avatar + ", cup=" + this.cup + ", age=" + this.age + ')';
    }
}
