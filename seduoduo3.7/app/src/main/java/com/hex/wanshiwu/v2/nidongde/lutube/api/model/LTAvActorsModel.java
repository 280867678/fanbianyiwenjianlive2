package com.hex.wanshiwu.v2.nidongde.lutube.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LTAvActorModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTAvActorsModel */
/* loaded from: classes2.dex */
public final class LTAvActorsModel {
    @NotNull
    public final List<LTAvActorModel> actors;

    public LTAvActorsModel(@NotNull List<LTAvActorModel> actors) {
        Intrinsics.m3923c(actors, "actors");
        this.actors = actors;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LTAvActorsModel copy$default(LTAvActorsModel lTAvActorsModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lTAvActorsModel.actors;
        }
        return lTAvActorsModel.copy(list);
    }

    @NotNull
    public final List<LTAvActorModel> component1() {
        return this.actors;
    }

    @NotNull
    public final LTAvActorsModel copy(@NotNull List<LTAvActorModel> actors) {
        Intrinsics.m3923c(actors, "actors");
        return new LTAvActorsModel(actors);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LTAvActorsModel) && Intrinsics.m3933a(this.actors, ((LTAvActorsModel) obj).actors);
    }

    @NotNull
    public final List<LTAvActorModel> getActors() {
        return this.actors;
    }

    public int hashCode() {
        return this.actors.hashCode();
    }

    @NotNull
    public String toString() {
        return "LTAvActorsModel(actors=" + this.actors + ')';
    }
}
