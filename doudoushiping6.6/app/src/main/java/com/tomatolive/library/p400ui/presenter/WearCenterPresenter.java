package com.tomatolive.library.p400ui.presenter;

import android.content.Context;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.http.HttpResultPageModel;
import com.tomatolive.library.http.HttpRxObserver;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.ChatPreviewEntity;
import com.tomatolive.library.model.MedalEntity;
import com.tomatolive.library.p400ui.view.iview.IWearCenterView;
import com.tomatolive.library.p400ui.view.widget.StateView;
import io.reactivex.AbstractC17741af;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17777k;
import io.reactivex.p471f.C17800b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.tomatolive.library.ui.presenter.WearCenterPresenter */
/* loaded from: classes5.dex */
public class WearCenterPresenter extends C14432a<IWearCenterView> {
    public static final String DATA_TYPE_CHAT_PREVIEW = "1";
    public static final String DATA_TYPE_MEDAL_TYPE_OWN = "3";
    public static final String DATA_TYPE_MEDAL_TYPE_USED = "2";
    public static final String DATA_TYPE_PREFIX_TYPE_OWN = "5";
    public static final String DATA_TYPE_PREFIX_TYPE_USED = "4";
    private int pageSize = 30;
    private int pageNum = 1;

    public WearCenterPresenter(Context context, IWearCenterView iWearCenterView) {
        super(context, iWearCenterView);
    }

    public void getAllData(StateView stateView) {
        AbstractC18590z.m15312b(this.mApiService.getChatPreviewService(new RequestParams().getDefaultParams()).m15073u(new ServerResultFunction<ChatPreviewEntity>() { // from class: com.tomatolive.library.ui.presenter.WearCenterPresenter.1
        }).m15070v(new HttpResultFunction()), this.mApiService.getBadgeListForUsedService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)).m15073u(new ServerResultFunction<HttpResultPageModel<MedalEntity>>() { // from class: com.tomatolive.library.ui.presenter.WearCenterPresenter.2
        }).m15070v(new HttpResultFunction()), this.mApiService.getBadgeListForOwnService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)).m15073u(new ServerResultFunction<HttpResultPageModel<MedalEntity>>() { // from class: com.tomatolive.library.ui.presenter.WearCenterPresenter.3
        }).m15070v(new HttpResultFunction()), this.mApiService.getPrefixListForUsedService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)).m15073u(new ServerResultFunction<HttpResultPageModel<MedalEntity>>() { // from class: com.tomatolive.library.ui.presenter.WearCenterPresenter.4
        }).m15070v(new HttpResultFunction()), this.mApiService.getPrefixForOwnService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)).m15073u(new ServerResultFunction<HttpResultPageModel<MedalEntity>>() { // from class: com.tomatolive.library.ui.presenter.WearCenterPresenter.5
        }).m15070v(new HttpResultFunction()), new AbstractC17777k<ChatPreviewEntity, HttpResultPageModel<MedalEntity>, HttpResultPageModel<MedalEntity>, HttpResultPageModel<MedalEntity>, HttpResultPageModel<MedalEntity>, Map<String, Object>>() { // from class: com.tomatolive.library.ui.presenter.WearCenterPresenter.7
            public Map<String, Object> apply(ChatPreviewEntity chatPreviewEntity, HttpResultPageModel<MedalEntity> httpResultPageModel, HttpResultPageModel<MedalEntity> httpResultPageModel2, HttpResultPageModel<MedalEntity> httpResultPageModel3, HttpResultPageModel<MedalEntity> httpResultPageModel4) throws Exception {
                HashMap hashMap = new HashMap();
                hashMap.put("1", chatPreviewEntity);
                List<MedalEntity> list = null;
                hashMap.put("2", httpResultPageModel == null ? null : httpResultPageModel.dataList);
                hashMap.put("3", httpResultPageModel2 == null ? null : httpResultPageModel2.dataList);
                hashMap.put("4", httpResultPageModel3 == null ? null : httpResultPageModel3.dataList);
                if (httpResultPageModel4 != null) {
                    list = httpResultPageModel4.dataList;
                }
                hashMap.put("5", list);
                return hashMap;
            }
        }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) getLifecycleProvider().bindToLifecycle()).subscribe(new HttpRxObserver(getContext(), (ResultCallBack) new ResultCallBack<Map<String, Object>>() { // from class: com.tomatolive.library.ui.presenter.WearCenterPresenter.6
            public void onSuccess(Map<String, Object> map) {
                ((IWearCenterView) WearCenterPresenter.this.getView()).onAllDataSuccess(map);
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IWearCenterView) WearCenterPresenter.this.getView()).onAllDataFail();
            }
        }, stateView, true));
    }

    public void getChatPreview() {
        addMapSubscription(this.mApiService.getChatPreviewService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<ChatPreviewEntity>() { // from class: com.tomatolive.library.ui.presenter.WearCenterPresenter.8
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            public void onSuccess(ChatPreviewEntity chatPreviewEntity) {
                ((IWearCenterView) WearCenterPresenter.this.getView()).onChatPreviewSuccess(chatPreviewEntity);
            }
        }));
    }

    public void getMedalListData(final int i) {
        if (i == 1) {
            addMapSubscription(this.mApiService.getBadgeListForUsedService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<MedalEntity>>() { // from class: com.tomatolive.library.ui.presenter.WearCenterPresenter.9
                public void onSuccess(HttpResultPageModel<MedalEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        ((IWearCenterView) WearCenterPresenter.this.getView()).onMedalDataSuccess(i, httpResultPageModel.dataList);
                    }
                }

                @Override // com.tomatolive.library.http.ResultCallBack
                public void onError(int i2, String str) {
                    ((IWearCenterView) WearCenterPresenter.this.getView()).onMedalDataFail(i);
                }
            }));
        } else if (i == 2) {
            addMapSubscription(this.mApiService.getBadgeListForOwnService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<MedalEntity>>() { // from class: com.tomatolive.library.ui.presenter.WearCenterPresenter.10
                public void onSuccess(HttpResultPageModel<MedalEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        ((IWearCenterView) WearCenterPresenter.this.getView()).onMedalDataSuccess(i, httpResultPageModel.dataList);
                    }
                }

                @Override // com.tomatolive.library.http.ResultCallBack
                public void onError(int i2, String str) {
                    ((IWearCenterView) WearCenterPresenter.this.getView()).onMedalDataFail(i);
                }
            }));
        }
    }

    public void getPrefixListData(final int i) {
        if (i == 1) {
            addMapSubscription(this.mApiService.getPrefixListForUsedService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<MedalEntity>>() { // from class: com.tomatolive.library.ui.presenter.WearCenterPresenter.11
                public void onSuccess(HttpResultPageModel<MedalEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        ((IWearCenterView) WearCenterPresenter.this.getView()).onPrefixDataSuccess(i, httpResultPageModel.dataList);
                    }
                }

                @Override // com.tomatolive.library.http.ResultCallBack
                public void onError(int i2, String str) {
                    ((IWearCenterView) WearCenterPresenter.this.getView()).onPrefixDataFail(i);
                }
            }));
        } else if (i == 2) {
            addMapSubscription(this.mApiService.getPrefixForOwnService(new RequestParams().getPageListParams(this.pageNum, this.pageSize)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<MedalEntity>>() { // from class: com.tomatolive.library.ui.presenter.WearCenterPresenter.12
                public void onSuccess(HttpResultPageModel<MedalEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        ((IWearCenterView) WearCenterPresenter.this.getView()).onPrefixDataSuccess(i, httpResultPageModel.dataList);
                    }
                }

                @Override // com.tomatolive.library.http.ResultCallBack
                public void onError(int i2, String str) {
                    ((IWearCenterView) WearCenterPresenter.this.getView()).onPrefixDataFail(i);
                }
            }));
        }
    }

    public void equipWearCenter(final String str, final boolean z, final MedalEntity medalEntity, final int i) {
        addMapSubscription(this.mApiService.equipWearCenterService(new RequestParams().getMarkIdParams(medalEntity.markId)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() { // from class: com.tomatolive.library.ui.presenter.WearCenterPresenter.13
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ((IWearCenterView) WearCenterPresenter.this.getView()).onEquipSuccess(str, z, medalEntity, i);
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i2, String str2) {
                ((IWearCenterView) WearCenterPresenter.this.getView()).onEquipFail(z);
            }
        }));
    }

    public void cancelWearCenter(final String str, String str2) {
        addMapSubscription(this.mApiService.cancelWearCenterService(new RequestParams().getMarkIdParams(str2)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() { // from class: com.tomatolive.library.ui.presenter.WearCenterPresenter.14
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ((IWearCenterView) WearCenterPresenter.this.getView()).onCancelWearCenterSuccess(str);
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str3) {
                ((IWearCenterView) WearCenterPresenter.this.getView()).onCancelWearCenterFail();
            }
        }));
    }
}
