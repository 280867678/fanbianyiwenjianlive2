package com.seven.movie.commonres.widget.floatView.slide;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import com.seven.movie.commonres.widget.floatView.WidgetExtensionsKt;
import com.seven.movie.commonres.widget.floatView.refresh.RefreshViewLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u0000 12\u00020\u0001:\u00011B#\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\u0010\u0007J$\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u000e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\tJ\b\u0010\u001e\u001a\u00020\u0006H\u0002J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\tH\u0002J\u0006\u0010!\u001a\u00020\u0006J\u0012\u0010\"\u001a\u00020\u00062\b\b\u0002\u0010#\u001a\u00020\u0013H\u0002J\u0006\u0010$\u001a\u00020\u0013J\u000e\u0010%\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010&\u001a\u00020\u0006J\u0006\u0010'\u001a\u00020\u0006J\u0016\u0010(\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010)\u001a\u00020\tJ\u0006\u0010*\u001a\u00020\u0006J\u0006\u0010+\u001a\u00020\u0006J\u0006\u0010,\u001a\u00020\u0006J\u000e\u0010-\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\tJ\u001a\u0010.\u001a\u00020\u00062\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\u0012J\b\u0010/\u001a\u00020\u0006H\u0002J\b\u00100\u001a\u00020\u0006H\u0002R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/seven/movie/commonres/widget/floatView/slide/RefreshPresenter;", "", "refreshView", "Lkotlin/Function0;", "Lcom/seven/movie/commonres/widget/floatView/refresh/RefreshViewLayout;", "updateCallback", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "containerHeight", "", "<set-?>", "height", "getHeight", "()I", "hideRefreshAnimator", "Landroid/animation/Animator;", "offset", "onRefreshListener", "Lkotlin/Function1;", "", "refreshByPull", "refreshing", "animateToHeight", "targetHeight", "duration", "", "listener", "Landroid/animation/Animator$AnimatorListener;", "canStopNonTouch", "dy", "cancelHideRefreshAnimation", "changeHeight", "h", "finishRefresh", "hideRefreshIfNeed", "force", "isVisible", "onContainerHeightReady", "onDetach", "onLayout", "onScroll", "type", "onStartScroll", "onStopScroll", "refresh", "setOffset", "setOnRefreshListener", "startRefresh", "tryStartRefresh", "Companion", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class RefreshPresenter {
    private static final long ANIM_DURATION = 200;
    public static final Companion Companion = new Companion();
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

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/seven/movie/commonres/widget/floatView/slide/RefreshPresenter$Companion;", "", "()V", "ANIM_DURATION", "", "DECELERATE", "Landroid/view/animation/DecelerateInterpolator;", "HIDE_REFRESH_DURATION", "", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

    public final boolean canStopNonTouch(int i) {
        return i < 0;
    }

    public RefreshPresenter(@NotNull Function0<RefreshViewLayout> function0, @NotNull Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(function0, "refreshView");
        Intrinsics.checkNotNullParameter(function02, "updateCallback");
        this.refreshView = function0;
        this.updateCallback = function02;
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

    private final void changeHeight(int i) {
        this.height = i;
        RefreshViewLayout refreshViewLayout = (RefreshViewLayout) this.refreshView.invoke();
        if (refreshViewLayout != null) {
            refreshViewLayout.updateVisibleHeight(i);
            refreshViewLayout.offsetTopAndBottom(((this.offset + i) - refreshViewLayout.getHeight()) - refreshViewLayout.getTop());
        }
        this.updateCallback.invoke();
    }

    public final void setOffset(int i) {
        this.offset = i;
        changeHeight(this.height);
    }

    public final void onContainerHeightReady(int i) {
        this.containerHeight = i;
        RefreshViewLayout refreshViewLayout = (RefreshViewLayout) this.refreshView.invoke();
        if (refreshViewLayout != null) {
            refreshViewLayout.onContainerHeightReady(i);
        }
    }

    public final void onStartScroll() {
        cancelHideRefreshAnimation();
    }

    public final int onScroll(int i, int i2) {
        RefreshViewLayout refreshViewLayout = (RefreshViewLayout) this.refreshView.invoke();
        if (refreshViewLayout == null) {
            return 0;
        }
        int height = refreshViewLayout.getHeight();
        if (i < 0) {
            if (i2 != 0) {
                return 0;
            }
            i2 = this.height;
            if (i2 >= height) {
                return 0;
            }
            i = Math.max(i, -(height - i2));
            changeHeight((int) (((float) this.height) - (((float) i) / refreshViewLayout.getDampFactor(this.containerHeight))));
        } else if (i <= 0) {
            return 0;
        } else {
            i = Math.min(i, this.height);
            changeHeight(this.height - i);
        }
        return i;
    }

    public final void onStopScroll() {
        tryStartRefresh();
        hideRefreshIfNeed$default(this, false, 1, null);
    }

    private final void tryStartRefresh() {
        RefreshViewLayout refreshViewLayout = (RefreshViewLayout) this.refreshView.invoke();
        if (refreshViewLayout != null && refreshViewLayout.canRefresh()) {
            startRefresh();
        }
    }

    private final void startRefresh() {
        if (!this.refreshing) {
            this.refreshing = true;
            Function1 function1 = this.onRefreshListener;
            if (function1 != null) {
                Unit unit = (Unit) function1.invoke(Boolean.valueOf(this.refreshByPull));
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
        if (isVisible()) {
            RefreshViewLayout refreshViewLayout = (RefreshViewLayout) this.refreshView.invoke();
            if (refreshViewLayout != null) {
                AnimatorListener animatorListener = null;
                if (this.height >= refreshViewLayout.getHeightCanRefresh() && !refreshViewLayout.isRestore()) {
                    if (!z) {
                        z = refreshViewLayout.getHeightCanRefresh();
                        animateToHeight(z, (long) (((Math.abs(z - this.height) * HIDE_REFRESH_DURATION) / refreshViewLayout.getHeight()) + HIDE_REFRESH_DURATION), animatorListener);
                        return;
                    }
                }
                animatorListener = new RefreshPresenter$hideRefreshIfNeed$1$1(refreshViewLayout);
                z = false;
                animateToHeight(z, (long) (((Math.abs(z - this.height) * HIDE_REFRESH_DURATION) / refreshViewLayout.getHeight()) + HIDE_REFRESH_DURATION), animatorListener);
                return;
            }
            return;
        }
        RefreshViewLayout refreshViewLayout2 = (RefreshViewLayout) this.refreshView.invoke();
        if (refreshViewLayout2 != null) {
            refreshViewLayout2.reset();
        }
    }

    static /* synthetic */ void animateToHeight$default(RefreshPresenter refreshPresenter, int i, long j, AnimatorListener animatorListener, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            animatorListener = null;
        }
        refreshPresenter.animateToHeight(i, j, animatorListener);
    }

    private final void animateToHeight(int i, long j, AnimatorListener animatorListener) {
        if (this.refreshView.invoke() != null && i != this.height) {
            cancelHideRefreshAnimation();
            i = ValueAnimator.ofInt(new int[]{this.height, i});
            i.addUpdateListener(new RefreshPresenter$animateToHeight$$inlined$apply$lambda$1(this, j, animatorListener));
            i.setInterpolator(DECELERATE);
            Intrinsics.checkNotNullExpressionValue(i, "this");
            i.setDuration(j);
            if (animatorListener != null) {
                i.addListener(animatorListener);
            }
            i.start();
            j = Unit.INSTANCE;
            this.hideRefreshAnimator = i;
        }
    }

    private final void cancelHideRefreshAnimation() {
        Animator animator = this.hideRefreshAnimator;
        if (animator != null) {
            WidgetExtensionsKt.cancel(animator, true);
            this.hideRefreshAnimator = null;
        }
    }

    public final void setOnRefreshListener(@NotNull Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "listener");
        this.onRefreshListener = function1;
    }

    public final void refresh() {
        RefreshViewLayout refreshViewLayout = (RefreshViewLayout) this.refreshView.invoke();
        if (refreshViewLayout != null) {
            Number valueOf = Integer.valueOf(refreshViewLayout.getHeightCanRefresh());
            if ((valueOf.intValue() > 0 ? 1 : null) == null) {
                valueOf = null;
            }
            if (valueOf != null) {
                animateToHeight(valueOf.intValue(), ANIM_DURATION, new RefreshPresenter$refresh$$inlined$also$lambda$1(this));
                this.refreshByPull = false;
            }
        }
    }

    public final void finishRefresh() {
        hideRefreshIfNeed(true);
        this.refreshing = false;
    }
}
