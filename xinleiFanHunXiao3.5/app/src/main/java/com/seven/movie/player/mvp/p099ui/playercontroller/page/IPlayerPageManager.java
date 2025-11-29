package com.seven.movie.player.mvp.p099ui.playercontroller.page;

import android.view.View;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commondata.entity.model.VideoExtraInfo;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.player.mvp.p099ui.playercontroller.AnimEndCallBack;
import com.seven.movie.player.mvp.p099ui.playercontroller.IPlayerSizeAnimation;
import com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController;
import com.seven.movie.player.mvp.p099ui.widget.player.DispatchLinearLayout;

/* renamed from: com.seven.movie.player.mvp.ui.playercontroller.page.IPlayerPageManager */
/* loaded from: classes3.dex */
public interface IPlayerPageManager {
    void add(PagerData pagerData);

    boolean back();

    void changeUrl(AddressInfoq addressInfoq);

    void closePage();

    void closeVideo();

    void doMiniSize();

    void doMiniSize(AnimEndCallBack animEndCallBack);

    void fromMiniToNormal(AddressInfoq addressInfoq);

    void fullToNormal();

    int getPlayerStatus();

    IPlayerPageManager init(IPlayerSizeAnimation iPlayerSizeAnimation, IVideoViewController iVideoViewController, DispatchLinearLayout dispatchLinearLayout, View view);

    void initEntryPlay(AddressInfoq addressInfoq);

    boolean isCanReSize();

    boolean isLockLand();

    boolean isStartAnim();

    boolean isTouch();

    boolean isVertical();

    void landscapeModel();

    void onBackPressed();

    void portraitModel();

    void setExtraInfo(VideoExtraInfo videoExtraInfo);

    IPlayerPageManager setFragmentProvider(FragmentProvider fragmentProvider);

    IPlayerPageManager setPlayerStatus(int i);

    void showAsActivity(PagerData pagerData);
}
