package com.seven.movie.community.app.service;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.community.bean.TagRep;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/community/app/service/CommunityModelServiceImpl$queryAllTag$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "", "Lcom/seven/movie/commonservice/community/bean/TagRep;", "onErrorHandlerCode", "", "code", "", "onSuccessHandler", "list", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityModelServiceImpl$queryAllTag$1 extends ResultHandleSubscriber<List<? extends TagRep>> {
    final /* synthetic */ BizCallback $callback;

    CommunityModelServiceImpl$queryAllTag$1(BizCallback bizCallback) {
        this.$callback = bizCallback;
    }

    public void onSuccessHandler(@Nullable List<TagRep> list) {
        BizCallback bizCallback = this.$callback;
        if (bizCallback != null) {
            bizCallback.onSuccess(list);
        }
    }

    public void onErrorHandlerCode(@Nullable String str) {
        super.onErrorHandlerCode(str);
        BizCallback bizCallback = this.$callback;
        if (bizCallback != null) {
            bizCallback.onError(str != null ? Integer.parseInt(str) : null);
        }
    }
}
