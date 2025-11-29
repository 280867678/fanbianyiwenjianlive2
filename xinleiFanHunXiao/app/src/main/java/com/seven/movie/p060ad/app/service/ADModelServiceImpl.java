package com.seven.movie.p060ad.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import com.seven.movie.commonservice.p069ad.service.ADModelService;
import com.seven.movie.p060ad.mvp.model.api.Api;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import java.util.Map;

@Route(name = "广告接口服务", path = RouterHub.ADComponent.FETCH_AD_MODEL_SERVICE)
/* renamed from: com.seven.movie.ad.app.service.ADModelServiceImpl */
/* loaded from: classes8.dex */
public class ADModelServiceImpl extends HModelService implements ADModelService {
    @Override // com.seven.movie.commonservice.p069ad.service.ADModelService
    public void loadAdData(ObservableTransformer observableTransformer, final NetModelCallback<PBootADs> netModelCallback) {
        ((Api) getApi(Api.class)).queryAllAd(convertBaseReq(new int[0])).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Map<String, List<PBootADs>>>() { // from class: com.seven.movie.ad.app.service.ADModelServiceImpl.1
            public void onSuccessHandler(Map<String, List<PBootADs>> map) throws Exception {
                AdLoader.getInstance().putAdData(map);
                List<PBootADs> adForKey = AdLoader.getInstance().getAdForKey(ADBizService.AD_TYPE_KEY_START_UP);
                PBootADs showAd = (adForKey == null || adForKey.size() == 0) ? null : new ShowSplashAd().showAd();
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(showAd);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.p069ad.service.ADModelService
    public void loadSelectNotice(ObservableTransformer observableTransformer, final NetModelCallback netModelCallback) {
        ((Api) getApi(Api.class)).selectNotice(convertBaseReq(0)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<SessionNotice>>() { // from class: com.seven.movie.ad.app.service.ADModelServiceImpl.2
            public void onSuccessHandler(List<SessionNotice> list) throws Exception {
                NoticeLoader.getInstance().putNotice(list);
                NoticeLoader.getInstance().parseNoticeData();
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NoticeLoader.getInstance().parseNoticeData();
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.p069ad.service.ADModelService
    public Observable<BaseRep<List<PBootADs>>> queryBootads(BaseReq<Integer> baseReq) {
        return ((Api) ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager().obtainRetrofitService(Api.class)).queryBootads(baseReq);
    }
}
