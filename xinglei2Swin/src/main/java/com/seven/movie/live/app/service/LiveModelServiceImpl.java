package com.seven.movie.live.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.live.service.LiveModelService;
import com.seven.movie.commonservice.systemsetting.bean.LiveConfigResponse;
import com.seven.movie.live.mvp.model.api.Api;
import com.seven.movie.live.mvp.model.entity.rep.ChannalInfo;
import com.seven.movie.live.mvp.model.entity.rep.GameList;
import com.seven.movie.live.mvp.model.entity.rep.LiveAdResponse;
import com.seven.movie.live.mvp.model.entity.rep.LiveDepositConfigResponse;
import com.seven.movie.live.mvp.model.entity.rep.LiveNoticeResponse;
import io.reactivex.ObservableTransformer;
import java.util.List;

@Route(name = "直播接口服务", path = "/live/service/LiveModelServiceImpl")
public class LiveModelServiceImpl extends HModelService implements LiveModelService {
    public void initModelService(IRepositoryManager iRepositoryManager) {
        super.initModelService(iRepositoryManager);
    }

    public void queryConfig(ObservableTransformer observableTransformer, final NetModelCallback<LiveConfigResponse> netModelCallback) {
        ((Api) getApi(Api.class)).queryLiveConfig(new BaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LiveConfigResponse>() {
            public void onSuccessHandler(LiveConfigResponse liveConfigResponse) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(liveConfigResponse);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void queryLivePayList(ObservableTransformer observableTransformer, final NetModelCallback<LiveDepositConfigResponse> netModelCallback) {
        if (observableTransformer == null) {
            observableTransformer = Transformer.getInstance().composeNoLoading();
        }
        ((Api) getApi(Api.class)).queryLivePayList(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LiveDepositConfigResponse>() {
            public void onSuccessHandler(LiveDepositConfigResponse liveDepositConfigResponse) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(liveDepositConfigResponse);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void queryLivePayList(NetModelCallback<LiveDepositConfigResponse> netModelCallback) {
        queryLivePayList(null, netModelCallback);
    }

    public void selectLiveNotice(final NetModelCallback<LiveNoticeResponse> netModelCallback) {
        ((Api) getApi(Api.class)).selectLiveNotice(convertBaseReq()).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<LiveNoticeResponse>() {
            public void onSuccessHandler(LiveNoticeResponse liveNoticeResponse) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(liveNoticeResponse);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void liveAdList(String str, final NetModelCallback<List<LiveAdResponse>> netModelCallback) {
        ((Api) getApi(Api.class)).liveAdList(convertBaseReq(Integer.valueOf(Integer.valueOf(str).intValue()))).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<LiveAdResponse>>() {
            public void onSuccessHandler(List<LiveAdResponse> list) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(list);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void getChannelInfo(final NetModelCallback<ChannalInfo> netModelCallback) {
        ((Api) getApi(Api.class)).getChannelInfo(convertBaseReq()).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<ChannalInfo>() {
            public void onSuccessHandler(ChannalInfo channalInfo) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(channalInfo);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void getGameList(final NetModelCallback<List<GameList>> netModelCallback) {
        ((Api) getApi(Api.class)).getGameList(convertBaseReq()).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<GameList>>() {
            public void onSuccessHandler(List<GameList> list) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(list);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void fetchLiveShowToken(final NetModelCallback<String> netModelCallback) {
        ((Api) getApi(Api.class)).fetchLiveShowToken(convertBaseReq()).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<String>() {
            public void onSuccessHandler(String str) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(str);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }
}
