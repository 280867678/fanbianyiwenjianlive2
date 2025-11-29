package com.seven.movie.home.mvp.presenter;

import com.seven.movie.commonservice.live.bean.ActorRanking;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/seven/movie/commonservice/live/bean/ActorRanking;", "kotlin.jvm.PlatformType", "call"}, k = 3, mv = {1, 4, 0})
final class HomeLivePresenter$fetchRankingActor$1<V> implements Callable<ActorRanking> {
    final /* synthetic */ HomeLivePresenter this$0;

    HomeLivePresenter$fetchRankingActor$1(HomeLivePresenter homeLivePresenter) {
        this.this$0 = homeLivePresenter;
    }

    public final ActorRanking call() {
        ObjectRef objectRef = new ObjectRef();
        objectRef.element = null;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.this$0.getLiveServices().fetchRankingActor(new HomeLivePresenter$fetchRankingActor$1$1(objectRef, countDownLatch));
        countDownLatch.await();
        return (ActorRanking) objectRef.element;
    }
}
