package com.seven.movie.player.mvp.p099ui.widget.player;

import android.view.View;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener;
import java.io.File;
import java.util.List;

/* renamed from: com.seven.movie.player.mvp.ui.widget.player.IPlayerLifeController */
/* loaded from: classes.dex */
public interface IPlayerLifeController {
    void clickVolume();

    void initView();

    void jumpVip(View view);

    void onFullScreen();

    void onMiniSize();

    void onNoNetwork(String str);

    void onNoVip();

    void onNormal();

    void onNormalSize();

    void quiteFullScreen();

    void refreshData(List<ResourceEntity> list, int i);

    void seekBack();

    void seekTo();

    void setAdsUrl(String str);

    void setOtherAdsUrl(String str, long j);

    void setResourceAndPlay(List<ResourceEntity> list, String str);

    void setResourceAndPlay(List<ResourceEntity> list, String str, File file, boolean z);

    void setStatusListener(PlayerStatesListener playerStatesListener);

    void setupView();

    void showResolution();

    void toggleVolume(boolean z);
}
