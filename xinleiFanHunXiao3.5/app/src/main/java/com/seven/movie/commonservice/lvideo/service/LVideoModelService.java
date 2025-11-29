package com.seven.movie.commonservice.lvideo.service;

import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.content.bean.PUpVideoPage;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.lvideo.bean.CommentRequestBean;
import com.seven.movie.commonservice.lvideo.bean.CommentSubmitResponse;
import com.seven.movie.commonservice.lvideo.bean.LevelDataBean;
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
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;

/* loaded from: classes10.dex */
public interface LVideoModelService extends ModelService {
    void buyLongVideo(ObservableTransformer observableTransformer, AddressInfoq addressInfoq, NetModelCallback netModelCallback);

    void buyVideo(ObservableTransformer observableTransformer, AddressInfoq addressInfoq, NetModelCallback<Boolean> netModelCallback);

    void clearSVideoData();

    void creatorApplication(ObservableTransformer observableTransformer, NetModelCallback<LevelDataBean> netModelCallback);

    void getBootadsVideoAddr(ObservableTransformer observableTransformer, int i, NetModelCallback<String> netModelCallback);

    void getPlayAddr(ObservableTransformer observableTransformer, AddressInfoq addressInfoq, NetModelCallback<LVideoAddr> netModelCallback);

    void getSearchTypeInfo(ObservableTransformer observableTransformer, NetModelCallback<List<SearchTypep>> netModelCallback, int i);

    void getUploadConfig(ObservableTransformer observableTransformer, NetModelCallback<UploadInfoConfig> netModelCallback);

    void getUploadToken(ObservableTransformer observableTransformer, NetModelCallback<UploadTokenConfigResponse> netModelCallback);

    void likeVideo(ObservableTransformer observableTransformer, int i, boolean z, NetModelCallback<String> netModelCallback);

    void queryDownAddr(ObservableTransformer observableTransformer, int i, NetModelCallback<LVideoAddr> netModelCallback);

    void queryNewWorksVideoInfo(ObservableTransformer observableTransformer, NetModelCallback<LVideoPage> netModelCallback, int i);

    void queryPhotoAlbum(ObservableTransformer observableTransformer, PhotoAlbumq photoAlbumq, NetModelCallback<PhotoAlbumBean> netModelCallback);

    void queryShareUrl(ObservableTransformer observableTransformer, String str, NetModelCallback<Sharep> netModelCallback);

    void queryUpLevelLimit(ObservableTransformer observableTransformer, NetModelCallback<UpLevelLimit> netModelCallback);

    void queryWorksVideoInfo(ObservableTransformer observableTransformer, NetModelCallback<LVideoPage> netModelCallback, int i);

    Observable<BaseRep<List<LVideoPage>>> searchShortVodOptScoll(BasePageReq basePageReq);

    void setLongTop(ObservableTransformer observableTransformer, NetModelCallback<Boolean> netModelCallback, TopVideoBean topVideoBean);

    void setShortTop(ObservableTransformer observableTransformer, NetModelCallback<Boolean> netModelCallback, TopVideoBean topVideoBean);

    void submitComment(CommentRequestBean commentRequestBean, ObservableTransformer observableTransformer, NetModelCallback<CommentSubmitResponse> netModelCallback);

    void subscribeUpUser(ObservableTransformer observableTransformer, NetModelCallback<String> netModelCallback, int i);

    void subscribeUpUser(ObservableTransformer observableTransformer, ShortAuthorRep shortAuthorRep, NetModelCallback<ShortAuthorRep> netModelCallback);

    void upLevelCenter(ObservableTransformer observableTransformer, NetModelCallback<LevelDataBean> netModelCallback);

    void upUserStat(ObservableTransformer observableTransformer, NetModelCallback<UpUserStat> netModelCallback);

    void uploadVideo(ObservableTransformer observableTransformer, NetModelCallback netModelCallback, UploadAppServiceRequest uploadAppServiceRequest);

    Observable<BaseRep<List<PUpVideoPage>>> userReleaseWorks(BasePageReq basePageReq);

    void userReleaseWorks(ObservableTransformer observableTransformer, NetModelCallback<List<PVideoPage>> netModelCallback, BasePageReq basePageReq);

    void validateUpLevelUpload(ObservableTransformer observableTransformer, NetModelCallback<Integer> netModelCallback, int i);

    void videoTitleCheck(ObservableTransformer observableTransformer, TitleCheckBean titleCheckBean, NetModelCallback netModelCallback);
}
