package com.seven.movie.commonservice.community.bean.rep;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, m104d2 = {"Lcom/seven/movie/commonservice/community/bean/rep/RefreshPageResponse;", "", "()V", "pageId", "", "getPageId", "()I", "setPageId", "(I)V", "pageResponse", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "getPageResponse", "()Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "setPageResponse", "(Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;)V", "position", "getPosition", "setPosition", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class RefreshPageResponse {
    @Nullable
    private PageResponse pageResponse;
    private int pageId = -1;
    private int position = -1;

    @Nullable
    public final PageResponse getPageResponse() {
        return this.pageResponse;
    }

    public final void setPageResponse(@Nullable PageResponse pageResponse) {
        this.pageResponse = pageResponse;
    }

    public final int getPageId() {
        return this.pageId;
    }

    public final void setPageId(int i) {
        this.pageId = i;
    }

    public final int getPosition() {
        return this.position;
    }

    public final void setPosition(int i) {
        this.position = i;
    }
}
