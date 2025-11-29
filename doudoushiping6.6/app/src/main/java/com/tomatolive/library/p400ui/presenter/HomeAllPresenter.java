package com.tomatolive.library.p400ui.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.tomatolive.library.TomatoLiveSDK;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.http.HttpResultPageModel;
import com.tomatolive.library.http.HttpRxObserver;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.BannerEntity;
import com.tomatolive.library.model.LiveAdEntity;
import com.tomatolive.library.model.LiveEntity;
import com.tomatolive.library.p400ui.view.iview.IHomeAllView;
import com.tomatolive.library.p400ui.view.widget.StateView;
import com.tomatolive.library.utils.CacheUtils;
import com.tomatolive.library.utils.GsonUtils;
import com.trello.rxlifecycle2.LifecycleTransformer;
import io.reactivex.AbstractC17741af;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.presenter.HomeAllPresenter */
/* loaded from: classes5.dex */
public class HomeAllPresenter extends C14432a<IHomeAllView> {
    public HomeAllPresenter(Context context, IHomeAllView iHomeAllView) {
        super(context, iHomeAllView);
    }

    public void getLiveList(StateView stateView, int i, boolean z, final boolean z2, LifecycleTransformer lifecycleTransformer) {
        this.mApiService.getV03AllListService(new RequestParams().getAdvChannelPageListParams(i)).m15073u(new ServerResultFunction<HttpResultPageModel<LiveAdEntity>>() { // from class: com.tomatolive.library.ui.presenter.HomeAllPresenter.2
        }).m15097o($$Lambda$HomeAllPresenter$yoSh6FMg6ZHXsaMRZSmhrcurzU.INSTANCE).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) lifecycleTransformer).subscribe(new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<LiveEntity>>() { // from class: com.tomatolive.library.ui.presenter.HomeAllPresenter.1
            public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    ((IHomeAllView) HomeAllPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, false, httpResultPageModel.isMorePage(), z2);
                }
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i2, String str) {
                ((IHomeAllView) HomeAllPresenter.this.getView()).onDataListFail(z2);
            }
        }, stateView, z, false));
    }

    public void getLiveListFirst(StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        if (TomatoLiveSDK.getSingleton().isLiveAdvChannel()) {
            initLiveListFirst(stateView, i, z, z2, lifecycleTransformer);
            return;
        }
        if (stateView != null && z) {
            stateView.showLoading();
        }
        if (TomatoLiveSDK.getSingleton().sdkCallbackListener != null) {
            TomatoLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelListener(getContext(), "5", new C147873(stateView, i, z, z2, lifecycleTransformer));
        }
    }

    /* renamed from: com.tomatolive.library.ui.presenter.HomeAllPresenter$3 */
    /* loaded from: classes5.dex */
    class C147873 implements TomatoLiveSDK.OnAdvChannelCallbackListener {
        final /* synthetic */ boolean val$isDownRefresh;
        final /* synthetic */ boolean val$isShow;
        final /* synthetic */ LifecycleTransformer val$lifecycleTransformer;
        final /* synthetic */ int val$pageNum;
        final /* synthetic */ StateView val$stateLayout;

        C147873(StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
            this.val$stateLayout = stateView;
            this.val$pageNum = i;
            this.val$isShow = z;
            this.val$isDownRefresh = z2;
            this.val$lifecycleTransformer = lifecycleTransformer;
        }

        @Override // com.tomatolive.library.TomatoLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataSuccess(Context context, String str) {
            try {
                if (TextUtils.isEmpty(str)) {
                    HomeAllPresenter.this.initLiveListFirst(this.val$stateLayout, this.val$pageNum, this.val$isShow, this.val$isDownRefresh, this.val$lifecycleTransformer);
                    return;
                }
                List list = (List) GsonUtils.fromJson(str, new TypeToken<List<BannerEntity>>() { // from class: com.tomatolive.library.ui.presenter.HomeAllPresenter.3.1
                }.getType());
                if (list != null && !list.isEmpty()) {
                    HomeAllPresenter.this.initObservableZip(this.val$stateLayout, this.val$isShow, this.val$isDownRefresh, HomeAllPresenter.this.mApiService.getV03AllListService(new RequestParams().getAdvChannelPageListParams(this.val$pageNum)).m15073u(new ServerResultFunction<HttpResultPageModel<LiveAdEntity>>() { // from class: com.tomatolive.library.ui.presenter.HomeAllPresenter.3.2
                    }).m15097o($$Lambda$HomeAllPresenter$3$TD60KyAxz4stET1psbfdmeKiU.INSTANCE).m15070v(new HttpResultFunction()), AbstractC18590z.m15369a(list), this.val$lifecycleTransformer);
                    return;
                }
                HomeAllPresenter.this.initLiveListFirst(this.val$stateLayout, this.val$pageNum, this.val$isShow, this.val$isDownRefresh, this.val$lifecycleTransformer);
            } catch (Exception unused) {
                HomeAllPresenter.this.initLiveListFirst(this.val$stateLayout, this.val$pageNum, this.val$isShow, this.val$isDownRefresh, this.val$lifecycleTransformer);
            }
        }

        @Override // com.tomatolive.library.TomatoLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataFail(int i, String str) {
            HomeAllPresenter.this.initLiveListFirst(this.val$stateLayout, this.val$pageNum, this.val$isShow, this.val$isDownRefresh, this.val$lifecycleTransformer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initLiveListFirst(StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        AbstractC18590z<List<BannerEntity>> zVar;
        AbstractC18590z<HttpResultPageModel<LiveEntity>> v = this.mApiService.getV03AllListService(new RequestParams().getAdvChannelPageListParams(i)).m15073u(new ServerResultFunction<HttpResultPageModel<LiveAdEntity>>() { // from class: com.tomatolive.library.ui.presenter.HomeAllPresenter.4
        }).m15097o($$Lambda$HomeAllPresenter$ZzadqxM5hsfJrGrKxSBFicEY6A.INSTANCE).m15070v(new HttpResultFunction());
        if (CacheUtils.isBannerListByCacheDisk("5")) {
            zVar = AbstractC18590z.m15369a(CacheUtils.getBannerListByCacheDisk("5"));
        } else {
            zVar = this.mApiService.getBannerListService(new RequestParams().getBannerListParams("5")).m15073u(new ServerResultFunction<List<BannerEntity>>() { // from class: com.tomatolive.library.ui.presenter.HomeAllPresenter.5
            }).m15070v(new HttpResultFunction());
        }
        initObservableZip(stateView, z, z2, v, zVar, lifecycleTransformer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initObservableZip(StateView stateView, boolean z, final boolean z2, AbstractC18590z<HttpResultPageModel<LiveEntity>> zVar, AbstractC18590z<List<BannerEntity>> zVar2, LifecycleTransformer lifecycleTransformer) {
        AbstractC18590z.m15309b(zVar, zVar2, $$Lambda$HomeAllPresenter$YDJBiExpTcg20QHbNpVwPrHRYo.INSTANCE).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) lifecycleTransformer).subscribe(new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<LiveEntity>>() { // from class: com.tomatolive.library.ui.presenter.HomeAllPresenter.6
            public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    ((IHomeAllView) HomeAllPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isHasBanner, httpResultPageModel.isMorePage(), z2);
                }
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IHomeAllView) HomeAllPresenter.this.getView()).onDataListFail(z2);
            }
        }, stateView, z, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ HttpResultPageModel lambda$initObservableZip$2(HttpResultPageModel httpResultPageModel, List list) throws Exception {
        if (list == null || list.isEmpty()) {
            httpResultPageModel.isHasBanner = false;
            return httpResultPageModel;
        }
        httpResultPageModel.isHasBanner = false;
        List<T> list2 = httpResultPageModel.dataList;
        if (list2 != 0 && list2.size() >= 6) {
            httpResultPageModel.isHasBanner = true;
            LiveEntity liveEntity = new LiveEntity();
            liveEntity.itemType = 2;
            liveEntity.bannerList = list;
            list2.add(6, liveEntity);
            CacheUtils.saveBannerListByCacheDisk("5", list);
        }
        return httpResultPageModel;
    }
}
