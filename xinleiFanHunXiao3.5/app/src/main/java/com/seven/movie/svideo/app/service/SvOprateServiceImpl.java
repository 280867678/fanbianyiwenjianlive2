package com.seven.movie.svideo.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.svideo.service.SvOprateService;
import com.seven.movie.svideo.mvp.model.api.Api;
import io.reactivex.ObservableTransformer;

@Route(name = "视频模块对外接口", path = RouterHub.SVideoComponent.SVIDEO_OPRATE_SERVICE)
/* loaded from: classes4.dex */
public class SvOprateServiceImpl extends HModelService implements SvOprateService {
    @Override // com.seven.movie.commonservice.svideo.service.SvOprateService
    public void subscribeUploader(ObservableTransformer observableTransformer, int i, final NetModelCallback<String> netModelCallback) {
        ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).subscribeUploader(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.svideo.app.service.SvOprateServiceImpl.1
            public void onSuccessHandler(String str) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(str);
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

    @Override // com.seven.movie.commonservice.svideo.service.SvOprateService
    public void unsubscribeUploader(ObservableTransformer observableTransformer, int i, final NetModelCallback<String> netModelCallback) {
        ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).unsubscribeUploader(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.svideo.app.service.SvOprateServiceImpl.2
            public void onSuccessHandler(String str) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(str);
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
}
