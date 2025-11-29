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
import com.slzhibo.library.model.LiveAdEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.view.iview.IHomeAllView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class HomeAllPresenter extends BasePresenter<IHomeAllView> {
    public final int bannerSpanPosition = 4;

    public HomeAllPresenter(Context context, IHomeAllView iHomeAllView) {
        super(context, iHomeAllView);
    }

    public void getLiveList(StateView stateView, int i, boolean z, final boolean z2, LifecycleTransformer lifecycleTransformer) {
        if (isApiService()) {
            getLiveObservable(i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleTransformer).subscribe(new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<LiveEntity>>() {
                public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
                    if (!HomeAllPresenter.this.isViewNull() && httpResultPageModel != null) {
                        ((IHomeAllView) HomeAllPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, false, httpResultPageModel.isMorePage(), z2);
                    }
                }

                public void onError(int i, String str) {
                    if (HomeAllPresenter.this.isViewNull() == 0) {
                        ((IHomeAllView) HomeAllPresenter.this.getView()).onDataListFail(z2);
                    }
                }
            }, stateView, z, false));
        }
    }

    public void getLiveListFirst(StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            initLiveListFirst(stateView, i, z, z2, lifecycleTransformer);
        } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            final StateView stateView2 = stateView;
            final int i2 = i;
            final boolean z3 = z;
            final boolean z4 = z2;
            final LifecycleTransformer lifecycleTransformer2 = lifecycleTransformer;
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelListener(getContext(), "5", new OnAdvChannelCallbackListener() {
                public void onAdvDataSuccess(android.content.Context r18, java.lang.String r19) {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                    /*
                    r17 = this;
                    r0 = r17;
                    r1 = android.text.TextUtils.isEmpty(r19);	 Catch:{ Exception -> 0x0067 }
                    if (r1 == 0) goto L_0x0018;	 Catch:{ Exception -> 0x0067 }
                L_0x0008:
                    r2 = com.slzhibo.library.ui.presenter.HomeAllPresenter.this;	 Catch:{ Exception -> 0x0067 }
                    r3 = r4;	 Catch:{ Exception -> 0x0067 }
                    r4 = r5;	 Catch:{ Exception -> 0x0067 }
                    r5 = r6;	 Catch:{ Exception -> 0x0067 }
                    r6 = r7;	 Catch:{ Exception -> 0x0067 }
                    r7 = r8;	 Catch:{ Exception -> 0x0067 }
                    r2.initLiveListFirst(r3, r4, r5, r6, r7);	 Catch:{ Exception -> 0x0067 }
                    return;	 Catch:{ Exception -> 0x0067 }
                L_0x0018:
                    r1 = new com.slzhibo.library.ui.presenter.HomeAllPresenter$2$1;	 Catch:{ Exception -> 0x0067 }
                    r1.<init>();	 Catch:{ Exception -> 0x0067 }
                    r1 = r1.getType();	 Catch:{ Exception -> 0x0067 }
                    r2 = r19;	 Catch:{ Exception -> 0x0067 }
                    r1 = com.slzhibo.library.utils.GsonUtils.fromJson(r2, r1);	 Catch:{ Exception -> 0x0067 }
                    r1 = (java.util.List) r1;	 Catch:{ Exception -> 0x0067 }
                    if (r1 == 0) goto L_0x0055;	 Catch:{ Exception -> 0x0067 }
                L_0x002b:
                    r2 = r1.isEmpty();	 Catch:{ Exception -> 0x0067 }
                    if (r2 == 0) goto L_0x0032;	 Catch:{ Exception -> 0x0067 }
                L_0x0031:
                    goto L_0x0055;	 Catch:{ Exception -> 0x0067 }
                L_0x0032:
                    r2 = com.slzhibo.library.ui.presenter.HomeAllPresenter.this;	 Catch:{ Exception -> 0x0067 }
                    r2 = r2.isApiService();	 Catch:{ Exception -> 0x0067 }
                    if (r2 != 0) goto L_0x003b;	 Catch:{ Exception -> 0x0067 }
                L_0x003a:
                    return;	 Catch:{ Exception -> 0x0067 }
                L_0x003b:
                    r2 = com.slzhibo.library.ui.presenter.HomeAllPresenter.this;	 Catch:{ Exception -> 0x0067 }
                    r3 = r5;	 Catch:{ Exception -> 0x0067 }
                    r8 = r2.getLiveObservable(r3);	 Catch:{ Exception -> 0x0067 }
                    r9 = io.reactivex.Observable.just(r1);	 Catch:{ Exception -> 0x0067 }
                    r4 = com.slzhibo.library.ui.presenter.HomeAllPresenter.this;	 Catch:{ Exception -> 0x0067 }
                    r5 = r4;	 Catch:{ Exception -> 0x0067 }
                    r6 = r6;	 Catch:{ Exception -> 0x0067 }
                    r7 = r7;	 Catch:{ Exception -> 0x0067 }
                    r10 = r8;	 Catch:{ Exception -> 0x0067 }
                    r4.initObservableZip(r5, r6, r7, r8, r9, r10);	 Catch:{ Exception -> 0x0067 }
                    goto L_0x0076;	 Catch:{ Exception -> 0x0067 }
                L_0x0055:
                    r11 = com.slzhibo.library.ui.presenter.HomeAllPresenter.this;	 Catch:{ Exception -> 0x0067 }
                    r12 = r4;	 Catch:{ Exception -> 0x0067 }
                    r13 = r5;	 Catch:{ Exception -> 0x0067 }
                    r14 = r6;	 Catch:{ Exception -> 0x0067 }
                    r15 = r7;	 Catch:{ Exception -> 0x0067 }
                    r1 = r8;	 Catch:{ Exception -> 0x0067 }
                    r16 = r1;	 Catch:{ Exception -> 0x0067 }
                    r11.initLiveListFirst(r12, r13, r14, r15, r16);	 Catch:{ Exception -> 0x0067 }
                    return;
                L_0x0067:
                    r2 = com.slzhibo.library.ui.presenter.HomeAllPresenter.this;
                    r3 = r4;
                    r4 = r5;
                    r5 = r6;
                    r6 = r7;
                    r7 = r8;
                    r2.initLiveListFirst(r3, r4, r5, r6, r7);
                L_0x0076:
                    return;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.presenter.HomeAllPresenter.2.onAdvDataSuccess(android.content.Context, java.lang.String):void");
                }

                public void onAdvDataFail(int i, String str) {
                    HomeAllPresenter.this.initLiveListFirst(stateView2, i2, z3, z4, lifecycleTransformer2);
                }
            });
        }
    }

    private void initLiveListFirst(StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        if (isApiService()) {
            Observable liveObservable = getLiveObservable(i);
            i = "5";
            if (CacheUtils.isBannerListByCacheDisk(i)) {
                i = Observable.just(CacheUtils.getBannerListByCacheDisk(i));
            } else {
                i = this.mApiService.getBannerListService(new RequestParams().getBannerListParams(i)).map(new ServerResultFunction<List<BannerEntity>>() {
                }).onErrorResumeNext(new HttpResultFunction());
            }
            initObservableZip(stateView, z, z2, liveObservable, i, lifecycleTransformer);
        }
    }

    private void initObservableZip(StateView stateView, boolean z, final boolean z2, Observable<HttpResultPageModel<LiveEntity>> observable, Observable<List<BannerEntity>> observable2, LifecycleTransformer lifecycleTransformer) {
        Observable.zip(observable, observable2, new -$$Lambda$HomeAllPresenter$tsova41xSl5ShKtOj2QfShG2-A4()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleTransformer).subscribe(new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<LiveEntity>>() {
            public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
                if (!HomeAllPresenter.this.isViewNull() && httpResultPageModel != null) {
                    ((IHomeAllView) HomeAllPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isHasBanner, httpResultPageModel.isMorePage(), z2);
                }
            }

            public void onError(int i, String str) {
                if (HomeAllPresenter.this.isViewNull() == 0) {
                    ((IHomeAllView) HomeAllPresenter.this.getView()).onDataListFail(z2);
                }
            }
        }, stateView, z, false));
    }

    public /* synthetic */ HttpResultPageModel lambda$initObservableZip$0$HomeAllPresenter(HttpResultPageModel httpResultPageModel, List list) throws Exception {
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

    private Observable<HttpResultPageModel<LiveEntity>> getLiveObservable(int i) {
        return this.mApiService.getV03AllListService(new RequestParams().getAdvChannelPageListParams(i)).map(new ServerResultFunction<HttpResultPageModel<LiveAdEntity>>() {
        }).flatMap(-$$Lambda$HomeAllPresenter$Jlh7Z1fikrHSgEg5x9QoFkMQm8w.INSTANCE).onErrorResumeNext(new HttpResultFunction());
    }
}
