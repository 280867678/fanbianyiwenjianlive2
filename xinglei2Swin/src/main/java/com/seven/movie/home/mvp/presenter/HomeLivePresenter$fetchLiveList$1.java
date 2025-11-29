package com.seven.movie.home.mvp.presenter;

import com.seven.movie.commonservice.live.bean.LiveItem;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/seven/movie/commonservice/live/bean/LiveItem;", "kotlin.jvm.PlatformType", "call"}, k = 3, mv = {1, 4, 0})
final class HomeLivePresenter$fetchLiveList$1<V> implements Callable<List<? extends LiveItem>> {
    final /* synthetic */ HomeLivePresenter this$0;

    HomeLivePresenter$fetchLiveList$1(HomeLivePresenter homeLivePresenter) {
        this.this$0 = homeLivePresenter;
    }

    public final List<LiveItem> call() {
        ObjectRef objectRef = new ObjectRef();
        objectRef.element = null;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.this$0.getLiveServices().fetchLiveList(2, 6, new HomeLivePresenter$fetchLiveList$1$1(objectRef, countDownLatch));
        countDownLatch.await();
        return (List) objectRef.element;
    }
}
