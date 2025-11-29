package com.slzhibo.library.ui.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener;
import com.slzhibo.library.SLLiveSDK.OnCommonCallbackListener;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.CacheApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.BoomStatusEntity;
import com.slzhibo.library.model.CheckTicketEntity;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.LYDevEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveInitInfoEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.model.OnLineUsersEntity;
import com.slzhibo.library.model.PKRecordEntity;
import com.slzhibo.library.model.PropConfigEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.model.QMInteractTaskListEntity;
import com.slzhibo.library.model.SJAnchorCardInfoEntity;
import com.slzhibo.library.model.TaskBoxEntity;
import com.slzhibo.library.model.TrumpetStatusEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.WSAddressEntity;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.model.YYNoticeEntity;
import com.slzhibo.library.model.db.GiftBoxEntity;
import com.slzhibo.library.ui.view.dialog.LoadingDialog;
import com.slzhibo.library.ui.view.iview.ISLLiveView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class SLLivePresenter extends BasePresenter<ISLLiveView> {
    private CompositeDisposable compositeDisposable;
    private LoadingDialog dialog = null;
    private boolean isLiveLeaveAction = null;

    public SLLivePresenter(Context context, ISLLiveView iSLLiveView) {
        super(context, iSLLiveView);
        if (this.compositeDisposable == null) {
            this.compositeDisposable = new CompositeDisposable();
        }
    }

    private void showLoadingDialogByLive(boolean z) {
        if (this.dialog == null) {
            this.dialog = new LoadingDialog(getContext(), false);
        }
        if (z) {
            z = this.dialog;
            if (z && !z.isShowing()) {
                this.dialog.show();
            }
        }
    }

    private void dismissLoadingDialogByLive() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.dialog;	 Catch:{ Exception -> 0x0011 }
        if (r0 == 0) goto L_0x0011;	 Catch:{ Exception -> 0x0011 }
    L_0x0004:
        r0 = r1.dialog;	 Catch:{ Exception -> 0x0011 }
        r0 = r0.isShowing();	 Catch:{ Exception -> 0x0011 }
        if (r0 == 0) goto L_0x0011;	 Catch:{ Exception -> 0x0011 }
    L_0x000c:
        r0 = r1.dialog;	 Catch:{ Exception -> 0x0011 }
        r0.dismiss();	 Catch:{ Exception -> 0x0011 }
    L_0x0011:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.presenter.SLLivePresenter.dismissLoadingDialogByLive():void");
    }

    public void setEnterOrLeaveLiveRoomMsg(final String str) {
        if (!AppUtils.isVisitor()) {
            if (TextUtils.equals(ConstantUtils.ENTER_TYPE, str)) {
                this.isLiveLeaveAction = false;
                compositeDisposableAdd(Observable.timer(10, TimeUnit.MINUTES, AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() {
                    public void accept(Long l) throws Exception {
                        SLLivePresenter.this.isLiveLeaveAction = true;
                        SLLivePresenter.this.mApiService.getLiveEnterActionService(new RequestParams().getUserLiveActionParams(str)).map(new ServerResultFunction<Object>() {
                        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SimpleRxObserver<Object>(SLLivePresenter.this.getContext(), false) {
                            public void accept(Object obj) {
                            }

                            public void onSubscribe(Disposable disposable) {
                                super.onSubscribe(disposable);
                                SLLivePresenter.this.compositeDisposableAdd(disposable);
                            }
                        });
                    }
                }));
            } else if (this.isLiveLeaveAction) {
                this.mApiService.getLiveLeaveActionService(new RequestParams().getUserLiveActionParams(str)).map(new ServerResultFunction<Object>() {
                }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SimpleRxObserver<Object>(getContext(), false) {
                    public void accept(Object obj) {
                    }

                    public void onSubscribe(Disposable disposable) {
                        super.onSubscribe(disposable);
                        SLLivePresenter.this.compositeDisposableAdd(disposable);
                    }
                });
            }
        }
    }

    public void getGiftList() {
        this.mApiService.giftListV2(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<GiftDownloadItemEntity>>() {
        }).flatMap(new Function<List<GiftDownloadItemEntity>, ObservableSource<List<GiftDownloadItemEntity>>>() {
            public ObservableSource<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
                GiftDownLoadManager.getInstance().updateLocalDownloadList(list);
                List arrayList = new ArrayList();
                for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
                    if (!giftDownloadItemEntity.isLuckyGift()) {
                        arrayList.add(giftDownloadItemEntity);
                    }
                }
                return Observable.just(arrayList);
            }
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<GiftDownloadItemEntity>>(getContext(), false) {
            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(List<GiftDownloadItemEntity> list) {
                if (list != null) {
                    ((ISLLiveView) SLLivePresenter.this.getView()).onGiftListSuccess(list);
                }
            }
        });
    }

    public void attentionAnchor(String str, int i) {
        this.mApiService.getAttentionAnchorService(new RequestParams().getAttentionAnchorParams(str, i)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext(), false) {
            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(Object obj) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onAttentionSuccess();
            }
        });
    }

    public void getAnchorInfo(String str) {
        ApiRetrofit.getInstance().getApiService().getAnchorInfoService(new RequestParams().getAnchorInfoParams(str)).map(new ServerResultFunction<AnchorEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<AnchorEntity>(getContext(), false) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(AnchorEntity anchorEntity) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onAnchorInfoSuccess(anchorEntity);
            }

            public void onError(Throwable th) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onAnchorInfoFail();
            }
        });
    }

    public void getUserCardInfo(String str) {
        this.mApiService.getUserCardInfo(new RequestParams().getUserCardInfoParams(str)).map(new ServerResultFunction<UserEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<UserEntity>(getContext(), false) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(UserEntity userEntity) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onUserCardInfoSuccess(userEntity);
            }

            public void onError(int i, String str) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onUserCardInfoFail(i, str);
            }
        });
    }

    public void getUserOver() {
        getUserOver(false, null);
    }

    public void getUserOver(boolean z, ResultCallBack<MyAccountEntity> resultCallBack) {
        final boolean z2 = z;
        final ResultCallBack<MyAccountEntity> resultCallBack2 = resultCallBack;
        ApiRetrofit.getInstance().getApiService().getQueryBalanceService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<MyAccountEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<MyAccountEntity>(getContext(), false) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
                if (z2 != null) {
                    SLLivePresenter.this.showLoadingDialogByLive(true);
                }
            }

            public void accept(MyAccountEntity myAccountEntity) {
                if (z2) {
                    SLLivePresenter.this.dismissLoadingDialogByLive();
                }
                ((ISLLiveView) SLLivePresenter.this.getView()).onUserOverSuccess(myAccountEntity);
                ResultCallBack resultCallBack = resultCallBack2;
                if (resultCallBack != null) {
                    resultCallBack.onSuccess(myAccountEntity);
                }
            }

            public void onError(Throwable th) {
                if (z2 != null) {
                    SLLivePresenter.this.dismissLoadingDialogByLive();
                }
                ((ISLLiveView) SLLivePresenter.this.getView()).onUserOverFail();
                th = resultCallBack2;
                if (th != null) {
                    th.onError(0, "");
                }
            }
        });
    }

    public void getCurrentOnlineUserList(final String str, long j) {
        compositeDisposableAdd(Observable.interval(0, j, TimeUnit.SECONDS).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer<Long>() {
            public void accept(Long l) throws Exception {
                SLLivePresenter.this.mApiService.getCurrentOnlineUserListService(new RequestParams().getCurrentOnlineUserList(str)).map(new ServerResultFunction<OnLineUsersEntity>() {
                }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<OnLineUsersEntity>(SLLivePresenter.this.getContext(), false) {
                    public void onSubscribe(Disposable disposable) {
                        super.onSubscribe(disposable);
                        SLLivePresenter.this.compositeDisposableAdd(disposable);
                    }

                    public void accept(OnLineUsersEntity onLineUsersEntity) {
                        if (onLineUsersEntity != null) {
                            ((ISLLiveView) SLLivePresenter.this.getView()).onLiveAudiencesSuccess(onLineUsersEntity);
                        }
                    }
                });
            }
        }));
    }

    public void getLiveInitInfo(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        final boolean z5 = z;
        final String str3 = str;
        final String str4 = str2;
        final boolean z6 = z2;
        final boolean z7 = z4;
        this.mApiService.getLiveInitInfoService(new RequestParams().getLiveInitInfoParams(str, str2, z3)).map(new ServerResultFunction<LiveInitInfoEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<LiveInitInfoEntity>(getContext()) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
                SLLivePresenter.this.showLoadingDialogByLive(z5);
            }

            public void accept(LiveInitInfoEntity liveInitInfoEntity) {
                SLLivePresenter.this.dismissLoadingDialogByLive();
                ((ISLLiveView) SLLivePresenter.this.getView()).onLiveInitInfoSuccess(str3, str4, liveInitInfoEntity, z6, z7);
            }

            public void onError(Throwable th) {
                super.onError(th);
                SLLivePresenter.this.dismissLoadingDialogByLive();
            }

            public void onError(int i, String str) {
                super.onError(i, str);
                ((ISLLiveView) SLLivePresenter.this.getView()).onLiveInitInfoFail(i, str);
            }
        });
    }

    public void getAdImageList(final String str) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            initAdImageList(str);
        } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelListener(getContext(), str, new OnAdvChannelCallbackListener() {
                public void onAdvDataSuccess(Context context, String str) {
                    try {
                        if (TextUtils.isEmpty(str) != null) {
                            SLLivePresenter.this.initAdImageList(str);
                            return;
                        }
                        List list = (List) GsonUtils.fromJson(str, new TypeToken<List<BannerEntity>>() {
                        }.getType());
                        if (list != null) {
                            if (list.isEmpty() == null) {
                                if (SLLivePresenter.this.isViewNull() == null) {
                                    ((ISLLiveView) SLLivePresenter.this.getView()).onLiveAdListSuccess(str, list);
                                    return;
                                }
                                return;
                            }
                        }
                        SLLivePresenter.this.initAdImageList(str);
                    } catch (Context context2) {
                        context2.printStackTrace();
                        SLLivePresenter.this.initAdImageList(str);
                    }
                }

                public void onAdvDataFail(int i, String str) {
                    SLLivePresenter.this.initAdImageList(str);
                }
            });
        }
    }

    private void initAdImageList(final String str) {
        if (CacheUtils.isBannerListByCacheDisk(str)) {
            Observable.just(CacheUtils.getBannerListByCacheDisk(str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<BannerEntity>>() {
                public void accept(List<BannerEntity> list) {
                    if (!SLLivePresenter.this.isViewNull()) {
                        ((ISLLiveView) SLLivePresenter.this.getView()).onLiveAdListSuccess(str, list);
                    }
                }
            });
        } else {
            ApiRetrofit.getInstance().getApiService().getBannerListService(new RequestParams().getBannerListParams(str)).map(new ServerResultFunction<List<BannerEntity>>() {
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<BannerEntity>>(getContext(), false) {
                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                    SLLivePresenter.this.compositeDisposableAdd(disposable);
                }

                public void accept(List<BannerEntity> list) {
                    if (list != null) {
                        CacheUtils.saveBannerListByCacheDisk(str, list);
                        if (!SLLivePresenter.this.isViewNull()) {
                            ((ISLLiveView) SLLivePresenter.this.getView()).onLiveAdListSuccess(str, list);
                        }
                    }
                }

                public void onError(Throwable th) {
                    if (SLLivePresenter.this.isViewNull() == null) {
                        ((ISLLiveView) SLLivePresenter.this.getView()).onLiveAdListFail(str);
                    }
                }
            });
        }
    }

    public void getLiveAdNoticeList() {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            initLiveAdNoticeList();
        } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelLiveNoticeListener(getContext(), new OnAdvChannelCallbackListener() {
                public void onAdvDataSuccess(android.content.Context r1, java.lang.String r2) {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                    /*
                    r0 = this;
                    r1 = android.text.TextUtils.isEmpty(r2);	 Catch:{ Exception -> 0x0031 }
                    if (r1 == 0) goto L_0x000c;	 Catch:{ Exception -> 0x0031 }
                L_0x0006:
                    r1 = com.slzhibo.library.ui.presenter.SLLivePresenter.this;	 Catch:{ Exception -> 0x0031 }
                    r1.initLiveAdNoticeList();	 Catch:{ Exception -> 0x0031 }
                    return;	 Catch:{ Exception -> 0x0031 }
                L_0x000c:
                    r1 = com.slzhibo.library.model.BannerEntity.class;	 Catch:{ Exception -> 0x0031 }
                    r1 = com.slzhibo.library.utils.GsonUtils.fromJson(r2, r1);	 Catch:{ Exception -> 0x0031 }
                    r1 = (com.slzhibo.library.model.BannerEntity) r1;	 Catch:{ Exception -> 0x0031 }
                    if (r1 != 0) goto L_0x001c;	 Catch:{ Exception -> 0x0031 }
                L_0x0016:
                    r1 = com.slzhibo.library.ui.presenter.SLLivePresenter.this;	 Catch:{ Exception -> 0x0031 }
                    r1.initLiveAdNoticeList();	 Catch:{ Exception -> 0x0031 }
                    return;	 Catch:{ Exception -> 0x0031 }
                L_0x001c:
                    r2 = com.slzhibo.library.ui.presenter.SLLivePresenter.this;	 Catch:{ Exception -> 0x0031 }
                    r2 = r2.isViewNull();	 Catch:{ Exception -> 0x0031 }
                    if (r2 == 0) goto L_0x0025;	 Catch:{ Exception -> 0x0031 }
                L_0x0024:
                    return;	 Catch:{ Exception -> 0x0031 }
                L_0x0025:
                    r2 = com.slzhibo.library.ui.presenter.SLLivePresenter.this;	 Catch:{ Exception -> 0x0031 }
                    r2 = r2.getView();	 Catch:{ Exception -> 0x0031 }
                    r2 = (com.slzhibo.library.ui.view.iview.ISLLiveView) r2;	 Catch:{ Exception -> 0x0031 }
                    r2.onLiveAdNoticeSuccess(r1);	 Catch:{ Exception -> 0x0031 }
                    goto L_0x0036;
                L_0x0031:
                    r1 = com.slzhibo.library.ui.presenter.SLLivePresenter.this;
                    r1.initLiveAdNoticeList();
                L_0x0036:
                    return;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.presenter.SLLivePresenter.22.onAdvDataSuccess(android.content.Context, java.lang.String):void");
                }

                public void onAdvDataFail(int i, String str) {
                    SLLivePresenter.this.initLiveAdNoticeList();
                }
            });
        }
    }

    private void initLiveAdNoticeList() {
        if (CacheUtils.isLiveNoticeByCacheDisk()) {
            Observable.just(CacheUtils.getLiveNoticeByCacheDisk()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<BannerEntity>() {
                public void accept(BannerEntity bannerEntity) {
                    if (!SLLivePresenter.this.isViewNull()) {
                        ((ISLLiveView) SLLivePresenter.this.getView()).onLiveAdNoticeSuccess(bannerEntity);
                    }
                }
            });
        } else {
            ApiRetrofit.getInstance().getApiService().getNoticeListService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<BannerEntity>() {
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<BannerEntity>(getContext(), false) {
                public void onError(Throwable th) {
                }

                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                    SLLivePresenter.this.compositeDisposableAdd(disposable);
                }

                public void accept(BannerEntity bannerEntity) {
                    if (bannerEntity != null) {
                        CacheUtils.saveLiveNoticeByCacheDisk(bannerEntity);
                        if (!SLLivePresenter.this.isViewNull()) {
                            ((ISLLiveView) SLLivePresenter.this.getView()).onLiveAdNoticeSuccess(bannerEntity);
                        }
                    }
                }
            });
        }
    }

    public void getBroadcastClick(String str) {
        this.mApiService.broadcastClickCountUpdate(new RequestParams().getBroadcastClickParams(str)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext(), false) {
            public void accept(Object obj) {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }
        });
    }

    public void getPersonalGuardInfo(String str) {
        this.mApiService.getMyGuardInfoService(new RequestParams().getPersonalGuardInfoParams(str)).map(new ServerResultFunction<GuardItemEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<GuardItemEntity>(getContext(), false) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(GuardItemEntity guardItemEntity) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onPersonalGuardInfoSuccess(guardItemEntity);
            }

            public void onError(Throwable th) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onPersonalGuardInfoFail();
            }
        });
    }

    public void getWebSocketAddress(String str, String str2) {
        this.mApiService.getWebSocketAddressService(new RequestParams().getWebSocketAddressParams(str, str2)).map(new ServerResultFunction<WSAddressEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<WSAddressEntity>(getContext(), false) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(WSAddressEntity wSAddressEntity) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onWebSocketAddressSuccess(wSAddressEntity);
            }

            public void onError(Throwable th) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onWebSocketAddressFail();
            }
        });
    }

    public void getLivePopularity(final String str, final String str2) {
        compositeDisposableAdd(Observable.interval(0, 15, TimeUnit.SECONDS).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer<Long>() {
            public void accept(Long l) throws Exception {
                CacheApiRetrofit.getInstance().getApiService().getLivePopularityService(str2, UserInfoManager.getInstance().getAppId(), str).map(new ServerResultFunction<LiveEntity>() {
                }).onErrorResumeNext(new HttpResultFunction<LiveEntity>() {
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<LiveEntity>(SLLivePresenter.this.getContext(), false) {
                    public void onSubscribe(Disposable disposable) {
                        super.onSubscribe(disposable);
                        SLLivePresenter.this.compositeDisposableAdd(disposable);
                    }

                    public void accept(LiveEntity liveEntity) {
                        if (liveEntity != null) {
                            ((ISLLiveView) SLLivePresenter.this.getView()).onLivePopularitySuccess(NumberUtils.string2long(liveEntity.popularity));
                        }
                    }
                });
            }
        }));
    }

    public void getGiftBoxList(long j, final String str) {
        onTimerDelayAction(j, new ResultCallBack<Object>() {
            public void onError(int i, String str) {
            }

            public void onSuccess(Object obj) {
                ApiRetrofit.getInstance().getApiService().getGiftBoxListService(new RequestParams().getGiftBoxListParams(str)).map(new ServerResultFunction<List<GiftBoxEntity>>() {
                }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<GiftBoxEntity>>(SLLivePresenter.this.getContext(), false) {
                    public void onError(Throwable th) {
                    }

                    public void onSubscribe(Disposable disposable) {
                        super.onSubscribe(disposable);
                        SLLivePresenter.this.compositeDisposableAdd(disposable);
                    }

                    public void accept(List<GiftBoxEntity> list) {
                        if (list != null) {
                            ((ISLLiveView) SLLivePresenter.this.getView()).onGiftBoxListSuccess(list);
                        }
                    }
                });
            }
        });
    }

    public void getTaskList(final boolean z) {
        ApiRetrofit.getInstance().getApiService().getTaskBoxList(new RequestParams().getTaskBoxListParams()).map(new ServerResultFunction<List<TaskBoxEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<TaskBoxEntity>>(getContext(), false) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(List<TaskBoxEntity> list) {
                if (list != null) {
                    ((ISLLiveView) SLLivePresenter.this.getView()).onTaskListSuccess(list, z);
                }
            }

            public void onError(Throwable th) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onTaskListFail();
            }
        });
    }

    public void getTaskTake(final TaskBoxEntity taskBoxEntity) {
        this.mApiService.getTaskBoxTake(new RequestParams().getTaskChangeParams(taskBoxEntity.getId())).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext()) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(Object obj) {
                if (obj != null) {
                    ((ISLLiveView) SLLivePresenter.this.getView()).onTaskTakeSuccess(taskBoxEntity);
                }
            }

            public void onError(Throwable th) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onTaskTakeFail();
            }
        });
    }

    public void changeTaskState(final TaskBoxEntity taskBoxEntity) {
        this.mApiService.changeTaskState(new RequestParams().getTaskChangeParams(taskBoxEntity.getId())).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext(), false) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(Object obj) {
                if (obj != null) {
                    ((ISLLiveView) SLLivePresenter.this.getView()).onTaskChangeSuccess(taskBoxEntity);
                }
            }

            public void onError(Throwable th) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onTaskChangeFail(taskBoxEntity);
            }
        });
    }

    public void getTrumpetStatus() {
        this.mApiService.getTrumpetStatus(new RequestParams().getDefaultParams()).map(new ServerResultFunction<TrumpetStatusEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<TrumpetStatusEntity>(getContext(), false) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(TrumpetStatusEntity trumpetStatusEntity) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onTrumpetStatusSuccess(trumpetStatusEntity);
            }

            public void onError(Throwable th) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onTrumpetStatusFail();
            }
        });
    }

    public void sendTrumpet(String str) {
        addMapSubscription(this.mApiService.sendTrumpet(new RequestParams().getTrumpetSendParams(str)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            public void onSuccess(Object obj) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onTrumpetSendSuccess();
            }

            public void onError(int i, String str) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onTrumpetSendFail(i);
            }
        }));
    }

    public void updateTrumpetClickCount(String str) {
        this.mApiService.updateClickTrumpetCount(new RequestParams().getTrumpetSendUpdateTrumpetClickCountParams(str)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext(), false) {
            public void accept(Object obj) {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }
        });
    }

    public void updateStartLiveNoticeCount(String str) {
        this.mApiService.startLiveNoticeClickCountUpdateService(new RequestParams().getVipSeatListParams(str)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext(), false) {
            public void accept(Object obj) {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }
        });
    }

    public void getFragmentConfig(String str) {
        this.mApiService.getPropFragmentConfigService(new RequestParams().getLiveId(str)).map(new ServerResultFunction<PropConfigEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<PropConfigEntity>(getContext()) {
            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(PropConfigEntity propConfigEntity) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onFragmentConfigSuccess(propConfigEntity);
            }
        });
    }

    public void getUsePropService(final PropConfigEntity propConfigEntity, String str) {
        this.mApiService.getUsePropService(new RequestParams().getLiveId(str)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext()) {
            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(Object obj) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onUseFragmentSuccess(propConfigEntity);
            }
        });
    }

    public void getBoomStatus(String str) {
        this.mApiService.getBoomStatusService(new RequestParams().getLiveId(str)).map(new ServerResultFunction<BoomStatusEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<BoomStatusEntity>(getContext(), false) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(BoomStatusEntity boomStatusEntity) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onBoomStatusSuccess(boomStatusEntity);
            }

            public void onError(Throwable th) {
                super.onError(th);
                ((ISLLiveView) SLLivePresenter.this.getView()).onBoomStatusFail();
            }
        });
    }

    public void showUserManageMenu(String str, String str2, ResultCallBack<UserEntity> resultCallBack) {
        addMapSubscription(this.mApiService.getJudgeUserBanPostService(new RequestParams().getJudgeUserBanPostParams(str, str2)), new HttpRxObserver(getContext(), resultCallBack));
    }

    public void watchHistoryReport(String str, long j) {
        this.mApiService.getWatchHistoryService(new RequestParams().getWatchHistoryParams(str, j)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SimpleRxObserver<Object>(getContext(), false) {
            public void accept(Object obj) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }
        });
    }

    public void clearCompositeDisposable() {
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    public void compositeDisposableAdd(Disposable disposable) {
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposable);
        }
    }

    public void getAnchorFrozenStatus(final ResultCallBack<AnchorEntity> resultCallBack) {
        this.mApiService.getAnchorFrozenStatusService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<AnchorEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<AnchorEntity>(getContext()) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(AnchorEntity anchorEntity) {
                ResultCallBack resultCallBack = resultCallBack;
                if (resultCallBack != null) {
                    resultCallBack.onSuccess(anchorEntity);
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
                ResultCallBack resultCallBack = resultCallBack;
                if (resultCallBack != null) {
                    resultCallBack.onError(-1, th.getMessage());
                }
            }
        });
    }

    public void onUserCheckTicket(String str, final boolean z) {
        this.mApiService.getCheckTicketService(new RequestParams().getUserCheckTicketParams(str)).map(new ServerResultFunction<CheckTicketEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<CheckTicketEntity>(getContext()) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
                SLLivePresenter.this.showLoadingDialogByLive(z);
            }

            public void accept(CheckTicketEntity checkTicketEntity) {
                SLLivePresenter.this.dismissLoadingDialogByLive();
                ((ISLLiveView) SLLivePresenter.this.getView()).onUserCheckTicketSuccess(checkTicketEntity);
            }

            public void onError(Throwable th) {
                super.onError(th);
                SLLivePresenter.this.dismissLoadingDialogByLive();
            }

            public void onError(int i, String str) {
                super.onError(i, str);
                ((ISLLiveView) SLLivePresenter.this.getView()).onUserCheckTicketFail(i, str);
            }
        });
    }

    public void initLocalComponentsCache() {
        if (SLLiveSDK.getSingleton().isLiveGameChannel()) {
            ApiRetrofit.getInstance().getApiService().getGameComponentService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<ComponentsEntity>>() {
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<ComponentsEntity>>(getContext(), false) {
                public void onError(Throwable th) {
                }

                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                    SLLivePresenter.this.compositeDisposableAdd(disposable);
                }

                public void accept(List<ComponentsEntity> list) {
                    CacheUtils.saveLocalComponentsCache(list);
                }
            });
        } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            loadChannelComponentsData(null);
        }
    }

    private void loadChannelComponentsData(ComponentsEntity componentsEntity) {
        SLLiveSDK.getSingleton().sdkCallbackListener.onAppCommonCallbackListener(getContext(), 274, new OnCommonCallbackListener() {
            public void onDataFail(Throwable th, int i) {
            }

            public void onDataSuccess(android.content.Context r4, java.lang.Object r5) {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r3 = this;
                if (r5 != 0) goto L_0x0008;
            L_0x0002:
                r4 = com.slzhibo.library.ui.presenter.SLLivePresenter.this;
                r4.saveLotteryComponentsCache();
                return;
            L_0x0008:
                r4 = r5 instanceof java.lang.String;
                if (r4 == 0) goto L_0x005b;
            L_0x000c:
                r5 = (java.lang.String) r5;	 Catch:{ Exception -> 0x0055 }
                r4 = new com.slzhibo.library.ui.presenter.SLLivePresenter$61$1;	 Catch:{ Exception -> 0x0055 }
                r4.<init>();	 Catch:{ Exception -> 0x0055 }
                r4 = r4.getType();	 Catch:{ Exception -> 0x0055 }
                r4 = com.slzhibo.library.utils.GsonUtils.fromJson(r5, r4);	 Catch:{ Exception -> 0x0055 }
                r4 = (java.util.List) r4;	 Catch:{ Exception -> 0x0055 }
                if (r4 == 0) goto L_0x004f;	 Catch:{ Exception -> 0x0055 }
            L_0x001f:
                r5 = r4.isEmpty();	 Catch:{ Exception -> 0x0055 }
                if (r5 == 0) goto L_0x0026;	 Catch:{ Exception -> 0x0055 }
            L_0x0025:
                goto L_0x004f;	 Catch:{ Exception -> 0x0055 }
            L_0x0026:
                r5 = r4.iterator();	 Catch:{ Exception -> 0x0055 }
                r0 = 0;	 Catch:{ Exception -> 0x0055 }
                r1 = 0;	 Catch:{ Exception -> 0x0055 }
            L_0x002c:
                r2 = r5.hasNext();	 Catch:{ Exception -> 0x0055 }
                if (r2 == 0) goto L_0x0040;	 Catch:{ Exception -> 0x0055 }
            L_0x0032:
                r2 = r5.next();	 Catch:{ Exception -> 0x0055 }
                r2 = (com.slzhibo.library.model.ComponentsEntity) r2;	 Catch:{ Exception -> 0x0055 }
                r2 = r2.isCacheLotteryComponents();	 Catch:{ Exception -> 0x0055 }
                if (r2 == 0) goto L_0x002c;	 Catch:{ Exception -> 0x0055 }
            L_0x003e:
                r1 = 1;	 Catch:{ Exception -> 0x0055 }
                goto L_0x002c;	 Catch:{ Exception -> 0x0055 }
            L_0x0040:
                if (r1 != 0) goto L_0x004b;	 Catch:{ Exception -> 0x0055 }
            L_0x0042:
                r5 = com.slzhibo.library.ui.presenter.SLLivePresenter.this;	 Catch:{ Exception -> 0x0055 }
                r5 = r5.getLocalLotteryComponents();	 Catch:{ Exception -> 0x0055 }
                r4.add(r0, r5);	 Catch:{ Exception -> 0x0055 }
            L_0x004b:
                com.slzhibo.library.utils.CacheUtils.saveLocalComponentsCache(r4);	 Catch:{ Exception -> 0x0055 }
                goto L_0x0060;	 Catch:{ Exception -> 0x0055 }
            L_0x004f:
                r4 = com.slzhibo.library.ui.presenter.SLLivePresenter.this;	 Catch:{ Exception -> 0x0055 }
                r4.saveLotteryComponentsCache();	 Catch:{ Exception -> 0x0055 }
                return;
            L_0x0055:
                r4 = com.slzhibo.library.ui.presenter.SLLivePresenter.this;
                r4.saveLotteryComponentsCache();
                goto L_0x0060;
            L_0x005b:
                r4 = com.slzhibo.library.ui.presenter.SLLivePresenter.this;
                r4.saveLotteryComponentsCache();
            L_0x0060:
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.presenter.SLLivePresenter.61.onDataSuccess(android.content.Context, java.lang.Object):void");
            }
        });
    }

    private ComponentsEntity getLocalLotteryComponents() {
        ComponentsEntity componentsEntity = new ComponentsEntity();
        componentsEntity.callType = 2;
        componentsEntity.gameId = "1";
        componentsEntity.name = getContext().getString(R.string.fq_lottery_menu);
        return componentsEntity;
    }

    private void saveLotteryComponentsCache() {
        List arrayList = new ArrayList();
        arrayList.add(getLocalLotteryComponents());
        CacheUtils.saveLocalComponentsCache(arrayList);
    }

    public void onGetFP(String str, final boolean z, final boolean z2) {
        ApiRetrofit.getInstance().getApiService().getPKFPService(new RequestParams().getLiveId(str)).map(new ServerResultFunction<PKRecordEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<PKRecordEntity>(getContext()) {
            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(PKRecordEntity pKRecordEntity) {
                ((ISLLiveView) SLLivePresenter.this.getView()).onPKLiveRoomFPSuccess(z, z2, pKRecordEntity);
            }
        });
    }

    public void onOpenNobilityMsgNotice(ResultCallBack<Object> resultCallBack) {
        onTimerDelayAction(5, resultCallBack);
    }

    public void onAttentionMsgNotice(ResultCallBack<Object> resultCallBack) {
        onTimerDelayAction(60, resultCallBack);
    }

    public void onTimerDelayAction(long j, final ResultCallBack<Object> resultCallBack) {
        if (j <= 0) {
            if (resultCallBack != null) {
                resultCallBack.onSuccess(0);
            }
            return;
        }
        compositeDisposableAdd(Observable.timer(j, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() {
            public void accept(Long l) throws Exception {
                l = resultCallBack;
                if (l != null) {
                    l.onSuccess(null);
                }
            }
        }));
    }

    public void onSendOfflinePrivateMsg() {
        ApiRetrofit.getInstance().getApiService().getSendOfflinePrivateMessageService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext()) {
            public void accept(Object obj) {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }
        });
    }

    public void onBuyLiveTicket(String str, final ResultCallBack<MyAccountEntity> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().getBuyLiveTicketService(new RequestParams().getLiveId(str)).map(new ServerResultFunction<MyAccountEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<MyAccountEntity>(getContext()) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
                SLLivePresenter.this.showLoadingDialogByLive(true);
            }

            public void accept(MyAccountEntity myAccountEntity) {
                SLLivePresenter.this.dismissLoadingDialogByLive();
                ResultCallBack resultCallBack = resultCallBack;
                if (resultCallBack != null) {
                    resultCallBack.onSuccess(myAccountEntity);
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
                SLLivePresenter.this.dismissLoadingDialogByLive();
            }

            public void onError(int i, String str) {
                super.onError(i, str);
                ResultCallBack resultCallBack = resultCallBack;
                if (resultCallBack != null) {
                    resultCallBack.onError(i, str);
                }
            }
        });
    }

    public void sendQMInteractInviteRequest(String str, String str2, String str3, String str4, String str5, final ResultCallBack<Object> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().userCommitTaskListService(new RequestParams().getUserCommitIntimateParams(str, str2, str3, str4, str5)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext()) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(Object obj) {
                ResultCallBack resultCallBack = resultCallBack;
                if (resultCallBack != null) {
                    resultCallBack.onSuccess(obj);
                }
            }

            public void onError(int i, String str) {
                super.onError(i, str);
                ResultCallBack resultCallBack = resultCallBack;
                if (resultCallBack != null) {
                    resultCallBack.onError(i, str);
                }
            }
        });
    }

    public void sendUserShowTaskListRequest(long j, final String str) {
        onTimerDelayAction(j, new ResultCallBack<Object>() {
            public void onError(int i, String str) {
            }

            public void onSuccess(Object obj) {
                ApiRetrofit.getInstance().getApiService().userShowTaskListService(new RequestParams().getLiveId(str)).map(new ServerResultFunction<QMInteractTaskListEntity>() {
                }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<QMInteractTaskListEntity>(SLLivePresenter.this.getContext()) {
                    public void onSubscribe(Disposable disposable) {
                        super.onSubscribe(disposable);
                        SLLivePresenter.this.compositeDisposableAdd(disposable);
                    }

                    public void accept(QMInteractTaskListEntity qMInteractTaskListEntity) {
                        if (qMInteractTaskListEntity != null) {
                            qMInteractTaskListEntity = qMInteractTaskListEntity.intimateTaskList;
                            if (qMInteractTaskListEntity != null) {
                                if (!qMInteractTaskListEntity.isEmpty()) {
                                    ((ISLLiveView) SLLivePresenter.this.getView()).onQMInteractShowTaskSuccess(qMInteractTaskListEntity);
                                }
                            }
                        }
                    }

                    public void onError(Throwable th) {
                        ((ISLLiveView) SLLivePresenter.this.getView()).onQMInteractShowTaskFail();
                    }
                });
            }
        });
    }

    public void sendUserPendingTaskRequest(String str, final ResultCallBack<QMInteractTaskEntity> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().userPendingTaskService(new RequestParams().getLiveId(str)).map(new ServerResultFunction<QMInteractTaskEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<QMInteractTaskEntity>(getContext()) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(QMInteractTaskEntity qMInteractTaskEntity) {
                if (qMInteractTaskEntity != null) {
                    if (!TextUtils.isEmpty(qMInteractTaskEntity.taskId)) {
                        ResultCallBack resultCallBack = resultCallBack;
                        if (resultCallBack != null) {
                            resultCallBack.onSuccess(qMInteractTaskEntity);
                        }
                        return;
                    }
                }
                onError(-1, "");
            }

            public void onError(int i, String str) {
                super.onError(i, str);
                ResultCallBack resultCallBack = resultCallBack;
                if (resultCallBack != null) {
                    resultCallBack.onError(i, str);
                }
            }
        });
    }

    public void sendSeatListRequest(long j, final String str, final String str2, final ResultCallBack<List<YYLinkApplyEntity>> resultCallBack) {
        onTimerDelayAction(j, new ResultCallBack<Object>() {
            public void onError(int i, String str) {
            }

            public void onSuccess(Object obj) {
                ApiRetrofit.getInstance().getApiService().voiceRoomSeatListService(new RequestParams().getLiveIdCountParams(str, str2)).map(new ServerResultFunction<List<YYLinkApplyEntity>>() {
                }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<YYLinkApplyEntity>>(SLLivePresenter.this.getContext()) {
                    public void onSubscribe(Disposable disposable) {
                        super.onSubscribe(disposable);
                        SLLivePresenter.this.compositeDisposableAdd(disposable);
                    }

                    public void accept(List<YYLinkApplyEntity> list) {
                        if (list != null) {
                            ResultCallBack resultCallBack = resultCallBack;
                            if (resultCallBack != null) {
                                resultCallBack.onSuccess(list);
                            }
                        }
                    }

                    public void onError(int i, String str) {
                        super.onError(i, str);
                        ResultCallBack resultCallBack = resultCallBack;
                        if (resultCallBack != null) {
                            resultCallBack.onError(i, str);
                        }
                    }
                });
            }
        });
    }

    public void onSendLinkNoticeRequest(long j, final String str, final ResultCallBack<YYNoticeEntity> resultCallBack) {
        onTimerDelayAction(j, new ResultCallBack<Object>() {
            public void onError(int i, String str) {
            }

            public void onSuccess(Object obj) {
                ApiRetrofit.getInstance().getApiService().getUserLinkNoticeService(new RequestParams().getLiveId(str)).map(new ServerResultFunction<YYNoticeEntity>() {
                }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<YYNoticeEntity>(SLLivePresenter.this.getContext()) {
                    public void onSubscribe(Disposable disposable) {
                        super.onSubscribe(disposable);
                        SLLivePresenter.this.compositeDisposableAdd(disposable);
                    }

                    public void accept(YYNoticeEntity yYNoticeEntity) {
                        ResultCallBack resultCallBack = resultCallBack;
                        if (resultCallBack != null) {
                            resultCallBack.onSuccess(yYNoticeEntity);
                        }
                    }

                    public void onError(int i, String str) {
                        super.onError(i, str);
                        ResultCallBack resultCallBack = resultCallBack;
                        if (resultCallBack != null) {
                            resultCallBack.onError(i, str);
                        }
                    }
                });
            }
        });
    }

    public void onSendVoiceRoomLikeAction(String str, String str2, String str3) {
        ApiRetrofit.getInstance().getApiService().voiceRoomLikeActionService(new RequestParams().getYYLinkActionMenuParams(str, str2, str3)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext(), false) {
            public void accept(Object obj) {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }
        });
    }

    public void onSendVideoLinkDetailRequest(long j, final String str, final String str2, final ResultCallBack<YYLinkApplyEntity> resultCallBack) {
        onTimerDelayAction(j, new ResultCallBack<Object>() {
            public void onError(int i, String str) {
            }

            public void onSuccess(Object obj) {
                ApiRetrofit.getInstance().getApiService().videoRoomLinkDetailService(new RequestParams().getLiveIdCountParams(str, str2)).map(new ServerResultFunction<YYLinkApplyEntity>() {
                }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<YYLinkApplyEntity>(SLLivePresenter.this.getContext()) {
                    public void onSubscribe(Disposable disposable) {
                        super.onSubscribe(disposable);
                        SLLivePresenter.this.compositeDisposableAdd(disposable);
                    }

                    public void accept(YYLinkApplyEntity yYLinkApplyEntity) {
                        ResultCallBack resultCallBack = resultCallBack;
                        if (resultCallBack != null) {
                            resultCallBack.onSuccess(yYLinkApplyEntity);
                        }
                    }

                    public void onError(int i, String str) {
                        super.onError(i, str);
                        ResultCallBack resultCallBack = resultCallBack;
                        if (resultCallBack != null) {
                            resultCallBack.onError(i, str);
                        }
                    }
                });
            }
        });
    }

    public void onSendVideoUserConnectSuccessRequest(String str, String str2, String str3) {
        ApiRetrofit.getInstance().getApiService().videoRoomUserConnectSuccessService(new RequestParams().getVideoLinkUserConnectSuccessParams(str, str2, str3)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext(), false) {
            public void accept(Object obj) {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }
        });
    }

    public void onSendUserDisconnectLinkRequest(boolean z, String str, String str2, final ResultCallBack<Object> resultCallBack) {
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        str = new RequestParams().getLiveIdCountParams(str, str2);
        if (z) {
            z = apiService.voiceRoomUserDisconnectLinkService(str).map(new ServerResultFunction<Object>() {
            }).onErrorResumeNext(new HttpResultFunction());
        } else {
            z = apiService.videoRoomUserDisconnectLinkService(str).map(new ServerResultFunction<Object>() {
            }).onErrorResumeNext(new HttpResultFunction());
        }
        z.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext(), false) {
            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(Object obj) {
                ResultCallBack resultCallBack = resultCallBack;
                if (resultCallBack != null) {
                    resultCallBack.onSuccess(obj);
                }
            }
        });
    }

    public void onSendVideoRoomUserRTCErrorRequest(String str, String str2) {
        ApiRetrofit.getInstance().getApiService().videoRoomUserRTCErrorService(new RequestParams().getLiveIdCountParams(str, str2)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext(), false) {
            public void accept(Object obj) {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }
        });
    }

    public void onSendQuietOptionRequest(boolean z, String str, String str2, int i) {
        String userId = UserInfoManager.getInstance().getUserId();
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        str = new RequestParams().getYYLinkMuteSeatParams(str, str2, userId, i);
        if (z) {
            z = apiService.voiceRoomMuteActionService(str).map(new ServerResultFunction<Object>() {
            }).onErrorResumeNext(new HttpResultFunction());
        } else {
            z = apiService.videoRoomAnchorSetQuietService(str).map(new ServerResultFunction<Object>() {
            }).onErrorResumeNext(new HttpResultFunction());
        }
        z.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext(), 0) {
            public void accept(Object obj) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }
        });
    }

    public void onSendHJShelfDetailRequest(long j, String str, final ResultCallBack<HJProductEntity> resultCallBack) {
        str = new RequestParams().getLiveId(str);
        onTimerDelayAction(j, new ResultCallBack<Object>() {
            public void onError(int i, String str) {
            }

            public void onSuccess(Object obj) {
                ApiRetrofit.getInstance().getApiService().productDetailWindowService(str).map(new ServerResultFunction<HJProductEntity>() {
                }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<HJProductEntity>(SLLivePresenter.this.getContext(), false) {
                    public void onSubscribe(Disposable disposable) {
                        super.onSubscribe(disposable);
                        SLLivePresenter.this.compositeDisposableAdd(disposable);
                    }

                    public void accept(HJProductEntity hJProductEntity) {
                        ResultCallBack resultCallBack = resultCallBack;
                        if (resultCallBack != null) {
                            resultCallBack.onSuccess(hJProductEntity);
                        }
                    }

                    public void onError(int i, String str) {
                        super.onError(i, str);
                        ResultCallBack resultCallBack = resultCallBack;
                        if (resultCallBack != null) {
                            resultCallBack.onError(i, str);
                        }
                    }
                });
            }
        });
    }

    public void sendBluetoothConnectionNotice(ResultCallBack<Object> resultCallBack) {
        onTimerDelayAction(5, resultCallBack);
    }

    public void onSendBluetoothSendRequest(String str, String str2, String str3, String str4, String str5, final ResultCallBack<Object> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().bluetoothSendService(new RequestParams().getBluetoothSendParams(str, str2, str3, str4, str5)).map(new ServerResultFunction<LYDevEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<LYDevEntity>(getContext()) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(LYDevEntity lYDevEntity) {
                if (lYDevEntity != null) {
                    ResultCallBack resultCallBack = resultCallBack;
                    if (resultCallBack != null) {
                        resultCallBack.onSuccess(lYDevEntity);
                    }
                    ((ISLLiveView) SLLivePresenter.this.getView()).onUserOverSuccess(lYDevEntity.balance);
                }
            }

            public void onError(int i, String str) {
                super.onError(i, str);
                ResultCallBack resultCallBack = resultCallBack;
                if (resultCallBack != null) {
                    resultCallBack.onError(i, str);
                }
                if (AppUtils.isBalanceNotEnoughToRecharge(SLLivePresenter.this.getContext(), i) == 0) {
                }
            }
        });
    }

    public void onSendBluetoothSendRequest(String str, final ResultCallBack<Object> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().bluetoothTeaseService(new RequestParams().getLiveId(str)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext()) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(Object obj) {
                ResultCallBack resultCallBack = resultCallBack;
                if (resultCallBack != null) {
                    resultCallBack.onSuccess(obj);
                }
            }

            public void onError(int i, String str) {
                super.onError(i, str);
                ResultCallBack resultCallBack = resultCallBack;
                if (resultCallBack != null) {
                    resultCallBack.onError(i, str);
                }
            }
        });
    }

    public void onSendThermometerBombRequest(String str) {
        ApiRetrofit.getInstance().getApiService().thermometerBombService(new RequestParams().getThermometerBombParams(str)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext(), false) {
            public void accept(Object obj) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void onError(int i, String str) {
                super.onError(i, str);
            }
        });
    }

    public void sendBluetoothCountdownRequest(String str, final ResultCallBack<Object> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().bluetoothCountdownService(new RequestParams().getLiveId(str)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext(), false) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(Object obj) {
                ResultCallBack resultCallBack = resultCallBack;
                if (resultCallBack != null) {
                    resultCallBack.onSuccess(obj);
                }
            }

            public void onError(int i, String str) {
                super.onError(i, str);
                ResultCallBack resultCallBack = resultCallBack;
                if (resultCallBack != null) {
                    resultCallBack.onError(i, str);
                }
            }
        });
    }

    public void sendAnchorCardConfigRequest(final String str, final ResultCallBack<SJAnchorCardInfoEntity> resultCallBack) {
        onTimerDelayAction(5, new ResultCallBack<Object>() {
            public void onError(int i, String str) {
            }

            public void onSuccess(Object obj) {
                ApiRetrofit.getInstance().getApiService().getCardConfigService(new RequestParams().getAnchorIdParams(str)).map(new ServerResultFunction<SJAnchorCardInfoEntity>() {
                }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<SJAnchorCardInfoEntity>(SLLivePresenter.this.getContext(), false) {
                    public void onSubscribe(Disposable disposable) {
                        super.onSubscribe(disposable);
                        SLLivePresenter.this.compositeDisposableAdd(disposable);
                    }

                    public void accept(SJAnchorCardInfoEntity sJAnchorCardInfoEntity) {
                        ResultCallBack resultCallBack = resultCallBack;
                        if (resultCallBack != null) {
                            resultCallBack.onSuccess(sJAnchorCardInfoEntity);
                        }
                    }

                    public void onError(int i, String str) {
                        super.onError(i, str);
                        ResultCallBack resultCallBack = resultCallBack;
                        if (resultCallBack != null) {
                            resultCallBack.onError(i, str);
                        }
                    }
                });
            }
        });
    }

    public void sendAnchorCardProgressRequest(String str, boolean z, ResultCallBack<SJAnchorCardInfoEntity> resultCallBack) {
        final boolean z2 = z;
        final ResultCallBack<SJAnchorCardInfoEntity> resultCallBack2 = resultCallBack;
        ApiRetrofit.getInstance().getApiService().getCardInfo(new RequestParams().getAnchorIdParams(str)).map(new ServerResultFunction<SJAnchorCardInfoEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<SJAnchorCardInfoEntity>(getContext(), false) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLLivePresenter.this.compositeDisposableAdd(disposable);
                if (z2 != null) {
                    SLLivePresenter.this.showLoadingDialogByLive(true);
                }
            }

            public void accept(SJAnchorCardInfoEntity sJAnchorCardInfoEntity) {
                if (z2) {
                    SLLivePresenter.this.dismissLoadingDialogByLive();
                }
                ResultCallBack resultCallBack = resultCallBack2;
                if (resultCallBack != null) {
                    resultCallBack.onSuccess(sJAnchorCardInfoEntity);
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
                if (z2 != null) {
                    SLLivePresenter.this.dismissLoadingDialogByLive();
                }
            }

            public void onError(int i, String str) {
                super.onError(i, str);
                if (z2) {
                    SLLivePresenter.this.dismissLoadingDialogByLive();
                }
                ResultCallBack resultCallBack = resultCallBack2;
                if (resultCallBack != null) {
                    resultCallBack.onError(i, str);
                }
            }
        });
    }
}
