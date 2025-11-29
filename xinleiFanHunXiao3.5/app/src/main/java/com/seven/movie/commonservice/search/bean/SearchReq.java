package com.seven.movie.commonservice.search.bean;

import com.facebook.common.util.UriUtil;
import com.seven.movie.svideo.mvp.p109ui.fragment.SearchResultLongVideoFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m104d2 = {"Lcom/seven/movie/commonservice/search/bean/SearchReq;", "", "()V", UriUtil.LOCAL_CONTENT_SCHEME, "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "queryType", "", "getQueryType", "()I", "setQueryType", "(I)V", SearchResultLongVideoFragment.VOD_TYPE, "getVodType", "()Ljava/lang/Integer;", "setVodType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class SearchReq {
    @Nullable
    private String content;
    private int queryType;
    @Nullable
    private Integer vodType;

    @Nullable
    public final String getContent() {
        return this.content;
    }

    public final void setContent(@Nullable String str) {
        this.content = str;
    }

    public final int getQueryType() {
        return this.queryType;
    }

    public final void setQueryType(int i) {
        this.queryType = i;
    }

    @Nullable
    public final Integer getVodType() {
        return this.vodType;
    }

    public final void setVodType(@Nullable Integer num) {
        this.vodType = num;
    }
}
