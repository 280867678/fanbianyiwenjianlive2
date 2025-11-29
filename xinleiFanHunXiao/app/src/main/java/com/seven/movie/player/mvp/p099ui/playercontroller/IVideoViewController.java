package com.seven.movie.player.mvp.p099ui.playercontroller;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.seven.movie.commondata.entity.model.VideoExtraInfo;
import com.seven.movie.commonservice.player.bean.AddressInfoq;

/* renamed from: com.seven.movie.player.mvp.ui.playercontroller.IVideoViewController */
/* loaded from: classes.dex */
public interface IVideoViewController {
    int getCurrentStatusHeight();

    boolean isCanReSize();

    boolean isLockLand();

    boolean isNoVip();

    boolean isVertical();

    boolean lockChangeSize();

    void lockProgressChange(boolean z);

    void noNetWork();

    void onCloseVideo();

    void onFullSize();

    void onMiniSize(AnimEndCallBack animEndCallBack);

    void onNetWork();

    void onNormalSize();

    void onStartPlay(AddressInfoq addressInfoq);

    void onViewDidAppear();

    void onViewDidDisappear();

    void onViewNormal();

    void onViewWillAppear();

    void onViewWillDisappear();

    void onVolumeChange(int i);

    View provideClose();

    View provideContent();

    Fragment provideFragment();

    View provideNoVipClose();

    View providePause();

    int provideStatusHeight(Context context);

    View provideTargetView();

    View provideVipBtn();

    void resetUI();

    void setExtraInfo(VideoExtraInfo videoExtraInfo);

    void setLockLand(boolean z);

    void setStatusAlpha(int i);

    void showStatusView(int i);

    void updateLayoutSize(float f);

    void updateLayoutSize(float f, float f2);
}
