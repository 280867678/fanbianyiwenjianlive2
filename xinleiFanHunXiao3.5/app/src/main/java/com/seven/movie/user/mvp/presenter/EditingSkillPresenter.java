package com.seven.movie.user.mvp.presenter;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.jess.arms.p047di.scope.ActivityScope;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesAdapter;
import com.seven.movie.player.mvp.p099ui.widget.player.FinishScreenListener;
import com.seven.movie.user.mvp.contract.EditingSkillContract;
import com.seven.movie.user.mvp.model.entity.rep.EditingSkillp;
import com.seven.movie.user.widget.SkillPlayerVideoView;
import com.seven.movie.user.widget.SkillVideoView;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 %2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001%B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0006\u0010\u0012\u001a\u00020\u000eJ\u0018\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\bJ\u0006\u0010\u0016\u001a\u00020\u000eJ\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0018\u001a\u00020\u000eH\u0002J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u000eH\u0002J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0006\u0010\u001e\u001a\u00020\u000eJ\u001a\u0010\u001f\u001a\u00020\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\bH\u0002J\u0016\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"J\u0006\u0010$\u001a\u00020\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006&"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/EditingSkillPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/user/mvp/contract/EditingSkillContract$Model;", "Lcom/seven/movie/user/mvp/contract/EditingSkillContract$View;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/EditingSkillContract$Model;Lcom/seven/movie/user/mvp/contract/EditingSkillContract$View;)V", "mVideoView", "Lcom/seven/movie/user/widget/SkillVideoView;", "getMVideoView", "()Lcom/seven/movie/user/widget/SkillVideoView;", "setMVideoView", "(Lcom/seven/movie/user/widget/SkillVideoView;)V", "backPressed", "", "checkUrl", "", "url", "destroy", "doPlay", "Lcom/seven/movie/user/mvp/model/entity/rep/EditingSkillp;", "videoPosterView", "finishPlay", "inWeb", "initListener", "initParameter", "dataBundle", "Landroid/content/Intent;", "initQueryEditCreateList", "outWeb", PlayRecord.FLOW_TAG_PAUSE, "play", "refreshPlayerStatus", "firstPosition", "", "lastPosition", "resume", "Companion", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes6.dex */
public final class EditingSkillPresenter extends HLWBasePresenter<EditingSkillContract.Model, EditingSkillContract.View> {
    public static final Companion Companion = new Companion(null);
    public static final int IN_WEB_BROWSER = 2;
    public static final int OUT_WEB_BROWSER = 1;
    public static final int PLAY = 3;
    @Nullable
    private SkillVideoView mVideoView;

    public static final /* synthetic */ EditingSkillContract.View access$getMRootView$p(EditingSkillPresenter editingSkillPresenter) {
        return (EditingSkillContract.View) editingSkillPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public EditingSkillPresenter(@NotNull EditingSkillContract.Model model, @NotNull EditingSkillContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Nullable
    public final SkillVideoView getMVideoView() {
        return this.mVideoView;
    }

    public final void setMVideoView(@Nullable SkillVideoView skillVideoView) {
        this.mVideoView = skillVideoView;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/EditingSkillPresenter$Companion;", "", "()V", "IN_WEB_BROWSER", "", "OUT_WEB_BROWSER", "PLAY", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(@NotNull Intent dataBundle) {
        Intrinsics.checkNotNullParameter(dataBundle, "dataBundle");
        initQueryEditCreateList();
    }

    private final void initQueryEditCreateList() {
        ((EditingSkillContract.Model) this.mModel).queryEditCreateList().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<List<? extends EditingSkillp>>() { // from class: com.seven.movie.user.mvp.presenter.EditingSkillPresenter$initQueryEditCreateList$1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public /* bridge */ /* synthetic */ void onSuccessHandler(List<? extends EditingSkillp> list) {
                onSuccessHandler2((List<EditingSkillp>) list);
            }

            /* renamed from: onSuccessHandler  reason: avoid collision after fix types in other method */
            public void onSuccessHandler2(@Nullable List<EditingSkillp> list) {
                if (list != null) {
                    EditingSkillPresenter.access$getMRootView$p(EditingSkillPresenter.this).queryCrateListSuccess(list);
                }
            }
        });
    }

    public final void doPlay(@Nullable EditingSkillp editingSkillp, @NotNull SkillVideoView videoPosterView) {
        Intrinsics.checkNotNullParameter(videoPosterView, "videoPosterView");
        if (this.mVideoView != null) {
            finishPlay();
        }
        this.mVideoView = videoPosterView;
        if (editingSkillp != null) {
            int targetType = editingSkillp.getTargetType();
            if (targetType == 1) {
                String url = HLWurlUtils.getUrl(checkUrl(editingSkillp.getTargetValue()));
                Intrinsics.checkNotNullExpressionValue(url, "HLWurlUtils.getUrl(checkUrl(it.targetValue))");
                outWeb(url);
            } else if (targetType == 2) {
                String url2 = HLWurlUtils.getUrl(checkUrl(editingSkillp.getTargetValue()));
                Intrinsics.checkNotNullExpressionValue(url2, "HLWurlUtils.getUrl(checkUrl(it.targetValue))");
                inWeb(url2);
            } else if (targetType == 3) {
                play(editingSkillp, videoPosterView);
                initListener();
            }
        }
    }

    private final String checkUrl(String str) {
        boolean startsWith$default;
        String str2 = null;
        startsWith$default = StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null);
        if (startsWith$default) {
            return str;
        }
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        if (sessionBrand != null) {
            str2 = sessionBrand.getH5DownUrl();
        }
        return Intrinsics.stringPlus(str2, str);
    }

    public final void refreshPlayerStatus(int i, int i2) {
        SkillVideoView skillVideoView;
        if (i != -1 && i2 != -1 && (skillVideoView = this.mVideoView) != null) {
            int position = skillVideoView.getPosition();
            if (i > position || i2 < position) {
                skillVideoView.finishPlay();
                this.mVideoView = null;
            }
        }
    }

    private final void initListener() {
        final SkillPlayerVideoView videoView;
        SkillVideoView skillVideoView = this.mVideoView;
        if (skillVideoView != null && (videoView = skillVideoView.getVideoView()) != null) {
            videoView.setStatusListener(new PlayerStatesAdapter() { // from class: com.seven.movie.user.mvp.presenter.EditingSkillPresenter$initListener$$inlined$apply$lambda$1
                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                public boolean checkPlayerStateCanPlay() {
                    return true;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesAdapter
                public boolean doCheckDoubleSpeed() {
                    return true;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                @NotNull
                public String fetchVideoInfo() {
                    return "";
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesAdapter
                @Nullable
                public PlayLog getPlayLog() {
                    return null;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesAdapter
                @Nullable
                public PVideoDetail getPlayerVideoDetail() {
                    return null;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                public boolean isCanPlay() {
                    return false;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                public boolean onCheckClarity(@Nullable ResourceEntity resourceEntity) {
                    return false;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                @NotNull
                public String provideResource(int i) {
                    return "";
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesAdapter, com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                public void onBackClick(boolean z, boolean z2) {
                    super.onBackClick(z, z2);
                    if (!z2 && z) {
                        SkillPlayerVideoView.this.setFinishScreen(new FinishScreenListener() { // from class: com.seven.movie.user.mvp.presenter.EditingSkillPresenter$initListener$$inlined$apply$lambda$1.1
                            @Override // com.seven.movie.player.mvp.p099ui.widget.player.FinishScreenListener
                            public void finishScreen() {
                                SkillVideoView mVideoView = this.getMVideoView();
                                if (mVideoView != null) {
                                    mVideoView.addPlayerView();
                                }
                            }
                        });
                        EditingSkillContract.View access$getMRootView$p = EditingSkillPresenter.access$getMRootView$p(this);
                        SkillVideoView mVideoView = this.getMVideoView();
                        SkillPlayerVideoView videoView2 = mVideoView != null ? mVideoView.getVideoView() : null;
                        Intrinsics.checkNotNull(videoView2);
                        access$getMRootView$p.backViewToListView(videoView2);
                    }
                }
            });
        }
    }

    private final void play(EditingSkillp editingSkillp, SkillVideoView skillVideoView) {
        String videoHost = SessionManager.getDefault().getVideoHost(editingSkillp != null ? editingSkillp.getTargetValue() : null);
        Intrinsics.checkNotNullExpressionValue(videoHost, "SessionManager.getDefaul…oHost(model?.targetValue)");
        skillVideoView.startPlay(videoHost);
    }

    public final void finishPlay() {
        SkillPlayerVideoView videoView;
        SkillVideoView skillVideoView = this.mVideoView;
        if (!(skillVideoView == null || (videoView = skillVideoView.getVideoView()) == null || !Intrinsics.areEqual(videoView.getParent(), this.mVideoView))) {
            videoView.release();
            videoView.setVisibility(8);
        }
        this.mVideoView = null;
    }

    public final void backPressed() {
        SkillPlayerVideoView videoView;
        SkillVideoView skillVideoView = this.mVideoView;
        if (skillVideoView != null && (videoView = skillVideoView.getVideoView()) != null && !videoView.isLockLand() && videoView.isIfCurrentIsFullscreen()) {
            videoView.getBackButton().callOnClick();
        }
    }

    private final void outWeb(String str) {
        Uri parse = Uri.parse(str);
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(parse);
        ArmsUtils.startActivity(intent);
    }

    private final void inWeb(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(ApiConstant.WEB_URL, str);
        bundle.putBoolean(ApiConstant.WEB_HAS_RIGHT_ICON, true);
        StartActivityUtils.normalWebviewActivity(bundle);
    }

    public final void pause() {
        SkillPlayerVideoView videoView;
        SkillVideoView skillVideoView = this.mVideoView;
        if (skillVideoView != null && (videoView = skillVideoView.getVideoView()) != null) {
            videoView.onVideoPause();
        }
    }

    public final void resume() {
        SkillPlayerVideoView videoView;
        SkillVideoView skillVideoView = this.mVideoView;
        if (skillVideoView != null && (videoView = skillVideoView.getVideoView()) != null) {
            videoView.onVideoResume();
        }
    }

    public final void destroy() {
        SkillPlayerVideoView videoView;
        SkillVideoView skillVideoView = this.mVideoView;
        if (skillVideoView != null && (videoView = skillVideoView.getVideoView()) != null) {
            videoView.release();
        }
    }
}
