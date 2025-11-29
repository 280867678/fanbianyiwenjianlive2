package com.seven.movie.home.mvp.presenter;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 0})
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void invoke2() {
        /*
            r6 = this;
            java.util.concurrent.FutureTask r0 = new java.util.concurrent.FutureTask
            com.seven.movie.home.mvp.presenter.HomeLivePresenter r1 = r6.this$0
            java.util.concurrent.Callable r1 = com.seven.movie.home.mvp.presenter.HomeLivePresenter.access$fetchRankingActor(r1)
            r0.<init>(r1)
            java.util.concurrent.FutureTask r1 = new java.util.concurrent.FutureTask
            com.seven.movie.home.mvp.presenter.HomeLivePresenter r2 = r6.this$0
            java.util.concurrent.Callable r2 = com.seven.movie.home.mvp.presenter.HomeLivePresenter.access$fetchLiveList(r2)
            r1.<init>(r2)
            java.util.concurrent.ExecutorService r2 = java.util.concurrent.Executors.newCachedThreadPool()
            java.lang.String r3 = "Executors.newCachedThreadPool()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r2.submit(r0)
            r2.submit(r1)
            java.lang.Object r0 = r0.get()
            com.seven.movie.commonservice.live.bean.ActorRanking r0 = (com.seven.movie.commonservice.live.bean.ActorRanking) r0
            r3 = 1
            if (r0 == 0) goto L_0x0058
            java.util.List<java.lang.String> r4 = r0.charmAvatarList
            r5 = 0
            if (r4 == 0) goto L_0x003c
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r4 = 0
            goto L_0x003d
        L_0x003c:
            r4 = 1
        L_0x003d:
            if (r4 == 0) goto L_0x004f
            java.util.List<java.lang.String> r4 = r0.strengthAvatarList
            if (r4 == 0) goto L_0x004c
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x004a
            goto L_0x004c
        L_0x004a:
            r4 = 0
            goto L_0x004d
        L_0x004c:
            r4 = 1
        L_0x004d:
            if (r4 != 0) goto L_0x0058
        L_0x004f:
            com.seven.movie.home.mvp.presenter.HomeLivePresenter r4 = r6.this$0
            com.seven.movie.home.mvp.ui.adapter.live.LiveTypeItemHelper r4 = r4.getDataHelper()
            r4.addItem(r0, r5)
        L_0x0058:
            java.lang.Object r0 = r1.get()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L_0x0069
            com.seven.movie.home.mvp.presenter.HomeLivePresenter r1 = r6.this$0
            com.seven.movie.home.mvp.ui.adapter.live.LiveTypeItemHelper r1 = r1.getDataHelper()
            r1.addList(r0, r3)
        L_0x0069:
            com.seven.movie.home.mvp.presenter.HomeLivePresenter r0 = r6.this$0
            com.seven.movie.home.mvp.ui.adapter.live.LiveTypeItemHelper r0 = r0.getDataHelper()
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r3 = 2
            r0.addItem(r1, r3)
            com.seven.movie.home.mvp.presenter.HomeLivePresenter r0 = r6.this$0
            com.seven.movie.home.mvp.contract.HomeLiveContract$View r0 = com.seven.movie.home.mvp.presenter.HomeLivePresenter.access$getMRootView$p(r0)
            java.lang.String r1 = "mRootView"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.app.Activity r0 = r0.getHActivity()
            com.seven.movie.home.mvp.presenter.HomeLivePresenter$initRankList$1$3 r1 = new com.seven.movie.home.mvp.presenter.HomeLivePresenter$initRankList$1$3
            r1.<init>()
            r0.runOnUiThread(r1)
            r2.shutdown()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.home.mvp.presenter.HomeLivePresenter$initRankList$1.invoke2():void");
    }
}
