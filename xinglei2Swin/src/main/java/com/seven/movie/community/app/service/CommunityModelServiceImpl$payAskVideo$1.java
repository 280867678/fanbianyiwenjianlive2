package com.seven.movie.community.app.service;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.common.NetModelCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0017\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"com/seven/movie/community/app/service/CommunityModelServiceImpl$payAskVideo$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "", "onErrorHandlerCode", "", "code", "", "onSuccessHandler", "e", "(Ljava/lang/Integer;)V", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityModelServiceImpl$payAskVideo$1 extends ResultHandleSubscriber<Integer> {
    final /* synthetic */ NetModelCallback $netModelCallback;

    CommunityModelServiceImpl$payAskVideo$1(NetModelCallback netModelCallback) {
        this.$netModelCallback = netModelCallback;
    }

    public void onSuccessHandler(@Nullable Integer num) {
        NetModelCallback netModelCallback = this.$netModelCallback;
        if (netModelCallback != null) {
            netModelCallback.onSuccess(num);
        }
    }

    public void onErrorHandlerCode(@Nullable String str) {
        if ((Intrinsics.areEqual(ResultCode.REWARD_NO_BALANCE, str != null ? str : "") ^ 1) != 0) {
            super.onErrorHandlerCode(str);
        }
        NetModelCallback netModelCallback = this.$netModelCallback;
        if (netModelCallback != null) {
            netModelCallback.onFail(str);
        }
    }
}
