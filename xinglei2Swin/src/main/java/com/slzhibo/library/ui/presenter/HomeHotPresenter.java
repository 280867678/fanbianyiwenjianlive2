package com.slzhibo.library.ui.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.IndexRankEntity;
import com.slzhibo.library.model.LiveAdEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import com.slzhibo.library.ui.view.iview.IHomeHotView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class HomeHotPresenter extends BasePresenter<IHomeHotView> {
    public HomeHotPresenter(Context context, IHomeHotView iHomeHotView) {
        super(context, iHomeHotView);
    }

    public void getLiveList(StateView stateView, int i, boolean z, final boolean z2, LifecycleTransformer lifecycleTransformer) {
        if (isApiService()) {
            this.mApiService.getV03RecommendListService(new RequestParams().getAdvChannelPageListParams(i)).map(new ServerResultFunction<HttpResultPageModel<LiveAdEntity>>() {
            }).flatMap(-$$Lambda$HomeHotPresenter$4GXTA1VxKXwgTQlqQXgOHhVefNg.INSTANCE).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleTransformer).subscribe(new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<LiveEntity>>() {
                public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
                    if (!HomeHotPresenter.this.isViewNull() && httpResultPageModel != null) {
                        ((IHomeHotView) HomeHotPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, false, httpResultPageModel.isMorePage(), z2);
                    }
                }

                public void onError(int i, String str) {
                    if (HomeHotPresenter.this.isViewNull() == 0) {
                        ((IHomeHotView) HomeHotPresenter.this.getView()).onDataListFail(z2);
                    }
                }
            }, stateView, z, false));
        }
    }

    public void onAnchorAuth() {
        if (isApiService()) {
            addMapSubscription(this.mApiService.getAnchorAuthService(new RequestParams().getUserIdParams()), new HttpRxObserver(getContext(), new ResultCallBack<AnchorEntity>() {
                public void onError(int i, String str) {
                }

                public void onSuccess(AnchorEntity anchorEntity) {
                    if (!HomeHotPresenter.this.isViewNull() && anchorEntity != null) {
                        ((IHomeHotView) HomeHotPresenter.this.getView()).onAnchorAuthSuccess(anchorEntity);
                    }
                }
            }, true));
        }
    }

    public void getBannerList(final String str) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            initBannerList(str);
        } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelListener(getContext(), str, new OnAdvChannelCallbackListener() {
                public void onAdvDataSuccess(Context context, String str) {
                    try {
                        if (TextUtils.isEmpty(str) != null) {
                            HomeHotPresenter.this.initBannerList(str);
                            return;
                        }
                        List list = (List) GsonUtils.fromJson(str, new TypeToken<List<BannerEntity>>() {
                        }.getType());
                        if (list != null) {
                            if (list.isEmpty() == null) {
                                if (HomeHotPresenter.this.isViewNull() == null) {
                                    ((IHomeHotView) HomeHotPresenter.this.getView()).onBannerListSuccess(list);
                                    return;
                                }
                                return;
                            }
                        }
                        HomeHotPresenter.this.initBannerList(str);
                    } catch (Context context2) {
                        context2.printStackTrace();
                        HomeHotPresenter.this.initBannerList(str);
                    }
                }

                public void onAdvDataFail(int i, String str) {
                    HomeHotPresenter.this.initBannerList(str);
                }
            });
        }
    }

    private void initBannerList(final String str) {
        if (CacheUtils.isBannerListByCacheDisk(str)) {
            Observable.just(CacheUtils.getBannerListByCacheDisk(str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<BannerEntity>>() {
                public void accept(List<BannerEntity> list) {
                    if (!HomeHotPresenter.this.isViewNull()) {
                        ((IHomeHotView) HomeHotPresenter.this.getView()).onBannerListSuccess(list);
                    }
                }
            });
        } else if (isApiService()) {
            addMapSubscription(this.mApiService.getBannerListService(new RequestParams().getBannerListParams(str)), new HttpRxObserver(getContext(), new ResultCallBack<List<BannerEntity>>() {
                public void onError(int i, String str) {
                }

                public void onSuccess(List<BannerEntity> list) {
                    CacheUtils.saveBannerListByCacheDisk(str, list);
                    if (!HomeHotPresenter.this.isViewNull()) {
                        ((IHomeHotView) HomeHotPresenter.this.getView()).onBannerListSuccess(list);
                    }
                }
            }, false, false));
        }
    }

    public void getTopList() {
        if (isApiService()) {
            addMapSubscription(this.mApiService.getIndexRankService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<List<IndexRankEntity>>() {
                public void onError(int i, String str) {
                }

                public void onSuccess(List<IndexRankEntity> list) {
                    if (!HomeHotPresenter.this.isViewNull() && list != null) {
                        ((IHomeHotView) HomeHotPresenter.this.getView()).onTopListSuccess(list);
                    }
                }
            }, false, false));
        }
    }

    public void getAllLiveList(LifecycleTransformer lifecycleTransformer) {
        SLLiveSDK.getSingleton().onAllLiveListUpdate(lifecycleTransformer);
    }

    public void getLiveHelperAppConfig() {
        if (isApiService()) {
            addMapSubscription(this.mApiService.getStartLiveAppConfigService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<LiveHelperAppConfigEntity>() {
                public void onSuccess(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
                    if (!HomeHotPresenter.this.isViewNull()) {
                        ((IHomeHotView) HomeHotPresenter.this.getView()).onLiveHelperAppConfigSuccess(liveHelperAppConfigEntity);
                    }
                }

                public void onError(int i, String str) {
                    if (HomeHotPresenter.this.isViewNull() == 0) {
                        ((IHomeHotView) HomeHotPresenter.this.getView()).onLiveHelperAppConfigFail();
                    }
                }
            }));
        }
    }
}
