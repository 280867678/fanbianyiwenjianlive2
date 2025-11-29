package com.seven.movie.commonres.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.widget.HLWNestedScrollView;

/* loaded from: classes10.dex */
public class ScrollViewController {
    public static final int MAX_HEIGHT = 44;
    private Activity mActivity;
    private ImageView mImageView;
    private Runnable mRunnable;
    private HLWNestedScrollView nestedScrollView;
    private RelativeLayout rlSet;
    private TextView tvTitle;
    private View vLine;
    private Handler mHandler = new Handler();
    private boolean isStop = true;

    public ScrollViewController(Activity activity, HLWNestedScrollView hLWNestedScrollView, ImageView imageView, TextView textView, RelativeLayout relativeLayout, View view) {
        this.nestedScrollView = hLWNestedScrollView;
        this.mImageView = imageView;
        this.mActivity = activity;
        this.tvTitle = textView;
        this.rlSet = relativeLayout;
        this.vLine = view;
        initRunable();
        initScrollView();
    }

    public void initScrollView() {
        final int dpToPixel = (int) DeviceUtils.dpToPixel(this.mActivity, 44.0f);
        this.nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.seven.movie.commonres.utils.ScrollViewController.1
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                if (ScrollViewController.this.isStop) {
                    AnimationUtil.startMoveToRight(ScrollViewController.this.mImageView, 4, 400);
                }
                if (i2 > i4) {
                    ScrollViewController.this.isStop = false;
                    ScrollViewController.this.removeRunable();
                } else if (i2 < i4) {
                    ScrollViewController.this.isStop = false;
                    ScrollViewController.this.removeRunable();
                }
                if (nestedScrollView.getScrollY() > 0 && nestedScrollView.getScrollY() < dpToPixel) {
                    float scrollY = nestedScrollView.getScrollY() / dpToPixel;
                    ScrollViewController.this.rlSet.setBackgroundColor(ContextCompat.getColor(ScrollViewController.this.mActivity, C4053R.C4056color.lv_background));
                    ScrollViewController.this.rlSet.setAlpha(scrollY);
                    ScrollViewController.this.tvTitle.setVisibility(0);
                    ScrollViewController.this.vLine.setVisibility(8);
                } else if (nestedScrollView.getScrollY() >= dpToPixel) {
                    ScrollViewController.this.rlSet.setAlpha(1.0f);
                } else if (nestedScrollView.getScrollY() == 0) {
                    ScrollViewController.this.rlSet.setBackgroundColor(ContextCompat.getColor(ScrollViewController.this.mActivity, C4053R.C4056color.transparent));
                    ScrollViewController.this.rlSet.setAlpha(1.0f);
                    ScrollViewController.this.tvTitle.setVisibility(8);
                    ScrollViewController.this.vLine.setVisibility(8);
                } else {
                    ScrollViewController.this.rlSet.setBackgroundColor(ContextCompat.getColor(ScrollViewController.this.mActivity, C4053R.C4056color.transparent));
                    ScrollViewController.this.rlSet.setAlpha(1.0f);
                    ScrollViewController.this.tvTitle.setVisibility(8);
                    ScrollViewController.this.vLine.setVisibility(8);
                }
            }
        });
        this.nestedScrollView.setScrollListener(new HLWNestedScrollView.ScrollListener() { // from class: com.seven.movie.commonres.utils.ScrollViewController.2
            @Override // com.seven.movie.commonres.widget.HLWNestedScrollView.ScrollListener
            public void stopScroller() {
                if (!ScrollViewController.this.isStop) {
                    ScrollViewController.this.mHandler.postDelayed(ScrollViewController.this.mRunnable, 400L);
                }
                ScrollViewController.this.isStop = true;
            }
        });
    }

    public void removeRunable() {
        Runnable runnable;
        Handler handler = this.mHandler;
        if (handler != null && (runnable = this.mRunnable) != null) {
            handler.removeCallbacks(runnable);
        }
    }

    public void initRunable() {
        this.mRunnable = new Runnable() { // from class: com.seven.movie.commonres.utils.-$$Lambda$ScrollViewController$y47zJKbc2fdMiQth-749qICwp7E
            @Override // java.lang.Runnable
            public final void run() {
                ScrollViewController.this.lambda$initRunable$0$ScrollViewController();
            }
        };
    }

    public /* synthetic */ void lambda$initRunable$0$ScrollViewController() {
        AnimationUtil.startMoveToLeft(this.mImageView, 4, 800, new AnimatorListenerAdapter() { // from class: com.seven.movie.commonres.utils.ScrollViewController.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
            }
        });
    }
}
