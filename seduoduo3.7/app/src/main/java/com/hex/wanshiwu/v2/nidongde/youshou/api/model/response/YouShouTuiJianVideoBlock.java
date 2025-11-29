package com.hex.wanshiwu.v2.nidongde.youshou.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YouShouTuiJian.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouTuiJianVideoBlock */
/* loaded from: classes2.dex */
public final class YouShouTuiJianVideoBlock {
    @NotNull
    public final List<YouShouVideo> content;

    public YouShouTuiJianVideoBlock(@NotNull List<YouShouVideo> content) {
        Intrinsics.m3923c(content, "content");
        this.content = content;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YouShouTuiJianVideoBlock copy$default(YouShouTuiJianVideoBlock youShouTuiJianVideoBlock, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = youShouTuiJianVideoBlock.content;
        }
        return youShouTuiJianVideoBlock.copy(list);
    }

    @NotNull
    public final List<YouShouVideo> component1() {
        return this.content;
    }

    @NotNull
    public final YouShouTuiJianVideoBlock copy(@NotNull List<YouShouVideo> content) {
        Intrinsics.m3923c(content, "content");
        return new YouShouTuiJianVideoBlock(content);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YouShouTuiJianVideoBlock) && Intrinsics.m3933a(this.content, ((YouShouTuiJianVideoBlock) obj).content);
    }

    @NotNull
    public final List<YouShouVideo> getContent() {
        return this.content;
    }

    public int hashCode() {
        return this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "YouShouTuiJianVideoBlock(content=" + this.content + ')';
    }
}
