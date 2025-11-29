package com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiongMaoHotWordsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoHotWordsResponse */
/* loaded from: classes2.dex */
public final class XiongMaoHotWordsResponse {
    @NotNull
    public final List<XiongMaoVideo> video;
    @NotNull
    public final List<XiongMaoHotWord> words;

    public XiongMaoHotWordsResponse(@NotNull List<XiongMaoHotWord> words, @NotNull List<XiongMaoVideo> video) {
        Intrinsics.m3923c(words, "words");
        Intrinsics.m3923c(video, "video");
        this.words = words;
        this.video = video;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiongMaoHotWordsResponse copy$default(XiongMaoHotWordsResponse xiongMaoHotWordsResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiongMaoHotWordsResponse.words;
        }
        if ((i & 2) != 0) {
            list2 = xiongMaoHotWordsResponse.video;
        }
        return xiongMaoHotWordsResponse.copy(list, list2);
    }

    @NotNull
    public final List<XiongMaoHotWord> component1() {
        return this.words;
    }

    @NotNull
    public final List<XiongMaoVideo> component2() {
        return this.video;
    }

    @NotNull
    public final XiongMaoHotWordsResponse copy(@NotNull List<XiongMaoHotWord> words, @NotNull List<XiongMaoVideo> video) {
        Intrinsics.m3923c(words, "words");
        Intrinsics.m3923c(video, "video");
        return new XiongMaoHotWordsResponse(words, video);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiongMaoHotWordsResponse)) {
            return false;
        }
        XiongMaoHotWordsResponse xiongMaoHotWordsResponse = (XiongMaoHotWordsResponse) obj;
        return Intrinsics.m3933a(this.words, xiongMaoHotWordsResponse.words) && Intrinsics.m3933a(this.video, xiongMaoHotWordsResponse.video);
    }

    @NotNull
    public final List<XiongMaoVideo> getVideo() {
        return this.video;
    }

    @NotNull
    public final List<XiongMaoHotWord> getWords() {
        return this.words;
    }

    public int hashCode() {
        return (this.words.hashCode() * 31) + this.video.hashCode();
    }

    @NotNull
    public String toString() {
        return "XiongMaoHotWordsResponse(words=" + this.words + ", video=" + this.video + ')';
    }
}
