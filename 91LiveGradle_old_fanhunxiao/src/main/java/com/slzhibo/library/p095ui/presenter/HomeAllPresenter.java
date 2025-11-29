package com.slzhibo.library.p095ui.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.LiveAdEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.p095ui.view.iview.IHomeAllView;
import com.slzhibo.library.p095ui.view.widget.StateView;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;
import java.util.List;
import p114io.reactivex.Observable;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.schedulers.Schedulers;

/* renamed from: com.slzhibo.library.ui.presenter.HomeAllPresenter */
public class HomeAllPresenter extends BasePresenter<IHomeAllView> {
    public HomeAllPresenter(Context context, IHomeAllView iHomeAllView) {
        super(context, iHomeAllView);
    }

    public void getLiveList(StateView stateView, int i, boolean z, final boolean z2, LifecycleTransformer lifecycleTransformer) {
        this.mApiService.getV03AllListService(new RequestParams().getAdvChannelPageListParams(i)).map(new ServerResultFunction<HttpResultPageModel<LiveAdEntity>>(this) {
            /* class com.slzhibo.library.p095ui.presenter.HomeAllPresenter.C32692 */
        }).flatMap($$Lambda$HomeAllPresenter$CDDp_iXhHTuO5NDetqB9NRBSKIE.INSTANCE).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleTransformer).subscribe(new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<LiveEntity>>() {
            /* class com.slzhibo.library.p095ui.presenter.HomeAllPresenter.C32681 */

            public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
                if (!HomeAllPresenter.this.isViewNull() && httpResultPageModel != null) {
                    ((IHomeAllView) HomeAllPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, false, httpResultPageModel.isMorePage(), z2);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                if (!HomeAllPresenter.this.isViewNull()) {
                    ((IHomeAllView) HomeAllPresenter.this.getView()).onDataListFail(z2);
                }
            }
        }, stateView, z, false));
    }

    public void getLiveListFirst(final StateView stateView, final int i, final boolean z, final boolean z2, final LifecycleTransformer lifecycleTransformer) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            initLiveListFirst(stateView, i, z, z2, lifecycleTransformer);
            return;
        }
        if (stateView != null && z) {
            stateView.showLoading();
        }
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelListener(getContext(), "5", new SLLiveSDK.OnAdvChannelCallbackListener() {
                /* class com.slzhibo.library.p095ui.presenter.HomeAllPresenter.C32703 */

                @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
                public void onAdvDataSuccess(Context context, String str) {
                    try {
                        if (TextUtils.isEmpty(str)) {
                            HomeAllPresenter.this.initLiveListFirst(stateView, i, z, z2, lifecycleTransformer);
                            return;
                        }
                        List list = (List) GsonUtils.fromJson(str, new TypeToken<List<BannerEntity>>(this) {
                            /* class com.slzhibo.library.p095ui.presenter.HomeAllPresenter.C32703.C32711 */
                        }.getType());
                        if (list != null) {
                            if (!list.isEmpty()) {
                                HomeAllPresenter.this.initObservableZip(stateView, z, z2, ((BasePresenter) HomeAllPresenter.this).mApiService.getV03AllListService(new RequestParams().getAdvChannelPageListParams(i)).map(new ServerResultFunction<HttpResultPageModel<LiveAdEntity>>(this) {
                                    /* class com.slzhibo.library.p095ui.presenter.HomeAllPresenter.C32703.C32722 */
                                }).flatMap($$Lambda$HomeAllPresenter$3$Sqb3Ub79pbL_GNuSvFeBVDgr4Y0.INSTANCE).onErrorResumeNext(new HttpResultFunction()), Observable.just(list), lifecycleTransformer);
                                return;
                            }
                        }
                        HomeAllPresenter.this.initLiveListFirst(stateView, i, z, z2, lifecycleTransformer);
                    } catch (Exception unused) {
                        HomeAllPresenter.this.initLiveListFirst(stateView, i, z, z2, lifecycleTransformer);
                    }
                }

                @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
                public void onAdvDataFail(int i, String str) {
                    HomeAllPresenter.this.initLiveListFirst(stateView, i, z, z2, lifecycleTransformer);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initLiveListFirst(StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        Observable<R> observable;
        Observable<R> onErrorResumeNext = this.mApiService.getV03AllListService(new RequestParams().getAdvChannelPageListParams(i)).map(new ServerResultFunction<HttpResultPageModel<LiveAdEntity>>(this) {
            /* class com.slzhibo.library.p095ui.presenter.HomeAllPresenter.C32734 */
        }).flatMap($$Lambda$HomeAllPresenter$DMPAt0oGQ2woIIbWFpAi5JTmc.INSTANCE).onErrorResumeNext(new HttpResultFunction());
        if (CacheUtils.isBannerListByCacheDisk("5")) {
            observable = Observable.just(CacheUtils.getBannerListByCacheDisk("5"));
        } else {
            observable = this.mApiService.getBannerListService(new RequestParams().getBannerListParams("5")).map(new ServerResultFunction<List<BannerEntity>>(this) {
                /* class com.slzhibo.library.p095ui.presenter.HomeAllPresenter.C32745 */
            }).onErrorResumeNext(new HttpResultFunction());
        }
        initObservableZip(stateView, z, z2, onErrorResumeNext, observable, lifecycleTransformer);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initObservableZip(StateView stateView, boolean z, final boolean z2, Observable<HttpResultPageModel<LiveEntity>> observable, Observable<List<BannerEntity>> observable2, LifecycleTransformer lifecycleTransformer) {
        Observable.zip(observable, observable2, $$Lambda$HomeAllPresenter$i3y4UUEzegyLlBX0lqRC0zlDsLI.INSTANCE).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleTransformer).subscribe(new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<LiveEntity>>() {
            /* class com.slzhibo.library.p095ui.presenter.HomeAllPresenter.C32756 */

            public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
                if (!HomeAllPresenter.this.isViewNull() && httpResultPageModel != null) {
                    ((IHomeAllView) HomeAllPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isHasBanner, httpResultPageModel.isMorePage(), z2);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                if (!HomeAllPresenter.this.isViewNull()) {
                    ((IHomeAllView) HomeAllPresenter.this.getView()).onDataListFail(z2);
                }
            }
        }, stateView, z, false));
    }

    static /* synthetic */ HttpResultPageModel lambda$initObservableZip$2(HttpResultPageModel httpResultPageModel, List list) throws Exception {
        if (list == null || list.isEmpty()) {
            httpResultPageModel.isHasBanner = false;
            return httpResultPageModel;
        }
        httpResultPageModel.isHasBanner = false;
        List<T> list2 = httpResultPageModel.dataList;
        if (list2 != null && list2.size() >= 6) {
            httpResultPageModel.isHasBanner = true;
            T t = (T) new LiveEntity();
            t.itemType = 2;
            t.bannerList = list;
            list2.add(6, t);
            CacheUtils.saveBannerListByCacheDisk("5", list);
        }
        return httpResultPageModel;
    }
}
