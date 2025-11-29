package com.seven.movie.share.mvp.model.api.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.share.service.ShareModelService;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.share.mvp.model.api.Api;
import com.seven.movie.share.mvp.model.entity.QQrcode;
import io.reactivex.ObservableTransformer;

@Route(name = "分享数据服务", path = "/share/service/ShareModelServiceImpl")
public class ShareModelServiceImpl extends HModelService implements ShareModelService {
    public void loadQrcodeConfig(ObservableTransformer observableTransformer, NetModelCallback<QQrcode> netModelCallback) {
        ((Api) getApi(Api.class)).getQrcodeConfig(convertBaseReq()).compose(observableTransformer).subscribe(new ShareModelServiceImpl$1(this, netModelCallback));
    }

    public void queryShareAddr(ObservableTransformer observableTransformer, NetModelCallback<Sharep> netModelCallback) {
        ((Api) getApi(Api.class)).queryShareAddr(convertBaseReq(HLWurlUtils.getWebSiteUrl())).compose(observableTransformer).subscribe(new ShareModelServiceImpl$2(this, netModelCallback));
    }
}
