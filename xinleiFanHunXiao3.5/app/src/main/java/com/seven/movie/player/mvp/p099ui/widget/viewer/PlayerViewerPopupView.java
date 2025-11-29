package com.seven.movie.player.mvp.p099ui.widget.viewer;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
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
import androidx.viewpager.widget.ViewPager;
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
import com.seven.movie.player.C5255R;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* renamed from: com.seven.movie.player.mvp.ui.widget.viewer.PlayerViewerPopupView */
/* loaded from: classes3.dex */
public class PlayerViewerPopupView extends BasePopupView implements OnDragChangeListener, View.OnClickListener {
    protected View customView;
    protected HackyViewPager pager;
    protected PlayerViewContainer photoViewContainer;
    protected BlankView placeholderView;
    protected int position;
    protected PhotoView snapshotView;
    protected ImageView srcView;
    protected OnSrcViewUpdateListener srcViewUpdateListener;
    protected TextView tv_pager_indicator;
    protected TextView tv_save;
    private PreVideoView videoView;
    protected ArgbEvaluator argbEvaluator = new ArgbEvaluator();
    protected List<Object> urls = new ArrayList();
    protected Rect rect = null;
    protected boolean isShowPlaceholder = false;
    protected int placeholderColor = -1;
    protected int placeholderStrokeColor = -1;
    protected int placeholderRadius = -1;
    protected boolean isShowSaveBtn = true;
    protected boolean isShowIndicator = true;
    protected boolean isInfinite = false;
    protected int bgColor = Color.rgb(32, 36, 46);
    protected FrameLayout container = (FrameLayout) findViewById(C5255R.C5260id.container);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void doAfterShow() {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getAnimationDuration() {
        return 0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public PlayerViewerPopupView(@NonNull Context context) {
        super(context);
        if (getImplLayoutId() > 0) {
            this.customView = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.container, false);
            this.customView.setVisibility(4);
            this.customView.setAlpha(0.0f);
            this.container.addView(this.customView);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return C5255R.C5262layout.video_viewer_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void initPopupContent() {
        super.initPopupContent();
        this.tv_pager_indicator = (TextView) findViewById(C5255R.C5260id.tv_pager_indicator);
        this.tv_save = (TextView) findViewById(C5255R.C5260id.tv_save);
        this.placeholderView = (BlankView) findViewById(C5255R.C5260id.placeholderView);
        this.photoViewContainer = (PlayerViewContainer) findViewById(C5255R.C5260id.photoViewContainer);
        this.photoViewContainer.setOnDragChangeListener(this);
        this.pager = (HackyViewPager) findViewById(C5255R.C5260id.pager);
        this.pager.setAdapter(new PhotoViewAdapter());
        this.pager.setCurrentItem(this.position);
        this.pager.setVisibility(4);
        addOrUpdateSnapshot();
        if (this.isInfinite) {
            this.pager.setOffscreenPageLimit(this.urls.size() / 2);
        }
        this.pager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.seven.movie.player.mvp.ui.widget.viewer.PlayerViewerPopupView.1
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                PlayerViewerPopupView playerViewerPopupView = PlayerViewerPopupView.this;
                playerViewerPopupView.position = i;
                playerViewerPopupView.showPagerIndicator();
            }
        });
        if (!this.isShowIndicator) {
            this.tv_pager_indicator.setVisibility(8);
        }
        if (!this.isShowSaveBtn) {
            this.tv_save.setVisibility(8);
        } else {
            this.tv_save.setOnClickListener(this);
        }
    }

    private void setupPlaceholder() {
        this.placeholderView.setVisibility(this.isShowPlaceholder ? 0 : 4);
        if (this.isShowPlaceholder) {
            int i = this.placeholderColor;
            if (i != -1) {
                this.placeholderView.color = i;
            }
            int i2 = this.placeholderRadius;
            if (i2 != -1) {
                this.placeholderView.radius = i2;
            }
            int i3 = this.placeholderStrokeColor;
            if (i3 != -1) {
                this.placeholderView.strokeColor = i3;
            }
            XPopupUtils.setWidthHeight(this.placeholderView, this.rect.width(), this.rect.height());
            this.placeholderView.setTranslationX(this.rect.left);
            this.placeholderView.setTranslationY(this.rect.top);
            this.placeholderView.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPagerIndicator() {
        if (this.urls.size() > 1) {
            int size = this.isInfinite ? this.position % this.urls.size() : this.position;
            TextView textView = this.tv_pager_indicator;
            textView.setText((size + 1) + "/" + this.urls.size());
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
                this.snapshotView.setTranslationX(this.rect.left);
                this.snapshotView.setTranslationY(this.rect.top);
                XPopupUtils.setWidthHeight(this.snapshotView, this.rect.width(), this.rect.height());
            }
            setupPlaceholder();
            this.snapshotView.setImageDrawable(this.srcView.getDrawable());
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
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
        this.snapshotView.post(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.viewer.PlayerViewerPopupView.2
            @Override // java.lang.Runnable
            public void run() {
                TransitionManager.beginDelayedTransition((ViewGroup) PlayerViewerPopupView.this.snapshotView.getParent(), new TransitionSet().setDuration(PlayerViewerPopupView.this.getDuration()).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()).setInterpolator((TimeInterpolator) new FastOutSlowInInterpolator()).addListener((Transition.TransitionListener) new TransitionListenerAdapter() { // from class: com.seven.movie.player.mvp.ui.widget.viewer.PlayerViewerPopupView.2.1
                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    public void onTransitionEnd(@NonNull Transition transition) {
                        PlayerViewerPopupView.this.pager.setVisibility(0);
                        PlayerViewerPopupView.this.snapshotView.setVisibility(4);
                        PlayerViewerPopupView.this.showPagerIndicator();
                        PlayerViewerPopupView playerViewerPopupView = PlayerViewerPopupView.this;
                        playerViewerPopupView.photoViewContainer.isReleasing = false;
                        RunnableC54152.super.doAfterShow();
                    }
                }));
                PlayerViewerPopupView.this.snapshotView.setTranslationY(0.0f);
                PlayerViewerPopupView.this.snapshotView.setTranslationX(0.0f);
                PlayerViewerPopupView.this.snapshotView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                PlayerViewerPopupView playerViewerPopupView = PlayerViewerPopupView.this;
                XPopupUtils.setWidthHeight(playerViewerPopupView.snapshotView, playerViewerPopupView.photoViewContainer.getWidth(), PlayerViewerPopupView.this.photoViewContainer.getHeight());
                PlayerViewerPopupView playerViewerPopupView2 = PlayerViewerPopupView.this;
                playerViewerPopupView2.animateShadowBg(playerViewerPopupView2.bgColor);
                View view2 = PlayerViewerPopupView.this.customView;
                if (view2 != null) {
                    view2.animate().alpha(1.0f).setDuration(PlayerViewerPopupView.this.getDuration()).start();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateShadowBg(final int i) {
        final int color = ((ColorDrawable) this.photoViewContainer.getBackground()).getColor();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.player.mvp.ui.widget.viewer.PlayerViewerPopupView.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PlayerViewerPopupView playerViewerPopupView = PlayerViewerPopupView.this;
                playerViewerPopupView.photoViewContainer.setBackgroundColor(((Integer) playerViewerPopupView.argbEvaluator.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(color), Integer.valueOf(i))).intValue());
            }
        });
        ofFloat.setDuration(getDuration()).setInterpolator(new LinearInterpolator());
        ofFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getDuration() {
        return XPopup.getAnimationDuration() + 60;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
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
        this.snapshotView.post(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.viewer.PlayerViewerPopupView.4
            @Override // java.lang.Runnable
            public void run() {
                TransitionManager.beginDelayedTransition((ViewGroup) PlayerViewerPopupView.this.snapshotView.getParent(), new TransitionSet().setDuration(PlayerViewerPopupView.this.getDuration()).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()).setInterpolator((TimeInterpolator) new FastOutSlowInInterpolator()).addListener((Transition.TransitionListener) new TransitionListenerAdapter() { // from class: com.seven.movie.player.mvp.ui.widget.viewer.PlayerViewerPopupView.4.1
                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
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
                playerViewerPopupView.snapshotView.setTranslationY(playerViewerPopupView.rect.top);
                PlayerViewerPopupView playerViewerPopupView2 = PlayerViewerPopupView.this;
                playerViewerPopupView2.snapshotView.setTranslationX(playerViewerPopupView2.rect.left);
                PlayerViewerPopupView playerViewerPopupView3 = PlayerViewerPopupView.this;
                playerViewerPopupView3.snapshotView.setScaleType(playerViewerPopupView3.srcView.getScaleType());
                PlayerViewerPopupView playerViewerPopupView4 = PlayerViewerPopupView.this;
                XPopupUtils.setWidthHeight(playerViewerPopupView4.snapshotView, playerViewerPopupView4.rect.width(), PlayerViewerPopupView.this.rect.height());
                PlayerViewerPopupView.this.animateShadowBg(0);
                View view = PlayerViewerPopupView.this.customView;
                if (view != null) {
                    view.animate().alpha(0.0f).setDuration(PlayerViewerPopupView.this.getDuration()).setListener(new AnimatorListenerAdapter() { // from class: com.seven.movie.player.mvp.ui.widget.viewer.PlayerViewerPopupView.4.2
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            super.onAnimationEnd(animator);
                            View view2 = PlayerViewerPopupView.this.customView;
                            if (view2 != null) {
                                view2.setVisibility(4);
                            }
                        }
                    }).start();
                }
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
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
        setSrcView(imageView, 0);
        return this;
    }

    public PlayerViewerPopupView setSrcView(ImageView imageView, int i) {
        this.srcView = imageView;
        this.position = i;
        if (imageView != null) {
            int[] iArr = new int[2];
            this.srcView.getLocationInWindow(iArr);
            this.rect = new Rect(iArr[0], iArr[1], iArr[0] + imageView.getWidth(), iArr[1] + imageView.getHeight());
        }
        return this;
    }

    public void updateSrcView(ImageView imageView) {
        setSrcView(imageView, this.position);
        addOrUpdateSnapshot();
    }

    @Override // com.lxj.xpopup.interfaces.OnDragChangeListener
    public void onRelease() {
        dismiss();
    }

    @Override // com.lxj.xpopup.interfaces.OnDragChangeListener
    public void onDragChange(int i, float f, float f2) {
        float f3 = 1.0f - f2;
        this.tv_pager_indicator.setAlpha(f3);
        View view = this.customView;
        if (view != null) {
            view.setAlpha(f3);
        }
        if (this.isShowSaveBtn) {
            this.tv_save.setAlpha(f3);
        }
        this.photoViewContainer.setBackgroundColor(((Integer) this.argbEvaluator.evaluate(f2 * 0.8f, Integer.valueOf(this.bgColor), 0)).intValue());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        this.srcView = null;
        this.srcViewUpdateListener = null;
    }

    /* renamed from: com.seven.movie.player.mvp.ui.widget.viewer.PlayerViewerPopupView$PhotoViewAdapter */
    /* loaded from: classes3.dex */
    public class PhotoViewAdapter extends PagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
            return obj == view;
        }

        public PhotoViewAdapter() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            PlayerViewerPopupView playerViewerPopupView = PlayerViewerPopupView.this;
            return playerViewerPopupView.isInfinite ? LockFreeTaskQueueCore.MAX_CAPACITY_MASK : playerViewerPopupView.urls.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C5255R.C5262layout.video_viewer_pop, (ViewGroup) null, false);
            PlayerViewerPopupView.this.videoView = (PreVideoView) inflate.findViewById(C5255R.C5260id.pre_video_view);
            PlayerViewerPopupView.this.videoView.setOnMatrixChangeListener(new OnMatrixChangedListener() { // from class: com.seven.movie.player.mvp.ui.widget.viewer.PlayerViewerPopupView.PhotoViewAdapter.1
                @Override // com.lxj.xpopup.photoview.OnMatrixChangedListener
                public void onMatrixChanged(RectF rectF) {
                    if (PlayerViewerPopupView.this.snapshotView != null) {
                        Matrix matrix = new Matrix();
                        PlayerViewerPopupView.this.videoView.getSuppMatrix(matrix);
                        PlayerViewerPopupView.this.snapshotView.setSuppMatrix(matrix);
                    }
                }
            });
            inflate.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.viewer.PlayerViewerPopupView.PhotoViewAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    PlayerViewerPopupView.this.dismiss();
                }
            });
            viewGroup.addView(inflate);
            PlayerViewerPopupView playerViewerPopupView = PlayerViewerPopupView.this;
            List<Object> list = playerViewerPopupView.urls;
            if (playerViewerPopupView.isInfinite) {
                i %= list.size();
            }
            PlayerViewerPopupView.this.videoView.playUrl(SessionManager.getDefault().getVideoHost(list.get(i).toString()), true, null);
            return inflate;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
            viewGroup.removeView((View) obj);
        }
    }
}
