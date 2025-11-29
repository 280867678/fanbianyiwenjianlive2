package com.seven.movie.community.app.service;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.common.BizCallback;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/community/app/service/CommunityModelServiceImpl$checkPostsUser$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "", "onErrorHandlerCode", "", "code", "", "onSuccessHandler", "result", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityModelServiceImpl$checkPostsUser$1 extends ResultHandleSubscriber<Object> {
    final /* synthetic */ BizCallback $callback;

    CommunityModelServiceImpl$checkPostsUser$1(BizCallback bizCallback) {
        this.$callback = bizCallback;
    }

    public void onSuccessHandler(@Nullable Object obj) {
        BizCallback bizCallback = this.$callback;
        if (bizCallback != null) {
            bizCallback.onSuccess(obj);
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
