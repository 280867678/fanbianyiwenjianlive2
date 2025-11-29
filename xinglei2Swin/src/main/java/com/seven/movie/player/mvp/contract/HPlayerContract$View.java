package com.seven.movie.player.mvp.contract;

import android.content.Context;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import com.seven.movie.player.mvp.model.VideoInfo;
import com.seven.movie.player.mvp.ui.widget.PlayerBottomView.DownloadStatus;
import java.util.List;

public interface HPlayerContract$View extends IView {
    void closeGame();

    void dismissDialog();

    void doFeedBackSuccess(Object obj);

    void getDetailSuccess(PVideoDetail pVideoDetail);

    void getDownloadFail();

    void getDownloadSuccess(int i, List<PVideoAddr> list);

    void getPlayAddressFail(String str);

    void getPlayAddressSuccess(PVideoAddr pVideoAddr, int i);

    VideoInfo getVideoInfo();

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

    void setIvDownloadState(DownloadStatus downloadStatus);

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
