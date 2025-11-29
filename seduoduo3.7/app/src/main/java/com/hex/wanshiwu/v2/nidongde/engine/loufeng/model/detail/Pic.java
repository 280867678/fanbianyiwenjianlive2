package com.hex.wanshiwu.v2.nidongde.engine.loufeng.model.detail;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Pic.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.loufeng.model.detail.Pic */
/* loaded from: classes2.dex */
public final class Pic {
    @NotNull
    public final String pic;

    public Pic(@NotNull String pic) {
        Intrinsics.m3923c(pic, "pic");
        this.pic = pic;
    }

    public static /* synthetic */ Pic copy$default(Pic pic, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pic.pic;
        }
        return pic.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.pic;
    }

    @NotNull
    public final Pic copy(@NotNull String pic) {
        Intrinsics.m3923c(pic, "pic");
        return new Pic(pic);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Pic) && Intrinsics.m3933a((Object) this.pic, (Object) ((Pic) obj).pic);
    }

    @NotNull
    public final String getPic() {
        return this.pic;
    }

    public int hashCode() {
        return this.pic.hashCode();
    }

    @NotNull
    public String toString() {
        return "Pic(pic=" + this.pic + ')';
    }
}
