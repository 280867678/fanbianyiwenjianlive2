package com.seven.movie.lvideo.mvp.p093ui.widget;

import android.content.Context;
import android.os.Handler;
import com.common.use.util.RandomUtils;
import com.seven.movie.lvideo.mvp.view.LVideoView;
import com.seven.movie.player.mvp.p099ui.widget.TipTopCommonView;
import com.seven.movie.player.mvp.p099ui.widget.listener.IChangeUserLine;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B-\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/ui/widget/LVChangeUserNetLine;", "Lcom/seven/movie/player/mvp/ui/widget/listener/IChangeUserLine;", "userType", "", "videoPageView", "Lcom/seven/movie/lvideo/mvp/ui/widget/LVideoPageView;", "viewHandler", "Landroid/os/Handler;", "runnableQueue", "", "Ljava/lang/Runnable;", "(ILcom/seven/movie/lvideo/mvp/ui/widget/LVideoPageView;Landroid/os/Handler;Ljava/util/List;)V", "lVideoPageView", "changeLine", "", "loadUserLine", "startPlay", "useUserLine", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.lvideo.mvp.ui.widget.LVChangeUserNetLine */
/* loaded from: classes14.dex */
public final class LVChangeUserNetLine implements IChangeUserLine {
    private LVideoPageView lVideoPageView;
    private List<Runnable> runnableQueue;
    private int userType;
    private Handler viewHandler;

    public LVChangeUserNetLine(int i, @NotNull LVideoPageView videoPageView, @NotNull Handler viewHandler, @NotNull List<Runnable> runnableQueue) {
        Intrinsics.checkNotNullParameter(videoPageView, "videoPageView");
        Intrinsics.checkNotNullParameter(viewHandler, "viewHandler");
        Intrinsics.checkNotNullParameter(runnableQueue, "runnableQueue");
        this.userType = i;
        this.lVideoPageView = videoPageView;
        this.viewHandler = viewHandler;
        this.runnableQueue = runnableQueue;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.IChangeUserLine
    public void loadUserLine() {
        LVideoView lVideoView;
        Context context;
        LVideoPageView lVideoPageView = this.lVideoPageView;
        TipTopCommonView tipTopCommonView = (lVideoPageView == null || (context = lVideoPageView.getContext()) == null) ? null : new TipTopCommonView(context, this.userType);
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
        LVideoPageView lVideoPageView2 = this.lVideoPageView;
        if (lVideoPageView2 != null) {
            lVideoPageView2.showTopTip(tipTopCommonView);
        }
        LVideoPageView lVideoPageView3 = this.lVideoPageView;
        if (lVideoPageView3 != null) {
            lVideoPageView3.showLoading();
        }
        LVideoPageView lVideoPageView4 = this.lVideoPageView;
        if (lVideoPageView4 != null && (lVideoView = lVideoPageView4.mLVideoView) != null) {
            lVideoView.onVideoPause();
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.IChangeUserLine
    public void useUserLine() {
        LVideoView lVideoView;
        LVideoPageView lVideoPageView = this.lVideoPageView;
        if (lVideoPageView != null) {
            lVideoPageView.showLoading();
        }
        LVideoPageView lVideoPageView2 = this.lVideoPageView;
        if (lVideoPageView2 != null && (lVideoView = lVideoPageView2.mLVideoView) != null) {
            lVideoView.onVideoPause();
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.IChangeUserLine
    public void startPlay() {
        LVideoView lVideoView;
        Context context;
        LVideoPageView lVideoPageView = this.lVideoPageView;
        TipTopCommonView tipTopCommonView = (lVideoPageView == null || (context = lVideoPageView.getContext()) == null) ? null : new TipTopCommonView(context, this.userType);
        int i = this.userType;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && tipTopCommonView != null) {
                            tipTopCommonView.setTip("线路一高速线路切换成功…");
                        }
                    } else if (tipTopCommonView != null) {
                        tipTopCommonView.setTip("线路二高速线路切换成功…");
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
        LVideoPageView lVideoPageView2 = this.lVideoPageView;
        if (lVideoPageView2 != null) {
            lVideoPageView2.showTopTip(tipTopCommonView);
        }
        LVideoPageView lVideoPageView3 = this.lVideoPageView;
        if (lVideoPageView3 != null) {
            lVideoPageView3.hiddenLoading();
        }
        LVideoPageView lVideoPageView4 = this.lVideoPageView;
        if (lVideoPageView4 != null && (lVideoView = lVideoPageView4.mLVideoView) != null) {
            lVideoView.onVideoResume();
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
            intRef.element = 1;
            intRef.element *= 1000;
        } else {
            intRef.element = RandomUtils.nextInt(0, 1);
            intRef.element *= 1000;
        }
        loadUserLine();
        Handler handler = this.viewHandler;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVChangeUserNetLine$changeLine$1
                @Override // java.lang.Runnable
                public final void run() {
                    Handler handler2;
                    LVChangeUserNetLine.this.useUserLine();
                    handler2 = LVChangeUserNetLine.this.viewHandler;
                    if (handler2 != null) {
                        handler2.postDelayed(new Runnable() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVChangeUserNetLine$changeLine$1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                LVChangeUserNetLine.this.startPlay();
                            }
                        }, intRef.element);
                    }
                }
            }, 1300L);
        }
    }
}
