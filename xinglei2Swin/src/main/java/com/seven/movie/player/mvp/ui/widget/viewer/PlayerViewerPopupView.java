package com.seven.movie.player.mvp.ui.widget.viewer;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.transition.ChangeBounds;
import androidx.transition.ChangeImageTransform;
import androidx.transition.ChangeTransform;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.interfaces.OnDragChangeListener;
import com.lxj.xpopup.interfaces.OnSrcViewUpdateListener;
import com.lxj.xpopup.photoview.OnMatrixChangedListener;
import com.lxj.xpopup.photoview.PhotoView;
import com.lxj.xpopup.util.XPopupUtils;
import com.lxj.xpopup.widget.BlankView;
import com.lxj.xpopup.widget.HackyViewPager;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.player.R;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

public class PlayerViewerPopupView extends BasePopupView implements OnDragChangeListener, OnClickListener {
    protected ArgbEvaluator argbEvaluator = new ArgbEvaluator();
    protected int bgColor = Color.rgb(32, 36, 46);
    protected FrameLayout container = ((FrameLayout) findViewById(R.id.container));
    protected View customView;
    protected boolean isInfinite = false;
    protected boolean isShowIndicator = true;
    protected boolean isShowPlaceholder = false;
    protected boolean isShowSaveBtn = true;
    protected HackyViewPager pager;
    protected PlayerViewContainer photoViewContainer;
    protected int placeholderColor = -1;
    protected int placeholderRadius = -1;
    protected int placeholderStrokeColor = -1;
    protected BlankView placeholderView;
    protected int position;
    protected Rect rect = null;
    protected PhotoView snapshotView;
    protected ImageView srcView;
    protected OnSrcViewUpdateListener srcViewUpdateListener;
    protected TextView tv_pager_indicator;
    protected TextView tv_save;
    protected List<Object> urls = new ArrayList();
    private PreVideoView videoView;

    public class PhotoViewAdapter extends PagerAdapter {
        public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
            return obj == view;
        }

        public int getCount() {
            PlayerViewerPopupView playerViewerPopupView = PlayerViewerPopupView.this;
            return playerViewerPopupView.isInfinite ? LockFreeTaskQueueCore.MAX_CAPACITY_MASK : playerViewerPopupView.urls.size();
        }

        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.video_viewer_pop, null, false);
            PlayerViewerPopupView.this.videoView = (PreVideoView) inflate.findViewById(R.id.pre_video_view);
            PlayerViewerPopupView.this.videoView.setOnMatrixChangeListener(new OnMatrixChangedListener() {
                public void onMatrixChanged(RectF rectF) {
                    if (PlayerViewerPopupView.this.snapshotView != null) {
                        rectF = new Matrix();
                        PlayerViewerPopupView.this.videoView.getSuppMatrix(rectF);
                        PlayerViewerPopupView.this.snapshotView.setSuppMatrix(rectF);
                    }
                }
            });
            inflate.setOnClickListener(new OnClickListener() {
                public void onClick(View view) {
                    PlayerViewerPopupView.this.dismiss();
                }
            });
            viewGroup.addView(inflate);
            viewGroup = PlayerViewerPopupView.this;
            List list = viewGroup.urls;
            if (viewGroup.isInfinite != null) {
                i %= list.size();
            }
            PlayerViewerPopupView.this.videoView.playUrl(SessionManager.getDefault().getVideoHost(list.get(i).toString()), true, null);
            return inflate;
        }

        public void destroyItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
            viewGroup.removeView((View) obj);
        }
    }

    protected void doAfterShow() {
    }

    public int getAnimationDuration() {
        return 0;
    }

    public void onClick(View view) {
    }

    public PlayerViewerPopupView(@NonNull Context context) {
        super(context);
        if (getImplLayoutId() > 0) {
            this.customView = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), this.container, false);
            this.customView.setVisibility(4);
            this.customView.setAlpha(0.0f);
            this.container.addView(this.customView);
        }
    }

    protected int getPopupLayoutId() {
        return R.layout.video_viewer_popup_view;
    }

    protected void initPopupContent() {
        super.initPopupContent();
        this.tv_pager_indicator = (TextView) findViewById(R.id.tv_pager_indicator);
        this.tv_save = (TextView) findViewById(R.id.tv_save);
        this.placeholderView = (BlankView) findViewById(R.id.placeholderView);
        this.photoViewContainer = (PlayerViewContainer) findViewById(R.id.photoViewContainer);
        this.photoViewContainer.setOnDragChangeListener(this);
        this.pager = (HackyViewPager) findViewById(R.id.pager);
        this.pager.setAdapter(new PhotoViewAdapter());
        this.pager.setCurrentItem(this.position);
        this.pager.setVisibility(4);
        addOrUpdateSnapshot();
        if (this.isInfinite) {
            this.pager.setOffscreenPageLimit(this.urls.size() / 2);
        }
        this.pager.addOnPageChangeListener(new SimpleOnPageChangeListener() {
            public void onPageSelected(int i) {
                PlayerViewerPopupView playerViewerPopupView = PlayerViewerPopupView.this;
                playerViewerPopupView.position = i;
                playerViewerPopupView.showPagerIndicator();
            }
        });
        if (!this.isShowIndicator) {
            this.tv_pager_indicator.setVisibility(8);
        }
        if (this.isShowSaveBtn) {
            this.tv_save.setOnClickListener(this);
        } else {
            this.tv_save.setVisibility(8);
        }
    }

    private void setupPlaceholder() {
        this.placeholderView.setVisibility(this.isShowPlaceholder ? 0 : 4);
        if (this.isShowPlaceholder) {
            int i = this.placeholderColor;
            if (i != -1) {
                this.placeholderView.color = i;
            }
            i = this.placeholderRadius;
            if (i != -1) {
                this.placeholderView.radius = i;
            }
            i = this.placeholderStrokeColor;
            if (i != -1) {
                this.placeholderView.strokeColor = i;
            }
            XPopupUtils.setWidthHeight(this.placeholderView, this.rect.width(), this.rect.height());
            this.placeholderView.setTranslationX((float) this.rect.left);
            this.placeholderView.setTranslationY((float) this.rect.top);
            this.placeholderView.invalidate();
        }
    }

    private void showPagerIndicator() {
        if (this.urls.size() > 1) {
            int size = this.isInfinite ? this.position % this.urls.size() : this.position;
            TextView textView = this.tv_pager_indicator;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(size + 1);
            stringBuilder.append("/");
            stringBuilder.append(this.urls.size());
            textView.setText(stringBuilder.toString());
        }
        if (this.isShowSaveBtn) {
            this.tv_save.setVisibility(0);
        }
    }

    private void addOrUpdateSnapshot() {
        if (this.srcView != null) {
            if (this.snapshotView == null) {
                this.snapshotView = new PhotoView(getContext());
                this.photoViewContainer.addView(this.snapshotView);
                this.snapshotView.setScaleType(this.srcView.getScaleType());
                this.snapshotView.setTranslationX((float) this.rect.left);
                this.snapshotView.setTranslationY((float) this.rect.top);
                XPopupUtils.setWidthHeight(this.snapshotView, this.rect.width(), this.rect.height());
            }
            setupPlaceholder();
            this.snapshotView.setImageDrawable(this.srcView.getDrawable());
        }
    }

    public void doShowAnimation() {
        if (this.srcView == null) {
            this.photoViewContainer.setBackgroundColor(this.bgColor);
            this.pager.setVisibility(0);
            showPagerIndicator();
            this.photoViewContainer.isReleasing = false;
            super.doAfterShow();
            return;
        }
        this.photoViewContainer.isReleasing = true;
        View view = this.customView;
        if (view != null) {
            view.setVisibility(0);
        }
        this.snapshotView.setVisibility(0);
        this.snapshotView.post(new Runnable() {
            public void run() {
                TransitionManager.beginDelayedTransition((ViewGroup) PlayerViewerPopupView.this.snapshotView.getParent(), new TransitionSet().setDuration((long) PlayerViewerPopupView.this.getDuration()).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()).setInterpolator(new FastOutSlowInInterpolator()).addListener(new TransitionListenerAdapter() {
                    public void onTransitionEnd(@NonNull Transition transition) {
                        PlayerViewerPopupView.this.pager.setVisibility(0);
                        PlayerViewerPopupView.this.snapshotView.setVisibility(4);
                        PlayerViewerPopupView.this.showPagerIndicator();
                        transition = PlayerViewerPopupView.this;
                        transition.photoViewContainer.isReleasing = false;
                        super.doAfterShow();
                    }
                }));
                PlayerViewerPopupView.this.snapshotView.setTranslationY(0.0f);
                PlayerViewerPopupView.this.snapshotView.setTranslationX(0.0f);
                PlayerViewerPopupView.this.snapshotView.setScaleType(ScaleType.FIT_CENTER);
                PlayerViewerPopupView playerViewerPopupView = PlayerViewerPopupView.this;
                XPopupUtils.setWidthHeight(playerViewerPopupView.snapshotView, playerViewerPopupView.photoViewContainer.getWidth(), PlayerViewerPopupView.this.photoViewContainer.getHeight());
                playerViewerPopupView = PlayerViewerPopupView.this;
                playerViewerPopupView.animateShadowBg(playerViewerPopupView.bgColor);
                View view = PlayerViewerPopupView.this.customView;
                if (view != null) {
                    view.animate().alpha(1.0f).setDuration((long) PlayerViewerPopupView.this.getDuration()).start();
                }
            }
        });
    }

    private void animateShadowBg(final int i) {
        final int color = ((ColorDrawable) this.photoViewContainer.getBackground()).getColor();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PlayerViewerPopupView playerViewerPopupView = PlayerViewerPopupView.this;
                playerViewerPopupView.photoViewContainer.setBackgroundColor(((Integer) playerViewerPopupView.argbEvaluator.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(color), Integer.valueOf(i))).intValue());
            }
        });
        ofFloat.setDuration((long) getDuration()).setInterpolator(new LinearInterpolator());
        ofFloat.start();
    }

    private int getDuration() {
        return XPopup.getAnimationDuration() + 60;
    }

    public void doDismissAnimation() {
        if (this.srcView == null) {
            this.photoViewContainer.setBackgroundColor(0);
            doAfterDismiss();
            this.pager.setVisibility(4);
            this.placeholderView.setVisibility(4);
            return;
        }
        this.tv_pager_indicator.setVisibility(4);
        this.tv_save.setVisibility(4);
        this.pager.setVisibility(4);
        this.photoViewContainer.isReleasing = true;
        this.snapshotView.setVisibility(0);
        this.snapshotView.post(new Runnable() {
            public void run() {
                TransitionManager.beginDelayedTransition((ViewGroup) PlayerViewerPopupView.this.snapshotView.getParent(), new TransitionSet().setDuration((long) PlayerViewerPopupView.this.getDuration()).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()).setInterpolator(new FastOutSlowInInterpolator()).addListener(new TransitionListenerAdapter() {
                    public void onTransitionEnd(@NonNull Transition transition) {
                        if (PlayerViewerPopupView.this.videoView != null) {
                            PlayerViewerPopupView.this.videoView.release();
                        }
                        PlayerViewerPopupView.this.doAfterDismiss();
                        PlayerViewerPopupView.this.pager.setVisibility(4);
                        PlayerViewerPopupView.this.snapshotView.setVisibility(0);
                        PlayerViewerPopupView.this.pager.setScaleX(1.0f);
                        PlayerViewerPopupView.this.pager.setScaleY(1.0f);
                        PlayerViewerPopupView.this.snapshotView.setScaleX(1.0f);
                        PlayerViewerPopupView.this.snapshotView.setScaleY(1.0f);
                        PlayerViewerPopupView.this.placeholderView.setVisibility(4);
                    }
                }));
                PlayerViewerPopupView.this.snapshotView.setScaleX(1.0f);
                PlayerViewerPopupView.this.snapshotView.setScaleY(1.0f);
                PlayerViewerPopupView playerViewerPopupView = PlayerViewerPopupView.this;
                playerViewerPopupView.snapshotView.setTranslationY((float) playerViewerPopupView.rect.top);
                playerViewerPopupView = PlayerViewerPopupView.this;
                playerViewerPopupView.snapshotView.setTranslationX((float) playerViewerPopupView.rect.left);
                playerViewerPopupView = PlayerViewerPopupView.this;
                playerViewerPopupView.snapshotView.setScaleType(playerViewerPopupView.srcView.getScaleType());
                playerViewerPopupView = PlayerViewerPopupView.this;
                XPopupUtils.setWidthHeight(playerViewerPopupView.snapshotView, playerViewerPopupView.rect.width(), PlayerViewerPopupView.this.rect.height());
                PlayerViewerPopupView.this.animateShadowBg(0);
                View view = PlayerViewerPopupView.this.customView;
                if (view != null) {
                    view.animate().alpha(0.0f).setDuration((long) PlayerViewerPopupView.this.getDuration()).setListener(new AnimatorListenerAdapter() {
                        public void onAnimationEnd(Animator animator) {
                            super.onAnimationEnd(animator);
                            animator = PlayerViewerPopupView.this.customView;
                            if (animator != null) {
                                animator.setVisibility(4);
                            }
                        }
                    }).start();
                }
            }
        });
    }

    public void dismiss() {
        if (this.popupStatus == PopupStatus.Show) {
            this.popupStatus = PopupStatus.Dismissing;
            doDismissAnimation();
        }
    }

    public PlayerViewerPopupView setImageUrls(List<Object> list) {
        this.urls = list;
        return this;
    }

    public PlayerViewerPopupView setSrcViewUpdateListener(OnSrcViewUpdateListener onSrcViewUpdateListener) {
        this.srcViewUpdateListener = onSrcViewUpdateListener;
        return this;
    }

    public PlayerViewerPopupView isShowPlaceholder(boolean z) {
        this.isShowPlaceholder = z;
        return this;
    }

    public PlayerViewerPopupView isShowIndicator(boolean z) {
        this.isShowIndicator = z;
        return this;
    }

    public PlayerViewerPopupView isShowSaveButton(boolean z) {
        this.isShowSaveBtn = z;
        return this;
    }

    public PlayerViewerPopupView isInfinite(boolean z) {
        this.isInfinite = z;
        return this;
    }

    public PlayerViewerPopupView setPlaceholderColor(int i) {
        this.placeholderColor = i;
        return this;
    }

    public PlayerViewerPopupView setPlaceholderRadius(int i) {
        this.placeholderRadius = i;
        return this;
    }

    public PlayerViewerPopupView setPlaceholderStrokeColor(int i) {
        this.placeholderStrokeColor = i;
        return this;
    }

    public PlayerViewerPopupView setSingleSrcView(ImageView imageView, Object obj) {
        if (this.urls == null) {
            this.urls = new ArrayList();
        }
        this.urls.clear();
        this.urls.add(obj);
        setSrcView(imageView, null);
        return this;
    }

    public PlayerViewerPopupView setSrcView(ImageView imageView, int i) {
        this.srcView = imageView;
        this.position = i;
        if (imageView != null) {
            i = new int[2];
            this.srcView.getLocationInWindow(i);
            this.rect = new Rect(i[0], i[1], i[0] + imageView.getWidth(), i[1] + imageView.getHeight());
        }
        return this;
    }

    public void updateSrcView(ImageView imageView) {
        setSrcView(imageView, this.position);
        addOrUpdateSnapshot();
    }

    public void onRelease() {
        dismiss();
    }

    public void onDragChange(int i, float f, float f2) {
        f = 1.0f - f2;
        this.tv_pager_indicator.setAlpha(f);
        i = this.customView;
        if (i != 0) {
            i.setAlpha(f);
        }
        if (this.isShowSaveBtn != 0) {
            this.tv_save.setAlpha(f);
        }
        this.photoViewContainer.setBackgroundColor(((Integer) this.argbEvaluator.evaluate(f2 * 0.8f, Integer.valueOf(this.bgColor), Integer.valueOf(0))).intValue());
    }

    protected void onDismiss() {
        super.onDismiss();
        this.srcView = null;
        this.srcViewUpdateListener = null;
    }
}
