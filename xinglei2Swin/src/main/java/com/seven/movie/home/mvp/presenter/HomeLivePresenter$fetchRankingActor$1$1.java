package com.seven.movie.home.mvp.presenter;

import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.BizCallback.-CC;
import com.seven.movie.commonservice.live.bean.ActorRanking;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/home/mvp/presenter/HomeLivePresenter$fetchRankingActor$1$1", "Lcom/seven/movie/commonservice/common/BizCallback;", "Lcom/seven/movie/commonservice/live/bean/ActorRanking;", "onError", "", "onSuccess", "data", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class HomeLivePresenter$fetchRankingActor$1$1 implements BizCallback<ActorRanking> {
    final /* synthetic */ CountDownLatch $countDownLatch;
    final /* synthetic */ ObjectRef $rankingData;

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

    HomeLivePresenter$fetchRankingActor$1$1(ObjectRef objectRef, CountDownLatch countDownLatch) {
        this.$rankingData = objectRef;
        this.$countDownLatch = countDownLatch;
    }

    public void onSuccess(@Nullable ActorRanking actorRanking) {
        this.$rankingData.element = actorRanking;
        this.$countDownLatch.countDown();
    }

    public void onError() {
        -CC.$default$onError(this);
        this.$countDownLatch.countDown();
    }
}
