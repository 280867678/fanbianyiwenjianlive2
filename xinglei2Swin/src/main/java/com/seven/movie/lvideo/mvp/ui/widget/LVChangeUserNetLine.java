package com.seven.movie.lvideo.mvp.ui.widget;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import com.common.use.util.RandomUtils;
import com.seven.movie.player.mvp.ui.widget.TipTopCommonView;
import com.seven.movie.player.mvp.ui.widget.listener.IChangeUserLine;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B-\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/seven/movie/lvideo/mvp/ui/widget/LVChangeUserNetLine;", "Lcom/seven/movie/player/mvp/ui/widget/listener/IChangeUserLine;", "userType", "", "videoPageView", "Lcom/seven/movie/lvideo/mvp/ui/widget/LVideoPageView;", "viewHandler", "Landroid/os/Handler;", "runnableQueue", "", "Ljava/lang/Runnable;", "(ILcom/seven/movie/lvideo/mvp/ui/widget/LVideoPageView;Landroid/os/Handler;Ljava/util/List;)V", "lVideoPageView", "changeLine", "", "loadUserLine", "startPlay", "useUserLine", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class LVChangeUserNetLine implements IChangeUserLine {
    private LVideoPageView lVideoPageView;
    private List<Runnable> runnableQueue;
    private int userType;
    private Handler viewHandler;

    public LVChangeUserNetLine(int i, @NotNull LVideoPageView lVideoPageView, @NotNull Handler handler, @NotNull List<Runnable> list) {
        Intrinsics.checkNotNullParameter(lVideoPageView, "videoPageView");
        Intrinsics.checkNotNullParameter(handler, "viewHandler");
        Intrinsics.checkNotNullParameter(list, "runnableQueue");
        this.userType = i;
        this.lVideoPageView = lVideoPageView;
        this.viewHandler = handler;
        this.runnableQueue = list;
    }

    public void loadUserLine() {
        View tipTopCommonView;
        int i;
        LVideoPageView lVideoPageView;
        GSYVideoView gSYVideoView;
        FrameLayout frameLayout = this.lVideoPageView;
        if (frameLayout != null) {
            Context context = frameLayout.getContext();
            if (context != null) {
                tipTopCommonView = new TipTopCommonView(context, this.userType);
                i = this.userType;
                if (i == 0) {
                    if (i == 1) {
                        if (i == 2) {
                            if (i == 3) {
                                if (i != 4) {
                                    if (tipTopCommonView != null) {
                                        tipTopCommonView.setTip("正在切换线路一高速线路…");
                                    }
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
                lVideoPageView = this.lVideoPageView;
                if (lVideoPageView != null) {
                    lVideoPageView.showTopTip(tipTopCommonView);
                }
                lVideoPageView = this.lVideoPageView;
                if (lVideoPageView != null) {
                    lVideoPageView.showLoading();
                }
                lVideoPageView = this.lVideoPageView;
                if (lVideoPageView != null) {
                    gSYVideoView = lVideoPageView.mLVideoView;
                    if (gSYVideoView != null) {
                        gSYVideoView.onVideoPause();
                    }
                }
            }
        }
        tipTopCommonView = null;
        i = this.userType;
        if (i == 0) {
            if (tipTopCommonView != null) {
                tipTopCommonView.setTip(tipTopCommonView.providerNormalUserLoading());
            }
        } else if (i == 1) {
            if (tipTopCommonView != null) {
                tipTopCommonView.setTip(tipTopCommonView.providerVipUserLoading());
            }
        } else if (i == 2) {
            if (tipTopCommonView != null) {
                tipTopCommonView.setTip("正在切换SVIP高速线路…");
            }
        } else if (i == 3) {
            if (tipTopCommonView != null) {
                tipTopCommonView.setTip("正在切换线路二高速线路…");
            }
        } else if (i != 4) {
            if (tipTopCommonView != null) {
                tipTopCommonView.setTip("正在切换线路一高速线路…");
            }
        }
        lVideoPageView = this.lVideoPageView;
        if (lVideoPageView != null) {
            lVideoPageView.showTopTip(tipTopCommonView);
        }
        lVideoPageView = this.lVideoPageView;
        if (lVideoPageView != null) {
            lVideoPageView.showLoading();
        }
        lVideoPageView = this.lVideoPageView;
        if (lVideoPageView != null) {
            gSYVideoView = lVideoPageView.mLVideoView;
            if (gSYVideoView != null) {
                gSYVideoView.onVideoPause();
            }
        }
    }

    public void useUserLine() {
        LVideoPageView lVideoPageView = this.lVideoPageView;
        if (lVideoPageView != null) {
            lVideoPageView.showLoading();
        }
        lVideoPageView = this.lVideoPageView;
        if (lVideoPageView != null) {
            GSYVideoView gSYVideoView = lVideoPageView.mLVideoView;
            if (gSYVideoView != null) {
                gSYVideoView.onVideoPause();
            }
        }
    }

    public void startPlay() {
        View tipTopCommonView;
        int i;
        LVideoPageView lVideoPageView;
        GSYVideoView gSYVideoView;
        FrameLayout frameLayout = this.lVideoPageView;
        if (frameLayout != null) {
            Context context = frameLayout.getContext();
            if (context != null) {
                tipTopCommonView = new TipTopCommonView(context, this.userType);
                i = this.userType;
                if (i == 0) {
                    if (i == 1) {
                        if (i == 2) {
                            if (i == 3) {
                                if (i != 4) {
                                    if (tipTopCommonView != null) {
                                        tipTopCommonView.setTip("线路一高速线路切换成功…");
                                    }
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
                lVideoPageView = this.lVideoPageView;
                if (lVideoPageView != null) {
                    lVideoPageView.showTopTip(tipTopCommonView);
                }
                lVideoPageView = this.lVideoPageView;
                if (lVideoPageView != null) {
                    lVideoPageView.hiddenLoading();
                }
                lVideoPageView = this.lVideoPageView;
                if (lVideoPageView != null) {
                    gSYVideoView = lVideoPageView.mLVideoView;
                    if (gSYVideoView != null) {
                        gSYVideoView.onVideoResume();
                    }
                }
            }
        }
        tipTopCommonView = null;
        i = this.userType;
        if (i == 0) {
            if (tipTopCommonView != null) {
                tipTopCommonView.setTip(tipTopCommonView.providerNormalUserChangeSuccess());
            }
        } else if (i == 1) {
            if (tipTopCommonView != null) {
                tipTopCommonView.setTip(tipTopCommonView.providerVipUserChangeSuccess());
            }
        } else if (i == 2) {
            if (tipTopCommonView != null) {
                tipTopCommonView.setTip("SVIP高速线路切换成功");
            }
        } else if (i == 3) {
            if (tipTopCommonView != null) {
                tipTopCommonView.setTip("线路二高速线路切换成功…");
            }
        } else if (i != 4) {
            if (tipTopCommonView != null) {
                tipTopCommonView.setTip("线路一高速线路切换成功…");
            }
        }
        lVideoPageView = this.lVideoPageView;
        if (lVideoPageView != null) {
            lVideoPageView.showTopTip(tipTopCommonView);
        }
        lVideoPageView = this.lVideoPageView;
        if (lVideoPageView != null) {
            lVideoPageView.hiddenLoading();
        }
        lVideoPageView = this.lVideoPageView;
        if (lVideoPageView != null) {
            gSYVideoView = lVideoPageView.mLVideoView;
            if (gSYVideoView != null) {
                gSYVideoView.onVideoResume();
            }
        }
    }

    public void changeLine() {
        IntRef intRef = new IntRef();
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
            handler.postDelayed(new LVChangeUserNetLine$changeLine$1(this, intRef), 1300);
        }
    }
}
