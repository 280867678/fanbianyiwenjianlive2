package com.seven.movie.player.mvp.p099ui.widget.player;

import android.view.View;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/player/IPlayerModelProxy;", "", "changeUiToError", "", "initNormalState", "onFullScreen", "setViewShowState", "view", "Landroid/view/View;", "visibility", "", "syncState", "updateStartImage", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.player.mvp.ui.widget.player.IPlayerModelProxy */
/* loaded from: classes3.dex */
public interface IPlayerModelProxy {
    void changeUiToError();

    void initNormalState();

    void onFullScreen();

    void setViewShowState(@NotNull View view, int i);

    void syncState();

    void updateStartImage();
}
