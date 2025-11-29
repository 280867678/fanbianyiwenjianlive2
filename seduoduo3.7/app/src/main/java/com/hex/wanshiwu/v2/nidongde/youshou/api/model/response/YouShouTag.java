package com.hex.wanshiwu.v2.nidongde.youshou.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YouShouTag.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouTag */
/* loaded from: classes2.dex */
public final class YouShouTag {
    @NotNull
    public final String hpic;
    @NotNull
    public final String name;

    public YouShouTag(@NotNull String name, @NotNull String hpic) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(hpic, "hpic");
        this.name = name;
        this.hpic = hpic;
    }

    public static /* synthetic */ YouShouTag copy$default(YouShouTag youShouTag, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = youShouTag.name;
        }
        if ((i & 2) != 0) {
            str2 = youShouTag.hpic;
        }
        return youShouTag.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.hpic;
    }

    @NotNull
    public final YouShouTag copy(@NotNull String name, @NotNull String hpic) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(hpic, "hpic");
        return new YouShouTag(name, hpic);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YouShouTag)) {
            return false;
        }
        YouShouTag youShouTag = (YouShouTag) obj;
        return Intrinsics.m3933a((Object) this.name, (Object) youShouTag.name) && Intrinsics.m3933a((Object) this.hpic, (Object) youShouTag.hpic);
    }

    @NotNull
    public final String getHpic() {
        return this.hpic;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.hpic.hashCode();
    }

    @NotNull
    public String toString() {
        return "YouShouTag(name=" + this.name + ", hpic=" + this.hpic + ')';
    }
}
