package com.seven.movie.ad.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.ad.mvp.model.api.Api;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.service.ADBizService;
import com.seven.movie.commonservice.ad.service.ADModelService;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import java.util.Map;

@Route(name = "广告接口服务", path = "/ad/service/ADModelService")
public class ADModelServiceImpl extends HModelService implements ADModelService {
    public void loadAdData(ObservableTransformer observableTransformer, final NetModelCallback<PBootADs> netModelCallback) {
        ((Api) getApi(Api.class)).queryAllAd(convertBaseReq(new int[0])).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Map<String, List<PBootADs>>>() {
            public void onSuccessHandler(Map<String, List<PBootADs>> map) throws Exception {
                AdLoader.getInstance().putAdData(map);
                map = AdLoader.getInstance().getAdForKey(ADBizService.AD_TYPE_KEY_START_UP);
                map = (map == null || map.size() == null) ? null : new ShowSplashAd().showAd();
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(map);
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

    public void loadSelectNotice(ObservableTransformer observableTransformer, final NetModelCallback netModelCallback) {
        ((Api) getApi(Api.class)).selectNotice(convertBaseReq(Integer.valueOf(0))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<SessionNotice>>() {
            public void onSuccessHandler(List<SessionNotice> list) throws Exception {
                NoticeLoader.getInstance().putNotice(list);
                NoticeLoader.getInstance().parseNoticeData();
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(list);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NoticeLoader.getInstance().parseNoticeData();
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public Observable<BaseRep<List<PBootADs>>> queryBootads(BaseReq<Integer> baseReq) {
        return ((Api) ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager().obtainRetrofitService(Api.class)).queryBootads(baseReq);
    }
}
