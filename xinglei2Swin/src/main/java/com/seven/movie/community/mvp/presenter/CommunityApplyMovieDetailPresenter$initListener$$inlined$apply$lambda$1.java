package com.seven.movie.community.mvp.presenter;

import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract$View;
import com.seven.movie.community.mvp.ui.widget.CommunityMovieItemView;
import com.seven.movie.community.mvp.ui.widget.CommunityVideoView;
import com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesAdapter;
import com.seven.movie.player.mvp.ui.widget.player.FinishScreenListener;
import com.seven.movie.player.mvp.uitls.ResolutionUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015H\u0016¨\u0006\u0016¸\u0006\u0000"}, d2 = {"com/seven/movie/community/mvp/presenter/CommunityApplyMovieDetailPresenter$initListener$1$1", "Lcom/seven/movie/player/mvp/ui/widget/listener/PlayerStatesAdapter;", "checkPlayerStateCanPlay", "", "doCheckDoubleSpeed", "fetchVideoInfo", "", "getPlayLog", "Lcom/seven/movie/commonservice/operation/bean/PlayLog;", "getPlayerVideoDetail", "Lcom/seven/movie/commonservice/ad/bean/PVideoDetail;", "isCanPlay", "onBackClick", "", "isFullScreen", "isLockLand", "onCheckClarity", "resolution", "Lcom/seven/movie/commonservice/ad/bean/ResourceEntity;", "provideResource", "resolutionType", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieDetailPresenter$initListener$$inlined$apply$lambda$1 extends PlayerStatesAdapter {
    final /* synthetic */ CommunityVideoView $this_apply;
    final /* synthetic */ CommunityApplyMovieDetailPresenter this$0;

    public boolean checkPlayerStateCanPlay() {
        return true;
    }

    public boolean doCheckDoubleSpeed() {
        return true;
    }

    @Nullable
    public PlayLog getPlayLog() {
        return null;
    }

    @Nullable
    public PVideoDetail getPlayerVideoDetail() {
        return null;
    }

    public boolean isCanPlay() {
        return false;
    }

    public boolean onCheckClarity(@Nullable ResourceEntity resourceEntity) {
        return true;
    }

    CommunityApplyMovieDetailPresenter$initListener$$inlined$apply$lambda$1(CommunityVideoView communityVideoView, CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter) {
        this.$this_apply = communityVideoView;
        this.this$0 = communityApplyMovieDetailPresenter;
    }

    @NotNull
    public String provideResource(int i) {
        VideoType m3u8Map = this.this$0.getM3u8Map();
        if (m3u8Map != null) {
            this.this$0.addPlayRecord();
            i = SessionManager.getDefault().getVideoHost(ResolutionUtils.getM3u8FormatByClarity(m3u8Map, i));
            if (i != 0) {
                return i;
            }
        }
        return "";
    }

    @NotNull
    public String fetchVideoInfo() {
        VideoType m3u8Map = this.this$0.getM3u8Map();
        if (m3u8Map != null) {
            String videoType = m3u8Map.toString();
            if (videoType != null) {
                return videoType;
            }
        }
        return "";
    }

    public void onBackClick(boolean z, boolean z2) {
        super.onBackClick(z, z2);
        if (!z2 && z) {
            this.$this_apply.setFinishScreen(new FinishScreenListener() {
                public void finishScreen() {
                    CommunityMovieItemView mVideoView = this.this$0.getMVideoView();
                    if (mVideoView != null) {
                        mVideoView.addPlayerView();
                    }
                }
            });
            z = this.this$0.getMVideoView();
            if (z) {
                z = z.getVideoView();
                if (z) {
                    z2 = ((CommunityApplyMovieDetailContract$View) this.this$0.mRootView);
                    if (z2) {
                        z2.backViewToListView(z);
                    }
                }
            }
        }
    }
}
