package com.hex.wanshiwu.v2.nidongde.p358kh.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KHActor.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.model.KHActor */
/* loaded from: classes2.dex */
public final class KHActor {
    @NotNull
    public final String actorId;
    @NotNull
    public final String actorName;
    @NotNull
    public final String actorUrl;

    public KHActor(@NotNull String actorId, @NotNull String actorName, @NotNull String actorUrl) {
        Intrinsics.m3923c(actorId, "actorId");
        Intrinsics.m3923c(actorName, "actorName");
        Intrinsics.m3923c(actorUrl, "actorUrl");
        this.actorId = actorId;
        this.actorName = actorName;
        this.actorUrl = actorUrl;
    }

    public static /* synthetic */ KHActor copy$default(KHActor kHActor, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHActor.actorId;
        }
        if ((i & 2) != 0) {
            str2 = kHActor.actorName;
        }
        if ((i & 4) != 0) {
            str3 = kHActor.actorUrl;
        }
        return kHActor.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.actorId;
    }

    @NotNull
    public final String component2() {
        return this.actorName;
    }

    @NotNull
    public final String component3() {
        return this.actorUrl;
    }

    @NotNull
    public final KHActor copy(@NotNull String actorId, @NotNull String actorName, @NotNull String actorUrl) {
        Intrinsics.m3923c(actorId, "actorId");
        Intrinsics.m3923c(actorName, "actorName");
        Intrinsics.m3923c(actorUrl, "actorUrl");
        return new KHActor(actorId, actorName, actorUrl);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHActor)) {
            return false;
        }
        KHActor kHActor = (KHActor) obj;
        return Intrinsics.m3933a((Object) this.actorId, (Object) kHActor.actorId) && Intrinsics.m3933a((Object) this.actorName, (Object) kHActor.actorName) && Intrinsics.m3933a((Object) this.actorUrl, (Object) kHActor.actorUrl);
    }

    @NotNull
    public final String getActorId() {
        return this.actorId;
    }

    @NotNull
    public final String getActorName() {
        return this.actorName;
    }

    @NotNull
    public final String getActorUrl() {
        return this.actorUrl;
    }

    public int hashCode() {
        return (((this.actorId.hashCode() * 31) + this.actorName.hashCode()) * 31) + this.actorUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "KHActor(actorId=" + this.actorId + ", actorName=" + this.actorName + ", actorUrl=" + this.actorUrl + ')';
    }
}
