package com.seven.movie.player.mvp.p099ui.widget.player;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/player/VideoOperationListener;", "", "buyComplete", "", "videoView", "Landroid/view/View;", "onClosePlay", "id", "", "position", "", "onFullScreen", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "onPlay", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.player.mvp.ui.widget.player.VideoOperationListener */
/* loaded from: classes.dex */
public interface VideoOperationListener {

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.player.mvp.ui.widget.player.VideoOperationListener$DefaultImpls */
    /* loaded from: classes3.dex */
    public static final class DefaultImpls {
        public static void buyComplete(@NotNull VideoOperationListener videoOperationListener, @NotNull View videoView) {
            Intrinsics.checkNotNullParameter(videoView, "videoView");
        }

        public static void onPlay(@NotNull VideoOperationListener videoOperationListener) {
        }
    }

    void buyComplete(@NotNull View view);

    void onClosePlay(int i, long j);

    void onFullScreen(@NotNull UpPlayerVideoView upPlayerVideoView);

    void onPlay();
}
