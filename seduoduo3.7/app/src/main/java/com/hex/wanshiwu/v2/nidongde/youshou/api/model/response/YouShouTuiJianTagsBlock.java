package com.hex.wanshiwu.v2.nidongde.youshou.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YouShouTuiJian.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouTuiJianTagsBlock */
/* loaded from: classes2.dex */
public final class YouShouTuiJianTagsBlock {
    @NotNull
    public final List<YouShouTag> tagsValue;

    public YouShouTuiJianTagsBlock(@NotNull List<YouShouTag> tagsValue) {
        Intrinsics.m3923c(tagsValue, "tagsValue");
        this.tagsValue = tagsValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YouShouTuiJianTagsBlock copy$default(YouShouTuiJianTagsBlock youShouTuiJianTagsBlock, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = youShouTuiJianTagsBlock.tagsValue;
        }
        return youShouTuiJianTagsBlock.copy(list);
    }

    @NotNull
    public final List<YouShouTag> component1() {
        return this.tagsValue;
    }

    @NotNull
    public final YouShouTuiJianTagsBlock copy(@NotNull List<YouShouTag> tagsValue) {
        Intrinsics.m3923c(tagsValue, "tagsValue");
        return new YouShouTuiJianTagsBlock(tagsValue);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YouShouTuiJianTagsBlock) && Intrinsics.m3933a(this.tagsValue, ((YouShouTuiJianTagsBlock) obj).tagsValue);
    }

    @NotNull
    public final List<YouShouTag> getTagsValue() {
        return this.tagsValue;
    }

    public int hashCode() {
        return this.tagsValue.hashCode();
    }

    @NotNull
    public String toString() {
        return "YouShouTuiJianTagsBlock(tagsValue=" + this.tagsValue + ')';
    }
}
