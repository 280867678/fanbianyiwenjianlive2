package com.seven.movie.home.mvp.presenter;

import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.BizCallback.-CC;
import com.seven.movie.commonservice.live.bean.LiveItem;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/seven/movie/home/mvp/presenter/HomeLivePresenter$fetchLiveList$1$1", "Lcom/seven/movie/commonservice/common/BizCallback;", "", "Lcom/seven/movie/commonservice/live/bean/LiveItem;", "onError", "", "onSuccess", "data", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class HomeLivePresenter$fetchLiveList$1$1 implements BizCallback<List<? extends LiveItem>> {
    final /* synthetic */ CountDownLatch $countDownLatch;
    final /* synthetic */ ObjectRef $liveList;

    public /* synthetic */ void onError(int i) {
        -CC.$default$onError(this, i);
    }

    public /* synthetic */ void onError(String str) {
        -CC.$default$onError(this, str);
    }

    public /* synthetic */ void onProgress() {
        -CC.$default$onProgress(this);
    }

    public /* synthetic */ void onSuccess() {
        -CC.$default$onSuccess(this);
    }

    HomeLivePresenter$fetchLiveList$1$1(ObjectRef objectRef, CountDownLatch countDownLatch) {
        this.$liveList = objectRef;
        this.$countDownLatch = countDownLatch;
    }

    public void onSuccess(@Nullable List<? extends LiveItem> list) {
        this.$liveList.element = list;
        this.$countDownLatch.countDown();
    }

    public void onError() {
        -CC.$default$onError(this);
        this.$countDownLatch.countDown();
    }
}
