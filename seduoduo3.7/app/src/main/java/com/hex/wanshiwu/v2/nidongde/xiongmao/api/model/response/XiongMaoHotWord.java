package com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiongMaoHotWordsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoHotWord */
/* loaded from: classes2.dex */
public final class XiongMaoHotWord {
    @NotNull
    public final String content;

    public XiongMaoHotWord(@NotNull String content) {
        Intrinsics.m3923c(content, "content");
        this.content = content;
    }

    public static /* synthetic */ XiongMaoHotWord copy$default(XiongMaoHotWord xiongMaoHotWord, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xiongMaoHotWord.content;
        }
        return xiongMaoHotWord.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.content;
    }

    @NotNull
    public final XiongMaoHotWord copy(@NotNull String content) {
        Intrinsics.m3923c(content, "content");
        return new XiongMaoHotWord(content);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiongMaoHotWord) && Intrinsics.m3933a((Object) this.content, (Object) ((XiongMaoHotWord) obj).content);
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public int hashCode() {
        return this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "XiongMaoHotWord(content=" + this.content + ')';
    }
}
