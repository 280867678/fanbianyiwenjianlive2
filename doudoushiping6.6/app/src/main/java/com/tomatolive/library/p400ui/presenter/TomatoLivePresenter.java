package com.tomatolive.library.p400ui.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.TomatoLiveSDK;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.download.GiftDownLoadManager;
import com.tomatolive.library.http.ApiRetrofit;
import com.tomatolive.library.http.ApiService;
import com.tomatolive.library.http.CacheApiRetrofit;
import com.tomatolive.library.http.HttpRxObserver;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.model.BannerEntity;
import com.tomatolive.library.model.BoomStatusEntity;
import com.tomatolive.library.model.CheckTicketEntity;
import com.tomatolive.library.model.ComponentsEntity;
import com.tomatolive.library.model.GiftDownloadItemEntity;
import com.tomatolive.library.model.GuardItemEntity;
import com.tomatolive.library.model.LiveEntity;
import com.tomatolive.library.model.LiveInitInfoEntity;
import com.tomatolive.library.model.MyAccountEntity;
import com.tomatolive.library.model.OnLineUsersEntity;
import com.tomatolive.library.model.PKRecordEntity;
import com.tomatolive.library.model.PropConfigEntity;
import com.tomatolive.library.model.QMInteractTaskEntity;
import com.tomatolive.library.model.QMInteractTaskListEntity;
import com.tomatolive.library.model.TaskBoxEntity;
import com.tomatolive.library.model.TrumpetStatusEntity;
import com.tomatolive.library.model.UserEntity;
import com.tomatolive.library.model.YYLinkApplyEntity;
import com.tomatolive.library.model.YYNoticeEntity;
import com.tomatolive.library.model.p399db.GiftBoxEntity;
import com.tomatolive.library.p400ui.view.dialog.LoadingDialog;
import com.tomatolive.library.p400ui.view.iview.ITomatoLiveView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.CacheUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.GsonUtils;
import com.tomatolive.library.utils.LogManager;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.UserInfoManager;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: com.tomatolive.library.ui.presenter.TomatoLivePresenter */
/* loaded from: classes5.dex */
public class TomatoLivePresenter extends C14432a<ITomatoLiveView> {
    private C17788a compositeDisposable;
    private boolean isLiveLeaveAction = false;
    private LoadingDialog dialog = null;

    public TomatoLivePresenter(Context context, ITomatoLiveView iTomatoLiveView) {
        super(context, iTomatoLiveView);
        if (this.compositeDisposable == null) {
            this.compositeDisposable = new C17788a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLoadingDialog(boolean z) {
        LoadingDialog loadingDialog;
        if (this.dialog == null) {
            this.dialog = new LoadingDialog(getContext());
        }
        if (z && (loadingDialog = this.dialog) != null && !loadingDialog.isShowing()) {
            this.dialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissProgressDialog() {
        try {
            if (this.dialog != null && this.dialog.isShowing()) {
                this.dialog.dismiss();
            }
        } catch (Exception unused) {
        }
    }

    public void setEnterOrLeaveLiveRoomMsg(final String str) {
        if (!AppUtils.isVisitor()) {
            if (TextUtils.equals(ConstantUtils.ENTER_TYPE, str)) {
                this.isLiveLeaveAction = false;
                compositeDisposableAdd(AbstractC18590z.m15325b(10L, TimeUnit.MINUTES, C17730a.m17310a()).m15126j(new AbstractC17773g<Long>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.1
                    public void accept(Long l) throws Exception {
                        TomatoLivePresenter.this.isLiveLeaveAction = true;
                        TomatoLivePresenter.this.mApiService.getLiveEnterActionService(new RequestParams().getUserLiveActionParams(str)).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.1.2
                        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17800b.m17020b()).subscribe(new SimpleRxObserver<Object>(TomatoLivePresenter.this.getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.1.1
                            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
                            public void accept(Object obj) {
                            }

                            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                            public void onSubscribe(AbstractC17789b bVar) {
                                super.onSubscribe(bVar);
                                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
                            }
                        });
                    }
                }));
            } else if (this.isLiveLeaveAction) {
                this.mApiService.getLiveLeaveActionService(new RequestParams().getUserLiveActionParams(str)).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.3
                }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17800b.m17020b()).subscribe(new SimpleRxObserver<Object>(getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.2
                    @Override // com.tomatolive.library.utils.live.SimpleRxObserver
                    public void accept(Object obj) {
                    }

                    @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                    public void onSubscribe(AbstractC17789b bVar) {
                        super.onSubscribe(bVar);
                        TomatoLivePresenter.this.compositeDisposableAdd(bVar);
                    }
                });
            }
        }
    }

    public void getGiftList() {
        this.mApiService.giftListV2(new RequestParams().getDefaultParams()).m15073u(new ServerResultFunction<List<GiftDownloadItemEntity>>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.6
        }).m15097o(new AbstractC17774h<List<GiftDownloadItemEntity>, AbstractC17740ae<List<GiftDownloadItemEntity>>>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.5
            public AbstractC17740ae<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
                GiftDownLoadManager.getInstance().updateLocalDownloadList(list);
                ArrayList arrayList = new ArrayList();
                for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
                    if (!giftDownloadItemEntity.isLuckyGift()) {
                        arrayList.add(giftDownloadItemEntity);
                    }
                }
                return AbstractC18590z.m15369a(arrayList);
            }
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<List<GiftDownloadItemEntity>>(getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.4
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }

            public void accept(List<GiftDownloadItemEntity> list) {
                if (list != null) {
                    ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onGiftListSuccess(list);
                }
            }
        });
    }

    public void attentionAnchor(String str, int i) {
        this.mApiService.getAttentionAnchorService(new RequestParams().getAttentionAnchorParams(str, i)).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.8
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Object>(getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.7
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onAttentionSuccess();
            }
        });
    }

    public void getAnchorInfo(String str) {
        ApiRetrofit.getInstance().getApiService().getAnchorInfoService(new RequestParams().getAnchorInfoParams(str)).m15073u(new ServerResultFunction<AnchorEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.10
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<AnchorEntity>(getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.9
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }

            public void accept(AnchorEntity anchorEntity) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onAnchorInfoSuccess(anchorEntity);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onAnchorInfoFail();
            }
        });
    }

    public void getUserCardInfo(String str) {
        this.mApiService.getUserCardInfo(new RequestParams().getUserCardInfoParams(str)).m15073u(new ServerResultFunction<UserEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.12
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<UserEntity>(getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.11
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }

            public void accept(UserEntity userEntity) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onUserCardInfoSuccess(userEntity);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void onError(int i, String str2) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onUserCardInfoFail(i, str2);
            }
        });
    }

    public void getUserOver() {
        getUserOver(false, null);
    }

    public void getUserOver(final boolean z, final ResultCallBack<MyAccountEntity> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().getQueryBalanceService(new RequestParams().getDefaultParams()).m15073u(new ServerResultFunction<MyAccountEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.14
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<MyAccountEntity>(getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.13
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
                if (z) {
                    TomatoLivePresenter.this.showLoadingDialog(true);
                }
            }

            public void accept(MyAccountEntity myAccountEntity) {
                if (z) {
                    TomatoLivePresenter.this.dismissProgressDialog();
                }
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onUserOverSuccess(myAccountEntity);
                ResultCallBack resultCallBack2 = resultCallBack;
                if (resultCallBack2 != null) {
                    resultCallBack2.onSuccess(myAccountEntity);
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                if (z) {
                    TomatoLivePresenter.this.dismissProgressDialog();
                }
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onUserOverFail();
                ResultCallBack resultCallBack2 = resultCallBack;
                if (resultCallBack2 != null) {
                    resultCallBack2.onError(0, "");
                }
            }
        });
    }

    public void getCurrentOnlineUserList(final String str, long j) {
        compositeDisposableAdd(AbstractC18590z.m15486a(0L, j, TimeUnit.SECONDS).m15425a(C17800b.m17020b()).m15250c(C17800b.m17020b()).m15126j(new AbstractC17773g<Long>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.15
            public void accept(Long l) throws Exception {
                TomatoLivePresenter.this.mApiService.getCurrentOnlineUserListService(new RequestParams().getCurrentOnlineUserList(str)).m15073u(new ServerResultFunction<OnLineUsersEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.15.2
                }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<OnLineUsersEntity>(TomatoLivePresenter.this.getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.15.1
                    @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                    public void onSubscribe(AbstractC17789b bVar) {
                        super.onSubscribe(bVar);
                        TomatoLivePresenter.this.compositeDisposableAdd(bVar);
                    }

                    public void accept(OnLineUsersEntity onLineUsersEntity) {
                        if (onLineUsersEntity != null) {
                            ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onLiveAudiencesSuccess(onLineUsersEntity);
                        }
                    }
                });
            }
        }));
    }

    public void getLiveInitInfo(final String str, final String str2, final boolean z, final boolean z2, boolean z3, final boolean z4) {
        this.mApiService.getLiveInitInfoService(new RequestParams().getLiveInitInfoParams(str, str2, z3)).m15073u(new ServerResultFunction<LiveInitInfoEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.17
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<LiveInitInfoEntity>(getContext()) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.16
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
                TomatoLivePresenter.this.showLoadingDialog(z);
            }

            public void accept(LiveInitInfoEntity liveInitInfoEntity) {
                TomatoLivePresenter.this.dismissProgressDialog();
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onLiveInitInfoSuccess(str, str2, liveInitInfoEntity, z2, z4);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void onError(int i, String str3) {
                super.onError(i, str3);
                TomatoLivePresenter.this.dismissProgressDialog();
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onLiveInitInfoFail(i, str3);
            }
        });
    }

    public void getAdImageList(final String str) {
        if (TomatoLiveSDK.getSingleton().isLiveAdvChannel()) {
            initAdImageList(str);
        } else if (TomatoLiveSDK.getSingleton().sdkCallbackListener != null) {
            TomatoLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelListener(getContext(), str, new TomatoLiveSDK.OnAdvChannelCallbackListener() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.18
                @Override // com.tomatolive.library.TomatoLiveSDK.OnAdvChannelCallbackListener
                public void onAdvDataSuccess(Context context, String str2) {
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            TomatoLivePresenter.this.initAdImageList(str);
                            return;
                        }
                        List<BannerEntity> list = (List) GsonUtils.fromJson(str2, new TypeToken<List<BannerEntity>>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.18.1
                        }.getType());
                        if (list != null && !list.isEmpty()) {
                            ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onLiveAdListSuccess(str, list);
                            return;
                        }
                        TomatoLivePresenter.this.initAdImageList(str);
                    } catch (Exception e) {
                        e.printStackTrace();
                        TomatoLivePresenter.this.initAdImageList(str);
                    }
                }

                @Override // com.tomatolive.library.TomatoLiveSDK.OnAdvChannelCallbackListener
                public void onAdvDataFail(int i, String str2) {
                    TomatoLivePresenter.this.initAdImageList(str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initAdImageList(final String str) {
        if (CacheUtils.isBannerListByCacheDisk(str)) {
            AbstractC18590z.m15369a(CacheUtils.getBannerListByCacheDisk(str)).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<List<BannerEntity>>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.19
                public void accept(List<BannerEntity> list) {
                    ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onLiveAdListSuccess(str, list);
                }
            });
        } else {
            ApiRetrofit.getInstance().getApiService().getBannerListService(new RequestParams().getBannerListParams(str)).m15073u(new ServerResultFunction<List<BannerEntity>>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.21
            }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<List<BannerEntity>>(getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.20
                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                    super.onSubscribe(bVar);
                    TomatoLivePresenter.this.compositeDisposableAdd(bVar);
                }

                public void accept(List<BannerEntity> list) {
                    if (list != null) {
                        CacheUtils.saveBannerListByCacheDisk(str, list);
                        ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onLiveAdListSuccess(str, list);
                    }
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                    ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onLiveAdListFail(str);
                }
            });
        }
    }

    public void getLiveAdNoticeList() {
        if (TomatoLiveSDK.getSingleton().isLiveAdvChannel()) {
            initLiveAdNoticeList();
        } else if (TomatoLiveSDK.getSingleton().sdkCallbackListener != null) {
            TomatoLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelLiveNoticeListener(getContext(), new TomatoLiveSDK.OnAdvChannelCallbackListener() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.22
                @Override // com.tomatolive.library.TomatoLiveSDK.OnAdvChannelCallbackListener
                public void onAdvDataSuccess(Context context, String str) {
                    try {
                        if (TextUtils.isEmpty(str)) {
                            TomatoLivePresenter.this.initLiveAdNoticeList();
                            return;
                        }
                        BannerEntity bannerEntity = (BannerEntity) GsonUtils.fromJson(str, (Class<Object>) BannerEntity.class);
                        if (bannerEntity == null) {
                            TomatoLivePresenter.this.initLiveAdNoticeList();
                        } else {
                            ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onLiveAdNoticeSuccess(bannerEntity);
                        }
                    } catch (Exception unused) {
                        TomatoLivePresenter.this.initLiveAdNoticeList();
                    }
                }

                @Override // com.tomatolive.library.TomatoLiveSDK.OnAdvChannelCallbackListener
                public void onAdvDataFail(int i, String str) {
                    TomatoLivePresenter.this.initLiveAdNoticeList();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initLiveAdNoticeList() {
        if (CacheUtils.isLiveNoticeByCacheDisk()) {
            AbstractC18590z.m15369a(CacheUtils.getLiveNoticeByCacheDisk()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<BannerEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.23
                public void accept(BannerEntity bannerEntity) {
                    ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onLiveAdNoticeSuccess(bannerEntity);
                }
            });
        } else {
            ApiRetrofit.getInstance().getApiService().getNoticeListService(new RequestParams().getDefaultParams()).m15073u(new ServerResultFunction<BannerEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.25
            }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<BannerEntity>(getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.24
                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                    super.onSubscribe(bVar);
                    TomatoLivePresenter.this.compositeDisposableAdd(bVar);
                }

                public void accept(BannerEntity bannerEntity) {
                    if (bannerEntity != null) {
                        CacheUtils.saveLiveNoticeByCacheDisk(bannerEntity);
                        ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onLiveAdNoticeSuccess(bannerEntity);
                    }
                }
            });
        }
    }

    public void getBroadcastClick(String str) {
        this.mApiService.broadcastClickCountUpdate(new RequestParams().getBroadcastClickParams(str)).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.27
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Object>(getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.26
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }
        });
    }

    public void getPersonalGuardInfo(String str) {
        this.mApiService.getMyGuardInfoService(new RequestParams().getPersonalGuardInfoParams(str)).m15073u(new ServerResultFunction<GuardItemEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.29
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<GuardItemEntity>(getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.28
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }

            public void accept(GuardItemEntity guardItemEntity) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onPersonalGuardInfoSuccess(guardItemEntity);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onPersonalGuardInfoFail();
            }
        });
    }

    public void getWebSocketAddress(String str, String str2) {
        this.mApiService.getWebSocketAddressService(new RequestParams().getWebSocketAddressParams(str, str2)).m15073u(new ServerResultFunction<LiveEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.31
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<LiveEntity>(getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.30
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }

            public void accept(LiveEntity liveEntity) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onWebSocketAddressSuccess(liveEntity);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onWebSocketAddressFail();
            }
        });
    }

    public void getLivePopularity(final String str, final String str2) {
        compositeDisposableAdd(AbstractC18590z.m15486a(0L, 15L, TimeUnit.SECONDS).m15425a(C17800b.m17020b()).m15250c(C17800b.m17020b()).m15126j(new AbstractC17773g<Long>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.32
            public void accept(Long l) throws Exception {
                CacheApiRetrofit.getInstance().getApiService().getLivePopularityService(str2, UserInfoManager.getInstance().getAppId(), str).m15073u(new ServerResultFunction<LiveEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.32.3
                }).m15070v(new HttpResultFunction<LiveEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.32.2
                }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<LiveEntity>(TomatoLivePresenter.this.getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.32.1
                    @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                    public void onSubscribe(AbstractC17789b bVar) {
                        super.onSubscribe(bVar);
                        TomatoLivePresenter.this.compositeDisposableAdd(bVar);
                    }

                    public void accept(LiveEntity liveEntity) {
                        if (liveEntity != null) {
                            ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onLivePopularitySuccess(NumberUtils.string2long(liveEntity.popularity));
                        }
                    }
                });
            }
        }));
    }

    public void getGiftBoxList(long j, final String str) {
        onTimerDelayAction(j, new ResultCallBack<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.33
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str2) {
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ApiRetrofit.getInstance().getApiService().getGiftBoxListService(new RequestParams().getGiftBoxListParams(str)).m15073u(new ServerResultFunction<List<GiftBoxEntity>>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.33.2
                }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<List<GiftBoxEntity>>(TomatoLivePresenter.this.getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.33.1
                    @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                    public void onError(Throwable th) {
                    }

                    @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                    public void onSubscribe(AbstractC17789b bVar) {
                        super.onSubscribe(bVar);
                        TomatoLivePresenter.this.compositeDisposableAdd(bVar);
                    }

                    public void accept(List<GiftBoxEntity> list) {
                        if (list != null) {
                            ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onGiftBoxListSuccess(list);
                        }
                    }
                });
            }
        });
    }

    public void getTaskList(final boolean z) {
        ApiRetrofit.getInstance().getApiService().getTaskBoxList(new RequestParams().getTaskBoxListParams()).m15073u(new ServerResultFunction<List<TaskBoxEntity>>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.35
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<List<TaskBoxEntity>>(getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.34
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }

            public void accept(List<TaskBoxEntity> list) {
                if (list != null) {
                    ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onTaskListSuccess(list, z);
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onTaskListFail();
            }
        });
    }

    public void getTaskTake(final TaskBoxEntity taskBoxEntity) {
        this.mApiService.getTaskBoxTake(new RequestParams().getTaskChangeParams(taskBoxEntity.getId())).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.37
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Object>(getContext()) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.36
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                if (obj != null) {
                    ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onTaskTakeSuccess(taskBoxEntity);
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onTaskTakeFail();
            }
        });
    }

    public void changeTaskState(final TaskBoxEntity taskBoxEntity) {
        this.mApiService.changeTaskState(new RequestParams().getTaskChangeParams(taskBoxEntity.getId())).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.39
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Object>(getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.38
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                if (obj != null) {
                    ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onTaskChangeSuccess(taskBoxEntity);
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onTaskChangeFail(taskBoxEntity);
            }
        });
    }

    public void getTrumpetStatus() {
        this.mApiService.getTrumpetStatus(new RequestParams().getDefaultParams()).m15073u(new ServerResultFunction<TrumpetStatusEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.41
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<TrumpetStatusEntity>(getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.40
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }

            public void accept(TrumpetStatusEntity trumpetStatusEntity) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onTrumpetStatusSuccess(trumpetStatusEntity);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onTrumpetStatusFail();
            }
        });
    }

    public void sendTrumpet(String str) {
        addMapSubscription(this.mApiService.sendTrumpet(new RequestParams().getTrumpetSendParams(str)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.42
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onTrumpetSendSuccess();
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str2) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onTrumpetSendFail(i);
            }
        }));
    }

    public void updateTrumpetClickCount(String str) {
        this.mApiService.updateClickTrumpetCount(new RequestParams().getTrumpetSendUpdateTrumpetClickCountParams(str)).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.44
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Object>(false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.43
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }
        });
    }

    public void updateStartLiveNoticeCount(String str) {
        this.mApiService.startLiveNoticeClickCountUpdateService(new RequestParams().getVipSeatListParams(str)).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.46
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Object>(getContext(), false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.45
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }
        });
    }

    public void getFragmentConfig(String str) {
        this.mApiService.getPropFragmentConfigService(new RequestParams().getLiveId(str)).m15073u(new ServerResultFunction<PropConfigEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.48
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<PropConfigEntity>(getContext()) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.47
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }

            public void accept(PropConfigEntity propConfigEntity) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onFragmentConfigSuccess(propConfigEntity);
            }
        });
    }

    public void getUsePropService(final PropConfigEntity propConfigEntity, String str) {
        this.mApiService.getUsePropService(new RequestParams().getLiveId(str)).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.50
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Object>(getContext()) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.49
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onUseFragmentSuccess(propConfigEntity);
            }
        });
    }

    public void getBoomStatus(String str) {
        this.mApiService.getBoomStatusService(new RequestParams().getLiveId(str)).m15073u(new ServerResultFunction<BoomStatusEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.52
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<BoomStatusEntity>(false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.51
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }

            public void accept(BoomStatusEntity boomStatusEntity) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onBoomStatusSuccess(boomStatusEntity);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                super.onError(th);
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onBoomStatusFail();
            }
        });
    }

    public void showUserManageMenu(String str, String str2, ResultCallBack<UserEntity> resultCallBack) {
        addMapSubscription(this.mApiService.getJudgeUserBanPostService(new RequestParams().getJudgeUserBanPostParams(str, str2)), new HttpRxObserver(getContext(), resultCallBack));
    }

    public void watchHistoryReport(String str, long j) {
        this.mApiService.getWatchHistoryService(new RequestParams().getWatchHistoryParams(str, j)).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.54
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17800b.m17020b()).subscribe(new SimpleRxObserver<Object>(false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.53
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }
        });
    }

    public void clearCompositeDisposable() {
        C17788a aVar = this.compositeDisposable;
        if (aVar != null) {
            aVar.m17132a();
        }
    }

    public void compositeDisposableAdd(AbstractC17789b bVar) {
        C17788a aVar = this.compositeDisposable;
        if (aVar != null) {
            aVar.mo16997a(bVar);
        }
    }

    public void getAnchorFrozenStatus(final ResultCallBack<AnchorEntity> resultCallBack) {
        this.mApiService.getAnchorFrozenStatusService(new RequestParams().getDefaultParams()).m15073u(new ServerResultFunction<AnchorEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.56
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<AnchorEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.55
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }

            public void accept(AnchorEntity anchorEntity) {
                ResultCallBack resultCallBack2 = resultCallBack;
                if (resultCallBack2 != null) {
                    resultCallBack2.onSuccess(anchorEntity);
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                super.onError(th);
                ResultCallBack resultCallBack2 = resultCallBack;
                if (resultCallBack2 != null) {
                    resultCallBack2.onError(-1, th.getMessage());
                }
            }
        });
    }

    public void onUserCheckTicket(String str, final boolean z) {
        this.mApiService.getCheckTicketService(new RequestParams().getUserCheckTicketParams(str)).m15073u(new ServerResultFunction<CheckTicketEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.58
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<CheckTicketEntity>(getContext()) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.57
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
                TomatoLivePresenter.this.showLoadingDialog(z);
            }

            public void accept(CheckTicketEntity checkTicketEntity) {
                TomatoLivePresenter.this.dismissProgressDialog();
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onUserCheckTicketSuccess(checkTicketEntity);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void onError(int i, String str2) {
                super.onError(i, str2);
                TomatoLivePresenter.this.dismissProgressDialog();
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onUserCheckTicketFail(i, str2);
            }
        });
    }

    public void initLocalComponentsCache() {
        if (TomatoLiveSDK.getSingleton().isLiveGameChannel()) {
            ApiRetrofit.getInstance().getApiService().getGameComponentService(new RequestParams().getDefaultParams()).m15073u(new ServerResultFunction<List<ComponentsEntity>>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.60
            }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<List<ComponentsEntity>>(false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.59
                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                    super.onSubscribe(bVar);
                    TomatoLivePresenter.this.compositeDisposableAdd(bVar);
                }

                public void accept(List<ComponentsEntity> list) {
                    CacheUtils.saveLocalComponentsCache(list);
                }
            });
        } else if (TomatoLiveSDK.getSingleton().sdkCallbackListener != null) {
            loadChannelComponentsData(null);
        }
    }

    private void loadChannelComponentsData(ComponentsEntity componentsEntity) {
        TomatoLiveSDK.getSingleton().sdkCallbackListener.onAppCommonCallbackListener(getContext(), 274, new TomatoLiveSDK.OnCommonCallbackListener() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.61
            @Override // com.tomatolive.library.TomatoLiveSDK.OnCommonCallbackListener
            public void onDataFail(Throwable th, int i) {
            }

            @Override // com.tomatolive.library.TomatoLiveSDK.OnCommonCallbackListener
            public void onDataSuccess(Context context, Object obj) {
                if (obj != null && (obj instanceof String)) {
                    try {
                        List<ComponentsEntity> list = (List) GsonUtils.fromJson((String) obj, new TypeToken<List<ComponentsEntity>>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.61.1
                        }.getType());
                        if (list != null && !list.isEmpty()) {
                            boolean z = false;
                            for (ComponentsEntity componentsEntity2 : list) {
                                if (componentsEntity2.isCacheLotteryComponents()) {
                                    z = true;
                                }
                            }
                            if (!z) {
                                list.add(0, TomatoLivePresenter.this.getLocalLotteryComponents());
                            }
                            CacheUtils.saveLocalComponentsCache(list);
                            return;
                        }
                        list.add(TomatoLivePresenter.this.getLocalLotteryComponents());
                    } catch (Exception unused) {
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ComponentsEntity getLocalLotteryComponents() {
        ComponentsEntity componentsEntity = new ComponentsEntity();
        componentsEntity.callType = 2;
        componentsEntity.gameId = "1";
        componentsEntity.name = getContext().getString(C14375R.string.fq_lottery_menu);
        return componentsEntity;
    }

    public void onGetFP(String str, final boolean z, final boolean z2) {
        ApiRetrofit.getInstance().getApiService().getPKFPService(new RequestParams().getLiveId(str)).m15073u(new ServerResultFunction<PKRecordEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.63
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<PKRecordEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.62
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }

            public void accept(PKRecordEntity pKRecordEntity) {
                ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onPKLiveRoomFPSuccess(z, z2, pKRecordEntity);
            }
        });
    }

    public void onOpenNobilityMsgNotice(ResultCallBack<Object> resultCallBack) {
        onTimerDelayAction(5L, resultCallBack);
    }

    public void onAttentionMsgNotice(ResultCallBack<Object> resultCallBack) {
        onTimerDelayAction(60L, resultCallBack);
    }

    public void onTimerDelayAction(long j, final ResultCallBack<Object> resultCallBack) {
        if (j > 0) {
            compositeDisposableAdd(AbstractC18590z.m15326b(j, TimeUnit.SECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15126j(new AbstractC17773g<Long>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.64
                public void accept(Long l) throws Exception {
                    ResultCallBack resultCallBack2 = resultCallBack;
                    if (resultCallBack2 != null) {
                        resultCallBack2.onSuccess(null);
                    }
                }
            }));
        } else if (resultCallBack != null) {
            resultCallBack.onSuccess(null);
        }
    }

    public void onSendOfflinePrivateMsg() {
        ApiRetrofit.getInstance().getApiService().getSendOfflinePrivateMessageService(new RequestParams().getDefaultParams()).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.66
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.65
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }
        });
    }

    public void onBuyLiveTicket(String str, final ResultCallBack<MyAccountEntity> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().getBuyLiveTicketService(new RequestParams().getLiveId(str)).m15073u(new ServerResultFunction<MyAccountEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.68
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<MyAccountEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.67
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
                TomatoLivePresenter.this.showLoadingDialog(true);
            }

            public void accept(MyAccountEntity myAccountEntity) {
                TomatoLivePresenter.this.dismissProgressDialog();
                ResultCallBack resultCallBack2 = resultCallBack;
                if (resultCallBack2 != null) {
                    resultCallBack2.onSuccess(myAccountEntity);
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                super.onError(th);
                TomatoLivePresenter.this.dismissProgressDialog();
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void onError(int i, String str2) {
                super.onError(i, str2);
                ResultCallBack resultCallBack2 = resultCallBack;
                if (resultCallBack2 != null) {
                    resultCallBack2.onError(i, str2);
                }
            }
        });
    }

    public void sendQMInteractInviteRequest(String str, String str2, String str3, String str4, String str5, final ResultCallBack<Object> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().userCommitTaskListService(new RequestParams().getUserCommitIntimateParams(str, str2, str3, str4, str5)).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.70
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.69
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                ResultCallBack resultCallBack2 = resultCallBack;
                if (resultCallBack2 != null) {
                    resultCallBack2.onSuccess(obj);
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void onError(int i, String str6) {
                super.onError(i, str6);
                ResultCallBack resultCallBack2 = resultCallBack;
                if (resultCallBack2 != null) {
                    resultCallBack2.onError(i, str6);
                }
            }
        });
    }

    public void sendUserShowTaskListRequest(long j, final String str) {
        onTimerDelayAction(j, new ResultCallBack<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.71
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str2) {
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ApiRetrofit.getInstance().getApiService().userShowTaskListService(new RequestParams().getLiveId(str)).m15073u(new ServerResultFunction<QMInteractTaskListEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.71.2
                }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<QMInteractTaskListEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.71.1
                    @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                    public void onSubscribe(AbstractC17789b bVar) {
                        super.onSubscribe(bVar);
                        TomatoLivePresenter.this.compositeDisposableAdd(bVar);
                    }

                    public void accept(QMInteractTaskListEntity qMInteractTaskListEntity) {
                        List<QMInteractTaskEntity> list;
                        if (qMInteractTaskListEntity != null && (list = qMInteractTaskListEntity.intimateTaskList) != null && !list.isEmpty()) {
                            ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onQMInteractShowTaskSuccess(list);
                        }
                    }

                    @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                    public void onError(Throwable th) {
                        ((ITomatoLiveView) TomatoLivePresenter.this.getView()).onQMInteractShowTaskFail();
                    }
                });
            }
        });
    }

    public void sendUserPendingTaskRequest(String str, final ResultCallBack<QMInteractTaskEntity> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().userPendingTaskService(new RequestParams().getLiveId(str)).m15073u(new ServerResultFunction<QMInteractTaskEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.73
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<QMInteractTaskEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.72
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }

            public void accept(QMInteractTaskEntity qMInteractTaskEntity) {
                if (qMInteractTaskEntity == null || TextUtils.isEmpty(qMInteractTaskEntity.taskId)) {
                    onError(-1, "");
                    return;
                }
                ResultCallBack resultCallBack2 = resultCallBack;
                if (resultCallBack2 != null) {
                    resultCallBack2.onSuccess(qMInteractTaskEntity);
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void onError(int i, String str2) {
                super.onError(i, str2);
                ResultCallBack resultCallBack2 = resultCallBack;
                if (resultCallBack2 != null) {
                    resultCallBack2.onError(i, str2);
                }
            }
        });
    }

    public void sendSeatListRequest(long j, final String str, final String str2, final ResultCallBack<List<YYLinkApplyEntity>> resultCallBack) {
        onTimerDelayAction(j, new ResultCallBack<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.74
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str3) {
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ApiRetrofit.getInstance().getApiService().voiceRoomSeatListService(new RequestParams().getLiveIdCountParams(str, str2)).m15073u(new ServerResultFunction<List<YYLinkApplyEntity>>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.74.2
                }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<List<YYLinkApplyEntity>>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.74.1
                    @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                    public void onSubscribe(AbstractC17789b bVar) {
                        super.onSubscribe(bVar);
                        TomatoLivePresenter.this.compositeDisposableAdd(bVar);
                    }

                    public void accept(List<YYLinkApplyEntity> list) {
                        if (list != null && resultCallBack != null) {
                            resultCallBack.onSuccess(list);
                        }
                    }

                    @Override // com.tomatolive.library.utils.live.SimpleRxObserver
                    public void onError(int i, String str3) {
                        super.onError(i, str3);
                        if (resultCallBack != null) {
                            resultCallBack.onError(i, str3);
                        }
                    }
                });
            }
        });
    }

    public void onSendLinkNoticeRequest(long j, final String str, final ResultCallBack<YYNoticeEntity> resultCallBack) {
        onTimerDelayAction(j, new ResultCallBack<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.75
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str2) {
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ApiRetrofit.getInstance().getApiService().getUserLinkNoticeService(new RequestParams().getLiveId(str)).m15073u(new ServerResultFunction<YYNoticeEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.75.2
                }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<YYNoticeEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.75.1
                    @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                    public void onSubscribe(AbstractC17789b bVar) {
                        super.onSubscribe(bVar);
                        TomatoLivePresenter.this.compositeDisposableAdd(bVar);
                    }

                    public void accept(YYNoticeEntity yYNoticeEntity) {
                        if (resultCallBack != null) {
                            resultCallBack.onSuccess(yYNoticeEntity);
                        }
                    }

                    @Override // com.tomatolive.library.utils.live.SimpleRxObserver
                    public void onError(int i, String str2) {
                        super.onError(i, str2);
                        if (resultCallBack != null) {
                            resultCallBack.onError(i, str2);
                        }
                    }
                });
            }
        });
    }

    public void onSendVoiceRoomLikeAction(String str, String str2, String str3) {
        LogManager.m25255t("view 点赞对象：" + str3);
        ApiRetrofit.getInstance().getApiService().voiceRoomLikeActionService(new RequestParams().getYYLinkActionMenuParams(str, str2, str3)).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.77
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Object>(false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.76
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }
        });
    }

    public void onSendVideoLinkDetailRequest(long j, final String str, final String str2, final ResultCallBack<YYLinkApplyEntity> resultCallBack) {
        onTimerDelayAction(j, new ResultCallBack<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.78
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str3) {
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ApiRetrofit.getInstance().getApiService().videoRoomLinkDetailService(new RequestParams().getLiveIdCountParams(str, str2)).m15073u(new ServerResultFunction<YYLinkApplyEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.78.2
                }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<YYLinkApplyEntity>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.78.1
                    @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                    public void onSubscribe(AbstractC17789b bVar) {
                        super.onSubscribe(bVar);
                        TomatoLivePresenter.this.compositeDisposableAdd(bVar);
                    }

                    public void accept(YYLinkApplyEntity yYLinkApplyEntity) {
                        if (resultCallBack != null) {
                            resultCallBack.onSuccess(yYLinkApplyEntity);
                        }
                    }

                    @Override // com.tomatolive.library.utils.live.SimpleRxObserver
                    public void onError(int i, String str3) {
                        super.onError(i, str3);
                        if (resultCallBack != null) {
                            resultCallBack.onError(i, str3);
                        }
                    }
                });
            }
        });
    }

    public void onSendVideoUserConnectSuccessRequest(String str, String str2, String str3) {
        ApiRetrofit.getInstance().getApiService().videoRoomUserConnectSuccessService(new RequestParams().getVideoLinkUserConnectSuccessParams(str, str2, str3)).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.80
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Object>(false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.79
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }
        });
    }

    public void onSendUserDisconnectLinkRequest(boolean z, String str, String str2, final ResultCallBack<Object> resultCallBack) {
        AbstractC18590z zVar;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map<String, Object> liveIdCountParams = new RequestParams().getLiveIdCountParams(str, str2);
        if (z) {
            zVar = apiService.voiceRoomUserDisconnectLinkService(liveIdCountParams).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.81
            }).m15070v(new HttpResultFunction());
        } else {
            zVar = apiService.videoRoomUserDisconnectLinkService(liveIdCountParams).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.82
            }).m15070v(new HttpResultFunction());
        }
        zVar.m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Object>(false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.83
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                ResultCallBack resultCallBack2 = resultCallBack;
                if (resultCallBack2 != null) {
                    resultCallBack2.onSuccess(obj);
                }
            }
        });
    }

    public void onSendVideoRoomUserRTCErrorRequest(String str, String str2) {
        ApiRetrofit.getInstance().getApiService().videoRoomUserRTCErrorService(new RequestParams().getLiveIdCountParams(str, str2)).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.85
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Object>(false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.84
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }
        });
    }

    public void onSendQuietOptionRequest(boolean z, String str, String str2, int i) {
        AbstractC18590z zVar;
        String userId = UserInfoManager.getInstance().getUserId();
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map<String, Object> yYLinkMuteSeatParams = new RequestParams().getYYLinkMuteSeatParams(str, str2, userId, i);
        if (z) {
            zVar = apiService.voiceRoomMuteActionService(yYLinkMuteSeatParams).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.86
            }).m15070v(new HttpResultFunction());
        } else {
            zVar = apiService.videoRoomAnchorSetQuietService(yYLinkMuteSeatParams).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.87
            }).m15070v(new HttpResultFunction());
        }
        zVar.m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Object>(false) { // from class: com.tomatolive.library.ui.presenter.TomatoLivePresenter.88
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                TomatoLivePresenter.this.compositeDisposableAdd(bVar);
            }
        });
    }
}
