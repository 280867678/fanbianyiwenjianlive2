package com.seven.movie.im.app.service;

import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.wallet.bean.FindMyWalletp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/im/app/service/RedBizServiceImpl$refreshMoney$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/wallet/bean/FindMyWalletp;", "onFail", "", "code", "", "onSuccess", "data", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class RedBizServiceImpl$refreshMoney$1 implements NetModelCallback<FindMyWalletp> {
    final /* synthetic */ NetModelCallback $netModelCallback;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    RedBizServiceImpl$refreshMoney$1(NetModelCallback netModelCallback) {
        this.$netModelCallback = netModelCallback;
    }

    public void onFail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "code");
        NetModelCallback netModelCallback = this.$netModelCallback;
        if (netModelCallback != null) {
            netModelCallback.onFail(str);
        }
    }

    public void onSuccess(@Nullable FindMyWalletp findMyWalletp) {
        NetModelCallback netModelCallback = this.$netModelCallback;
        if (netModelCallback != null) {
            netModelCallback.onSuccess(findMyWalletp);
        }
        EventBus.getDefault().post(findMyWalletp, EventBusHub.REFRESH_WALLET_BALANCE);
    }
}
