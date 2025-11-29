package com.seven.movie.player.mvp.ui.widget;

import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&¨\u0006\u0015"}, d2 = {"Lcom/seven/movie/player/mvp/ui/widget/TVCastView$ITVCastListener;", "", "addVolume", "", "changeDevice", "disconnectedDevice", "exitDevice", "getResolutionPosition", "", "minVolume", "onPause", "onPlay", "onSeekTo", "time", "playFormResolution", "model", "Lcom/seven/movie/commonservice/ad/bean/ResourceEntity;", "rePlay", "toBack", "toFull", "toFullScreen", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface TVCastView$ITVCastListener {
    void addVolume();

    void changeDevice();

    void disconnectedDevice();

    void exitDevice();

    int getResolutionPosition();

    void minVolume();

    void onPause();

    void onPlay();

    void onSeekTo(int i);

    void playFormResolution(@NotNull ResourceEntity resourceEntity);

    void rePlay();

    void toBack();

    void toFull();

    void toFullScreen();
}
