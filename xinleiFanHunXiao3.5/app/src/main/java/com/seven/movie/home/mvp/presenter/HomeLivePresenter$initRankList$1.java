package com.seven.movie.home.mvp.presenter;

import com.seven.movie.commonservice.live.bean.ActorRanking;
import com.seven.movie.home.mvp.contract.HomeLiveContract;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "", "invoke"}, m103k = 3, m102mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class HomeLivePresenter$initRankList$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ HomeLivePresenter this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeLivePresenter$initRankList$1(HomeLivePresenter homeLivePresenter) {
        super(0);
        this.this$0 = homeLivePresenter;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
        if ((r4 == null || r4.isEmpty()) == false) goto L_0x004f;
     */
    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void invoke2() {
        Callable fetchRankingActor;
        Callable fetchLiveList;
        fetchRankingActor = this.this$0.fetchRankingActor();
        FutureTask futureTask = new FutureTask(fetchRankingActor);
        fetchLiveList = this.this$0.fetchLiveList();
        FutureTask futureTask2 = new FutureTask(fetchLiveList);
        ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
        Intrinsics.checkNotNullExpressionValue(newCachedThreadPool, "Executors.newCachedThreadPool()");
        newCachedThreadPool.submit(futureTask);
        newCachedThreadPool.submit(futureTask2);
        ActorRanking actorRanking = (ActorRanking) futureTask.get();
        if (actorRanking != null) {
            List<String> list = actorRanking.charmAvatarList;
            if (list == null || list.isEmpty()) {
                List<String> list2 = actorRanking.strengthAvatarList;
            }
            this.this$0.getDataHelper().addItem(actorRanking, 0);
        }
        List<? extends Object> list3 = (List) futureTask2.get();
        if (list3 != null) {
            this.this$0.getDataHelper().addList(list3, 1);
        }
        this.this$0.getDataHelper().addItem(new Object(), 2);
        HomeLiveContract.View mRootView = HomeLivePresenter.access$getMRootView$p(this.this$0);
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        mRootView.getHActivity().runOnUiThread(new Runnable() { // from class: com.seven.movie.home.mvp.presenter.HomeLivePresenter$initRankList$1.3
            @Override // java.lang.Runnable
            public final void run() {
                HomeLiveContract.View access$getMRootView$p = HomeLivePresenter.access$getMRootView$p(HomeLivePresenter$initRankList$1.this.this$0);
                if (access$getMRootView$p != null) {
                    access$getMRootView$p.setLiveList(HomeLivePresenter$initRankList$1.this.this$0.getDataHelper().getTypeItemLinkedList());
                }
            }
        });
        newCachedThreadPool.shutdown();
    }
}
