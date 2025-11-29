package com.seven.movie.content.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.ToastUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.bean.McnInfoDetailInfop;
import com.seven.movie.commonservice.content.bean.McnInfoDetailInfoq;
import com.seven.movie.commonservice.content.bean.McnInfop;
import com.seven.movie.commonservice.content.bean.McnInfoq;
import com.seven.movie.commonservice.content.bean.PCollect;
import com.seven.movie.commonservice.content.bean.PUpVideoPage;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.content.mvp.model.api.Api;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;

@Route(name = "内容服务", path = RouterHub.ContentComponent.CONTENT_SERVICE)
/* loaded from: classes11.dex */
public class ContentModelServiceImpl extends HModelService implements ContentModelService {
    @Override // com.seven.movie.commonservice.content.service.ContentModelService
    public Observable<BaseRep<List<PActress>>> queryGirlList(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).queryGirlList(basePageReq);
    }

    @Override // com.seven.movie.commonservice.content.service.ContentModelService
    public Observable<BaseRep<PCollect>> queryCollects(Likeq likeq) {
        BaseReq<Likeq> baseReq = new BaseReq<>();
        baseReq.setData(likeq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryLikes(baseReq);
    }

    @Override // com.seven.movie.commonservice.content.service.ContentModelService
    public Observable<BaseRep<List<PUpVideoPage>>> queryLongCollects(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).queryLikesByLongVod(basePageReq);
    }

    @Override // com.seven.movie.commonservice.content.service.ContentModelService
    public void addCollect(ObservableTransformer observableTransformer, final NetModelCallback<Boolean> netModelCallback, Likeq likeq) {
        ((Api) getApi(Api.class)).addLikes(convertBaseReq(likeq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Boolean>() { // from class: com.seven.movie.content.app.service.ContentModelServiceImpl.1
            public void onSuccessHandler(Boolean bool) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(bool);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                ToastUtils.showShort("喜欢失败");
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.content.service.ContentModelService
    public void deleteCollect(ObservableTransformer observableTransformer, final NetModelCallback<Boolean> netModelCallback, DeleteLikeq deleteLikeq) {
        ((Api) getApi(Api.class)).removeLikes(convertBaseReq(deleteLikeq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Boolean>() { // from class: com.seven.movie.content.app.service.ContentModelServiceImpl.2
            public void onSuccessHandler(Boolean bool) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(bool);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                ToastUtils.showShort("取消喜欢失败");
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.content.service.ContentModelService
    public Observable<BaseRep<List<McnInfop>>> queryModulePage(BasePageReq<McnInfoq> basePageReq) {
        return ((Api) getApi(Api.class)).queryModulePage(basePageReq);
    }

    @Override // com.seven.movie.commonservice.content.service.ContentModelService
    public void queryModuleUpInfo(ObservableTransformer observableTransformer, final NetModelCallback<McnInfoDetailInfop> netModelCallback, McnInfoDetailInfoq mcnInfoDetailInfoq) {
        ((Api) getApi(Api.class)).queryModuleUpInfo(convertBaseReq(mcnInfoDetailInfoq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<McnInfoDetailInfop>() { // from class: com.seven.movie.content.app.service.ContentModelServiceImpl.3
            public void onSuccessHandler(McnInfoDetailInfop mcnInfoDetailInfop) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(mcnInfoDetailInfop);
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

    @Override // com.seven.movie.commonservice.content.service.ContentModelService
    public Observable<BaseRep<List<PVideoPage>>> queryModuleVodInfoPage(BasePageReq<McnInfoDetailInfoq> basePageReq) {
        return ((Api) getApi(Api.class)).queryModuleVodInfoPage(basePageReq);
    }
}
