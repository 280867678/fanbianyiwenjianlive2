package com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MTV2ActorResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.mt.api.model.response.MTV2Actor */
/* loaded from: classes2.dex */
public final class MTV2Actor {
    @NotNull
    public final String actor_name;
    @NotNull
    public final String actor_pic;

    public MTV2Actor(@NotNull String actor_name, @NotNull String actor_pic) {
        Intrinsics.m3923c(actor_name, "actor_name");
        Intrinsics.m3923c(actor_pic, "actor_pic");
        this.actor_name = actor_name;
        this.actor_pic = actor_pic;
    }

    public static /* synthetic */ MTV2Actor copy$default(MTV2Actor mTV2Actor, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mTV2Actor.actor_name;
        }
        if ((i & 2) != 0) {
            str2 = mTV2Actor.actor_pic;
        }
        return mTV2Actor.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.actor_name;
    }

    @NotNull
    public final String component2() {
        return this.actor_pic;
    }

    @NotNull
    public final MTV2Actor copy(@NotNull String actor_name, @NotNull String actor_pic) {
        Intrinsics.m3923c(actor_name, "actor_name");
        Intrinsics.m3923c(actor_pic, "actor_pic");
        return new MTV2Actor(actor_name, actor_pic);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MTV2Actor)) {
            return false;
        }
        MTV2Actor mTV2Actor = (MTV2Actor) obj;
        return Intrinsics.m3933a((Object) this.actor_name, (Object) mTV2Actor.actor_name) && Intrinsics.m3933a((Object) this.actor_pic, (Object) mTV2Actor.actor_pic);
    }

    @NotNull
    public final String getActor_name() {
        return this.actor_name;
    }

    @NotNull
    public final String getActor_pic() {
        return this.actor_pic;
    }

    public int hashCode() {
        return (this.actor_name.hashCode() * 31) + this.actor_pic.hashCode();
    }

    @NotNull
    public String toString() {
        return "MTV2Actor(actor_name=" + this.actor_name + ", actor_pic=" + this.actor_pic + ')';
    }
}
