package com.seven.movie.commonservice.community.bean.rep;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/commonservice/community/bean/rep/RefreshBestMovieData;", "", "()V", "bestId", "", "getBestId", "()Ljava/lang/Integer;", "setBestId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "position", "getPosition", "()I", "setPosition", "(I)V", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class RefreshBestMovieData {
    @Nullable
    private Integer bestId;
    private int position = -1;

    @Nullable
    public final Integer getBestId() {
        return this.bestId;
    }

    public final void setBestId(@Nullable Integer num) {
        this.bestId = num;
    }

    public final int getPosition() {
        return this.position;
    }

    public final void setPosition(int i) {
        this.position = i;
    }
}
