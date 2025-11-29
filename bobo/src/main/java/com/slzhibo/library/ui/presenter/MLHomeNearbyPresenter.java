package com.slzhibo.library.ui.presenter;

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
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.view.iview.IMLHomeNearbyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class MLHomeNearbyPresenter extends BasePresenter<IMLHomeNearbyView> {
    public final int bannerSpanPosition = 4;
    private final String bannerType = "5";

    public MLHomeNearbyPresenter(Context context, IMLHomeNearbyView iMLHomeNearbyView) {
        super(context, iMLHomeNearbyView);
    }

    public void getLiveList(String str, StateView stateView, int i, boolean z, final boolean z2, LifecycleTransformer lifecycleTransformer) {
        if (isApiService()) {
            getLiveObservable(str, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleTransformer).subscribe(new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<LiveEntity>>() {
                /* class com.slzhibo.library.ui.presenter.MLHomeNearbyPresenter.AnonymousClass1 */

                public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
                    if (!MLHomeNearbyPresenter.this.isViewNull() && httpResultPageModel != null) {
                        ((IMLHomeNearbyView) MLHomeNearbyPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, false, httpResultPageModel.isMorePage(), z2);
                    }
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                    if (!MLHomeNearbyPresenter.this.isViewNull()) {
                        ((IMLHomeNearbyView) MLHomeNearbyPresenter.this.getView()).onDataListFail(z2);
                    }
                }
            }, stateView, z, false));
        }
    }

    public void getLiveListFirst(final String str, final StateView stateView, final int i, final boolean z, final boolean z2, final LifecycleTransformer lifecycleTransformer) {
        if (isApiService()) {
            if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
                initLiveListFirst(str, stateView, i, z, z2, lifecycleTransformer);
            } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
                SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelListener(getContext(), "5", new SLLiveSDK.OnAdvChannelCallbackListener() {
                    /* class com.slzhibo.library.ui.presenter.MLHomeNearbyPresenter.AnonymousClass2 */

                    @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
                    public void onAdvDataSuccess(Context context, String str) {
                        try {
                            if (TextUtils.isEmpty(str)) {
                                MLHomeNearbyPresenter.this.initLiveListFirst(str, stateView, i, z, z2, lifecycleTransformer);
                                return;
                            }
                            List list = (List) GsonUtils.fromJson(str, new TypeToken<List<BannerEntity>>() {
                                /* class com.slzhibo.library.ui.presenter.MLHomeNearbyPresenter.AnonymousClass2.AnonymousClass1 */
                            }.getType());
                            if (list != null) {
                                if (!list.isEmpty()) {
                                    MLHomeNearbyPresenter.this.initObservableZip(stateView, z, z2, MLHomeNearbyPresenter.this.getLiveObservable(str, i), Observable.just(list), lifecycleTransformer);
                                    return;
                                }
                            }
                            MLHomeNearbyPresenter.this.initLiveListFirst(str, stateView, i, z, z2, lifecycleTransformer);
                        } catch (Exception unused) {
                            MLHomeNearbyPresenter.this.initLiveListFirst(str, stateView, i, z, z2, lifecycleTransformer);
                        }
                    }

                    @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
                    public void onAdvDataFail(int i, String str) {
                        MLHomeNearbyPresenter.this.initLiveListFirst(str, stateView, i, z, z2, lifecycleTransformer);
                    }
                });
            }
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initLiveListFirst(String str, StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        Observable<R> observable;
        if (isApiService()) {
            Observable<HttpResultPageModel<LiveEntity>> liveObservable = getLiveObservable(str, i);
            if (CacheUtils.isBannerListByCacheDisk("5")) {
                observable = Observable.just(CacheUtils.getBannerListByCacheDisk("5"));
            } else {
                observable = this.mApiService.getBannerListService(new RequestParams().getBannerListParams("5")).map(new ServerResultFunction<List<BannerEntity>>() {
                    /* class com.slzhibo.library.ui.presenter.MLHomeNearbyPresenter.AnonymousClass3 */
                }).onErrorResumeNext(new HttpResultFunction());
            }
            initObservableZip(stateView, z, z2, liveObservable, observable, lifecycleTransformer);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initObservableZip(StateView stateView, boolean z, final boolean z2, Observable<HttpResultPageModel<LiveEntity>> observable, Observable<List<BannerEntity>> observable2, LifecycleTransformer lifecycleTransformer) {
        Observable.zip(observable, observable2, new BiFunction() {
            /* class com.slzhibo.library.ui.presenter.$$Lambda$MLHomeNearbyPresenter$oZNHw_R5BI1T2JwLGMWnMvIofE */

            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return MLHomeNearbyPresenter.this.lambda$initObservableZip$0$MLHomeNearbyPresenter((HttpResultPageModel) obj, (List) obj2);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleTransformer).subscribe(new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<LiveEntity>>() {
            /* class com.slzhibo.library.ui.presenter.MLHomeNearbyPresenter.AnonymousClass4 */

            public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
                if (!MLHomeNearbyPresenter.this.isViewNull() && httpResultPageModel != null) {
                    ((IMLHomeNearbyView) MLHomeNearbyPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isHasBanner, httpResultPageModel.isMorePage(), z2);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                if (!MLHomeNearbyPresenter.this.isViewNull()) {
                    ((IMLHomeNearbyView) MLHomeNearbyPresenter.this.getView()).onDataListFail(z2);
                }
            }
        }, stateView, z, false));
    }

    public /* synthetic */ HttpResultPageModel lambda$initObservableZip$0$MLHomeNearbyPresenter(HttpResultPageModel httpResultPageModel, List list) throws Exception {
        if (list == null || list.isEmpty()) {
            httpResultPageModel.isHasBanner = false;
            return httpResultPageModel;
        }
        httpResultPageModel.isHasBanner = false;
        List<T> list2 = httpResultPageModel.dataList;
        if (list2 != null && list2.size() == 3) {
            T t = (T) new LiveEntity();
            t.itemType = 4;
            list2.add(t);
        }
        if (list2 != null && list2.size() >= 4) {
            httpResultPageModel.isHasBanner = true;
            T t2 = (T) new LiveEntity();
            t2.itemType = 2;
            t2.bannerList = AppUtils.getImgBannerItem(list);
            list2.add(4, t2);
            CacheUtils.saveBannerListByCacheDisk("5", t2.bannerList);
        }
        return httpResultPageModel;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private Observable<HttpResultPageModel<LiveEntity>> getLiveObservable(String str, int i) {
        return this.mApiService.getNearbyListService(new RequestParams().getAdvChannelPageListParams(i, str)).map(new ServerResultFunction<HttpResultPageModel<LiveEntity>>() {
            /* class com.slzhibo.library.ui.presenter.MLHomeNearbyPresenter.AnonymousClass5 */
        }).onErrorResumeNext(new HttpResultFunction());
    }
}
