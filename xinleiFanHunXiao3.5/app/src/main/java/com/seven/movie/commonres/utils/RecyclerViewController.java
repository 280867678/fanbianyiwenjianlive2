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
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.widget.anim.CancelAnimatorListenerAdapter;

/* loaded from: classes10.dex */
public class RecyclerViewController {
    public static final int MAX_HEIGHT = 44;
    private boolean isGameCenter;
    private boolean isMyTitle;
    ImageView mImageView;
    RecyclerView mRecyclerView;
    private Runnable mRunnable;
    private RelativeLayout rlSet;
    private TextView tvTitle;
    private View vLine;
    private boolean isStop = true;
    private boolean isTop = false;
    private boolean isBottom = false;
    private Handler mHandler = new Handler();
    private int totailDy = 0;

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
        this.mRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.seven.movie.commonres.utils.RecyclerViewController.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (((!RecyclerViewController.this.isBottom && !RecyclerViewController.this.isTop) || !RecyclerViewController.this.isStop) && i == 0) {
                    RecyclerViewController.this.mHandler.postDelayed(RecyclerViewController.this.mRunnable, 400L);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (!recyclerView.canScrollVertically(-1)) {
                    RecyclerViewController.this.isTop = true;
                } else if (!recyclerView.canScrollVertically(1)) {
                    RecyclerViewController.this.isBottom = true;
                } else if (i2 < 0) {
                    RecyclerViewController.this.scrollStatus();
                    RecyclerViewController.this.isBottom = false;
                } else if (i2 > 0) {
                    RecyclerViewController.this.scrollStatus();
                    RecyclerViewController.this.isTop = false;
                }
                if (RecyclerViewController.this.isMyTitle) {
                    RecyclerViewController.this.totailDy += i2;
                    int dpToPixel = (int) DeviceUtils.dpToPixel(AppManager.getAppManager().getTopActivity(), 44.0f);
                    if (RecyclerViewController.this.totailDy > 0 && RecyclerViewController.this.totailDy < dpToPixel) {
                        RecyclerViewController.this.rlSet.setBackgroundColor(ContextCompat.getColor(AppManager.getAppManager().getTopActivity(), C4053R.C4056color.lv_background));
                        RecyclerViewController.this.rlSet.setAlpha(RecyclerViewController.this.totailDy / dpToPixel);
                        RecyclerViewController.this.tvTitle.setVisibility(0);
                        RecyclerViewController.this.vLine.setVisibility(8);
                    } else if (RecyclerViewController.this.totailDy >= dpToPixel) {
                        RecyclerViewController.this.rlSet.setAlpha(1.0f);
                    } else if (RecyclerViewController.this.totailDy == 0) {
                        RecyclerViewController.this.rlSet.setBackgroundColor(ContextCompat.getColor(AppManager.getAppManager().getTopActivity(), C4053R.C4056color.transparent));
                        RecyclerViewController.this.rlSet.setAlpha(1.0f);
                        RecyclerViewController.this.tvTitle.setVisibility(8);
                        RecyclerViewController.this.vLine.setVisibility(8);
                    } else {
                        RecyclerViewController.this.rlSet.setBackgroundColor(ContextCompat.getColor(AppManager.getAppManager().getTopActivity(), C4053R.C4056color.transparent));
                        RecyclerViewController.this.rlSet.setAlpha(1.0f);
                        RecyclerViewController.this.tvTitle.setVisibility(8);
                        RecyclerViewController.this.vLine.setVisibility(8);
                    }
                }
            }
        });
    }

    public void scrollStatus() {
        ImageView imageView;
        if (this.isStop && (imageView = this.mImageView) != null) {
            AnimationUtil.startMoveToRight(imageView, getShowWith(), 400);
            this.isStop = false;
        }
    }

    public void removeRunable() {
        Runnable runnable;
        Handler handler = this.mHandler;
        if (handler != null && (runnable = this.mRunnable) != null) {
            handler.removeCallbacks(runnable);
        }
    }

    public void initRunable() {
        this.mRunnable = new Runnable() { // from class: com.seven.movie.commonres.utils.RecyclerViewController.2
            @Override // java.lang.Runnable
            public void run() {
                RecyclerViewController recyclerViewController = RecyclerViewController.this;
                ImageView imageView = recyclerViewController.mImageView;
                if (imageView != null) {
                    AnimationUtil.startMoveToLeft(imageView, recyclerViewController.getShowWith(), RecyclerViewController.this.getIconBackDuration(), new CancelAnimatorListenerAdapter() { // from class: com.seven.movie.commonres.utils.RecyclerViewController.2.1
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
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
