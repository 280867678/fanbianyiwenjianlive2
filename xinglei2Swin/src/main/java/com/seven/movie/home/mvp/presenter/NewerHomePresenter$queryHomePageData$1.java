package com.seven.movie.home.mvp.presenter;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.cache.entity.ISessionSysConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.home.mvp.model.entity.rep.HomePageTabRep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/home/mvp/presenter/NewerHomePresenter$queryHomePageData$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "", "Lcom/seven/movie/home/mvp/model/entity/rep/HomePageTabRep;", "onErrorHandlerCode", "", "code", "", "onSuccessHandler", "data", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class NewerHomePresenter$queryHomePageData$1 extends ResultHandleSubscriber<List<? extends HomePageTabRep>> {
    final /* synthetic */ boolean $showEmptyView;
    final /* synthetic */ NewerHomePresenter this$0;

    NewerHomePresenter$queryHomePageData$1(NewerHomePresenter newerHomePresenter, boolean z) {
        this.this$0 = newerHomePresenter;
        this.$showEmptyView = z;
    }

    public void onSuccessHandler(@Nullable List<HomePageTabRep> list) {
        NewerHomePresenter newerHomePresenter = this.this$0;
        ISessionSysConfig iSessionSysConfig = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionSysConfig, "MMKVSessionManager.getDefault()");
        NewerHomePresenter.access$setLastRequestTime$p(newerHomePresenter, iSessionSysConfig.getDiffServerTime());
        if (list != null) {
            List<HomePageTabRep> arrayList = new ArrayList();
            list = list.iterator();
            while (true) {
                int i = 1;
                if (!list.hasNext()) {
                    break;
                }
                Object next = list.next();
                HomePageTabRep homePageTabRep = (HomePageTabRep) next;
                if (!this.this$0.isOpenTheSpecialSwitch()) {
                    i = homePageTabRep.isSupportYellowState();
                }
                if (i != 0) {
                    arrayList.add(next);
                }
            }
            int i2 = 0;
            for (HomePageTabRep isGamePage : arrayList) {
                if (isGamePage.isGamePage()) {
                    break;
                }
                i2++;
            }
            i2 = -1;
            this.this$0.setGameSelectPosition(i2);
            list = NewerHomePresenter.access$getMRootView$p(this.this$0).getCurrentItem();
            NewerHomePresenter newerHomePresenter2 = this.this$0;
            ISessionSysConfig iSessionSysConfig2 = SessionManager.getDefault();
            String str = EventBusHub.HOME_GAME_SELECT;
            NewerHomePresenter.access$setGameSelect$p(newerHomePresenter2, iSessionSysConfig2.getCommonBoolCache(str));
            if (NewerHomePresenter.access$isGameSelect$p(this.this$0)) {
                SessionManager.getDefault().putCommonCache(str, false);
                NewerHomePresenter.access$setGameSelect$p(this.this$0, false);
                list = NewerHomePresenter.access$getGameSelectPosition$p(this.this$0);
            } else {
                list = Math.min(list, arrayList.size() - 1);
            }
            NewerHomePresenter.access$getMRootView$p(this.this$0).setPageData(arrayList, list);
        }
    }

    public void onErrorHandlerCode(@Nullable String str) {
        super.onErrorHandlerCode(str);
        if (this.$showEmptyView != null) {
            NewerHomePresenter.access$getMRootView$p(this.this$0).showErrorView();
        }
    }
}
