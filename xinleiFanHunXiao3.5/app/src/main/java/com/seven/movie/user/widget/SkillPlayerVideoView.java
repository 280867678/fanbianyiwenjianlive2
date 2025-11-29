package com.seven.movie.user.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.seven.movie.player.mvp.model.VideoInfo;
import com.seven.movie.player.mvp.p099ui.widget.PlayerDialogFrameLayout;
import com.seven.movie.player.mvp.p099ui.widget.VideoSettingView;
import com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerVideoView;
import com.seven.movie.user.C5753R;
import com.shuyu.gsyvideoplayer.render.GSYRenderView;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/user/widget/SkillPlayerVideoView;", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "onFullScreen", "", "startSettingUI", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class SkillPlayerVideoView extends UpPlayerVideoView {
    private HashMap _$_findViewCache;

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerVideoView
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerVideoView
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public SkillPlayerVideoView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        View findViewById = findViewById(C5753R.C5758id.iv_play_logo);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById<View>(R.id.iv_play_logo)");
        findViewById.setAlpha(0.0f);
    }

    public /* synthetic */ SkillPlayerVideoView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerVideoView, com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void onFullScreen() {
        super.onFullScreen();
        View errorView = getErrorView();
        if (errorView != null) {
            errorView.setVisibility(8);
        }
        View resolutionView = getResolutionView();
        if (resolutionView != null) {
            resolutionView.setVisibility(8);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView
    public void startSettingUI() {
        hideAllWidget();
        Context activityContext = getActivityContext();
        VideoInfo videoInfo = getVideoInfo();
        Intrinsics.checkNotNullExpressionValue(videoInfo, "videoInfo");
        boolean isLike = videoInfo.isLike();
        VideoInfo videoInfo2 = getVideoInfo();
        Intrinsics.checkNotNullExpressionValue(videoInfo2, "videoInfo");
        VideoSettingView videoSettingView = new VideoSettingView(activityContext, isLike, true, videoInfo2.getVideoType());
        videoSettingView.setPlayerDialogCallback(new VideoSettingView.VideoSettingCallback() { // from class: com.seven.movie.user.widget.SkillPlayerVideoView$startSettingUI$1
            @Override // com.seven.movie.player.mvp.p099ui.widget.VideoSettingView.VideoSettingCallback
            public void isNotLoading() {
                SkillPlayerVideoView.this.playerDialogFrameLayout.dismissView();
                SkillPlayerVideoView.this.showUserLoadingDialog();
            }

            @Override // com.seven.movie.player.mvp.p099ui.widget.VideoSettingView.VideoSettingCallback
            public void onCollect() {
                VideoInfo videoInfo3 = SkillPlayerVideoView.this.getVideoInfo();
                Intrinsics.checkNotNullExpressionValue(videoInfo3, "videoInfo");
                VideoInfo videoInfo4 = SkillPlayerVideoView.this.getVideoInfo();
                Intrinsics.checkNotNullExpressionValue(videoInfo4, "videoInfo");
                videoInfo3.setLike(!videoInfo4.isLike());
                SkillPlayerVideoView.this.mStatesListener.onCollectClick();
            }

            @Override // com.seven.movie.player.mvp.p099ui.widget.VideoSettingView.VideoSettingCallback
            public void onChangeSize(int i) {
                GSYRenderView gSYRenderView;
                GSYRenderView gSYRenderView2;
                GSYVideoType.setShowType(i == 1 ? -4 : i == 2 ? 4 : 0);
                SkillPlayerVideoView.this.changeTextureViewShowType();
                gSYRenderView = ((GSYTextureRenderView) SkillPlayerVideoView.this).mTextureView;
                if (gSYRenderView != null) {
                    gSYRenderView2 = ((GSYTextureRenderView) SkillPlayerVideoView.this).mTextureView;
                    gSYRenderView2.requestLayout();
                }
            }
        });
        this.playerDialogFrameLayout.addContentView(videoSettingView);
        this.playerDialogFrameLayout.setCallback(new PlayerDialogFrameLayout.Callback() { // from class: com.seven.movie.user.widget.SkillPlayerVideoView$startSettingUI$2
            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerDialogFrameLayout.Callback
            public final void showControlWidget() {
                SkillPlayerVideoView.this.onClickUiToggle();
            }
        });
        this.playerDialogFrameLayout.setCanceledOnTouchOutside(true);
        this.playerDialogFrameLayout.show();
    }
}
