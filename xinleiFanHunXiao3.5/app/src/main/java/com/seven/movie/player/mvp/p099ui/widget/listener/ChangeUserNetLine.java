package com.seven.movie.player.mvp.p099ui.widget.listener;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import com.common.use.util.RandomUtils;
import com.seven.movie.commonres.loading.LoadingView;
import com.seven.movie.player.mvp.p099ui.widget.TipTopCommonView;
import com.seven.movie.player.mvp.p099ui.widget.player.HVideoView;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B=\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/listener/ChangeUserNetLine;", "Lcom/seven/movie/player/mvp/ui/widget/listener/IChangeUserLine;", "userType", "", "videoView", "Lcom/seven/movie/player/mvp/ui/widget/player/HVideoView;", "loadingView", "Landroid/view/View;", "gSYVideoManager", "Lcom/shuyu/gsyvideoplayer/video/base/GSYVideoViewBridge;", "viewHandler", "Landroid/os/Handler;", "runnableQueue", "", "Ljava/lang/Runnable;", "(ILcom/seven/movie/player/mvp/ui/widget/player/HVideoView;Landroid/view/View;Lcom/shuyu/gsyvideoplayer/video/base/GSYVideoViewBridge;Landroid/os/Handler;Ljava/util/List;)V", "changeLine", "", "loadUserLine", "startPlay", "useUserLine", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.player.mvp.ui.widget.listener.ChangeUserNetLine */
/* loaded from: classes3.dex */
public final class ChangeUserNetLine implements IChangeUserLine {
    private GSYVideoViewBridge gSYVideoManager;
    private View loadingView;
    private List<Runnable> runnableQueue;
    private int userType;
    private HVideoView videoView;
    private Handler viewHandler;

    public ChangeUserNetLine(int i, @NotNull HVideoView videoView, @NotNull View loadingView, @NotNull GSYVideoViewBridge gSYVideoManager, @NotNull Handler viewHandler, @NotNull List<Runnable> runnableQueue) {
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        Intrinsics.checkNotNullParameter(gSYVideoManager, "gSYVideoManager");
        Intrinsics.checkNotNullParameter(viewHandler, "viewHandler");
        Intrinsics.checkNotNullParameter(runnableQueue, "runnableQueue");
        this.userType = i;
        this.videoView = videoView;
        this.loadingView = loadingView;
        this.gSYVideoManager = gSYVideoManager;
        this.viewHandler = viewHandler;
        this.runnableQueue = runnableQueue;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.IChangeUserLine
    public void loadUserLine() {
        Context context;
        HVideoView hVideoView = this.videoView;
        TipTopCommonView tipTopCommonView = (hVideoView == null || (context = hVideoView.getContext()) == null) ? null : new TipTopCommonView(context, this.userType);
        int i = this.userType;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && tipTopCommonView != null) {
                            tipTopCommonView.setTip("正在切换线路一高速线路…");
                        }
                    } else if (tipTopCommonView != null) {
                        tipTopCommonView.setTip("正在切换线路二高速线路…");
                    }
                } else if (tipTopCommonView != null) {
                    tipTopCommonView.setTip("正在切换SVIP高速线路…");
                }
            } else if (tipTopCommonView != null) {
                tipTopCommonView.setTip(tipTopCommonView.providerVipUserLoading());
            }
        } else if (tipTopCommonView != null) {
            tipTopCommonView.setTip(tipTopCommonView.providerNormalUserLoading());
        }
        HVideoView hVideoView2 = this.videoView;
        if (hVideoView2 != null) {
            hVideoView2.showTopTip(tipTopCommonView);
        }
        View view = this.loadingView;
        if (view instanceof LoadingView) {
            if (view != null) {
                ((LoadingView) view).showLoading(true);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonres.loading.LoadingView");
            }
        }
        try {
            if (this.gSYVideoManager != null && this.gSYVideoManager.isPlaying()) {
                this.gSYVideoManager.pause();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.IChangeUserLine
    public void useUserLine() {
        View view = this.loadingView;
        if (view instanceof LoadingView) {
            if (view != null) {
                ((LoadingView) view).showLoading(true);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonres.loading.LoadingView");
            }
        }
        try {
            if (this.gSYVideoManager != null && this.gSYVideoManager.isPlaying()) {
                this.gSYVideoManager.pause();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.IChangeUserLine
    public void startPlay() {
        Context context;
        HVideoView hVideoView = this.videoView;
        TipTopCommonView tipTopCommonView = (hVideoView == null || (context = hVideoView.getContext()) == null) ? null : new TipTopCommonView(context, this.userType);
        int i = this.userType;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && tipTopCommonView != null) {
                            tipTopCommonView.setTip("线路一高速线路切换成功");
                        }
                    } else if (tipTopCommonView != null) {
                        tipTopCommonView.setTip("线路二高速线路切换成功");
                    }
                } else if (tipTopCommonView != null) {
                    tipTopCommonView.setTip("SVIP高速线路切换成功");
                }
            } else if (tipTopCommonView != null) {
                tipTopCommonView.setTip(tipTopCommonView.providerVipUserChangeSuccess());
            }
        } else if (tipTopCommonView != null) {
            tipTopCommonView.setTip(tipTopCommonView.providerNormalUserChangeSuccess());
        }
        HVideoView hVideoView2 = this.videoView;
        if (hVideoView2 != null) {
            hVideoView2.showTopTip(tipTopCommonView);
        }
        View view = this.loadingView;
        if (view instanceof LoadingView) {
            if (view != null) {
                ((LoadingView) view).showLoading(false);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonres.loading.LoadingView");
            }
        }
        try {
            if (this.gSYVideoManager != null) {
                this.gSYVideoManager.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.IChangeUserLine
    public void changeLine() {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        int i = this.userType;
        if (i == 0) {
            intRef.element = RandomUtils.nextInt(2, 5);
            intRef.element *= 1000;
        } else if (i == 1) {
            intRef.element = RandomUtils.nextInt(1, 3);
            intRef.element *= 1000;
        } else if (i != 2) {
            intRef.element = RandomUtils.nextInt(1, 3);
            intRef.element *= 1000;
        } else {
            intRef.element = RandomUtils.nextInt(0, 1);
            intRef.element *= 1000;
        }
        loadUserLine();
        Handler handler = this.viewHandler;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.listener.ChangeUserNetLine$changeLine$1
                @Override // java.lang.Runnable
                public final void run() {
                    Handler handler2;
                    ChangeUserNetLine.this.useUserLine();
                    handler2 = ChangeUserNetLine.this.viewHandler;
                    if (handler2 != null) {
                        handler2.postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.listener.ChangeUserNetLine$changeLine$1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                ChangeUserNetLine.this.startPlay();
                            }
                        }, intRef.element);
                    }
                }
            }, 1300L);
        }
    }
}
