package com.seven.movie.player.mvp.contract;

import android.content.Context;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.PageParamReq;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.user.bean.Feedbackq;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.player.mvp.model.VideoInfo;
import com.seven.movie.player.mvp.model.entity.req.AddrParamReq;
import com.seven.movie.player.mvp.model.entity.req.DownAdressReq;
import com.seven.movie.player.mvp.model.entity.req.HistoryInfoq;
import com.seven.movie.player.mvp.model.entity.req.IsLikeReq;
import com.seven.movie.player.mvp.p099ui.widget.PlayerBottomView;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes3.dex */
public interface HPlayerContract {

    /* loaded from: classes3.dex */
    public interface Model extends IModel {
        Observable<BaseRep> addHistory(HistoryInfoq historyInfoq);

        Observable<BaseRep<PVideoAddr>> getDownloadAddress(int i);

        Observable<BaseRep<List<PVideoAddr>>> getFcDownloadAddress(DownAdressReq downAdressReq);

        Observable<BaseRep<PVideoAddr>> getPlayAddress(AddressInfoq addressInfoq);

        Observable<BaseRep<PVideoAddr>> getPlayAddress(AddrParamReq addrParamReq);

        Observable<BaseRep<PVideoDetail>> getVideoDetail(int i);

        Observable<BaseRep<List<PBootADs>>> queryBootAds(int i);

        Observable<BaseRep<Sharep>> queryShareAddr(String str);

        Observable<BaseRep<List<VideoListBean>>> searchEpisodePage(PageParamReq pageParamReq);

        Observable<BaseRep> submitFeedBack(Feedbackq feedbackq);

        Observable<BaseRep> userIsLikeSet(IsLikeReq isLikeReq);
    }

    /* loaded from: classes.dex */
    public interface View extends IView {
        void closeGame();

        void dismissDialog();

        void doFeedBackSuccess(Object obj);

        void getDetailSuccess(PVideoDetail pVideoDetail);

        void getDownloadFail();

        void getDownloadSuccess(int i, List<PVideoAddr> list);

        void getPlayAddressFail(String str);

        void getPlayAddressSuccess(PVideoAddr pVideoAddr, int i);

        VideoInfo getVideoInfo();

        boolean isClosePlyaer();

        boolean isPlayerActivity();

        void jumpVip();

        void loadWebView(String str, String str2, int i);

        void onFinishPage();

        void onPlayerError(String str);

        Context provideContext();

        void queryLikeBack(int i, boolean z);

        void refreshDownloadStatus(int i);

        void reloadPlayAddressSuccess(PVideoAddr pVideoAddr);

        void resetPlayer();

        void restartPlay(int i);

        void scrollPartPos();

        void setIvDownloadState(PlayerBottomView.DownloadStatus downloadStatus);

        void setPreviewData();

        void setVideoTitle(String str);

        void shareUrl(String str);

        void showCollectCtl(boolean z);

        void showDialog();

        void showGame(List<GameCenterp> list);

        void showGameFail();

        void showPreviewJpg(boolean z);

        void showSmallLoadingView(boolean z);

        void showTVPartList(List<VideoListBean> list);

        void toReadyFreeTryPlay(PVideoDetail pVideoDetail);

        void toReadyPlay(String str, String str2);

        void updateVideoInfo();
    }
}
