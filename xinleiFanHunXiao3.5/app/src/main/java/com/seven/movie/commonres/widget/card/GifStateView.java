package com.seven.movie.commonres.widget.card;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
public class GifStateView extends FrameLayout {
    public static final int GIF_STATE_HIDDEN = 5;
    public static final int GIF_STATE_LOADING = 2;
    public static final int GIF_STATE_NORMAL = 1;
    public static final int GIF_STATE_PLAY = 3;
    public static final int GIF_STATE_RELEASE = 4;
    public static final int GIF_STATE_RETRY = 7;
    public static final int GIF_STATE_SHOW = 6;
    private IGifState iGifState;
    private ImageView ivGifState;
    private LinearLayout llGifStateContainer;
    private AnimatorSet mAnimatorSet;
    private AnimationDrawable mFrameAnim;
    private int mGifState = 1;
    private ObjectAnimator objectAnimator;

    /* loaded from: classes10.dex */
    public interface IGifState {
        void loadView();
    }

    public GifStateView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        LayoutInflater.from(context).inflate(C4053R.C4060layout.view_gif_state, (ViewGroup) this, true);
        this.llGifStateContainer = (LinearLayout) findViewById(C4053R.C4058id.ll_gif_state_container);
        this.ivGifState = (ImageView) findViewById(C4053R.C4058id.iv_gif_state);
        this.ivGifState.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.card.GifStateView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (GifStateView.this.iGifState != null && GifStateView.this.mGifState == 1) {
                    GifStateView.this.iGifState.loadView();
                }
            }
        });
        normalGif();
    }

    public void normalGif() {
        this.mGifState = 1;
        setVisibility(0);
        AnimationDrawable animationDrawable = this.mFrameAnim;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
        AnimatorSet animatorSet = this.mAnimatorSet;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.mAnimatorSet.end();
            this.mAnimatorSet.cancel();
        }
        this.ivGifState.setBackgroundResource(0);
        this.llGifStateContainer.setBackgroundResource(0);
        this.ivGifState.setImageResource(C4053R.mipmap.home_cover_icon_play);
    }

    public void loadingGif() {
        this.mGifState = 2;
        this.ivGifState.setImageResource(C4053R.mipmap.common_loading_center);
        this.objectAnimator = ObjectAnimator.ofFloat(this.ivGifState, "rotation", 0.0f, 360.0f).setDuration(1000L);
        this.objectAnimator.setInterpolator(new LinearInterpolator());
        this.objectAnimator.setRepeatCount(-1);
        this.objectAnimator.setRepeatMode(1);
        this.mAnimatorSet = new AnimatorSet();
        this.mAnimatorSet.play(this.objectAnimator);
        this.mAnimatorSet.start();
    }

    public void playGif() {
        if (this.mGifState == 2) {
            this.mGifState = 3;
            AnimatorSet animatorSet = this.mAnimatorSet;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                this.mAnimatorSet.end();
                this.mAnimatorSet.cancel();
            }
            this.llGifStateContainer.setBackgroundResource(0);
            this.ivGifState.setImageResource(0);
        }
    }

    public void hidden() {
        releaseGif();
        this.llGifStateContainer.setVisibility(8);
        this.llGifStateContainer.invalidate();
    }

    public void show() {
        releaseGif();
        normalGif();
        this.llGifStateContainer.setVisibility(0);
        this.llGifStateContainer.invalidate();
    }

    public void showRetryState() {
        releaseGif();
        this.ivGifState.setBackgroundResource(0);
        this.llGifStateContainer.setBackgroundResource(0);
        this.ivGifState.setImageResource(C4053R.mipmap.home_cover_icon_play);
    }

    public void releaseGif() {
        AnimationDrawable animationDrawable = this.mFrameAnim;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
        AnimatorSet animatorSet = this.mAnimatorSet;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.mAnimatorSet.end();
            this.mAnimatorSet.cancel();
        }
        if (this.ivGifState != null) {
            normalGif();
        }
    }

    public void setiGifState(IGifState iGifState) {
        this.iGifState = iGifState;
    }
}
