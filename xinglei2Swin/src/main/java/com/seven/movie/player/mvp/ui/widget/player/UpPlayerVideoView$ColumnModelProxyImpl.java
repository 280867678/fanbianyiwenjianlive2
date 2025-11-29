package com.seven.movie.player.mvp.ui.widget.player;

import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonres.R$style;
import com.seven.movie.player.R;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016¨\u0006\u000e"}, d2 = {"Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView$ColumnModelProxyImpl;", "Lcom/seven/movie/player/mvp/ui/widget/player/IPlayerModelProxy;", "(Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;)V", "changeUiToError", "", "initNormalState", "onFullScreen", "setViewShowState", "view", "Landroid/view/View;", "visibility", "", "syncState", "updateStartImage", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UpPlayerVideoView$ColumnModelProxyImpl implements IPlayerModelProxy {
    final /* synthetic */ UpPlayerVideoView this$0;

    public UpPlayerVideoView$ColumnModelProxyImpl(UpPlayerVideoView upPlayerVideoView) {
        this.this$0 = upPlayerVideoView;
    }

    public void initNormalState() {
        GSYVideoControlView gSYVideoControlView = this.this$0;
        int i = 0;
        gSYVideoControlView.isShowPauseAd = false;
        gSYVideoControlView.isShowAds = false;
        gSYVideoControlView.disableLongClick();
        RelativeLayout relativeLayout = (RelativeLayout) this.this$0._$_findCachedViewById(R.id.rl_bottom_menu);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        LinearLayout linearLayout = (LinearLayout) this.this$0._$_findCachedViewById(R.id.title_layout);
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        ImageView imageView = (ImageView) this.this$0._$_findCachedViewById(R.id.back);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_video_network);
        if (textView != null) {
            textView.setVisibility(8);
        }
        linearLayout = (LinearLayout) this.this$0._$_findCachedViewById(R.id.ll_right_info);
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        imageView = (ImageView) this.this$0._$_findCachedViewById(R.id.img_error);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        imageView = (ImageView) this.this$0._$_findCachedViewById(R.id.iv_right_full_screen);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        imageView = (ImageView) this.this$0._$_findCachedViewById(R.id.iv_right_full_screen);
        if (imageView != null) {
            imageView.setImageResource(R$mipmap.home_lv_ic_fullscreen);
        }
        imageView = UpPlayerVideoView.access$getIvUpPlayControl$p(this.this$0);
        if (imageView != null) {
            View findViewById = this.this$0.findViewById(R.id.layout_top);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById<View>(R.id.layout_top)");
            imageView.setVisibility(findViewById.getVisibility());
        }
        if (UpPlayerVideoView.access$getLlBuyContainer$p(this.this$0) == null) {
            FrameLayout frameLayout = this.this$0;
            UpPlayerVideoView.access$setLlBuyContainer$p(frameLayout, new RelativeLayout(frameLayout.getContext()));
            linearLayout = (LinearLayout) this.this$0._$_findCachedViewById(R.id.layout_top);
            Intrinsics.checkNotNullExpressionValue(linearLayout, "layout_top");
            Object obj = linearLayout.getVisibility() == 0 ? 1 : null;
            RelativeLayout access$getLlBuyContainer$p = UpPlayerVideoView.access$getLlBuyContainer$p(this.this$0);
            if (access$getLlBuyContainer$p != null) {
                access$getLlBuyContainer$p.setPadding(0, 0, UpPlayerVideoView.access$getDp8$p(this.this$0), obj != null ? UpPlayerVideoView.access$getDp40$p(this.this$0) : UpPlayerVideoView.access$getDp20$p(this.this$0));
            }
            frameLayout = this.this$0;
            UpPlayerVideoView.access$setLlBuy$p(frameLayout, new LinearLayout(frameLayout.getContext()));
            linearLayout = UpPlayerVideoView.access$getLlBuy$p(this.this$0);
            if (linearLayout != null) {
                linearLayout.setGravity(17);
            }
            linearLayout = UpPlayerVideoView.access$getLlBuy$p(this.this$0);
            if (linearLayout != null) {
                linearLayout.setBackgroundResource(R.drawable.buy_complete_bg);
            }
            View imageView2 = new ImageView(this.this$0.getContext());
            imageView2.setImageResource(R.mipmap.iv_icon_complete_buy);
            LinearLayout access$getLlBuy$p = UpPlayerVideoView.access$getLlBuy$p(this.this$0);
            if (access$getLlBuy$p != null) {
                access$getLlBuy$p.addView(imageView2);
            }
            imageView2 = new TextView(this.this$0.getContext());
            TextViewCompat.setTextAppearance(imageView2, R$style.text_theme2_14_bold);
            imageView2.setGravity(17);
            imageView2.setText("购买完整版");
            imageView2.setPadding(ArmsUtils.dip2px(this.this$0.getContext(), 6.0f), 0, 0, 0);
            LinearLayout access$getLlBuy$p2 = UpPlayerVideoView.access$getLlBuy$p(this.this$0);
            if (access$getLlBuy$p2 != null) {
                access$getLlBuy$p2.addView(imageView2);
            }
            LayoutParams layoutParams = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(this.this$0.getContext(), 116.0f), ArmsUtils.dip2px(this.this$0.getContext(), 28.0f));
            access$getLlBuyContainer$p = UpPlayerVideoView.access$getLlBuyContainer$p(this.this$0);
            if (access$getLlBuyContainer$p != null) {
                access$getLlBuyContainer$p.addView(UpPlayerVideoView.access$getLlBuy$p(this.this$0), layoutParams);
            }
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(11, -1);
            layoutParams.addRule(12, -1);
            ((RelativeLayout) this.this$0._$_findCachedViewById(R.id.layout_main)).addView(UpPlayerVideoView.access$getLlBuyContainer$p(this.this$0), layoutParams);
            linearLayout = UpPlayerVideoView.access$getLlBuy$p(this.this$0);
            if (linearLayout != null) {
                linearLayout.setOnClickListener(new UpPlayerVideoView$ColumnModelProxyImpl$initNormalState$2(this));
            }
        }
        UpPlayerVideoView upPlayerVideoView = this.this$0;
        upPlayerVideoView.setBuyBtnMargin(UpPlayerVideoView.access$getDp40$p(upPlayerVideoView), true);
        relativeLayout = UpPlayerVideoView.access$getLlBuyContainer$p(this.this$0);
        if (relativeLayout != null) {
            if (!this.this$0.isFree()) {
                i = 8;
            }
            relativeLayout.setVisibility(i);
        }
        imageView = (ImageView) this.this$0._$_findCachedViewById(R.id.img_error);
        Intrinsics.checkNotNullExpressionValue(imageView, "img_error");
        imageView.setVisibility(8);
        imageView = (ImageView) this.this$0._$_findCachedViewById(R.id.img_share);
        Intrinsics.checkNotNullExpressionValue(imageView, "img_share");
        imageView.setVisibility(8);
        imageView = this.this$0.imgClingTV;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public void onFullScreen() {
        RelativeLayout relativeLayout = (RelativeLayout) this.this$0._$_findCachedViewById(R.id.rl_bottom_menu);
        boolean z = false;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        ImageView imageView = (ImageView) this.this$0._$_findCachedViewById(R.id.back);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_video_network);
        if (textView != null) {
            textView.setVisibility(0);
        }
        LinearLayout linearLayout = (LinearLayout) this.this$0._$_findCachedViewById(R.id.ll_right_info);
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        imageView = (ImageView) this.this$0._$_findCachedViewById(R.id.img_error);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        imageView = (ImageView) this.this$0._$_findCachedViewById(R.id.iv_right_full_screen);
        Intrinsics.checkNotNullExpressionValue(imageView, "iv_right_full_screen");
        imageView.setVisibility(8);
        imageView = (ImageView) this.this$0._$_findCachedViewById(R.id.img_error);
        Intrinsics.checkNotNullExpressionValue(imageView, "img_error");
        imageView.setVisibility(0);
        imageView = (ImageView) this.this$0._$_findCachedViewById(R.id.img_share);
        Intrinsics.checkNotNullExpressionValue(imageView, "img_share");
        imageView.setVisibility(8);
        imageView = UpPlayerVideoView.access$getIvUpPlayControl$p(this.this$0);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        imageView = this.this$0.imgClingTV;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        linearLayout = (LinearLayout) this.this$0._$_findCachedViewById(R.id.layout_top);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "layout_top");
        if (linearLayout.getVisibility() == 0) {
            z = true;
        }
        UpPlayerVideoView upPlayerVideoView = this.this$0;
        upPlayerVideoView.setBuyBtnMargin(z ? UpPlayerVideoView.access$getDp92$p(upPlayerVideoView) : UpPlayerVideoView.access$getDp32$p(upPlayerVideoView), z);
    }

    public void setViewShowState(@NotNull View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() != R.id.layout_top) {
            return;
        }
        if (i == 0) {
            if (this.this$0.isIfCurrentIsFullscreen() == 0) {
                i = UpPlayerVideoView.access$getIvUpPlayControl$p(this.this$0);
                if (i != 0) {
                    i.setVisibility(0);
                }
            }
            view = this.this$0;
            view.setBuyBtnMargin(UpPlayerVideoView.access$getBuyBtnAnimEndHeight(view), true);
            return;
        }
        if (this.this$0.isIfCurrentIsFullscreen() == 0) {
            i = UpPlayerVideoView.access$getIvUpPlayControl$p(this.this$0);
            if (i != 0) {
                i.setVisibility(8);
            }
        }
        i = this.this$0;
        i.setBuyBtnMargin(UpPlayerVideoView.access$getBuyBtnAnimStartHeight(i), false);
    }

    public void changeUiToError() {
        View findViewById = this.this$0.findViewById(R.id.iv_back);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById<View>(R.id.iv_back)");
        findViewById.setVisibility(8);
        RelativeLayout access$getLlBuyContainer$p = UpPlayerVideoView.access$getLlBuyContainer$p(this.this$0);
        if (access$getLlBuyContainer$p != null) {
            access$getLlBuyContainer$p.setVisibility(8);
        }
    }

    public void updateStartImage() {
        int access$getMCurrentState$p = UpPlayerVideoView.access$getMCurrentState$p(this.this$0);
        ImageView access$getIvUpPlayControl$p;
        if (access$getMCurrentState$p == 2) {
            access$getIvUpPlayControl$p = UpPlayerVideoView.access$getIvUpPlayControl$p(this.this$0);
            if (access$getIvUpPlayControl$p != null) {
                access$getIvUpPlayControl$p.setImageResource(R.mipmap.home_lv_ic_pause);
            }
            access$getIvUpPlayControl$p = UpPlayerVideoView.access$getIvUpPlayControl$p(this.this$0);
            if (access$getIvUpPlayControl$p != null) {
                access$getIvUpPlayControl$p.setSelected(true);
            }
        } else if (access$getMCurrentState$p != 6) {
            access$getIvUpPlayControl$p = UpPlayerVideoView.access$getIvUpPlayControl$p(this.this$0);
            if (access$getIvUpPlayControl$p != null) {
                access$getIvUpPlayControl$p.setImageResource(R.mipmap.home_lv_ic_play);
            }
            access$getIvUpPlayControl$p = UpPlayerVideoView.access$getIvUpPlayControl$p(this.this$0);
            if (access$getIvUpPlayControl$p != null) {
                access$getIvUpPlayControl$p.setSelected(false);
            }
        } else {
            View access$getMStartButton$p = UpPlayerVideoView.access$getMStartButton$p(this.this$0);
            if (access$getMStartButton$p != null) {
                access$getIvUpPlayControl$p = (ImageView) access$getMStartButton$p;
                if (access$getIvUpPlayControl$p != null) {
                    access$getIvUpPlayControl$p.setImageResource(R.mipmap.player_ic_replay);
                }
                access$getIvUpPlayControl$p = UpPlayerVideoView.access$getIvUpPlayControl$p(this.this$0);
                if (access$getIvUpPlayControl$p != null) {
                    access$getIvUpPlayControl$p.setImageResource(R.mipmap.home_lv_ic_replay);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
        }
    }

    public void syncState() {
        this.this$0.hideAllWidget();
    }
}
