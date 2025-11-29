package com.seven.movie.player.mvp.p099ui.widget.listener;

import com.seven.movie.commonres.helper.CommonInterface;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;

/* renamed from: com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesListener */
/* loaded from: classes.dex */
public interface PlayerStatesListener {
    void autoComplete();

    void buyVideo(int i);

    boolean checkPlayerStateCanPlay();

    String fetchVideoInfo();

    void freeWatchVideo(String str);

    PlayLog getMyPlayLog();

    PVideoDetail getVideoMyDetail();

    boolean isCanPlay();

    void onAdsCLick();

    void onBackClick(boolean z, boolean z2);

    void onBuffingUpdate(int i);

    boolean onCheckClarity(ResourceEntity resourceEntity);

    boolean onCheckDoubleSpeed();

    void onCollectClick();

    void onEpisodeClick(VideoListBean videoListBean, int i);

    void onErrorClick();

    void onOtherAdsCLick();

    void onPrepared(int i);

    void onReadyPlayClick();

    void onRefresh();

    void onShareClick();

    void onTabClick(int i, CommonInterface.TabClickCallBack tabClickCallBack);

    void onThrowingOnClick();

    void onTryPlay();

    void onTvNext();

    String provideResource(int i);

    void setStatus(int i);
}
