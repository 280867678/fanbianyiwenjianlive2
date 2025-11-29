package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener;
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
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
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
                public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
                    if (!MLHomeNearbyPresenter.this.isViewNull() && httpResultPageModel != null) {
                        ((IMLHomeNearbyView) MLHomeNearbyPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, false, httpResultPageModel.isMorePage(), z2);
                    }
                }

                public void onError(int i, String str) {
                    if (MLHomeNearbyPresenter.this.isViewNull() == 0) {
                        ((IMLHomeNearbyView) MLHomeNearbyPresenter.this.getView()).onDataListFail(z2);
                    }
                }
            }, stateView, z, false));
        }
    }

    public void getLiveListFirst(String str, StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        if (isApiService()) {
            if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
                initLiveListFirst(str, stateView, i, z, z2, lifecycleTransformer);
            } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
                final String str2 = str;
                final StateView stateView2 = stateView;
                final int i2 = i;
                final boolean z3 = z;
                final boolean z4 = z2;
                final LifecycleTransformer lifecycleTransformer2 = lifecycleTransformer;
                SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelListener(getContext(), "5", new OnAdvChannelCallbackListener() {
                    public void onAdvDataSuccess(android.content.Context r20, java.lang.String r21) {
                        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                        /*
                        r19 = this;
                        r0 = r19;
                        r1 = android.text.TextUtils.isEmpty(r21);	 Catch:{ Exception -> 0x0068 }
                        if (r1 == 0) goto L_0x001a;	 Catch:{ Exception -> 0x0068 }
                    L_0x0008:
                        r2 = com.slzhibo.library.ui.presenter.MLHomeNearbyPresenter.this;	 Catch:{ Exception -> 0x0068 }
                        r3 = r4;	 Catch:{ Exception -> 0x0068 }
                        r4 = r5;	 Catch:{ Exception -> 0x0068 }
                        r5 = r6;	 Catch:{ Exception -> 0x0068 }
                        r6 = r7;	 Catch:{ Exception -> 0x0068 }
                        r7 = r8;	 Catch:{ Exception -> 0x0068 }
                        r8 = r9;	 Catch:{ Exception -> 0x0068 }
                        r2.initLiveListFirst(r3, r4, r5, r6, r7, r8);	 Catch:{ Exception -> 0x0068 }
                        return;	 Catch:{ Exception -> 0x0068 }
                    L_0x001a:
                        r1 = new com.slzhibo.library.ui.presenter.MLHomeNearbyPresenter$2$1;	 Catch:{ Exception -> 0x0068 }
                        r1.<init>();	 Catch:{ Exception -> 0x0068 }
                        r1 = r1.getType();	 Catch:{ Exception -> 0x0068 }
                        r2 = r21;	 Catch:{ Exception -> 0x0068 }
                        r1 = com.slzhibo.library.utils.GsonUtils.fromJson(r2, r1);	 Catch:{ Exception -> 0x0068 }
                        r1 = (java.util.List) r1;	 Catch:{ Exception -> 0x0068 }
                        if (r1 == 0) goto L_0x0050;	 Catch:{ Exception -> 0x0068 }
                    L_0x002d:
                        r2 = r1.isEmpty();	 Catch:{ Exception -> 0x0068 }
                        if (r2 == 0) goto L_0x0034;	 Catch:{ Exception -> 0x0068 }
                    L_0x0033:
                        goto L_0x0050;	 Catch:{ Exception -> 0x0068 }
                    L_0x0034:
                        r2 = com.slzhibo.library.ui.presenter.MLHomeNearbyPresenter.this;	 Catch:{ Exception -> 0x0068 }
                        r3 = r4;	 Catch:{ Exception -> 0x0068 }
                        r4 = r6;	 Catch:{ Exception -> 0x0068 }
                        r9 = r2.getLiveObservable(r3, r4);	 Catch:{ Exception -> 0x0068 }
                        r10 = io.reactivex.Observable.just(r1);	 Catch:{ Exception -> 0x0068 }
                        r5 = com.slzhibo.library.ui.presenter.MLHomeNearbyPresenter.this;	 Catch:{ Exception -> 0x0068 }
                        r6 = r5;	 Catch:{ Exception -> 0x0068 }
                        r7 = r7;	 Catch:{ Exception -> 0x0068 }
                        r8 = r8;	 Catch:{ Exception -> 0x0068 }
                        r11 = r9;	 Catch:{ Exception -> 0x0068 }
                        r5.initObservableZip(r6, r7, r8, r9, r10, r11);	 Catch:{ Exception -> 0x0068 }
                        goto L_0x0079;	 Catch:{ Exception -> 0x0068 }
                    L_0x0050:
                        r12 = com.slzhibo.library.ui.presenter.MLHomeNearbyPresenter.this;	 Catch:{ Exception -> 0x0068 }
                        r13 = r4;	 Catch:{ Exception -> 0x0068 }
                        r14 = r5;	 Catch:{ Exception -> 0x0068 }
                        r15 = r6;	 Catch:{ Exception -> 0x0068 }
                        r1 = r7;	 Catch:{ Exception -> 0x0068 }
                        r2 = r8;	 Catch:{ Exception -> 0x0068 }
                        r3 = r9;	 Catch:{ Exception -> 0x0068 }
                        r16 = r1;	 Catch:{ Exception -> 0x0068 }
                        r17 = r2;	 Catch:{ Exception -> 0x0068 }
                        r18 = r3;	 Catch:{ Exception -> 0x0068 }
                        r12.initLiveListFirst(r13, r14, r15, r16, r17, r18);	 Catch:{ Exception -> 0x0068 }
                        return;
                    L_0x0068:
                        r4 = com.slzhibo.library.ui.presenter.MLHomeNearbyPresenter.this;
                        r5 = r4;
                        r6 = r5;
                        r7 = r6;
                        r8 = r7;
                        r9 = r8;
                        r10 = r9;
                        r4.initLiveListFirst(r5, r6, r7, r8, r9, r10);
                    L_0x0079:
                        return;
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.presenter.MLHomeNearbyPresenter.2.onAdvDataSuccess(android.content.Context, java.lang.String):void");
                    }

                    public void onAdvDataFail(int i, String str) {
                        MLHomeNearbyPresenter.this.initLiveListFirst(str2, stateView2, i2, z3, z4, lifecycleTransformer2);
                    }
                });
            }
        }
    }

    private void initLiveListFirst(String str, StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        if (isApiService()) {
            Observable liveObservable = getLiveObservable(str, i);
            str = "5";
            if (CacheUtils.isBannerListByCacheDisk(str) != 0) {
                str = Observable.just(CacheUtils.getBannerListByCacheDisk(str));
            } else {
                str = this.mApiService.getBannerListService(new RequestParams().getBannerListParams(str)).map(new ServerResultFunction<List<BannerEntity>>() {
                }).onErrorResumeNext(new HttpResultFunction());
            }
            initObservableZip(stateView, z, z2, liveObservable, str, lifecycleTransformer);
        }
    }

    private void initObservableZip(StateView stateView, boolean z, final boolean z2, Observable<HttpResultPageModel<LiveEntity>> observable, Observable<List<BannerEntity>> observable2, LifecycleTransformer lifecycleTransformer) {
        Observable.zip(observable, observable2, new -$$Lambda$MLHomeNearbyPresenter$oZNHw_-R5BI1T2JwLGMWnMvIofE()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleTransformer).subscribe(new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<LiveEntity>>() {
            public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
                if (!MLHomeNearbyPresenter.this.isViewNull() && httpResultPageModel != null) {
                    ((IMLHomeNearbyView) MLHomeNearbyPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isHasBanner, httpResultPageModel.isMorePage(), z2);
                }
            }

            public void onError(int i, String str) {
                if (MLHomeNearbyPresenter.this.isViewNull() == 0) {
                    ((IMLHomeNearbyView) MLHomeNearbyPresenter.this.getView()).onDataListFail(z2);
                }
            }
        }, stateView, z, false));
    }

    public /* synthetic */ HttpResultPageModel lambda$initObservableZip$0$MLHomeNearbyPresenter(HttpResultPageModel httpResultPageModel, List list) throws Exception {
        if (list != null) {
            if (!list.isEmpty()) {
                LiveEntity liveEntity;
                httpResultPageModel.isHasBanner = false;
                List list2 = httpResultPageModel.dataList;
                if (list2 != null && list2.size() == 3) {
                    liveEntity = new LiveEntity();
                    liveEntity.itemType = 4;
                    list2.add(liveEntity);
                }
                if (list2 != null && list2.size() >= 4) {
                    httpResultPageModel.isHasBanner = true;
                    liveEntity = new LiveEntity();
                    liveEntity.itemType = 2;
                    liveEntity.bannerList = AppUtils.getImgBannerItem(list);
                    list2.add(4, liveEntity);
                    CacheUtils.saveBannerListByCacheDisk("5", liveEntity.bannerList);
                }
                return httpResultPageModel;
            }
        }
        httpResultPageModel.isHasBanner = false;
        return httpResultPageModel;
    }

    private Observable<HttpResultPageModel<LiveEntity>> getLiveObservable(String str, int i) {
        return this.mApiService.getNearbyListService(new RequestParams().getAdvChannelPageListParams(i, str)).map(new ServerResultFunction<HttpResultPageModel<LiveEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction());
    }
}
