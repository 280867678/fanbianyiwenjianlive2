package com.seven.movie.lvideo.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.ToastUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.utils.data.UploadInfoUtils;
import com.seven.movie.commonres.utils.data.UploadTokenInfoUtils;
import com.seven.movie.commonsdk.core.EventBusHub.SVIDEO;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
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

@Route(name = "用户短视频数据接口", path = "/lvideo/service/LVideoModelServiceImpl")
public class LVideoModelServiceImpl extends HModelService implements LVideoModelService {
    public void upUserStat(ObservableTransformer observableTransformer, final NetModelCallback<UpUserStat> netModelCallback) {
        ((Api) getApi(Api.class)).upUserStat(convertBaseReq(Integer.valueOf(SessionManager.getDefault().getSessionUser().getUserId()))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<UpUserStat>() {
            public void onSuccessHandler(UpUserStat upUserStat) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(upUserStat);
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

    public void submitComment(CommentRequestBean commentRequestBean, ObservableTransformer observableTransformer, final NetModelCallback<CommentSubmitResponse> netModelCallback) {
        ((Api) getApi(Api.class)).submitComment(convertBaseReq(commentRequestBean)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<CommentSubmitResponse>() {
            public void onSuccessHandler(CommentSubmitResponse commentSubmitResponse) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(commentSubmitResponse);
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

    public void getPlayAddr(ObservableTransformer observableTransformer, AddressInfoq addressInfoq, final NetModelCallback<LVideoAddr> netModelCallback) {
        ((Api) getApi(Api.class)).getPlayAddr(convertBaseReq(addressInfoq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LVideoAddr>() {
            public void onSuccessHandler(LVideoAddr lVideoAddr) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(lVideoAddr);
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

    public void likeVideo(ObservableTransformer observableTransformer, int i, boolean z, NetModelCallback<String> netModelCallback) {
        if (z) {
            likeVideo(observableTransformer, i, netModelCallback);
        } else {
            unlikeVideo(observableTransformer, i, netModelCallback);
        }
    }

    private void likeVideo(ObservableTransformer observableTransformer, int i, final NetModelCallback<String> netModelCallback) {
        ((Api) getApi(Api.class)).likeVideo(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() {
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

    private void unlikeVideo(ObservableTransformer observableTransformer, int i, final NetModelCallback<String> netModelCallback) {
        ((Api) getApi(Api.class)).unLikeVideo(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() {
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

    public void subscribeUpUser(ObservableTransformer observableTransformer, final ShortAuthorRep shortAuthorRep, final NetModelCallback<ShortAuthorRep> netModelCallback) {
        Class cls = Api.class;
        if (shortAuthorRep.isNotice()) {
            ((Api) getApi(cls)).unsubscribeUpUser(convertBaseReq(Integer.valueOf(shortAuthorRep.getUpUid()))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() {
                public void onSuccessHandler(String str) throws Exception {
                    if (shortAuthorRep.getRelation() == 3) {
                        shortAuthorRep.setRelation(2);
                    } else {
                        shortAuthorRep.setRelation(0);
                    }
                    EventBus.getDefault().post(shortAuthorRep, SVIDEO.ATTENTION_CHANGE);
                    str = netModelCallback;
                    if (str != null) {
                        str.onSuccess(shortAuthorRep);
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
        } else {
            ((Api) getApi(cls)).subscribeUpUser(convertBaseReq(Integer.valueOf(shortAuthorRep.getUpUid()))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() {
                public void onSuccessHandler(String str) throws Exception {
                    if (shortAuthorRep.getRelation() == 2) {
                        shortAuthorRep.setRelation(3);
                    } else {
                        shortAuthorRep.setRelation(1);
                    }
                    EventBus.getDefault().post(shortAuthorRep, SVIDEO.ATTENTION_CHANGE);
                    str = netModelCallback;
                    if (str != null) {
                        str.onSuccess(shortAuthorRep);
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

    public void queryShareUrl(ObservableTransformer observableTransformer, String str, final NetModelCallback<Sharep> netModelCallback) {
        ((com.seven.movie.common.mvp.model.api.Api) getApi(com.seven.movie.common.mvp.model.api.Api.class)).queryShareAddr(convertBaseReq(str)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Sharep>() {
            public void onSuccessHandler(Sharep sharep) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(sharep);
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

    public void getUploadToken(ObservableTransformer observableTransformer, final NetModelCallback<UploadTokenConfigResponse> netModelCallback) {
        ((Api) getApi(Api.class)).getUploadToken(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<UploadTokenConfigResponse>() {
            public void onSuccessHandler(UploadTokenConfigResponse uploadTokenConfigResponse) throws Exception {
                UploadTokenInfoUtils.saveUploadConfig(uploadTokenConfigResponse);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(uploadTokenConfigResponse);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void getUploadConfig(ObservableTransformer observableTransformer, final NetModelCallback<UploadInfoConfig> netModelCallback) {
        ((Api) getApi(Api.class)).getUploadConfig(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<UploadInfoConfig>() {
            public void onSuccessHandler(UploadInfoConfig uploadInfoConfig) throws Exception {
                UploadInfoUtils.saveUploadInfoConfig(uploadInfoConfig);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(uploadInfoConfig);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void uploadVideo(ObservableTransformer observableTransformer, final NetModelCallback netModelCallback, UploadAppServiceRequest uploadAppServiceRequest) {
        ((Api) getApi(Api.class)).uploadVideo(convertBaseReq(uploadAppServiceRequest)).compose(observableTransformer).subscribe(new ResultHandleSubscriber() {
            public void onSuccessHandler(Object obj) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(obj);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void queryDownAddr(ObservableTransformer observableTransformer, int i, final NetModelCallback<LVideoAddr> netModelCallback) {
        ((Api) getApi(Api.class)).downloadAddr(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LVideoAddr>() {
            public void onErrorHandlerMsg(@NotNull String str) {
            }

            public void onSuccessHandler(LVideoAddr lVideoAddr) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(lVideoAddr);
                }
            }

            public void onErrorHandlerCode(String str) {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void videoTitleCheck(ObservableTransformer observableTransformer, TitleCheckBean titleCheckBean, final NetModelCallback netModelCallback) {
        ((Api) getApi(Api.class)).videoTitleCheck(convertBaseReq(titleCheckBean)).compose(observableTransformer).subscribe(new ResultHandleSubscriber() {
            public void onSuccessHandler(Object obj) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(obj);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void buyVideo(ObservableTransformer observableTransformer, AddressInfoq addressInfoq, final NetModelCallback netModelCallback) {
        ((Api) getApi(Api.class)).buyShortVideo(convertBaseReq(addressInfoq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber() {
            public void onSuccessHandler(Object obj) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(obj);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void buyLongVideo(ObservableTransformer observableTransformer, AddressInfoq addressInfoq, final NetModelCallback netModelCallback) {
        ((Api) getApi(Api.class)).buyVideo(convertBaseReq(addressInfoq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<PVideoAddr>() {
            public void onSuccessHandler(PVideoAddr pVideoAddr) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(pVideoAddr);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void queryPhotoAlbum(ObservableTransformer observableTransformer, PhotoAlbumq photoAlbumq, final NetModelCallback<PhotoAlbumBean> netModelCallback) {
        ((Api) getApi(Api.class)).queryPhotoAlbum(convertBaseReq(photoAlbumq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<PhotoAlbumBean>() {
            public void onSuccessHandler(PhotoAlbumBean photoAlbumBean) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(photoAlbumBean);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void upLevelCenter(ObservableTransformer observableTransformer, final NetModelCallback<LevelDataBean> netModelCallback) {
        ((Api) getApi(Api.class)).upLevelCenter(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LevelDataBean>() {
            public void onSuccessHandler(LevelDataBean levelDataBean) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(levelDataBean);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void creatorApplication(ObservableTransformer observableTransformer, final NetModelCallback<LevelDataBean> netModelCallback) {
        ((Api) getApi(Api.class)).creatorApplication(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LevelDataBean>() {
            public void onSuccessHandler(LevelDataBean levelDataBean) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(levelDataBean);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void getSearchTypeInfo(ObservableTransformer observableTransformer, final NetModelCallback<List<SearchTypep>> netModelCallback, int i) {
        ((Api) getApi(Api.class)).getSearchTypeInfo(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<SearchTypep>>() {
            public void onSuccessHandler(List<SearchTypep> list) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(list);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void userReleaseWorks(ObservableTransformer observableTransformer, final NetModelCallback<List<PVideoPage>> netModelCallback, BasePageReq basePageReq) {
        ((Api) getApi(Api.class)).userReleaseWorks(basePageReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<PVideoPage>>() {
            public void onSuccessHandler(List<PVideoPage> list) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(list);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public Observable<BaseRep<List<PUpVideoPage>>> userReleaseWorks(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).userReleaseWorks(basePageReq);
    }

    public void subscribeUpUser(ObservableTransformer observableTransformer, final NetModelCallback<String> netModelCallback, int i) {
        ((Api) getApi(Api.class)).subscribeUpUser(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() {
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

    public void queryWorksVideoInfo(ObservableTransformer observableTransformer, final NetModelCallback<LVideoPage> netModelCallback, int i) {
        ((Api) getApi(Api.class)).queryWorksVideoInfo(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LVideoPage>() {
            public void onSuccessHandler(LVideoPage lVideoPage) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(lVideoPage);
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

    public void queryNewWorksVideoInfo(ObservableTransformer observableTransformer, final NetModelCallback<LVideoPage> netModelCallback, int i) {
        ((Api) getApi(Api.class)).queryWorksVideoInfo(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LVideoPage>() {
            public void onSuccessHandler(LVideoPage lVideoPage) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(lVideoPage);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public Observable<BaseRep<List<LVideoPage>>> searchShortVodOptScoll(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).searchShortVodOptScoll(basePageReq);
    }

    public void clearSVideoData() {
        LVideoPlayerManager.getInstance().clearVideoAdr();
    }

    public void validateUpLevelUpload(ObservableTransformer observableTransformer, final NetModelCallback<Integer> netModelCallback, int i) {
        ((Api) getApi(Api.class)).validateUpLevelUpload(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Integer>() {
            public void onSuccessHandler(Integer num) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(num);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void setShortTop(ObservableTransformer observableTransformer, final NetModelCallback<Boolean> netModelCallback, TopVideoBean topVideoBean) {
        ((Api) getApi(Api.class)).setShortTop(convertBaseReq(topVideoBean)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Boolean>() {
            public void onSuccessHandler(Boolean bool) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(bool);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void setLongTop(ObservableTransformer observableTransformer, final NetModelCallback<Boolean> netModelCallback, TopVideoBean topVideoBean) {
        ((Api) getApi(Api.class)).setLongTop(convertBaseReq(topVideoBean)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Boolean>() {
            public void onSuccessHandler(Boolean bool) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(bool);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void queryUpLevelLimit(ObservableTransformer observableTransformer, final NetModelCallback<UpLevelLimit> netModelCallback) {
        ((Api) getApi(Api.class)).queryUpLevelLimit(convertBaseReq("")).compose(observableTransformer).subscribe(new ResultHandleSubscriber<UpLevelLimit>() {
            public void onSuccessHandler(UpLevelLimit upLevelLimit) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(upLevelLimit);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void getReviewVideo(ObservableTransformer observableTransformer, final NetModelCallback<LVideoPage> netModelCallback) {
        ((Api) getApi(Api.class)).getReviewVideo(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LVideoPage>() {
            public void onSuccessHandler(LVideoPage lVideoPage) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(lVideoPage);
                }
            }

            public void onErrorHandlerCode(String str) {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
                if (ResultCode.VOD_SHORT_REVIEW_TIMEOUT.equals(str)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("审核间隔至少需");
                    stringBuilder.append(this.mBaseResponse.getDescription());
                    stringBuilder.append("秒,错误码：");
                    stringBuilder.append(str);
                    str = stringBuilder.toString();
                    netModelCallback = netModelCallback;
                    if (netModelCallback != null) {
                        netModelCallback.onFail(str);
                        ToastUtils.showShort(str);
                    }
                    return;
                }
                super.onErrorHandlerCode(str);
            }
        });
    }

    public void reviewVideo(ObservableTransformer observableTransformer, QReviewVideo qReviewVideo, final NetModelCallback<Boolean> netModelCallback) {
        ((Api) getApi(Api.class)).reviewVideo(convertBaseReq(qReviewVideo)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Boolean>() {
            public void onSuccessHandler(Boolean bool) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(bool);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void getReviewLongVideo(ObservableTransformer observableTransformer, final NetModelCallback<LongVideoReview> netModelCallback) {
        ((Api) getApi(Api.class)).getReviewLongVideo(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LongVideoReview>() {
            public void onSuccessHandler(LongVideoReview longVideoReview) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(longVideoReview);
                }
            }

            public void onErrorHandlerCode(String str) {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
                if (ResultCode.VOD_LONG_REVIEW_TIMEOUT.equals(str)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("审核间隔至少需");
                    stringBuilder.append(this.mBaseResponse.getDescription());
                    stringBuilder.append("秒,错误码：");
                    stringBuilder.append(str);
                    str = stringBuilder.toString();
                    netModelCallback = netModelCallback;
                    if (netModelCallback != null) {
                        netModelCallback.onFail(str);
                        ToastUtils.showShort(str);
                    }
                    return;
                }
                super.onErrorHandlerCode(str);
            }
        });
    }

    public void reviewLongVideo(ObservableTransformer observableTransformer, QReviewVideo qReviewVideo, final NetModelCallback<Boolean> netModelCallback) {
        ((Api) getApi(Api.class)).reviewLongVideo(convertBaseReq(qReviewVideo)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Boolean>() {
            public void onSuccessHandler(Boolean bool) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(bool);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }
}
