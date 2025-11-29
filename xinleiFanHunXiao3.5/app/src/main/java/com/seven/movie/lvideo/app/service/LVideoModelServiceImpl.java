package com.seven.movie.lvideo.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.ToastUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.utils.data.UploadInfoUtils;
import com.seven.movie.commonres.utils.data.UploadTokenInfoUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.content.bean.PUpVideoPage;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.lvideo.bean.CommentRequestBean;
import com.seven.movie.commonservice.lvideo.bean.CommentSubmitResponse;
import com.seven.movie.commonservice.lvideo.bean.LevelDataBean;
import com.seven.movie.commonservice.lvideo.bean.LongVideoReview;
import com.seven.movie.commonservice.lvideo.bean.PhotoAlbumBean;
import com.seven.movie.commonservice.lvideo.bean.PhotoAlbumq;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.commonservice.lvideo.bean.TitleCheckBean;
import com.seven.movie.commonservice.lvideo.bean.TopVideoBean;
import com.seven.movie.commonservice.lvideo.bean.UpLevelLimit;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.commonservice.lvideo.bean.UploadAppServiceRequest;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;
import com.seven.movie.commonservice.lvideo.bean.UploadTokenConfigResponse;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.lvideo.mvp.mgr.LVideoPlayerManager;
import com.seven.movie.lvideo.mvp.model.api.Api;
import com.seven.movie.lvideo.mvp.model.entity.QReviewVideo;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

@Route(name = "用户短视频数据接口", path = RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE)
/* loaded from: classes14.dex */
public class LVideoModelServiceImpl extends HModelService implements LVideoModelService {
    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void upUserStat(ObservableTransformer observableTransformer, final NetModelCallback<UpUserStat> netModelCallback) {
        ((Api) getApi(Api.class)).upUserStat(convertBaseReq(Integer.valueOf(SessionManager.getDefault().getSessionUser().getUserId()))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<UpUserStat>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.1
            public void onSuccessHandler(UpUserStat upUserStat) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(upUserStat);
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

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void submitComment(CommentRequestBean commentRequestBean, ObservableTransformer observableTransformer, final NetModelCallback<CommentSubmitResponse> netModelCallback) {
        ((Api) getApi(Api.class)).submitComment(convertBaseReq(commentRequestBean)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<CommentSubmitResponse>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.2
            public void onSuccessHandler(CommentSubmitResponse commentSubmitResponse) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(commentSubmitResponse);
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

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void getPlayAddr(ObservableTransformer observableTransformer, AddressInfoq addressInfoq, final NetModelCallback<LVideoAddr> netModelCallback) {
        ((Api) getApi(Api.class)).getPlayAddr(convertBaseReq(addressInfoq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LVideoAddr>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.3
            public void onSuccessHandler(LVideoAddr lVideoAddr) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(lVideoAddr);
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

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void getBootadsVideoAddr(ObservableTransformer observableTransformer, int i, final NetModelCallback<String> netModelCallback) {
        ((Api) getApi(Api.class)).getBootadsVideoAddr(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.4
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

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void likeVideo(ObservableTransformer observableTransformer, int i, boolean z, NetModelCallback<String> netModelCallback) {
        if (z) {
            likeVideo(observableTransformer, i, netModelCallback);
        } else {
            unlikeVideo(observableTransformer, i, netModelCallback);
        }
    }

    private void likeVideo(ObservableTransformer observableTransformer, int i, final NetModelCallback<String> netModelCallback) {
        ((Api) getApi(Api.class)).likeVideo(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.5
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

    private void unlikeVideo(ObservableTransformer observableTransformer, int i, final NetModelCallback<String> netModelCallback) {
        ((Api) getApi(Api.class)).unLikeVideo(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.6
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

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void subscribeUpUser(ObservableTransformer observableTransformer, final ShortAuthorRep shortAuthorRep, final NetModelCallback<ShortAuthorRep> netModelCallback) {
        if (shortAuthorRep.isNotice()) {
            ((Api) getApi(Api.class)).unsubscribeUpUser(convertBaseReq(Integer.valueOf(shortAuthorRep.getUpUid()))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.7
                public void onSuccessHandler(String str) throws Exception {
                    if (shortAuthorRep.getRelation() == 3) {
                        shortAuthorRep.setRelation(2);
                    } else {
                        shortAuthorRep.setRelation(0);
                    }
                    EventBus.getDefault().post(shortAuthorRep, EventBusHub.SVIDEO.ATTENTION_CHANGE);
                    NetModelCallback netModelCallback2 = netModelCallback;
                    if (netModelCallback2 != null) {
                        netModelCallback2.onSuccess(shortAuthorRep);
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
        } else {
            ((Api) getApi(Api.class)).subscribeUpUser(convertBaseReq(Integer.valueOf(shortAuthorRep.getUpUid()))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.8
                public void onSuccessHandler(String str) throws Exception {
                    if (shortAuthorRep.getRelation() == 2) {
                        shortAuthorRep.setRelation(3);
                    } else {
                        shortAuthorRep.setRelation(1);
                    }
                    EventBus.getDefault().post(shortAuthorRep, EventBusHub.SVIDEO.ATTENTION_CHANGE);
                    NetModelCallback netModelCallback2 = netModelCallback;
                    if (netModelCallback2 != null) {
                        netModelCallback2.onSuccess(shortAuthorRep);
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

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void queryShareUrl(ObservableTransformer observableTransformer, String str, final NetModelCallback<Sharep> netModelCallback) {
        ((com.seven.movie.common.mvp.model.api.Api) getApi(com.seven.movie.common.mvp.model.api.Api.class)).queryShareAddr(convertBaseReq(str)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Sharep>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.9
            public void onSuccessHandler(Sharep sharep) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(sharep);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str2) {
                super.onErrorHandlerCode(str2);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str2);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void getUploadToken(ObservableTransformer observableTransformer, final NetModelCallback<UploadTokenConfigResponse> netModelCallback) {
        ((Api) getApi(Api.class)).getUploadToken(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<UploadTokenConfigResponse>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.10
            public void onSuccessHandler(UploadTokenConfigResponse uploadTokenConfigResponse) throws Exception {
                UploadTokenInfoUtils.saveUploadConfig(uploadTokenConfigResponse);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(uploadTokenConfigResponse);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void getUploadConfig(ObservableTransformer observableTransformer, final NetModelCallback<UploadInfoConfig> netModelCallback) {
        ((Api) getApi(Api.class)).getUploadConfig(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<UploadInfoConfig>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.11
            public void onSuccessHandler(UploadInfoConfig uploadInfoConfig) throws Exception {
                UploadInfoUtils.saveUploadInfoConfig(uploadInfoConfig);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(uploadInfoConfig);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void uploadVideo(ObservableTransformer observableTransformer, final NetModelCallback netModelCallback, UploadAppServiceRequest uploadAppServiceRequest) {
        ((Api) getApi(Api.class)).uploadVideo(convertBaseReq(uploadAppServiceRequest)).compose(observableTransformer).subscribe(new ResultHandleSubscriber() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.12
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(obj);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void queryDownAddr(ObservableTransformer observableTransformer, int i, final NetModelCallback<LVideoAddr> netModelCallback) {
        ((Api) getApi(Api.class)).downloadAddr(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LVideoAddr>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.13
            public void onSuccessHandler(LVideoAddr lVideoAddr) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(lVideoAddr);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
                NetModelCallback netModelCallback3 = netModelCallback;
                if (netModelCallback3 != null) {
                    netModelCallback3.onFail(str, this.mBaseResponse.getDescription());
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void videoTitleCheck(ObservableTransformer observableTransformer, TitleCheckBean titleCheckBean, final NetModelCallback netModelCallback) {
        ((Api) getApi(Api.class)).videoTitleCheck(convertBaseReq(titleCheckBean)).compose(observableTransformer).subscribe(new ResultHandleSubscriber() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.14
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(obj);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void buyVideo(ObservableTransformer observableTransformer, AddressInfoq addressInfoq, final NetModelCallback netModelCallback) {
        ((Api) getApi(Api.class)).buyShortVideo(convertBaseReq(addressInfoq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.15
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(obj);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void buyLongVideo(ObservableTransformer observableTransformer, AddressInfoq addressInfoq, final NetModelCallback netModelCallback) {
        ((Api) getApi(Api.class)).buyVideo(convertBaseReq(addressInfoq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<PVideoAddr>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.16
            public void onSuccessHandler(PVideoAddr pVideoAddr) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(pVideoAddr);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void queryPhotoAlbum(ObservableTransformer observableTransformer, PhotoAlbumq photoAlbumq, final NetModelCallback<PhotoAlbumBean> netModelCallback) {
        ((Api) getApi(Api.class)).queryPhotoAlbum(convertBaseReq(photoAlbumq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<PhotoAlbumBean>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.17
            public void onSuccessHandler(PhotoAlbumBean photoAlbumBean) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(photoAlbumBean);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void upLevelCenter(ObservableTransformer observableTransformer, final NetModelCallback<LevelDataBean> netModelCallback) {
        ((Api) getApi(Api.class)).upLevelCenter(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LevelDataBean>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.18
            public void onSuccessHandler(LevelDataBean levelDataBean) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(levelDataBean);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void creatorApplication(ObservableTransformer observableTransformer, final NetModelCallback<LevelDataBean> netModelCallback) {
        ((Api) getApi(Api.class)).creatorApplication(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LevelDataBean>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.19
            public void onSuccessHandler(LevelDataBean levelDataBean) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(levelDataBean);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void getSearchTypeInfo(ObservableTransformer observableTransformer, final NetModelCallback<List<SearchTypep>> netModelCallback, int i) {
        ((Api) getApi(Api.class)).getSearchTypeInfo(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<SearchTypep>>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.20
            public void onSuccessHandler(List<SearchTypep> list) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void userReleaseWorks(ObservableTransformer observableTransformer, final NetModelCallback<List<PVideoPage>> netModelCallback, BasePageReq basePageReq) {
        ((Api) getApi(Api.class)).userReleaseWorks(basePageReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<PVideoPage>>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.21
            public void onSuccessHandler(List<PVideoPage> list) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public Observable<BaseRep<List<PUpVideoPage>>> userReleaseWorks(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).userReleaseWorks(basePageReq);
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void subscribeUpUser(ObservableTransformer observableTransformer, final NetModelCallback<String> netModelCallback, int i) {
        ((Api) getApi(Api.class)).subscribeUpUser(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.22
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

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void queryWorksVideoInfo(ObservableTransformer observableTransformer, final NetModelCallback<LVideoPage> netModelCallback, int i) {
        ((Api) getApi(Api.class)).queryWorksVideoInfo(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LVideoPage>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.23
            public void onSuccessHandler(LVideoPage lVideoPage) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(lVideoPage);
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

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void queryNewWorksVideoInfo(ObservableTransformer observableTransformer, final NetModelCallback<LVideoPage> netModelCallback, int i) {
        ((Api) getApi(Api.class)).queryWorksVideoInfo(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LVideoPage>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.24
            public void onSuccessHandler(LVideoPage lVideoPage) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(lVideoPage);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public Observable<BaseRep<List<LVideoPage>>> searchShortVodOptScoll(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).searchShortVodOptScoll(basePageReq);
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void clearSVideoData() {
        LVideoPlayerManager.getInstance().clearVideoAdr();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void validateUpLevelUpload(ObservableTransformer observableTransformer, final NetModelCallback<Integer> netModelCallback, int i) {
        ((Api) getApi(Api.class)).validateUpLevelUpload(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.25
            public void onSuccessHandler(Integer num) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(num);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void setShortTop(ObservableTransformer observableTransformer, final NetModelCallback<Boolean> netModelCallback, TopVideoBean topVideoBean) {
        ((Api) getApi(Api.class)).setShortTop(convertBaseReq(topVideoBean)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Boolean>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.26
            public void onSuccessHandler(Boolean bool) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(bool);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void setLongTop(ObservableTransformer observableTransformer, final NetModelCallback<Boolean> netModelCallback, TopVideoBean topVideoBean) {
        ((Api) getApi(Api.class)).setLongTop(convertBaseReq(topVideoBean)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Boolean>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.27
            public void onSuccessHandler(Boolean bool) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(bool);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.LVideoModelService
    public void queryUpLevelLimit(ObservableTransformer observableTransformer, final NetModelCallback<UpLevelLimit> netModelCallback) {
        ((Api) getApi(Api.class)).queryUpLevelLimit(convertBaseReq("")).compose(observableTransformer).subscribe(new ResultHandleSubscriber<UpLevelLimit>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.28
            public void onSuccessHandler(UpLevelLimit upLevelLimit) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(upLevelLimit);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    public void getReviewVideo(ObservableTransformer observableTransformer, final NetModelCallback<LVideoPage> netModelCallback) {
        ((Api) getApi(Api.class)).getReviewVideo(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LVideoPage>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.29
            public void onSuccessHandler(LVideoPage lVideoPage) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(lVideoPage);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
                if (ResultCode.VOD_SHORT_REVIEW_TIMEOUT.equals(str)) {
                    String str2 = "审核间隔至少需" + this.mBaseResponse.getDescription() + "秒,错误码：" + str;
                    NetModelCallback netModelCallback3 = netModelCallback;
                    if (netModelCallback3 != null) {
                        netModelCallback3.onFail(str2);
                        ToastUtils.showShort(str2);
                        return;
                    }
                    return;
                }
                super.onErrorHandlerCode(str);
            }
        });
    }

    public void reviewVideo(ObservableTransformer observableTransformer, QReviewVideo qReviewVideo, final NetModelCallback<Boolean> netModelCallback) {
        ((Api) getApi(Api.class)).reviewVideo(convertBaseReq(qReviewVideo)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Boolean>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.30
            public void onSuccessHandler(Boolean bool) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(bool);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    public void getReviewLongVideo(ObservableTransformer observableTransformer, final NetModelCallback<LongVideoReview> netModelCallback) {
        ((Api) getApi(Api.class)).getReviewLongVideo(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LongVideoReview>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.31
            public void onSuccessHandler(LongVideoReview longVideoReview) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(longVideoReview);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
                if (ResultCode.VOD_LONG_REVIEW_TIMEOUT.equals(str)) {
                    String str2 = "审核间隔至少需" + this.mBaseResponse.getDescription() + "秒,错误码：" + str;
                    NetModelCallback netModelCallback3 = netModelCallback;
                    if (netModelCallback3 != null) {
                        netModelCallback3.onFail(str2);
                        ToastUtils.showShort(str2);
                        return;
                    }
                    return;
                }
                super.onErrorHandlerCode(str);
            }
        });
    }

    public void reviewLongVideo(ObservableTransformer observableTransformer, QReviewVideo qReviewVideo, final NetModelCallback<Boolean> netModelCallback) {
        ((Api) getApi(Api.class)).reviewLongVideo(convertBaseReq(qReviewVideo)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Boolean>() { // from class: com.seven.movie.lvideo.app.service.LVideoModelServiceImpl.32
            public void onSuccessHandler(Boolean bool) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(bool);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }
}
