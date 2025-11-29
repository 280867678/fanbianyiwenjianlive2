package com.seven.movie.player.mvp.p099ui.playercontroller;

import android.view.View;
import com.seven.movie.commonservice.player.bean.AddressInfoq;

/* renamed from: com.seven.movie.player.mvp.ui.playercontroller.IPlayerSizeAnimation */
/* loaded from: classes2.dex */
public interface IPlayerSizeAnimation {
    public static final int NO_ID = -1;

    void closeVideo(int i, IVideoViewController iVideoViewController, View view);

    void fullToNormal(int i, IVideoViewController iVideoViewController);

    void initEntryPlay(AddressInfoq addressInfoq, IVideoViewController iVideoViewController, View view);

    void miniSize(View view, View view2, AnimEndCallBack animEndCallBack);

    void miniSizeToNormal(float f, float f2, View view, View view2, AnimEndCallBack animEndCallBack);

    void playerMiniSize(IVideoViewController iVideoViewController, View view);

    void playerMiniSize(IVideoViewController iVideoViewController, View view, AnimEndCallBack animEndCallBack);

    void playerMiniToNormal(AddressInfoq addressInfoq, IVideoViewController iVideoViewController, View view);
}
