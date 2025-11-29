package com.seven.movie.player.mvp.p099ui.widget.player;

import com.shuyu.gsyvideoplayer.model.PlayRecord;
import kotlin.Metadata;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerControl;", "", "buyComplete", "", PlayRecord.FLOW_TAG_COMPLETE, "position", "", "finishPlay", "fullScreen", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.player.mvp.ui.widget.player.UpPlayerControl */
/* loaded from: classes.dex */
public interface UpPlayerControl {
    void buyComplete();

    void complete(long j);

    void finishPlay();

    void fullScreen();
}
