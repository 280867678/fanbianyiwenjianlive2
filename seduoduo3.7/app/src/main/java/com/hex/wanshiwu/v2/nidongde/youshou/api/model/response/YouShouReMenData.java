package com.hex.wanshiwu.v2.nidongde.youshou.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YouShouReMenData.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouReMenData */
/* loaded from: classes2.dex */
public final class YouShouReMenData {
    @NotNull
    public final List<YouShouTag> content;

    public YouShouReMenData(@NotNull List<YouShouTag> content) {
        Intrinsics.m3923c(content, "content");
        this.content = content;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YouShouReMenData copy$default(YouShouReMenData youShouReMenData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = youShouReMenData.content;
        }
        return youShouReMenData.copy(list);
    }

    @NotNull
    public final List<YouShouTag> component1() {
        return this.content;
    }

    @NotNull
    public final YouShouReMenData copy(@NotNull List<YouShouTag> content) {
        Intrinsics.m3923c(content, "content");
        return new YouShouReMenData(content);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YouShouReMenData) && Intrinsics.m3933a(this.content, ((YouShouReMenData) obj).content);
    }

    @NotNull
    public final List<YouShouTag> getContent() {
        return this.content;
    }

    public int hashCode() {
        return this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "YouShouReMenData(content=" + this.content + ')';
    }
}
