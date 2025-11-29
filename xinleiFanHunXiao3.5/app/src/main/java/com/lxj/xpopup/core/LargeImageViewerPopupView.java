package com.lxj.xpopup.core;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.ChangeBounds;
import androidx.transition.ChangeImageTransform;
import androidx.transition.ChangeTransform;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import androidx.viewpager.widget.ViewPager;
import com.lxj.xpopup.C3278R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.adapter.LargeImageViewAdapter;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.interfaces.OnDragChangeListener;
import com.lxj.xpopup.interfaces.OnSrcLViewUpdateListener;
import com.lxj.xpopup.interfaces.XPopupLargeImageLoader;
import com.lxj.xpopup.photoview.PhotoView;
import com.lxj.xpopup.util.XPopupUtils;
import com.lxj.xpopup.widget.BlankView;
import com.lxj.xpopup.widget.HackyViewPager;
import com.lxj.xpopup.widget.LargeImageViewerContainer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class LargeImageViewerPopupView extends BasePopupView implements OnDragChangeListener, View.OnClickListener {
    protected View customView;
    protected XPopupLargeImageLoader imageLoader;
    protected IndicatorAdapter indicatorAdapter;
    protected HackyViewPager pager;
    protected LargeImageViewerContainer photoViewContainer;
    protected BlankView placeholderView;
    protected int position;
    protected RecyclerView rvIndicator;
    protected PhotoView snapshotView;
    protected ImageView srcView;
    protected OnSrcLViewUpdateListener srcViewUpdateListener;
    protected TextView tv_pager_indicator;
    protected TextView tv_save;
    protected ArgbEvaluator argbEvaluator = new ArgbEvaluator();
    protected List<Object> urls = new ArrayList();
    protected Rect rect = null;
    protected boolean isShowPlaceholder = false;
    protected int placeholderColor = -1;
    protected int placeholderStrokeColor = -1;
    protected int placeholderRadius = -1;
    protected boolean isShowSaveBtn = true;
    protected boolean isShowIndicator = true;
    protected boolean isCircleIndicator = true;
    protected boolean isInfinite = false;
    protected int bgColor = Color.rgb(32, 36, 46);
    protected FrameLayout container = (FrameLayout) findViewById(C3278R.C3283id.container);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void doAfterShow() {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getAnimationDuration() {
        return 0;
    }

    protected void save() {
    }

    public LargeImageViewerPopupView(@NonNull Context context) {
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
        return C3278R.C3285layout._xpopup_big_image_viewer_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void initPopupContent() {
        super.initPopupContent();
        this.tv_pager_indicator = (TextView) findViewById(C3278R.C3283id.tv_pager_indicator);
        this.rvIndicator = (RecyclerView) findViewById(C3278R.C3283id.rv_indicator);
        this.rvIndicator.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.indicatorAdapter = new IndicatorAdapter(this.urls.size(), this.position);
        this.rvIndicator.setAdapter(this.indicatorAdapter);
        this.tv_save = (TextView) findViewById(C3278R.C3283id.tv_save);
        this.placeholderView = (BlankView) findViewById(C3278R.C3283id.placeholderView);
        this.photoViewContainer = (LargeImageViewerContainer) findViewById(C3278R.C3283id.photoViewContainer);
        this.photoViewContainer.setOnDragChangeListener(this);
        this.pager = (HackyViewPager) findViewById(C3278R.C3283id.pager);
        this.pager.setAdapter(new LargeImageViewAdapter(this.urls, this.imageLoader));
        this.pager.setCurrentItem(this.position);
        this.pager.setVisibility(4);
        addOrUpdateSnapshot();
        if (this.isInfinite) {
            this.pager.setOffscreenPageLimit(this.urls.size() / 2);
        }
        this.pager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.lxj.xpopup.core.LargeImageViewerPopupView.1
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                LargeImageViewerPopupView largeImageViewerPopupView = LargeImageViewerPopupView.this;
                largeImageViewerPopupView.position = i;
                largeImageViewerPopupView.showPagerIndicator();
                LargeImageViewerPopupView largeImageViewerPopupView2 = LargeImageViewerPopupView.this;
                OnSrcLViewUpdateListener onSrcLViewUpdateListener = largeImageViewerPopupView2.srcViewUpdateListener;
                if (onSrcLViewUpdateListener != null) {
                    onSrcLViewUpdateListener.onSrcViewUpdate(largeImageViewerPopupView2, i);
                }
            }
        });
        if (!this.isShowIndicator) {
            this.tv_pager_indicator.setVisibility(8);
        }
        if (!this.isCircleIndicator) {
            this.rvIndicator.setVisibility(8);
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
            this.indicatorAdapter.selectPosition = this.position;
            this.indicatorAdapter.notifyDataSetChanged();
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
        this.snapshotView.post(new Runnable() { // from class: com.lxj.xpopup.core.LargeImageViewerPopupView.2
            @Override // java.lang.Runnable
            public void run() {
                TransitionManager.beginDelayedTransition((ViewGroup) LargeImageViewerPopupView.this.snapshotView.getParent(), new TransitionSet().setDuration(LargeImageViewerPopupView.this.getDuration()).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()).setInterpolator((TimeInterpolator) new FastOutSlowInInterpolator()).addListener((Transition.TransitionListener) new TransitionListenerAdapter() { // from class: com.lxj.xpopup.core.LargeImageViewerPopupView.2.1
                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    public void onTransitionEnd(@NonNull Transition transition) {
                        LargeImageViewerPopupView.this.pager.setVisibility(0);
                        LargeImageViewerPopupView.this.snapshotView.setVisibility(4);
                        LargeImageViewerPopupView.this.showPagerIndicator();
                        LargeImageViewerPopupView largeImageViewerPopupView = LargeImageViewerPopupView.this;
                        largeImageViewerPopupView.photoViewContainer.isReleasing = false;
                        RunnableC33322.super.doAfterShow();
                    }
                }));
                LargeImageViewerPopupView.this.snapshotView.setTranslationY(0.0f);
                LargeImageViewerPopupView.this.snapshotView.setTranslationX(0.0f);
                LargeImageViewerPopupView.this.snapshotView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                LargeImageViewerPopupView largeImageViewerPopupView = LargeImageViewerPopupView.this;
                XPopupUtils.setWidthHeight(largeImageViewerPopupView.snapshotView, largeImageViewerPopupView.photoViewContainer.getWidth(), LargeImageViewerPopupView.this.photoViewContainer.getHeight());
                LargeImageViewerPopupView largeImageViewerPopupView2 = LargeImageViewerPopupView.this;
                largeImageViewerPopupView2.animateShadowBg(largeImageViewerPopupView2.bgColor);
                View view2 = LargeImageViewerPopupView.this.customView;
                if (view2 != null) {
                    view2.animate().alpha(1.0f).setDuration(LargeImageViewerPopupView.this.getDuration()).start();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateShadowBg(final int i) {
        final int color = ((ColorDrawable) this.photoViewContainer.getBackground()).getColor();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lxj.xpopup.core.LargeImageViewerPopupView.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LargeImageViewerPopupView largeImageViewerPopupView = LargeImageViewerPopupView.this;
                largeImageViewerPopupView.photoViewContainer.setBackgroundColor(((Integer) largeImageViewerPopupView.argbEvaluator.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(color), Integer.valueOf(i))).intValue());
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
        this.snapshotView.post(new Runnable() { // from class: com.lxj.xpopup.core.LargeImageViewerPopupView.4
            @Override // java.lang.Runnable
            public void run() {
                TransitionManager.beginDelayedTransition((ViewGroup) LargeImageViewerPopupView.this.snapshotView.getParent(), new TransitionSet().setDuration(LargeImageViewerPopupView.this.getDuration()).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()).setInterpolator((TimeInterpolator) new FastOutSlowInInterpolator()).addListener((Transition.TransitionListener) new TransitionListenerAdapter() { // from class: com.lxj.xpopup.core.LargeImageViewerPopupView.4.1
                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    public void onTransitionEnd(@NonNull Transition transition) {
                        LargeImageViewerPopupView.this.doAfterDismiss();
                        LargeImageViewerPopupView.this.pager.setVisibility(4);
                        LargeImageViewerPopupView.this.snapshotView.setVisibility(0);
                        LargeImageViewerPopupView.this.pager.setScaleX(1.0f);
                        LargeImageViewerPopupView.this.pager.setScaleY(1.0f);
                        LargeImageViewerPopupView.this.snapshotView.setScaleX(1.0f);
                        LargeImageViewerPopupView.this.snapshotView.setScaleY(1.0f);
                        LargeImageViewerPopupView.this.placeholderView.setVisibility(4);
                    }
                }));
                LargeImageViewerPopupView.this.snapshotView.setScaleX(1.0f);
                LargeImageViewerPopupView.this.snapshotView.setScaleY(1.0f);
                LargeImageViewerPopupView largeImageViewerPopupView = LargeImageViewerPopupView.this;
                largeImageViewerPopupView.snapshotView.setTranslationY(largeImageViewerPopupView.rect.top);
                LargeImageViewerPopupView largeImageViewerPopupView2 = LargeImageViewerPopupView.this;
                largeImageViewerPopupView2.snapshotView.setTranslationX(largeImageViewerPopupView2.rect.left);
                LargeImageViewerPopupView largeImageViewerPopupView3 = LargeImageViewerPopupView.this;
                largeImageViewerPopupView3.snapshotView.setScaleType(largeImageViewerPopupView3.srcView.getScaleType());
                LargeImageViewerPopupView largeImageViewerPopupView4 = LargeImageViewerPopupView.this;
                XPopupUtils.setWidthHeight(largeImageViewerPopupView4.snapshotView, largeImageViewerPopupView4.rect.width(), LargeImageViewerPopupView.this.rect.height());
                LargeImageViewerPopupView.this.animateShadowBg(0);
                View view = LargeImageViewerPopupView.this.customView;
                if (view != null) {
                    view.animate().alpha(0.0f).setDuration(LargeImageViewerPopupView.this.getDuration()).setListener(new AnimatorListenerAdapter() { // from class: com.lxj.xpopup.core.LargeImageViewerPopupView.4.2
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            super.onAnimationEnd(animator);
                            View view2 = LargeImageViewerPopupView.this.customView;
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

    public LargeImageViewerPopupView setImageUrls(List<Object> list) {
        this.urls = list;
        return this;
    }

    public LargeImageViewerPopupView setSrcViewUpdateListener(OnSrcLViewUpdateListener onSrcLViewUpdateListener) {
        this.srcViewUpdateListener = onSrcLViewUpdateListener;
        return this;
    }

    public LargeImageViewerPopupView setXPopupImageLoader(XPopupLargeImageLoader xPopupLargeImageLoader) {
        this.imageLoader = xPopupLargeImageLoader;
        return this;
    }

    public LargeImageViewerPopupView isShowPlaceholder(boolean z) {
        this.isShowPlaceholder = z;
        return this;
    }

    public LargeImageViewerPopupView isShowIndicator(boolean z) {
        this.isShowIndicator = z;
        return this;
    }

    public LargeImageViewerPopupView isShowCircleIndicator(boolean z) {
        this.isCircleIndicator = z;
        return this;
    }

    public LargeImageViewerPopupView isShowSaveButton(boolean z) {
        this.isShowSaveBtn = z;
        return this;
    }

    public LargeImageViewerPopupView isInfinite(boolean z) {
        this.isInfinite = z;
        return this;
    }

    public LargeImageViewerPopupView setPlaceholderColor(int i) {
        this.placeholderColor = i;
        return this;
    }

    public LargeImageViewerPopupView setPlaceholderRadius(int i) {
        this.placeholderRadius = i;
        return this;
    }

    public LargeImageViewerPopupView setPlaceholderStrokeColor(int i) {
        this.placeholderStrokeColor = i;
        return this;
    }

    public LargeImageViewerPopupView setSingleSrcView(ImageView imageView, Object obj) {
        if (this.urls == null) {
            this.urls = new ArrayList();
        }
        this.urls.clear();
        this.urls.add(obj);
        setSrcView(imageView, 0);
        return this;
    }

    public LargeImageViewerPopupView setSrcView(ImageView imageView, int i) {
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
        XPopupLargeImageLoader xPopupLargeImageLoader = this.imageLoader;
        if (xPopupLargeImageLoader != null) {
            xPopupLargeImageLoader.releaseMemory(getContext());
        }
        super.onDismiss();
        this.srcView = null;
        this.srcViewUpdateListener = null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.tv_save) {
            save();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes7.dex */
    public static class IndicatorAdapter extends RecyclerView.Adapter<IndicatorViewHolder> {
        private int indicatorCount;
        private int selectPosition;

        public IndicatorAdapter(int i, int i2) {
            this.indicatorCount = i;
            this.selectPosition = i2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public IndicatorViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new IndicatorViewHolder((ImageView) LayoutInflater.from(viewGroup.getContext()).inflate(C3278R.C3285layout._indicator, viewGroup, false));
        }

        public void onBindViewHolder(@NonNull IndicatorViewHolder indicatorViewHolder, int i) {
            int i2 = C3278R.C3282drawable._white_point;
            if (this.selectPosition != i) {
                i2 = C3278R.C3282drawable._grey_point;
            }
            indicatorViewHolder.indicatorView.setImageResource(i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.indicatorCount;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes7.dex */
    public static class IndicatorViewHolder extends RecyclerView.ViewHolder {
        public ImageView indicatorView;

        public IndicatorViewHolder(@NonNull View view) {
            super(view);
            this.indicatorView = (ImageView) view.findViewById(C3278R.C3283id.iv_indicator);
        }
    }
}
