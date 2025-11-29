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
import androidx.core.widget.NestedScrollView.OnScrollChangeListener;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.widget.HLWNestedScrollView;
import com.seven.movie.commonres.widget.HLWNestedScrollView.ScrollListener;

public class ScrollViewController {
    public static final int MAX_HEIGHT = 44;
    private boolean isStop = true;
    private Activity mActivity;
    private Handler mHandler = new Handler();
    private ImageView mImageView;
    private Runnable mRunnable;
    private HLWNestedScrollView nestedScrollView;
    private RelativeLayout rlSet;
    private TextView tvTitle;
    private View vLine;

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
        this.nestedScrollView.setOnScrollChangeListener(new OnScrollChangeListener() {
            public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                if (ScrollViewController.this.isStop != 0) {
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
                    nestedScrollView = ((float) nestedScrollView.getScrollY()) / ((float) dpToPixel);
                    ScrollViewController.this.rlSet.setBackgroundColor(ContextCompat.getColor(ScrollViewController.this.mActivity, R$color.lv_background));
                    ScrollViewController.this.rlSet.setAlpha(nestedScrollView);
                    ScrollViewController.this.tvTitle.setVisibility(0);
                    ScrollViewController.this.vLine.setVisibility(8);
                } else if (nestedScrollView.getScrollY() >= dpToPixel) {
                    ScrollViewController.this.rlSet.setAlpha(1.0f);
                } else if (nestedScrollView.getScrollY() == null) {
                    ScrollViewController.this.rlSet.setBackgroundColor(ContextCompat.getColor(ScrollViewController.this.mActivity, R$color.transparent));
                    ScrollViewController.this.rlSet.setAlpha(1.0f);
                    ScrollViewController.this.tvTitle.setVisibility(8);
                    ScrollViewController.this.vLine.setVisibility(8);
                } else {
                    ScrollViewController.this.rlSet.setBackgroundColor(ContextCompat.getColor(ScrollViewController.this.mActivity, R$color.transparent));
                    ScrollViewController.this.rlSet.setAlpha(1.0f);
                    ScrollViewController.this.tvTitle.setVisibility(8);
                    ScrollViewController.this.vLine.setVisibility(8);
                }
            }
        });
        this.nestedScrollView.setScrollListener(new ScrollListener() {
            public void stopScroller() {
                if (!ScrollViewController.this.isStop) {
                    ScrollViewController.this.mHandler.postDelayed(ScrollViewController.this.mRunnable, 400);
                }
                ScrollViewController.this.isStop = true;
            }
        });
    }

    public void removeRunable() {
        Handler handler = this.mHandler;
        if (handler != null) {
            Runnable runnable = this.mRunnable;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
        }
    }

    public void initRunable() {
        this.mRunnable = new -$$Lambda$ScrollViewController$y47zJKbc2fdMiQth-749qICwp7E();
    }

    public /* synthetic */ void lambda$initRunable$0$ScrollViewController() {
        AnimationUtil.startMoveToLeft(this.mImageView, 4, 800, new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
            }
        });
    }
}
