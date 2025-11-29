package com.seven.movie.commonservice.user.bean;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, m104d2 = {"Lcom/seven/movie/commonservice/user/bean/CreatorRankInfoq;", "", "()V", "rankRange", "", "getRankRange", "()Ljava/lang/String;", "setRankRange", "(Ljava/lang/String;)V", "rankType", "getRankType", "setRankType", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class CreatorRankInfoq {
    @Nullable
    private String rankRange;
    @Nullable
    private String rankType;

    @Nullable
    public final String getRankRange() {
        return this.rankRange;
    }

    public final void setRankRange(@Nullable String str) {
        this.rankRange = str;
    }

    @Nullable
    public final String getRankType() {
        return this.rankType;
    }

    public final void setRankType(@Nullable String str) {
        this.rankType = str;
    }
}
