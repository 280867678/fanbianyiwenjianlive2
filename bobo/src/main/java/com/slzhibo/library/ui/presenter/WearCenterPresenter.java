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
import java.util.List;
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
            /* class com.slzhibo.library.ui.presenter.WearCenterPresenter.AnonymousClass1 */
        }).onErrorResumeNext(new HttpResultFunction()), this.mApiService.getBadgeListForUsedService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)).map(new ServerResultFunction<HttpResultPageModel<MedalEntity>>() {
            /* class com.slzhibo.library.ui.presenter.WearCenterPresenter.AnonymousClass2 */
        }).onErrorResumeNext(new HttpResultFunction()), this.mApiService.getBadgeListForOwnService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)).map(new ServerResultFunction<HttpResultPageModel<MedalEntity>>() {
            /* class com.slzhibo.library.ui.presenter.WearCenterPresenter.AnonymousClass3 */
        }).onErrorResumeNext(new HttpResultFunction()), this.mApiService.getPrefixListForUsedService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)).map(new ServerResultFunction<HttpResultPageModel<MedalEntity>>() {
            /* class com.slzhibo.library.ui.presenter.WearCenterPresenter.AnonymousClass4 */
        }).onErrorResumeNext(new HttpResultFunction()), this.mApiService.getPrefixForOwnService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)).map(new ServerResultFunction<HttpResultPageModel<MedalEntity>>() {
            /* class com.slzhibo.library.ui.presenter.WearCenterPresenter.AnonymousClass5 */
        }).onErrorResumeNext(new HttpResultFunction()), new Function5<ChatPreviewEntity, HttpResultPageModel<MedalEntity>, HttpResultPageModel<MedalEntity>, HttpResultPageModel<MedalEntity>, HttpResultPageModel<MedalEntity>, Map<String, Object>>() {
            /* class com.slzhibo.library.ui.presenter.WearCenterPresenter.AnonymousClass7 */

            public Map<String, Object> apply(ChatPreviewEntity chatPreviewEntity, HttpResultPageModel<MedalEntity> httpResultPageModel, HttpResultPageModel<MedalEntity> httpResultPageModel2, HttpResultPageModel<MedalEntity> httpResultPageModel3, HttpResultPageModel<MedalEntity> httpResultPageModel4) throws Exception {
                List<T> list;
                List<T> list2;
                List<T> list3;
                HashMap hashMap = new HashMap();
                hashMap.put("1", chatPreviewEntity);
                List<T> list4 = null;
                if (httpResultPageModel == null) {
                    list = null;
                } else {
                    list = httpResultPageModel.dataList;
                }
                hashMap.put("2", list);
                if (httpResultPageModel2 == null) {
                    list2 = null;
                } else {
                    list2 = httpResultPageModel2.dataList;
                }
                hashMap.put("3", list2);
                if (httpResultPageModel3 == null) {
                    list3 = null;
                } else {
                    list3 = httpResultPageModel3.dataList;
                }
                hashMap.put("4", list3);
                if (httpResultPageModel4 != null) {
                    list4 = httpResultPageModel4.dataList;
                }
                hashMap.put("5", list4);
                return hashMap;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new HttpRxObserver(getContext(), (ResultCallBack) new ResultCallBackImpl<Map<String, Object>>() {
            /* class com.slzhibo.library.ui.presenter.WearCenterPresenter.AnonymousClass6 */

            @Override // com.slzhibo.library.http.ResultCallBackImpl
            public void onSubscribeCallBack(Disposable disposable) {
                super.onSubscribeCallBack(disposable);
                WearCenterPresenter.this.baseCompositeDisposableAdd(disposable);
            }

            public void onSuccess(Map<String, Object> map) {
                if (!WearCenterPresenter.this.isViewNull()) {
                    ((IWearCenterView) WearCenterPresenter.this.getView()).onAllDataSuccess(map);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                if (!WearCenterPresenter.this.isViewNull()) {
                    ((IWearCenterView) WearCenterPresenter.this.getView()).onAllDataFail();
                }
            }
        }, stateView, true));
    }

    public void getChatPreview() {
        addMapSubscription(this.mApiService.getChatPreviewService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<ChatPreviewEntity>() {
            /* class com.slzhibo.library.ui.presenter.WearCenterPresenter.AnonymousClass8 */

            @Override // com.slzhibo.library.http.ResultCallBack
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
                /* class com.slzhibo.library.ui.presenter.WearCenterPresenter.AnonymousClass9 */

                public void onSuccess(HttpResultPageModel<MedalEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        ((IWearCenterView) WearCenterPresenter.this.getView()).onMedalDataSuccess(i, httpResultPageModel.dataList);
                    }
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                    ((IWearCenterView) WearCenterPresenter.this.getView()).onMedalDataFail(i);
                }
            }));
        } else if (i == 2) {
            addMapSubscription(this.mApiService.getBadgeListForOwnService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<MedalEntity>>() {
                /* class com.slzhibo.library.ui.presenter.WearCenterPresenter.AnonymousClass10 */

                public void onSuccess(HttpResultPageModel<MedalEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        ((IWearCenterView) WearCenterPresenter.this.getView()).onMedalDataSuccess(i, httpResultPageModel.dataList);
                    }
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                    ((IWearCenterView) WearCenterPresenter.this.getView()).onMedalDataFail(i);
                }
            }));
        }
    }

    public void getPrefixListData(final int i) {
        if (i == 1) {
            addMapSubscription(this.mApiService.getPrefixListForUsedService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<MedalEntity>>() {
                /* class com.slzhibo.library.ui.presenter.WearCenterPresenter.AnonymousClass11 */

                public void onSuccess(HttpResultPageModel<MedalEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        ((IWearCenterView) WearCenterPresenter.this.getView()).onPrefixDataSuccess(i, httpResultPageModel.dataList);
                    }
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                    ((IWearCenterView) WearCenterPresenter.this.getView()).onPrefixDataFail(i);
                }
            }));
        } else if (i == 2) {
            addMapSubscription(this.mApiService.getPrefixForOwnService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<MedalEntity>>() {
                /* class com.slzhibo.library.ui.presenter.WearCenterPresenter.AnonymousClass12 */

                public void onSuccess(HttpResultPageModel<MedalEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        ((IWearCenterView) WearCenterPresenter.this.getView()).onPrefixDataSuccess(i, httpResultPageModel.dataList);
                    }
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                    ((IWearCenterView) WearCenterPresenter.this.getView()).onPrefixDataFail(i);
                }
            }));
        }
    }

    public void equipWearCenter(final String str, final boolean z, final MedalEntity medalEntity, final int i) {
        addMapSubscription(this.mApiService.equipWearCenterService(new RequestParams().getMarkIdParams(medalEntity.markId)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            /* class com.slzhibo.library.ui.presenter.WearCenterPresenter.AnonymousClass13 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ((IWearCenterView) WearCenterPresenter.this.getView()).onEquipSuccess(str, z, medalEntity, i);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IWearCenterView) WearCenterPresenter.this.getView()).onEquipFail(z);
            }
        }));
    }

    public void cancelWearCenter(final String str, String str2) {
        addMapSubscription(this.mApiService.cancelWearCenterService(new RequestParams().getMarkIdParams(str2)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            /* class com.slzhibo.library.ui.presenter.WearCenterPresenter.AnonymousClass14 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ((IWearCenterView) WearCenterPresenter.this.getView()).onCancelWearCenterSuccess(str);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IWearCenterView) WearCenterPresenter.this.getView()).onCancelWearCenterFail();
            }
        }));
    }
}
