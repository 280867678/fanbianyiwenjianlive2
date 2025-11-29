package com.seven.movie.content.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.ToastUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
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

@Route(name = "内容服务", path = "/content/ContentModelService")
public class ContentModelServiceImpl extends HModelService implements ContentModelService {
    public Observable<BaseRep<List<PActress>>> queryGirlList(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).queryGirlList(basePageReq);
    }

    public Observable<BaseRep<PCollect>> queryCollects(Likeq likeq) {
        BaseReq baseReq = new BaseReq();
        baseReq.setData(likeq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryLikes(baseReq);
    }

    public Observable<BaseRep<List<PUpVideoPage>>> queryLongCollects(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).queryLikesByLongVod(basePageReq);
    }

    public void addCollect(ObservableTransformer observableTransformer, final NetModelCallback<Boolean> netModelCallback, Likeq likeq) {
        ((Api) getApi(Api.class)).addLikes(convertBaseReq(likeq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Boolean>() {
            public void onSuccessHandler(Boolean bool) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(bool);
                }
            }

            public void onErrorHandlerCode(String str) {
                ToastUtils.showShort("喜欢失败");
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void deleteCollect(ObservableTransformer observableTransformer, final NetModelCallback<Boolean> netModelCallback, DeleteLikeq deleteLikeq) {
        ((Api) getApi(Api.class)).removeLikes(convertBaseReq(deleteLikeq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Boolean>() {
            public void onSuccessHandler(Boolean bool) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(bool);
                }
            }

            public void onErrorHandlerCode(String str) {
                ToastUtils.showShort("取消喜欢失败");
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public Observable<BaseRep<List<McnInfop>>> queryModulePage(BasePageReq<McnInfoq> basePageReq) {
        return ((Api) getApi(Api.class)).queryModulePage(basePageReq);
    }

    public void queryModuleUpInfo(ObservableTransformer observableTransformer, final NetModelCallback<McnInfoDetailInfop> netModelCallback, McnInfoDetailInfoq mcnInfoDetailInfoq) {
        ((Api) getApi(Api.class)).queryModuleUpInfo(convertBaseReq(mcnInfoDetailInfoq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<McnInfoDetailInfop>() {
            public void onSuccessHandler(McnInfoDetailInfop mcnInfoDetailInfop) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(mcnInfoDetailInfop);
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

    public Observable<BaseRep<List<PVideoPage>>> queryModuleVodInfoPage(BasePageReq<McnInfoDetailInfoq> basePageReq) {
        return ((Api) getApi(Api.class)).queryModuleVodInfoPage(basePageReq);
    }
}
