package com.seven.movie.share.mvp.model.api.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.ToastUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.share.service.ShareModelService;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.share.mvp.model.api.Api;
import com.seven.movie.share.mvp.model.entity.QQrcode;
import io.reactivex.ObservableTransformer;
import org.jetbrains.annotations.NotNull;

@Route(name = "分享数据服务", path = RouterHub.ShareComponent.MODEL)
/* loaded from: classes4.dex */
public class ShareModelServiceImpl extends HModelService implements ShareModelService {
    public void loadQrcodeConfig(ObservableTransformer observableTransformer, final NetModelCallback<QQrcode> netModelCallback) {
        ((Api) getApi(Api.class)).getQrcodeConfig(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<QQrcode>() { // from class: com.seven.movie.share.mvp.model.api.service.ShareModelServiceImpl.1
            public void onSuccessHandler(QQrcode qQrcode) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(qQrcode);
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

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                ToastUtils.showShort("网络连接错误");
            }
        });
    }

    @Override // com.seven.movie.commonservice.share.service.ShareModelService
    public void queryShareAddr(ObservableTransformer observableTransformer, final NetModelCallback<Sharep> netModelCallback) {
        ((Api) getApi(Api.class)).queryShareAddr(convertBaseReq(HLWurlUtils.getWebSiteUrl())).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Sharep>() { // from class: com.seven.movie.share.mvp.model.api.service.ShareModelServiceImpl.2
            public void onSuccessHandler(Sharep sharep) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(sharep);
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
