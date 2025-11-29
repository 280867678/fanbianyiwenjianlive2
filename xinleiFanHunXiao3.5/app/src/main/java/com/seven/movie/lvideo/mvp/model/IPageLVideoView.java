package com.seven.movie.lvideo.mvp.model;

import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;

/* loaded from: classes14.dex */
public interface IPageLVideoView extends IPageView {
    int getPlayPos();

    void onPageResume();

    void playUrl(String str, int i);

    void selectPos(int i);

    void showCurrentPosition();

    void showLikeAction();

    void showNoticeAction();

    void showVideoPlay(LVideoAddr lVideoAddr);

    void updateCommentCount(int i);

    void updateLikeState(boolean z, int i);

    void updateNoticeState(ShortAuthorRep shortAuthorRep);

    void updateShareCount(int i);
}
