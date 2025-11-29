package com.seven.movie.home.mvp.presenter;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 0})
final class HomeLivePresenter$initRankList$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ HomeLivePresenter this$0;

    HomeLivePresenter$initRankList$1(HomeLivePresenter homeLivePresenter) {
        this.this$0 = homeLivePresenter;
        super(0);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke() {
        /*
        r6 = this;
        r0 = new java.util.concurrent.FutureTask;
        r1 = r6.this$0;
        r1 = r1.fetchRankingActor();
        r0.<init>(r1);
        r1 = new java.util.concurrent.FutureTask;
        r2 = r6.this$0;
        r2 = r2.fetchLiveList();
        r1.<init>(r2);
        r2 = java.util.concurrent.Executors.newCachedThreadPool();
        r3 = "Executors.newCachedThreadPool()";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3);
        r2.submit(r0);
        r2.submit(r1);
        r0 = r0.get();
        r0 = (com.seven.movie.commonservice.live.bean.ActorRanking) r0;
        r3 = 1;
        if (r0 == 0) goto L_0x0058;
    L_0x002e:
        r4 = r0.charmAvatarList;
        r5 = 0;
        if (r4 == 0) goto L_0x003c;
    L_0x0033:
        r4 = r4.isEmpty();
        if (r4 == 0) goto L_0x003a;
    L_0x0039:
        goto L_0x003c;
    L_0x003a:
        r4 = 0;
        goto L_0x003d;
    L_0x003c:
        r4 = 1;
    L_0x003d:
        if (r4 == 0) goto L_0x004f;
    L_0x003f:
        r4 = r0.strengthAvatarList;
        if (r4 == 0) goto L_0x004c;
    L_0x0043:
        r4 = r4.isEmpty();
        if (r4 == 0) goto L_0x004a;
    L_0x0049:
        goto L_0x004c;
    L_0x004a:
        r4 = 0;
        goto L_0x004d;
    L_0x004c:
        r4 = 1;
    L_0x004d:
        if (r4 != 0) goto L_0x0058;
    L_0x004f:
        r4 = r6.this$0;
        r4 = r4.getDataHelper();
        r4.addItem(r0, r5);
    L_0x0058:
        r0 = r1.get();
        r0 = (java.util.List) r0;
        if (r0 == 0) goto L_0x0069;
    L_0x0060:
        r1 = r6.this$0;
        r1 = r1.getDataHelper();
        r1.addList(r0, r3);
    L_0x0069:
        r0 = r6.this$0;
        r0 = r0.getDataHelper();
        r1 = new java.lang.Object;
        r1.<init>();
        r3 = 2;
        r0.addItem(r1, r3);
        r0 = r6.this$0;
        r0 = ((com.seven.movie.home.mvp.contract.HomeLiveContract$View) r0.mRootView);
        r1 = "mRootView";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1);
        r0 = r0.getHActivity();
        r1 = new com.seven.movie.home.mvp.presenter.HomeLivePresenter$initRankList$1$3;
        r1.<init>(r6);
        r0.runOnUiThread(r1);
        r2.shutdown();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.home.mvp.presenter.HomeLivePresenter$initRankList$1.invoke():void");
    }
}
