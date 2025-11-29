package com.seven.movie.commonres.widget.floatView.slide;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import com.alipay.sdk.widget.C1065j;
import com.seven.movie.commonres.widget.floatView.WidgetExtensionsKt;
import com.seven.movie.commonres.widget.floatView.refresh.RefreshViewLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.seamless.xhtml.XHTMLElement;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u0000 12\u00020\u0001:\u00011B#\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\u0010\u0007J$\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u000e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\tJ\b\u0010\u001e\u001a\u00020\u0006H\u0002J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\tH\u0002J\u0006\u0010!\u001a\u00020\u0006J\u0012\u0010\"\u001a\u00020\u00062\b\b\u0002\u0010#\u001a\u00020\u0013H\u0002J\u0006\u0010$\u001a\u00020\u0013J\u000e\u0010%\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010&\u001a\u00020\u0006J\u0006\u0010'\u001a\u00020\u0006J\u0016\u0010(\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010)\u001a\u00020\tJ\u0006\u0010*\u001a\u00020\u0006J\u0006\u0010+\u001a\u00020\u0006J\u0006\u0010,\u001a\u00020\u0006J\u000e\u0010-\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\tJ\u001a\u0010.\u001a\u00020\u00062\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\u0012J\b\u0010/\u001a\u00020\u0006H\u0002J\b\u00100\u001a\u00020\u0006H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, m104d2 = {"Lcom/seven/movie/commonres/widget/floatView/slide/RefreshPresenter;", "", "refreshView", "Lkotlin/Function0;", "Lcom/seven/movie/commonres/widget/floatView/refresh/RefreshViewLayout;", "updateCallback", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "containerHeight", "", "<set-?>", "height", "getHeight", "()I", "hideRefreshAnimator", "Landroid/animation/Animator;", "offset", "onRefreshListener", "Lkotlin/Function1;", "", "refreshByPull", "refreshing", "animateToHeight", "targetHeight", "duration", "", "listener", "Landroid/animation/Animator$AnimatorListener;", "canStopNonTouch", "dy", "cancelHideRefreshAnimation", "changeHeight", XHTMLElement.XPATH_PREFIX, "finishRefresh", "hideRefreshIfNeed", "force", "isVisible", "onContainerHeightReady", "onDetach", "onLayout", "onScroll", "type", "onStartScroll", "onStopScroll", C1065j.f703l, "setOffset", "setOnRefreshListener", "startRefresh", "tryStartRefresh", "Companion", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class RefreshPresenter {
    private static final long ANIM_DURATION = 200;
    public static final Companion Companion = new Companion(null);
    private static final DecelerateInterpolator DECELERATE = new DecelerateInterpolator();
    private static final int HIDE_REFRESH_DURATION = 150;
    private int containerHeight;
    private int height;
    private Animator hideRefreshAnimator;
    private int offset;
    private Function1<? super Boolean, Unit> onRefreshListener;
    private boolean refreshByPull = true;
    private final Function0<RefreshViewLayout> refreshView;
    private boolean refreshing;
    private final Function0<Unit> updateCallback;

    public final boolean canStopNonTouch(int i) {
        return i < 0;
    }

    public RefreshPresenter(@NotNull Function0<RefreshViewLayout> refreshView, @NotNull Function0<Unit> updateCallback) {
        Intrinsics.checkNotNullParameter(refreshView, "refreshView");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        this.refreshView = refreshView;
        this.updateCallback = updateCallback;
    }

    public final int getHeight() {
        return this.height;
    }

    public final boolean isVisible() {
        return this.height > 0;
    }

    public final void onLayout() {
        changeHeight(this.height);
    }

    public final void onDetach() {
        cancelHideRefreshAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeHeight(int i) {
        this.height = i;
        RefreshViewLayout invoke = this.refreshView.invoke();
        if (invoke != null) {
            invoke.updateVisibleHeight(i);
            invoke.offsetTopAndBottom(((this.offset + i) - invoke.getHeight()) - invoke.getTop());
        }
        this.updateCallback.invoke();
    }

    public final void setOffset(int i) {
        this.offset = i;
        changeHeight(this.height);
    }

    public final void onContainerHeightReady(int i) {
        this.containerHeight = i;
        RefreshViewLayout invoke = this.refreshView.invoke();
        if (invoke != null) {
            invoke.onContainerHeightReady(i);
        }
    }

    public final void onStartScroll() {
        cancelHideRefreshAnimation();
    }

    public final int onScroll(int i, int i2) {
        int i3;
        int i4;
        RefreshViewLayout invoke = this.refreshView.invoke();
        if (invoke == null) {
            return 0;
        }
        int height = invoke.getHeight();
        if (i < 0) {
            if (i2 != 0 || (i4 = this.height) >= height) {
                return 0;
            }
            i3 = Math.max(i, -(height - i4));
            changeHeight((int) (this.height - (i3 / invoke.getDampFactor(this.containerHeight))));
        } else if (i <= 0) {
            return 0;
        } else {
            i3 = Math.min(i, this.height);
            changeHeight(this.height - i3);
        }
        return i3;
    }

    public final void onStopScroll() {
        tryStartRefresh();
        hideRefreshIfNeed$default(this, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tryStartRefresh() {
        RefreshViewLayout invoke = this.refreshView.invoke();
        if (invoke != null && invoke.canRefresh()) {
            startRefresh();
        }
    }

    private final void startRefresh() {
        if (!this.refreshing) {
            this.refreshing = true;
            Function1<? super Boolean, Unit> function1 = this.onRefreshListener;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(this.refreshByPull));
            }
            this.refreshByPull = true;
        }
    }

    static /* synthetic */ void hideRefreshIfNeed$default(RefreshPresenter refreshPresenter, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        refreshPresenter.hideRefreshIfNeed(z);
    }

    private final void hideRefreshIfNeed(boolean z) {
        int i;
        if (isVisible()) {
            final RefreshViewLayout invoke = this.refreshView.invoke();
            if (invoke != null) {
                Animator.AnimatorListener animatorListener = null;
                if (this.height < invoke.getHeightCanRefresh() || invoke.isRestore() || z) {
                    animatorListener = new Animator.AnimatorListener() { // from class: com.seven.movie.commonres.widget.floatView.slide.RefreshPresenter$hideRefreshIfNeed$1$1
                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(@Nullable Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationRepeat(@Nullable Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationStart(@NotNull Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            RefreshViewLayout.this.restore();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(@NotNull Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            RefreshViewLayout.this.reset();
                        }
                    };
                    i = 0;
                } else {
                    i = invoke.getHeightCanRefresh();
                }
                animateToHeight(i, ((Math.abs(i - this.height) * HIDE_REFRESH_DURATION) / invoke.getHeight()) + HIDE_REFRESH_DURATION, animatorListener);
                return;
            }
            return;
        }
        RefreshViewLayout invoke2 = this.refreshView.invoke();
        if (invoke2 != null) {
            invoke2.reset();
        }
    }

    static /* synthetic */ void animateToHeight$default(RefreshPresenter refreshPresenter, int i, long j, Animator.AnimatorListener animatorListener, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            animatorListener = null;
        }
        refreshPresenter.animateToHeight(i, j, animatorListener);
    }

    private final void animateToHeight(int i, final long j, final Animator.AnimatorListener animatorListener) {
        if (this.refreshView.invoke() != null && i != this.height) {
            cancelHideRefreshAnimation();
            ValueAnimator ofInt = ValueAnimator.ofInt(this.height, i);
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.commonres.widget.floatView.slide.RefreshPresenter$animateToHeight$$inlined$apply$lambda$1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it2) {
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    Object animatedValue = it2.getAnimatedValue();
                    if (animatedValue != null) {
                        RefreshPresenter.this.changeHeight(((Integer) animatedValue).intValue());
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
            });
            ofInt.setInterpolator(DECELERATE);
            Intrinsics.checkNotNullExpressionValue(ofInt, "this");
            ofInt.setDuration(j);
            if (animatorListener != null) {
                ofInt.addListener(animatorListener);
            }
            ofInt.start();
            Unit unit = Unit.INSTANCE;
            this.hideRefreshAnimator = ofInt;
        }
    }

    private final void cancelHideRefreshAnimation() {
        Animator animator = this.hideRefreshAnimator;
        if (animator != null) {
            WidgetExtensionsKt.cancel(animator, true);
            this.hideRefreshAnimator = null;
        }
    }

    public final void setOnRefreshListener(@NotNull Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onRefreshListener = listener;
    }

    public final void refresh() {
        RefreshViewLayout invoke = this.refreshView.invoke();
        if (invoke != null) {
            Integer valueOf = Integer.valueOf(invoke.getHeightCanRefresh());
            if (!(valueOf.intValue() > 0)) {
                valueOf = null;
            }
            if (valueOf != null) {
                animateToHeight(valueOf.intValue(), ANIM_DURATION, new Animator.AnimatorListener() { // from class: com.seven.movie.commonres.widget.floatView.slide.RefreshPresenter$refresh$$inlined$also$lambda$1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(@NotNull Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(@NotNull Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(@NotNull Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(@NotNull Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        RefreshPresenter.this.tryStartRefresh();
                    }
                });
                this.refreshByPull = false;
            }
        }
    }

    public final void finishRefresh() {
        hideRefreshIfNeed(true);
        this.refreshing = false;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/commonres/widget/floatView/slide/RefreshPresenter$Companion;", "", "()V", "ANIM_DURATION", "", "DECELERATE", "Landroid/view/animation/DecelerateInterpolator;", "HIDE_REFRESH_DURATION", "", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
