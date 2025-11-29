package com.seven.movie.commonservice.content.bean;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/commonservice/content/bean/CommentErrorData;", "", "()V", "errorIdList", "", "", "getErrorIdList", "()Ljava/util/List;", "setErrorIdList", "(Ljava/util/List;)V", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class CommentErrorData {
    @Nullable
    private List<Integer> errorIdList;

    @Nullable
    public final List<Integer> getErrorIdList() {
        return this.errorIdList;
    }

    public final void setErrorIdList(@Nullable List<Integer> list) {
        this.errorIdList = list;
    }
}
