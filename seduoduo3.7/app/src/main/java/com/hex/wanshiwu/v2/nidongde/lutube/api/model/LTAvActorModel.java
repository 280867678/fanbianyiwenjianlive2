package com.hex.wanshiwu.v2.nidongde.lutube.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LTAvActorModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTAvActorModel */
/* loaded from: classes2.dex */
public final class LTAvActorModel {
    public final int actor_id;
    @NotNull
    public final String actor_name;
    @NotNull
    public final String actor_url;

    public LTAvActorModel(int i, @NotNull String actor_name, @NotNull String actor_url) {
        Intrinsics.m3923c(actor_name, "actor_name");
        Intrinsics.m3923c(actor_url, "actor_url");
        this.actor_id = i;
        this.actor_name = actor_name;
        this.actor_url = actor_url;
    }

    public static /* synthetic */ LTAvActorModel copy$default(LTAvActorModel lTAvActorModel, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = lTAvActorModel.actor_id;
        }
        if ((i2 & 2) != 0) {
            str = lTAvActorModel.actor_name;
        }
        if ((i2 & 4) != 0) {
            str2 = lTAvActorModel.actor_url;
        }
        return lTAvActorModel.copy(i, str, str2);
    }

    public final int component1() {
        return this.actor_id;
    }

    @NotNull
    public final String component2() {
        return this.actor_name;
    }

    @NotNull
    public final String component3() {
        return this.actor_url;
    }

    @NotNull
    public final LTAvActorModel copy(int i, @NotNull String actor_name, @NotNull String actor_url) {
        Intrinsics.m3923c(actor_name, "actor_name");
        Intrinsics.m3923c(actor_url, "actor_url");
        return new LTAvActorModel(i, actor_name, actor_url);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LTAvActorModel)) {
            return false;
        }
        LTAvActorModel lTAvActorModel = (LTAvActorModel) obj;
        return this.actor_id == lTAvActorModel.actor_id && Intrinsics.m3933a((Object) this.actor_name, (Object) lTAvActorModel.actor_name) && Intrinsics.m3933a((Object) this.actor_url, (Object) lTAvActorModel.actor_url);
    }

    public final int getActor_id() {
        return this.actor_id;
    }

    @NotNull
    public final String getActor_name() {
        return this.actor_name;
    }

    @NotNull
    public final String getActor_url() {
        return this.actor_url;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.actor_id).hashCode();
        return (((hashCode * 31) + this.actor_name.hashCode()) * 31) + this.actor_url.hashCode();
    }

    @NotNull
    public String toString() {
        return "LTAvActorModel(actor_id=" + this.actor_id + ", actor_name=" + this.actor_name + ", actor_url=" + this.actor_url + ')';
    }
}
