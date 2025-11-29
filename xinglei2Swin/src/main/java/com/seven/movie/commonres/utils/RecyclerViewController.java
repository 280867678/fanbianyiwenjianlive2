package com.seven.movie.commonres.utils;

import android.animation.Animator;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.widget.anim.CancelAnimatorListenerAdapter;

public class RecyclerViewController {
    public static final int MAX_HEIGHT = 44;
    private boolean isBottom = false;
    private boolean isGameCenter;
    private boolean isMyTitle;
    private boolean isStop = true;
    private boolean isTop = false;
    private Handler mHandler = new Handler();
    ImageView mImageView;
    RecyclerView mRecyclerView;
    private Runnable mRunnable;
    private RelativeLayout rlSet;
    private int totailDy = 0;
    private TextView tvTitle;
    private View vLine;

    public RecyclerViewController(RecyclerView recyclerView, ImageView imageView, boolean z) {
        this.mRecyclerView = recyclerView;
        this.mImageView = imageView;
        this.isGameCenter = z;
        imageView.setVisibility(0);
        initRecyclerViewScollListener();
        initRunable();
    }

    public RecyclerViewController(RecyclerView recyclerView, boolean z, boolean z2, TextView textView, RelativeLayout relativeLayout, View view) {
        this.mRecyclerView = recyclerView;
        this.isGameCenter = z;
        this.isMyTitle = z2;
        this.tvTitle = textView;
        this.rlSet = relativeLayout;
        this.vLine = view;
        initRecyclerViewScollListener();
        initRunable();
    }

    public void initRecyclerViewScollListener() {
        this.mRecyclerView.addOnScrollListener(new OnScrollListener() {
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if ((RecyclerViewController.this.isBottom == null && RecyclerViewController.this.isTop == null) || RecyclerViewController.this.isStop == null) {
                    if (i == 0) {
                        RecyclerViewController.this.mHandler.postDelayed(RecyclerViewController.this.mRunnable, 400);
                    }
                }
            }

            public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (recyclerView.canScrollVertically(-1) == 0) {
                    RecyclerViewController.this.isTop = true;
                } else if (recyclerView.canScrollVertically(1) == null) {
                    RecyclerViewController.this.isBottom = true;
                } else if (i2 < 0) {
                    RecyclerViewController.this.scrollStatus();
                    RecyclerViewController.this.isBottom = false;
                } else if (i2 > 0) {
                    RecyclerViewController.this.scrollStatus();
                    RecyclerViewController.this.isTop = false;
                }
                if (RecyclerViewController.this.isMyTitle != null) {
                    recyclerView = RecyclerViewController.this;
                    recyclerView.totailDy = recyclerView.totailDy + i2;
                    recyclerView = (int) DeviceUtils.dpToPixel(AppManager.getAppManager().getTopActivity(), 1110441984);
                    if (RecyclerViewController.this.totailDy > 0 && RecyclerViewController.this.totailDy < recyclerView) {
                        i = ((float) RecyclerViewController.this.totailDy) / ((float) recyclerView);
                        RecyclerViewController.this.rlSet.setBackgroundColor(ContextCompat.getColor(AppManager.getAppManager().getTopActivity(), R$color.lv_background));
                        RecyclerViewController.this.rlSet.setAlpha(i);
                        RecyclerViewController.this.tvTitle.setVisibility(0);
                        RecyclerViewController.this.vLine.setVisibility(8);
                    } else if (RecyclerViewController.this.totailDy >= recyclerView) {
                        RecyclerViewController.this.rlSet.setAlpha(1.0f);
                    } else if (RecyclerViewController.this.totailDy == null) {
                        RecyclerViewController.this.rlSet.setBackgroundColor(ContextCompat.getColor(AppManager.getAppManager().getTopActivity(), R$color.transparent));
                        RecyclerViewController.this.rlSet.setAlpha(1.0f);
                        RecyclerViewController.this.tvTitle.setVisibility(8);
                        RecyclerViewController.this.vLine.setVisibility(8);
                    } else {
                        RecyclerViewController.this.rlSet.setBackgroundColor(ContextCompat.getColor(AppManager.getAppManager().getTopActivity(), R$color.transparent));
                        RecyclerViewController.this.rlSet.setAlpha(1.0f);
                        RecyclerViewController.this.tvTitle.setVisibility(8);
                        RecyclerViewController.this.vLine.setVisibility(8);
                    }
                }
            }
        });
    }

    public void scrollStatus() {
        if (this.isStop) {
            View view = this.mImageView;
            if (view != null) {
                AnimationUtil.startMoveToRight(view, getShowWith(), 400);
                this.isStop = false;
            }
        }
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
        this.mRunnable = new Runnable() {
            public void run() {
                RecyclerViewController recyclerViewController = RecyclerViewController.this;
                View view = recyclerViewController.mImageView;
                if (view != null) {
                    AnimationUtil.startMoveToLeft(view, recyclerViewController.getShowWith(), RecyclerViewController.this.getIconBackDuration(), new CancelAnimatorListenerAdapter() {
                        public void onAnimationEnd(Animator animator) {
                            super.onAnimationEnd(animator);
                            RecyclerViewController.this.isStop = true;
                        }
                    });
                }
            }
        };
    }

    public int getShowWith() {
        return this.isMyTitle ? 4 : 3;
    }

    public int getIconBackDuration() {
        return this.isMyTitle ? 800 : 400;
    }
}
