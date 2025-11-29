package com.gen.p172mh.webapp_extensions.views.player;

import android.view.View;
import com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g;
import com.gen.p172mh.webapp_extensions.views.player.custom.C5665k;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import java.io.File;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.views.player.b */
/* loaded from: classes4.dex */
public interface AbstractC5615b {
    /* renamed from: a */
    void mo51785a();

    /* renamed from: a */
    void mo51782a(float f, float f2, String str);

    /* renamed from: a */
    void mo51779a(int i);

    /* renamed from: b */
    StandardGSYVideoPlayer mo51765b();

    /* renamed from: c */
    void mo51759c();

    void changeTextureViewShowType();

    /* renamed from: d */
    void mo51755d();

    /* renamed from: e */
    void mo51751e();

    int getCurPosition();

    int getCurrentPositionWhenPlaying();

    int getDuration();

    View getFullscreenButton();

    boolean getVerticalScreen();

    float getVolume();

    void hideAllWidget();

    boolean isIfCurrentIsFullscreen();

    boolean isPlaying();

    void onClickUiToggle();

    void onVideoPause();

    void onVideoReset();

    void onVideoResume();

    void release();

    void seekTo(long j);

    void setAdsUrl(String str);

    void setCollection(boolean z);

    void setControl(boolean z);

    void setCover(String str);

    void setHeaderVodUrl(String str);

    void setIfCurrentIsFullscreen(boolean z);

    void setLogo(String str);

    void setLoopPlay(boolean z);

    void setOtherAdsUrl(String str, long j);

    void setPlayerControllerCallBack(AbstractC5616c cVar);

    void setPreViewList(String str, List list, int i);

    void setResolution(String str);

    void setResolutions(List<C5665k> list, String str, File file);

    void setSeekOnStart(long j);

    void setStatusListener(AbstractC5658g gVar);

    boolean setUp(String str, boolean z, String str2);

    void startClick(View.OnClickListener onClickListener);

    void startPlayLogic();
}
