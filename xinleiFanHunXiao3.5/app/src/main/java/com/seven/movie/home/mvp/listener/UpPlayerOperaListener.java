package com.seven.movie.home.mvp.listener;

import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.home.mvp.p080ui.view.VideoPlayerView;
import com.seven.movie.player.mvp.model.entity.req.HistoryInfoq;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/home/mvp/listener/UpPlayerOperaListener;", "", "buyComplete", "", "view", "Lcom/seven/movie/home/mvp/ui/view/VideoPlayerView;", "goDetail", "id", "", "boolean", "", "position", "uploadHistory", Gamep.HISTORY, "Lcom/seven/movie/player/mvp/model/entity/req/HistoryInfoq;", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public interface UpPlayerOperaListener {
    void buyComplete(@NotNull VideoPlayerView videoPlayerView);

    void goDetail(int i, boolean z, int i2);

    void uploadHistory(@NotNull HistoryInfoq historyInfoq);
}
