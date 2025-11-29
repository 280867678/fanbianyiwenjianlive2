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
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.MLAnchorEntity;
import com.slzhibo.library.model.MLCallAnchorEntity;
import com.slzhibo.library.ui.view.iview.IMLFriendsView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class MLFriendsPresenter extends BasePresenter<IMLFriendsView> {
    public MLFriendsPresenter(Context context, IMLFriendsView iMLFriendsView) {
        super(context, iMLFriendsView);
    }

    public void sendDataListRequest(int i, StateView stateView, boolean z, int i2, final boolean z2) {
        addMapSubscription(this.mApiService.getMLAnchorListService(new RequestParams().getPageListParams(i2, 100)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<MLAnchorEntity>>() {
            public void onSuccess(HttpResultPageModel<MLAnchorEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    ((IMLFriendsView) MLFriendsPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z2);
                }
            }

            public void onError(int i, String str) {
                ((IMLFriendsView) MLFriendsPresenter.this.getView()).onDataListFail(z2);
            }
        }, stateView, z));
        if (z2 && AppUtils.isEnableVideoCallUrl() == 0) {
            SLLiveSDK.getSingleton().onSendMLCallUrlRequest();
        }
    }

    public void sendCallAnchorRequest(MLAnchorEntity mLAnchorEntity) {
        addMapSubscription(this.mApiService.getMLCallAnchorService(new RequestParams().getUserCardInfoParams(mLAnchorEntity.anchorId)), new HttpRxObserver(getContext(), new ResultCallBack<MLCallAnchorEntity>() {
            public void onSuccess(MLCallAnchorEntity mLCallAnchorEntity) {
                ((IMLFriendsView) MLFriendsPresenter.this.getView()).onCallAnchorSuccess(mLCallAnchorEntity);
            }

            public void onError(int i, String str) {
                if (AppUtils.isBalanceNotEnoughToRecharge(MLFriendsPresenter.this.getContext(), i) == null) {
                    ((IMLFriendsView) MLFriendsPresenter.this.getView()).onCallAnchorFail(i);
                }
            }
        }, true));
    }

    public void getBannerList(final String str) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            initBannerList(str);
        } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelListener(getContext(), str, new OnAdvChannelCallbackListener() {
                public void onAdvDataSuccess(Context context, String str) {
                    try {
                        if (TextUtils.isEmpty(str) != null) {
                            MLFriendsPresenter.this.initBannerList(str);
                            return;
                        }
                        List list = (List) GsonUtils.fromJson(str, new TypeToken<List<BannerEntity>>() {
                        }.getType());
                        if (list != null) {
                            if (list.isEmpty() == null) {
                                if (MLFriendsPresenter.this.isViewNull() == null) {
                                    ((IMLFriendsView) MLFriendsPresenter.this.getView()).onBannerListSuccess(list);
                                    return;
                                }
                                return;
                            }
                        }
                        MLFriendsPresenter.this.initBannerList(str);
                    } catch (Context context2) {
                        context2.printStackTrace();
                        MLFriendsPresenter.this.initBannerList(str);
                    }
                }

                public void onAdvDataFail(int i, String str) {
                    MLFriendsPresenter.this.initBannerList(str);
                }
            });
        }
    }

    private void initBannerList(final String str) {
        if (CacheUtils.isBannerListByCacheDisk(str)) {
            Observable.just(CacheUtils.getBannerListByCacheDisk(str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<BannerEntity>>() {
                public void accept(List<BannerEntity> list) {
                    if (!MLFriendsPresenter.this.isViewNull()) {
                        ((IMLFriendsView) MLFriendsPresenter.this.getView()).onBannerListSuccess(list);
                    }
                }
            });
        } else if (isApiService()) {
            addMapSubscription(this.mApiService.getBannerListService(new RequestParams().getBannerListParams(str)), new HttpRxObserver(getContext(), new ResultCallBack<List<BannerEntity>>() {
                public void onError(int i, String str) {
                }

                public void onSuccess(List<BannerEntity> list) {
                    CacheUtils.saveBannerListByCacheDisk(str, list);
                    if (!MLFriendsPresenter.this.isViewNull()) {
                        ((IMLFriendsView) MLFriendsPresenter.this.getView()).onBannerListSuccess(list);
                    }
                }
            }, false, false));
        }
    }

    public void sendRecommendAnchorRequest() {
        addMapSubscription(this.mApiService.getMLRecommendAnchorListService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<List<MLAnchorEntity>>() {
            public void onError(int i, String str) {
            }

            public void onSuccess(List<MLAnchorEntity> list) {
                ((IMLFriendsView) MLFriendsPresenter.this.getView()).onRecommendAnchorDataListSuccess(list);
            }
        }));
    }
}
