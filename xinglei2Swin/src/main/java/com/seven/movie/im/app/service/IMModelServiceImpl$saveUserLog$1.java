package com.seven.movie.im.app.service;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.common.NetModelCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0016J\u0017\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"com/seven/movie/im/app/service/IMModelServiceImpl$saveUserLog$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "", "onErrorHandlerCode", "", "code", "", "onErrorHandlerMsg", "msg", "onSuccessHandler", "data", "(Ljava/lang/Boolean;)V", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class IMModelServiceImpl$saveUserLog$1 extends ResultHandleSubscriber<Boolean> {
    final /* synthetic */ NetModelCallback $callback;

    public void onErrorHandlerCode(@Nullable String str) {
    }

    IMModelServiceImpl$saveUserLog$1(NetModelCallback netModelCallback) {
        this.$callback = netModelCallback;
    }

    public void onSuccessHandler(@Nullable Boolean bool) {
        NetModelCallback netModelCallback = this.$callback;
        if (netModelCallback != null) {
            netModelCallback.onSuccess(bool);
        }
    }

    public void onErrorHandlerMsg(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        NetModelCallback netModelCallback = this.$callback;
        if (netModelCallback != null) {
            netModelCallback.onFail(str);
        }
    }
}
