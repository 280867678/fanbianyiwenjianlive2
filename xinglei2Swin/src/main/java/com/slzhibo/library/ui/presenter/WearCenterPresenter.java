package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.ResultCallBackImpl;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.ChatPreviewEntity;
import com.slzhibo.library.model.MedalEntity;
import com.slzhibo.library.ui.view.iview.IWearCenterView;
import com.slzhibo.library.ui.view.widget.StateView;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function5;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;

public class WearCenterPresenter extends BasePresenter<IWearCenterView> {
    public static final String DATA_TYPE_CHAT_PREVIEW = "1";
    public static final String DATA_TYPE_MEDAL_TYPE_OWN = "3";
    public static final String DATA_TYPE_MEDAL_TYPE_USED = "2";
    public static final String DATA_TYPE_PREFIX_TYPE_OWN = "5";
    public static final String DATA_TYPE_PREFIX_TYPE_USED = "4";
    private int pageNum = 1;
    private int pageSize = 30;

    public WearCenterPresenter(Context context, IWearCenterView iWearCenterView) {
        super(context, iWearCenterView);
    }

    public void getAllData(StateView stateView) {
        Observable.zip(this.mApiService.getChatPreviewService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<ChatPreviewEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()), this.mApiService.getBadgeListForUsedService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)).map(new ServerResultFunction<HttpResultPageModel<MedalEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()), this.mApiService.getBadgeListForOwnService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)).map(new ServerResultFunction<HttpResultPageModel<MedalEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()), this.mApiService.getPrefixListForUsedService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)).map(new ServerResultFunction<HttpResultPageModel<MedalEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()), this.mApiService.getPrefixForOwnService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)).map(new ServerResultFunction<HttpResultPageModel<MedalEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()), new Function5<ChatPreviewEntity, HttpResultPageModel<MedalEntity>, HttpResultPageModel<MedalEntity>, HttpResultPageModel<MedalEntity>, HttpResultPageModel<MedalEntity>, Map<String, Object>>() {
            public Map<String, Object> apply(ChatPreviewEntity chatPreviewEntity, HttpResultPageModel<MedalEntity> httpResultPageModel, HttpResultPageModel<MedalEntity> httpResultPageModel2, HttpResultPageModel<MedalEntity> httpResultPageModel3, HttpResultPageModel<MedalEntity> httpResultPageModel4) throws Exception {
                Map<String, Object> hashMap = new HashMap();
                hashMap.put("1", chatPreviewEntity);
                chatPreviewEntity = null;
                if (httpResultPageModel == null) {
                    httpResultPageModel = null;
                } else {
                    httpResultPageModel = httpResultPageModel.dataList;
                }
                hashMap.put("2", httpResultPageModel);
                if (httpResultPageModel2 == null) {
                    httpResultPageModel = null;
                } else {
                    httpResultPageModel = httpResultPageModel2.dataList;
                }
                hashMap.put("3", httpResultPageModel);
                if (httpResultPageModel3 == null) {
                    httpResultPageModel = null;
                } else {
                    httpResultPageModel = httpResultPageModel3.dataList;
                }
                hashMap.put("4", httpResultPageModel);
                if (httpResultPageModel4 != null) {
                    chatPreviewEntity = httpResultPageModel4.dataList;
                }
                hashMap.put("5", chatPreviewEntity);
                return hashMap;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new HttpRxObserver(getContext(), new ResultCallBackImpl<Map<String, Object>>() {
            public void onSubscribeCallBack(Disposable disposable) {
                super.onSubscribeCallBack(disposable);
                WearCenterPresenter.this.baseCompositeDisposableAdd(disposable);
            }

            public void onSuccess(Map<String, Object> map) {
                if (!WearCenterPresenter.this.isViewNull()) {
                    ((IWearCenterView) WearCenterPresenter.this.getView()).onAllDataSuccess(map);
                }
            }

            public void onError(int i, String str) {
                if (WearCenterPresenter.this.isViewNull() == 0) {
                    ((IWearCenterView) WearCenterPresenter.this.getView()).onAllDataFail();
                }
            }
        }, stateView, true));
    }

    public void getChatPreview() {
        addMapSubscription(this.mApiService.getChatPreviewService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<ChatPreviewEntity>() {
            public void onError(int i, String str) {
            }

            public void onSuccess(ChatPreviewEntity chatPreviewEntity) {
                ((IWearCenterView) WearCenterPresenter.this.getView()).onChatPreviewSuccess(chatPreviewEntity);
            }
        }));
    }

    public void getMedalListData(final int i) {
        if (i == 1) {
            addMapSubscription(this.mApiService.getBadgeListForUsedService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<MedalEntity>>() {
                public void onSuccess(HttpResultPageModel<MedalEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        ((IWearCenterView) WearCenterPresenter.this.getView()).onMedalDataSuccess(i, httpResultPageModel.dataList);
                    }
                }

                public void onError(int i, String str) {
                    ((IWearCenterView) WearCenterPresenter.this.getView()).onMedalDataFail(i);
                }
            }));
        } else if (i == 2) {
            addMapSubscription(this.mApiService.getBadgeListForOwnService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<MedalEntity>>() {
                public void onSuccess(HttpResultPageModel<MedalEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        ((IWearCenterView) WearCenterPresenter.this.getView()).onMedalDataSuccess(i, httpResultPageModel.dataList);
                    }
                }

                public void onError(int i, String str) {
                    ((IWearCenterView) WearCenterPresenter.this.getView()).onMedalDataFail(i);
                }
            }));
        }
    }

    public void getPrefixListData(final int i) {
        if (i == 1) {
            addMapSubscription(this.mApiService.getPrefixListForUsedService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<MedalEntity>>() {
                public void onSuccess(HttpResultPageModel<MedalEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        ((IWearCenterView) WearCenterPresenter.this.getView()).onPrefixDataSuccess(i, httpResultPageModel.dataList);
                    }
                }

                public void onError(int i, String str) {
                    ((IWearCenterView) WearCenterPresenter.this.getView()).onPrefixDataFail(i);
                }
            }));
        } else if (i == 2) {
            addMapSubscription(this.mApiService.getPrefixForOwnService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<MedalEntity>>() {
                public void onSuccess(HttpResultPageModel<MedalEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        ((IWearCenterView) WearCenterPresenter.this.getView()).onPrefixDataSuccess(i, httpResultPageModel.dataList);
                    }
                }

                public void onError(int i, String str) {
                    ((IWearCenterView) WearCenterPresenter.this.getView()).onPrefixDataFail(i);
                }
            }));
        }
    }

    public void equipWearCenter(String str, boolean z, MedalEntity medalEntity, int i) {
        final String str2 = str;
        final boolean z2 = z;
        final MedalEntity medalEntity2 = medalEntity;
        final int i2 = i;
        addMapSubscription(this.mApiService.equipWearCenterService(new RequestParams().getMarkIdParams(medalEntity.markId)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            public void onSuccess(Object obj) {
                ((IWearCenterView) WearCenterPresenter.this.getView()).onEquipSuccess(str2, z2, medalEntity2, i2);
            }

            public void onError(int i, String str) {
                ((IWearCenterView) WearCenterPresenter.this.getView()).onEquipFail(z2);
            }
        }));
    }

    public void cancelWearCenter(final String str, String str2) {
        addMapSubscription(this.mApiService.cancelWearCenterService(new RequestParams().getMarkIdParams(str2)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            public void onSuccess(Object obj) {
                ((IWearCenterView) WearCenterPresenter.this.getView()).onCancelWearCenterSuccess(str);
            }

            public void onError(int i, String str) {
                ((IWearCenterView) WearCenterPresenter.this.getView()).onCancelWearCenterFail();
            }
        }));
    }
}
