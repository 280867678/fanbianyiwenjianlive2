package razerdp.basepopup;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.support.constraint.solver.widgets.analyzer.BasicMeasure;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import razerdp.basepopup.BasePopupWindow;
import razerdp.util.PopupUiUtils;
import razerdp.util.PopupUtils;
import razerdp.util.log.PopupLog;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public final class PopupDecorViewProxy extends ViewGroup implements PopupKeyboardStateChangeListener {
    private int childBottomMargin;
    private int childLeftMargin;
    private int childRightMargin;
    private int childTopMargin;
    private boolean lastVisibleState;
    private CheckAndCallAutoAnchorLocate mCheckAndCallAutoAnchorLocate;
    private Flag mFlag;
    private BasePopupHelper mHelper;
    private PopupMaskLayout mMaskLayout;
    private View mTarget;
    private Rect mTouchRect;
    private WindowManagerProxy mWindowManagerProxy;
    private int offset;
    private int originY;
    private ValueAnimator valueAnimator;
    private Rect viewRect;

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    private PopupDecorViewProxy(Context context) {
        this(context, null);
    }

    private PopupDecorViewProxy(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private PopupDecorViewProxy(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTouchRect = new Rect();
        this.mFlag = new Flag();
        this.viewRect = new Rect();
    }

    public static PopupDecorViewProxy create(Context context, WindowManagerProxy windowManagerProxy, BasePopupHelper basePopupHelper) {
        PopupDecorViewProxy popupDecorViewProxy = new PopupDecorViewProxy(context);
        popupDecorViewProxy.init(basePopupHelper, windowManagerProxy);
        return popupDecorViewProxy;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void init(BasePopupHelper basePopupHelper, WindowManagerProxy windowManagerProxy) {
        this.mWindowManagerProxy = windowManagerProxy;
        this.mHelper = basePopupHelper;
        this.mHelper.registerKeyboardStateChangeListener(this);
        setClipChildren(this.mHelper.isClipChildren());
        this.mMaskLayout = PopupMaskLayout.create(getContext(), this.mHelper);
        this.mFlag.flag = 0;
        if (!this.mHelper.isOutSideTouchable()) {
            setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            addViewInLayout(this.mMaskLayout, -1, new ViewGroup.LayoutParams(-1, -1));
            this.mMaskLayout.setOnTouchListener(new View.OnTouchListener() { // from class: razerdp.basepopup.PopupDecorViewProxy.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        return PopupDecorViewProxy.this.mHelper.isOutSideDismiss();
                    }
                    if (action != 1 || !PopupDecorViewProxy.this.mHelper.isOutSideDismiss()) {
                        return false;
                    }
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    if (PopupDecorViewProxy.this.mTarget != null) {
                        View findViewById = PopupDecorViewProxy.this.mTarget.findViewById(PopupDecorViewProxy.this.mHelper.getContentRootId());
                        if (findViewById == null) {
                            PopupDecorViewProxy.this.mTarget.getGlobalVisibleRect(PopupDecorViewProxy.this.mTouchRect);
                        } else {
                            findViewById.getGlobalVisibleRect(PopupDecorViewProxy.this.mTouchRect);
                        }
                    }
                    if (PopupDecorViewProxy.this.mTouchRect.contains(x, y)) {
                        return false;
                    }
                    PopupDecorViewProxy.this.mHelper.onOutSideTouch();
                    return false;
                }
            });
            return;
        }
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        Activity scanForActivity = PopupUtils.scanForActivity(getContext(), 15);
        if (scanForActivity != null) {
            checkAndClearDecorMaskLayout(scanForActivity);
            addMaskToDecor(scanForActivity.getWindow());
        }
    }

    private void checkAndClearDecorMaskLayout(Activity activity) {
        if (!(activity == null || activity.getWindow() == null)) {
            View decorView = activity.getWindow().getDecorView();
            if (decorView instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) decorView;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    if (childAt instanceof PopupMaskLayout) {
                        viewGroup.removeViewInLayout(childAt);
                    }
                }
            }
        }
    }

    private void addMaskToDecor(Window window) {
        View decorView = window == null ? null : window.getDecorView();
        if (!(decorView instanceof ViewGroup)) {
            PopupMaskLayout popupMaskLayout = this.mMaskLayout;
            if (popupMaskLayout != null) {
                popupMaskLayout.onDetachedFromWindow();
                this.mMaskLayout = null;
                return;
            }
            return;
        }
        ((ViewGroup) decorView).addView(this.mMaskLayout, -1, -1);
    }

    public void addPopupDecorView(View view, WindowManager.LayoutParams layoutParams) {
        View childAt;
        if (view != null) {
            if (getChildCount() == 2) {
                removeViewsInLayout(1, 1);
            }
            this.mTarget = view;
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
            layoutParams2.copyFrom(layoutParams);
            layoutParams2.x = 0;
            layoutParams2.y = 0;
            if (this.mHelper.getParaseFromXmlParams() == null) {
                View findContentView = findContentView(view);
                if (findContentView != null) {
                    if (!this.mHelper.isCustomMeasure()) {
                        if (layoutParams2.width <= 0) {
                            layoutParams2.width = findContentView.getMeasuredWidth() <= 0 ? this.mHelper.getPopupViewWidth() : findContentView.getMeasuredWidth();
                        }
                        if (layoutParams2.height <= 0) {
                            layoutParams2.height = findContentView.getMeasuredHeight() <= 0 ? this.mHelper.getPopupViewHeight() : findContentView.getMeasuredHeight();
                        }
                    } else {
                        layoutParams2.width = this.mHelper.getPopupViewWidth();
                        layoutParams2.height = this.mHelper.getPopupViewHeight();
                    }
                }
            } else {
                if ((view instanceof ViewGroup) && (childAt = ((ViewGroup) view).getChildAt(0)) != null) {
                    childAt.setLayoutParams(new FrameLayout.LayoutParams(this.mHelper.getParaseFromXmlParams()));
                }
                layoutParams2.width = this.mHelper.getPopupViewWidth();
                layoutParams2.height = this.mHelper.getPopupViewHeight();
                this.childLeftMargin = this.mHelper.getParaseFromXmlParams().leftMargin;
                this.childTopMargin = this.mHelper.getParaseFromXmlParams().topMargin;
                this.childRightMargin = this.mHelper.getParaseFromXmlParams().rightMargin;
                this.childBottomMargin = this.mHelper.getParaseFromXmlParams().bottomMargin;
            }
            addView(view, layoutParams2);
            return;
        }
        throw new NullPointerException("contentView不能为空");
    }

    private View findContentView(View view) {
        View view2 = null;
        if (view == null) {
            return null;
        }
        if (!(view instanceof ViewGroup)) {
            return view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getChildCount() <= 0) {
            return view;
        }
        String simpleName = viewGroup.getClass().getSimpleName();
        while (!isContentView(simpleName)) {
            view2 = viewGroup.getChildAt(0);
            simpleName = view2.getClass().getSimpleName();
            if (!(view2 instanceof ViewGroup)) {
                break;
            }
            viewGroup = (ViewGroup) view2;
        }
        return view2;
    }

    private boolean isContentView(String str) {
        return !TextUtils.equals(str, "PopupDecorView") && !TextUtils.equals(str, "PopupViewContainer") && !TextUtils.equals(str, "PopupBackgroundView");
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        Flag flag = this.mFlag;
        flag.flag &= -2;
        flag.flag &= -17;
        PopupLog.i("onMeasure", Integer.valueOf(View.MeasureSpec.getSize(i)), Integer.valueOf(View.MeasureSpec.getSize(i2)));
        if (!this.mHelper.isOutSideTouchable()) {
            measureWithIntercept(i, i2);
        } else {
            measureWithOutIntercept(i, i2);
        }
    }

    private void measureWithIntercept(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (getResources().getConfiguration().orientation == 2) {
            if (size < size2) {
                i = View.MeasureSpec.makeMeasureSpec(size2, mode2);
                i2 = View.MeasureSpec.makeMeasureSpec(size, mode);
            }
        } else if (size > size2) {
            i = View.MeasureSpec.makeMeasureSpec(size2, mode2);
            i2 = View.MeasureSpec.makeMeasureSpec(size, mode);
        }
        PopupLog.i("measureWithIntercept", Integer.valueOf(View.MeasureSpec.getSize(i)), Integer.valueOf(View.MeasureSpec.getSize(i2)));
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt == this.mMaskLayout) {
                measureChild(childAt, View.MeasureSpec.makeMeasureSpec(getScreenWidth(), BasicMeasure.EXACTLY), View.MeasureSpec.makeMeasureSpec(getScreenHeight(), BasicMeasure.EXACTLY));
            } else {
                measureWrappedDecorView(childAt, i, i2);
            }
        }
        setMeasuredDimension(getScreenWidth(), getScreenHeight());
    }

    private void measureWithOutIntercept(int i, int i2) {
        int childCount = getChildCount();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            View view = this.mTarget;
            if (childAt == view) {
                measureWrappedDecorView(view, i, i2);
            } else {
                measureChild(childAt, i, i2);
            }
            i3 = Math.max(i3, childAt.getMeasuredWidth());
            i5 = Math.max(i5, childAt.getMeasuredHeight());
            i4 = ViewGroup.combineMeasuredStates(i4, childAt.getMeasuredState());
        }
        setMeasuredDimension(ViewGroup.resolveSizeAndState(i3, i, i4), ViewGroup.resolveSizeAndState(i5, i2, i4 << 16));
    }

    private void measureWrappedDecorView(View view, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int range;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            boolean z = false;
            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, 0, layoutParams.width);
            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, 0, layoutParams.height);
            int size = View.MeasureSpec.getSize(childMeasureSpec);
            int size2 = View.MeasureSpec.getSize(childMeasureSpec2);
            int mode = View.MeasureSpec.getMode(childMeasureSpec);
            int mode2 = View.MeasureSpec.getMode(childMeasureSpec2);
            int popupGravity = this.mHelper.getPopupGravity();
            boolean z2 = this.mHelper.getGravityMode() == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE;
            if (this.mHelper.isClipToScreen() && this.mHelper.isShowAsDropDown()) {
                z = true;
            }
            if (z && size > (range = PopupUtils.range(size, this.mHelper.getMinWidth(), size)) && !this.mHelper.isKeepSize()) {
                Flag flag = this.mFlag;
                flag.flag = 1 | flag.flag;
                size = range;
            }
            if (this.mHelper.getMinWidth() > 0 && size2 < this.mHelper.getMinWidth()) {
                size = this.mHelper.getMinWidth();
            }
            if (this.mHelper.getMaxWidth() > 0 && size > this.mHelper.getMaxWidth()) {
                size = this.mHelper.getMaxWidth();
            }
            if (z) {
                if ((popupGravity & 112) != 48) {
                    if (z2) {
                        i3 = this.mHelper.getAnchorY() + this.mHelper.getAnchorHeight();
                    } else {
                        i3 = getScreenHeight() - (this.mHelper.getAnchorY() + this.mHelper.getAnchorHeight());
                    }
                    if (this.mHelper.isAutoLocatePopup() && ((this.mHelper.getMinHeight() > 0 && i3 < this.mHelper.getMinHeight()) || i3 <= (size2 >> 2))) {
                        if (z2) {
                            i3 = this.mHelper.getAnchorY() + this.mHelper.getAnchorHeight();
                        } else {
                            i3 = this.mHelper.getAnchorY();
                        }
                    }
                } else {
                    if (z2) {
                        i3 = getScreenHeight() - this.mHelper.getAnchorY();
                    } else {
                        i3 = this.mHelper.getAnchorY();
                    }
                    if (this.mHelper.isAutoLocatePopup() && ((this.mHelper.getMinHeight() > 0 && i3 < this.mHelper.getMinHeight()) || i3 <= (size2 >> 2))) {
                        if (z2) {
                            i6 = getScreenHeight();
                            i5 = this.mHelper.getAnchorY();
                        } else {
                            i6 = getScreenHeight();
                            i5 = this.mHelper.getAnchorY() + this.mHelper.getAnchorHeight();
                        }
                        i3 = i6 - i5;
                    }
                }
                int i7 = (i3 - this.childTopMargin) - this.childBottomMargin;
                if (i7 <= 0) {
                    Log.e("PopupDecorViewProxy", "BasePopup 可用展示空间小于或等于0，高度将按原测量值设定，不进行调整适配");
                    this.mFlag.flag |= 16;
                    i4 = size2;
                } else {
                    i4 = PopupUtils.range(i7, this.mHelper.getMinHeight(), i7);
                }
                if (size2 > i4 && !this.mHelper.isKeepSize()) {
                    this.mFlag.flag |= 16;
                    size2 = i4;
                }
            }
            if (this.mHelper.getMinHeight() > 0 && size2 < this.mHelper.getMinHeight()) {
                size2 = this.mHelper.getMinHeight();
            }
            if (this.mHelper.getMaxHeight() > 0 && size2 > this.mHelper.getMaxHeight()) {
                size2 = this.mHelper.getMaxHeight();
            }
            view.measure(View.MeasureSpec.makeMeasureSpec(size, mode), View.MeasureSpec.makeMeasureSpec(size2, mode2));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        PopupLog.i("onLayout", Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        if (!this.mHelper.isOutSideTouchable()) {
            layoutWithIntercept(i, i2, i3, i4);
        } else {
            layoutWithOutIntercept(i, i2, i3, i4);
        }
    }

    private void layoutWithOutIntercept(int i, int i2, int i3, int i4) {
        if ((this.mFlag.flag & 256) != 0 && (getLayoutParams() instanceof WindowManager.LayoutParams)) {
            this.mWindowManagerProxy.updateViewLayout(this, getLayoutParams());
        }
        int childCount = getChildCount();
        if (childCount > 0) {
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                childAt.layout(i, i2, i3, i4);
                if (childAt == this.mTarget && this.mMaskLayout != null && this.mHelper.isAlignBackground() && this.mHelper.getAlignBackgroundGravity() != 0) {
                    if (getLayoutParams() instanceof WindowManager.LayoutParams) {
                        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
                        int i6 = layoutParams.x;
                        i += i6;
                        int i7 = layoutParams.y;
                        i2 += i7;
                        i3 += i6;
                        i4 += i7;
                    }
                    this.mMaskLayout.handleAlignBackground(this.mHelper.getAlignBackgroundGravity(), i, i2, i3, i4);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b6, code lost:
        if (r4 != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c7, code lost:
        if (r4 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0271 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0289 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02d3 A[SYNTHETIC] */
    @SuppressLint({"RtlHardcoded"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void layoutWithIntercept(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = i;
        int i17 = i2;
        int childCount = getChildCount();
        int i18 = 0;
        while (i18 < childCount) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int popupGravity = this.mHelper.getPopupGravity();
                int offsetX = this.mHelper.getOffsetX();
                int offsetY = this.mHelper.getOffsetY();
                boolean z2 = this.mHelper.isAlignBackground() && this.mHelper.getAlignBackgroundGravity() != 0;
                getMeasuredWidth();
                int measuredHeight2 = getMeasuredHeight();
                if (childAt == this.mMaskLayout) {
                    childAt.layout(i16, i17, measuredWidth + i16, measuredHeight + i17);
                } else {
                    boolean isShowAsDropDown = this.mHelper.isShowAsDropDown();
                    boolean z3 = this.mHelper.getGravityMode() == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE;
                    i6 = childCount;
                    int anchorX = this.mHelper.getAnchorX() + (this.mHelper.getAnchorWidth() >> 1);
                    i5 = i18;
                    int anchorY = this.mHelper.getAnchorY() + (this.mHelper.getAnchorHeight() >> 1);
                    int i19 = popupGravity & 7;
                    if (i19 != 1) {
                        if (i19 == 3) {
                            if (isShowAsDropDown) {
                                i7 = this.mHelper.getAnchorX();
                            }
                            i7 = i16;
                        } else if (i19 != 5) {
                            if (isShowAsDropDown) {
                                i7 = this.mHelper.getAnchorX();
                            }
                            i7 = i16;
                        } else {
                            if (isShowAsDropDown) {
                                i7 = this.mHelper.getAnchorX() + this.mHelper.getAnchorWidth();
                            } else {
                                i7 = getMeasuredWidth();
                            }
                            i7 -= measuredWidth;
                        }
                        i18 = i5 + 1;
                        i16 = i;
                        i17 = i2;
                        childCount = i6;
                    } else if (isShowAsDropDown) {
                        i7 = this.mHelper.getAnchorX();
                        offsetX += anchorX - ((measuredWidth >> 1) + i7);
                    } else {
                        i7 = ((i3 - i16) - measuredWidth) >> 1;
                    }
                    int measuredWidth2 = getMeasuredWidth();
                    int i20 = (i7 + this.childLeftMargin) - this.childRightMargin;
                    int i21 = popupGravity & 112;
                    if (i21 != 16) {
                        if (i21 == 48) {
                            if (isShowAsDropDown) {
                                i10 = this.mHelper.getAnchorY();
                                if (!z3) {
                                    i10 -= measuredHeight;
                                }
                                i9 = z3 ? this.mHelper.getAnchorY() : 0;
                                i8 = z3 ? getMeasuredHeight() : this.mHelper.getAnchorY();
                            }
                            i10 = i17;
                            i8 = measuredHeight2;
                        } else if (i21 != 80) {
                            if (isShowAsDropDown) {
                                i8 = getMeasuredHeight();
                                i10 = this.mHelper.getAnchorY() + this.mHelper.getAnchorHeight();
                            }
                            i10 = i17;
                            i8 = measuredHeight2;
                        } else if (isShowAsDropDown) {
                            int anchorY2 = this.mHelper.getAnchorY() + this.mHelper.getAnchorHeight();
                            if (z3) {
                                anchorY2 -= measuredHeight;
                            }
                            i10 = anchorY2;
                            i9 = z3 ? 0 : this.mHelper.getAnchorY() + this.mHelper.getAnchorHeight();
                            i8 = z3 ? this.mHelper.getAnchorY() + this.mHelper.getAnchorHeight() : getMeasuredHeight();
                        } else {
                            i10 = (i4 - i17) - measuredHeight;
                            i8 = measuredHeight2;
                        }
                        i9 = 0;
                    } else if (isShowAsDropDown) {
                        i10 = this.mHelper.getAnchorY() + this.mHelper.getAnchorHeight();
                        offsetY += anchorY - ((measuredHeight >> 1) + i10);
                        i8 = getMeasuredHeight();
                        i9 = 0;
                    } else {
                        i10 = ((i4 - i17) - measuredHeight) >> 1;
                        i8 = measuredHeight2;
                        i9 = 0;
                    }
                    int i22 = (i10 + this.childTopMargin) - this.childBottomMargin;
                    if (!this.mHelper.isAutoLocatePopup() || !this.mHelper.isClipToScreen()) {
                        z = true;
                        measuredWidth2 = getMeasuredWidth();
                        i8 = getMeasuredHeight();
                    } else {
                        int i23 = i22 + offsetY + (this.mHelper.isFullScreen() ? 0 : -PopupUiUtils.getStatusBarHeight(getContext()));
                        if (i21 != 48) {
                            if (z3) {
                                i15 = this.mHelper.getAnchorY() + this.mHelper.getAnchorHeight();
                                i13 = i9;
                            } else {
                                i13 = i9;
                                i15 = getMeasuredHeight() - (this.mHelper.getAnchorY() + this.mHelper.getAnchorHeight());
                            }
                            if (measuredHeight > i15) {
                                offsetY -= z3 ? 0 : i23 - this.mHelper.getAnchorY();
                                i8 = this.mHelper.getAnchorY();
                                z = true;
                                postAnchorLocation(true);
                            } else {
                                z = true;
                            }
                        } else {
                            i13 = i9;
                            z = true;
                            if (z3) {
                                i14 = getMeasuredHeight() - this.mHelper.getAnchorY();
                            } else {
                                i14 = this.mHelper.getAnchorY();
                            }
                            if (measuredHeight > i14) {
                                offsetY += z3 ? 0 : (this.mHelper.getAnchorY() + this.mHelper.getAnchorHeight()) - i22;
                                i11 = this.mHelper.getAnchorY() + this.mHelper.getAnchorHeight();
                                postAnchorLocation(false);
                                i12 = i20 + offsetX;
                                int i24 = i22 + offsetY + (this.mHelper.isFullScreen() ? 0 : -PopupUiUtils.getStatusBarHeight(getContext()));
                                int i25 = i12 + measuredWidth;
                                int i26 = i24 + measuredHeight;
                                if (i12 >= 0 && i24 >= 0 && i25 <= getMeasuredWidth() && i26 <= getMeasuredHeight()) {
                                    z = false;
                                }
                                if (!this.mHelper.isClipToScreen() && z) {
                                    if (i12 < 0) {
                                        int i27 = 0 - i12;
                                        if (i27 <= measuredWidth2 - i25) {
                                            i12 += i27;
                                            i25 = i12 + measuredWidth;
                                        } else {
                                            i12 = 0;
                                        }
                                    }
                                    if (i25 > measuredWidth2) {
                                        int i28 = i25 - measuredWidth2;
                                        if (i28 <= i12) {
                                            i12 -= i28;
                                            measuredWidth2 = i12 + measuredWidth;
                                        }
                                        i25 = measuredWidth2;
                                    }
                                    if (i24 < i11) {
                                        int i29 = i11 - i24;
                                        if (i29 <= i8 - i26) {
                                            i24 += i29;
                                            i26 = i24 + measuredHeight;
                                        } else {
                                            i24 = i11;
                                        }
                                    }
                                    if (i26 > i8) {
                                        int i30 = i26 - i8;
                                        if (i11 == 0) {
                                            i24 -= i30;
                                        }
                                        i26 = i24 + measuredHeight;
                                    }
                                }
                                childAt.layout(i12, i24, i25, i26);
                                if (z2) {
                                    this.mMaskLayout.handleAlignBackground(this.mHelper.getAlignBackgroundGravity(), i12, i24, i25, i26);
                                }
                                i18 = i5 + 1;
                                i16 = i;
                                i17 = i2;
                                childCount = i6;
                            }
                        }
                        i11 = i13;
                        i12 = i20 + offsetX;
                        int i242 = i22 + offsetY + (this.mHelper.isFullScreen() ? 0 : -PopupUiUtils.getStatusBarHeight(getContext()));
                        int i252 = i12 + measuredWidth;
                        int i262 = i242 + measuredHeight;
                        if (i12 >= 0) {
                            z = false;
                        }
                        if (!this.mHelper.isClipToScreen()) {
                        }
                        childAt.layout(i12, i242, i252, i262);
                        if (z2) {
                        }
                        i18 = i5 + 1;
                        i16 = i;
                        i17 = i2;
                        childCount = i6;
                    }
                    i11 = 0;
                    i12 = i20 + offsetX;
                    int i2422 = i22 + offsetY + (this.mHelper.isFullScreen() ? 0 : -PopupUiUtils.getStatusBarHeight(getContext()));
                    int i2522 = i12 + measuredWidth;
                    int i2622 = i2422 + measuredHeight;
                    if (i12 >= 0) {
                    }
                    if (!this.mHelper.isClipToScreen()) {
                    }
                    childAt.layout(i12, i2422, i2522, i2622);
                    if (z2) {
                    }
                    i18 = i5 + 1;
                    i16 = i;
                    i17 = i2;
                    childCount = i6;
                }
            }
            i6 = childCount;
            i5 = i18;
            i18 = i5 + 1;
            i16 = i;
            i17 = i2;
            childCount = i6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void fitWindowParams(WindowManager.LayoutParams layoutParams) {
        int i;
        int popupGravity;
        int i2;
        int i3;
        int i4;
        int i5;
        int anchorY;
        int i6;
        int i7;
        int anchorX;
        int measuredWidth;
        if (getMeasuredWidth() == 0 || getMeasuredHeight() == 0) {
            this.mFlag.flag |= 256;
            return;
        }
        int popupGravity2 = this.mHelper.getPopupGravity();
        int i8 = 0;
        boolean z = this.mHelper.getGravityMode() == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE;
        int popupGravity3 = this.mHelper.getPopupGravity() & 7;
        if (popupGravity3 != 1) {
            if (popupGravity3 != 3) {
                if (popupGravity3 == 5) {
                    if (this.mHelper.isShowAsDropDown()) {
                        anchorX = this.mHelper.getAnchorX() + this.mHelper.getAnchorWidth();
                        if (z) {
                            measuredWidth = getMeasuredWidth();
                        }
                    } else {
                        anchorX = getScreenWidth();
                        measuredWidth = getMeasuredWidth();
                    }
                    anchorX -= measuredWidth;
                }
                i = 0;
            } else {
                if (this.mHelper.isShowAsDropDown()) {
                    anchorX = this.mHelper.getAnchorX();
                    if (!z) {
                        measuredWidth = getMeasuredWidth();
                        anchorX -= measuredWidth;
                    }
                }
                i = 0;
            }
            int i9 = (i + this.childLeftMargin) - this.childRightMargin;
            popupGravity = this.mHelper.getPopupGravity() & 112;
            if (popupGravity == 16) {
                if (popupGravity != 48) {
                    if (popupGravity == 80) {
                        if (this.mHelper.isShowAsDropDown()) {
                            i6 = this.mHelper.getAnchorY() + this.mHelper.getAnchorHeight();
                            if (z) {
                                i7 = getMeasuredHeight();
                                i6 -= i7;
                            }
                            i2 = i6 + 0;
                        } else {
                            anchorY = getScreenHeight() - getMeasuredHeight();
                        }
                    }
                    i2 = 0;
                } else {
                    if (this.mHelper.isShowAsDropDown()) {
                        i6 = this.mHelper.getAnchorY();
                        if (!z) {
                            i7 = getMeasuredHeight();
                            i6 -= i7;
                        }
                        i2 = i6 + 0;
                    }
                    i2 = 0;
                }
                i3 = (i2 + this.childTopMargin) - this.childBottomMargin;
                PopupLog.i("fitWindowParams  ::  {\n\t\tscreenWidth = " + getScreenWidth() + "\n\t\tscreenHeight = " + getScreenHeight() + "\n\t\tanchorX = " + this.mHelper.getAnchorX() + "\n\t\tanchorY = " + this.mHelper.getAnchorY() + "\n\t\tviewWidth = " + getMeasuredWidth() + "\n\t\tviewHeight = " + getMeasuredHeight() + "\n\t\toffsetX = " + i9 + "\n\t\toffsetY = " + i3 + "\n}");
                if (this.mHelper.isAutoLocatePopup() && this.mHelper.isClipToScreen()) {
                    int i10 = (!this.mHelper.isFullScreen() ? 0 : -PopupUiUtils.getStatusBarHeight(getContext())) + i3;
                    if ((popupGravity2 & 112) == 48) {
                        if (z) {
                            i5 = this.mHelper.getAnchorY() + this.mHelper.getAnchorHeight();
                        } else {
                            i5 = getScreenHeight() - (this.mHelper.getAnchorY() + this.mHelper.getAnchorHeight());
                        }
                        if (getMeasuredHeight() > i5) {
                            if (!z) {
                                i8 = i10 - this.mHelper.getAnchorY();
                            }
                            i3 -= i8;
                            postAnchorLocation(true);
                        }
                    } else {
                        if (z) {
                            i4 = getScreenHeight() - this.mHelper.getAnchorY();
                        } else {
                            i4 = this.mHelper.getAnchorY();
                        }
                        if (getMeasuredHeight() > i4) {
                            i3 += z ? 0 : (this.mHelper.getAnchorY() + this.mHelper.getMinHeight()) - i3;
                            postAnchorLocation(false);
                        }
                    }
                }
                layoutParams.x = i9 + this.mHelper.getOffsetX();
                layoutParams.y = i3 + this.mHelper.getOffsetY();
                this.originY = layoutParams.y;
                this.mFlag.flag &= -257;
            }
            anchorY = this.mHelper.isShowAsDropDown() ? this.mHelper.getAnchorY() + ((this.mHelper.getAnchorHeight() - getMeasuredHeight()) >> 1) : (getScreenHeight() - getMeasuredHeight()) >> 1;
            i2 = anchorY + 0;
            i3 = (i2 + this.childTopMargin) - this.childBottomMargin;
            PopupLog.i("fitWindowParams  ::  {\n\t\tscreenWidth = " + getScreenWidth() + "\n\t\tscreenHeight = " + getScreenHeight() + "\n\t\tanchorX = " + this.mHelper.getAnchorX() + "\n\t\tanchorY = " + this.mHelper.getAnchorY() + "\n\t\tviewWidth = " + getMeasuredWidth() + "\n\t\tviewHeight = " + getMeasuredHeight() + "\n\t\toffsetX = " + i9 + "\n\t\toffsetY = " + i3 + "\n}");
            if (this.mHelper.isAutoLocatePopup()) {
                int i102 = (!this.mHelper.isFullScreen() ? 0 : -PopupUiUtils.getStatusBarHeight(getContext())) + i3;
                if ((popupGravity2 & 112) == 48) {
                }
            }
            layoutParams.x = i9 + this.mHelper.getOffsetX();
            layoutParams.y = i3 + this.mHelper.getOffsetY();
            this.originY = layoutParams.y;
            this.mFlag.flag &= -257;
        }
        anchorX = this.mHelper.isShowAsDropDown() ? this.mHelper.getAnchorX() + ((this.mHelper.getAnchorWidth() - getMeasuredWidth()) >> 1) : (getScreenWidth() - getMeasuredWidth()) >> 1;
        i = anchorX + 0;
        int i92 = (i + this.childLeftMargin) - this.childRightMargin;
        popupGravity = this.mHelper.getPopupGravity() & 112;
        if (popupGravity == 16) {
        }
        i2 = anchorY + 0;
        i3 = (i2 + this.childTopMargin) - this.childBottomMargin;
        PopupLog.i("fitWindowParams  ::  {\n\t\tscreenWidth = " + getScreenWidth() + "\n\t\tscreenHeight = " + getScreenHeight() + "\n\t\tanchorX = " + this.mHelper.getAnchorX() + "\n\t\tanchorY = " + this.mHelper.getAnchorY() + "\n\t\tviewWidth = " + getMeasuredWidth() + "\n\t\tviewHeight = " + getMeasuredHeight() + "\n\t\toffsetX = " + i92 + "\n\t\toffsetY = " + i3 + "\n}");
        if (this.mHelper.isAutoLocatePopup()) {
        }
        layoutParams.x = i92 + this.mHelper.getOffsetX();
        layoutParams.y = i3 + this.mHelper.getOffsetY();
        this.originY = layoutParams.y;
        this.mFlag.flag &= -257;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        PopupMaskLayout popupMaskLayout = this.mMaskLayout;
        if (popupMaskLayout != null) {
            popupMaskLayout.handleStart(-2L);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null) {
            return basePopupHelper.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null && basePopupHelper.onDispatchKeyEvent(keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() != 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (getKeyDispatcherState() == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
            if (keyDispatcherState2 != null) {
                keyDispatcherState2.startTracking(keyEvent, this);
            }
            return true;
        } else if (keyEvent.getAction() != 1 || (keyDispatcherState = getKeyDispatcherState()) == null || !keyDispatcherState.isTracking(keyEvent) || keyEvent.isCanceled() || this.mHelper == null) {
            return super.dispatchKeyEvent(keyEvent);
        } else {
            PopupLog.i("PopupDecorViewProxy", "dispatchKeyEvent: >>> onBackPressed");
            return this.mHelper.onBackPressed();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null && basePopupHelper.onTouchEvent(motionEvent)) {
            return true;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (motionEvent.getAction() != 0 || (x >= 0 && x < getWidth() && y >= 0 && y < getHeight())) {
            if (motionEvent.getAction() == 4 && this.mHelper != null) {
                PopupLog.i("PopupDecorViewProxy", "onTouchEvent:[ACTION_OUTSIDE] >>> onOutSideTouch");
                return this.mHelper.onOutSideTouch();
            }
        } else if (this.mHelper != null) {
            PopupLog.i("PopupDecorViewProxy", "onTouchEvent:[ACTION_DOWN] >>> onOutSideTouch");
            return this.mHelper.onOutSideTouch();
        }
        return super.onTouchEvent(motionEvent);
    }

    int getScreenWidth() {
        int screenWidthCompat = PopupUiUtils.getScreenWidthCompat(getContext());
        PopupLog.i("autoSize  width = " + screenWidthCompat);
        return screenWidthCompat;
    }

    int getScreenHeight() {
        int screenHeightCompat = PopupUiUtils.getScreenHeightCompat(getContext());
        PopupLog.i("autoSize  height = " + screenHeightCompat);
        return screenHeightCompat;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        PopupMaskLayout popupMaskLayout;
        super.onDetachedFromWindow();
        if (!(!this.mHelper.isOutSideTouchable() || (popupMaskLayout = this.mMaskLayout) == null || popupMaskLayout.getParent() == null)) {
            ((ViewGroup) this.mMaskLayout.getParent()).removeViewInLayout(this.mMaskLayout);
        }
        this.mHelper.registerKeyboardStateChangeListener(null);
        CheckAndCallAutoAnchorLocate checkAndCallAutoAnchorLocate = this.mCheckAndCallAutoAnchorLocate;
        if (checkAndCallAutoAnchorLocate != null) {
            removeCallbacks(checkAndCallAutoAnchorLocate);
            this.mCheckAndCallAutoAnchorLocate = null;
        }
    }

    public void updateLayout() {
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null) {
            basePopupHelper.onUpdate();
        }
        PopupMaskLayout popupMaskLayout = this.mMaskLayout;
        if (popupMaskLayout != null) {
            popupMaskLayout.update();
        }
        if (isLayoutRequested()) {
            requestLayout();
        }
    }

    private void removeAnchorLocationChecker() {
        CheckAndCallAutoAnchorLocate checkAndCallAutoAnchorLocate = this.mCheckAndCallAutoAnchorLocate;
        if (checkAndCallAutoAnchorLocate != null) {
            removeCallbacks(checkAndCallAutoAnchorLocate);
        }
    }

    private void postAnchorLocation(boolean z) {
        if (this.mCheckAndCallAutoAnchorLocate == null) {
            this.mCheckAndCallAutoAnchorLocate = new CheckAndCallAutoAnchorLocate(z);
        } else {
            removeAnchorLocationChecker();
        }
        this.mCheckAndCallAutoAnchorLocate.onTop = z;
        postDelayed(this.mCheckAndCallAutoAnchorLocate, 32L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public final class CheckAndCallAutoAnchorLocate implements Runnable {
        private boolean hasCalled;
        private boolean onTop;

        CheckAndCallAutoAnchorLocate(boolean z) {
            this.onTop = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PopupDecorViewProxy.this.mHelper != null && !this.hasCalled) {
                if (this.onTop) {
                    PopupDecorViewProxy.this.mHelper.onAnchorTop();
                } else {
                    PopupDecorViewProxy.this.mHelper.onAnchorBottom();
                }
                this.hasCalled = true;
            }
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        (getContext() instanceof Activity ? ((Activity) getContext()).getWindow().getDecorView() : this).post(new Runnable() { // from class: razerdp.basepopup.PopupDecorViewProxy.2
            @Override // java.lang.Runnable
            public void run() {
                PopupDecorViewProxy.this.updateLayout();
            }
        });
    }

    @Override // razerdp.basepopup.PopupKeyboardStateChangeListener
    public void onKeyboardChange(int i, int i2, boolean z, boolean z2) {
        View findFocus;
        int i3;
        int onKeyboardChangeResult;
        if (PopupUiUtils.getScreenOrientation(getContext()) != 2) {
            if ((this.mHelper.getSoftInputMode() == 32 || this.mHelper.getSoftInputMode() == 16) && (findFocus = findFocus()) != null && this.lastVisibleState != z) {
                findFocus.getGlobalVisibleRect(this.viewRect);
                final ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (this.mHelper.isOutSideTouchable()) {
                    i3 = layoutParams instanceof WindowManager.LayoutParams ? ((WindowManager.LayoutParams) layoutParams).y : this.mTarget.getTop();
                } else {
                    i3 = 0;
                }
                if (!z2) {
                    i3 -= PopupUiUtils.getStatusBarHeight(getContext());
                }
                if (!z || i <= 0) {
                    this.offset = 0;
                } else {
                    int bottom = (this.mTarget.getBottom() + i3) - i;
                    if (bottom > 0 && this.viewRect.top + i3 >= bottom) {
                        this.offset = bottom;
                    } else {
                        int i4 = this.viewRect.bottom;
                        if (i4 > i) {
                            this.offset = i4 - i;
                        }
                    }
                }
                if (!(this.mHelper.getEventInterceptor() == null || (onKeyboardChangeResult = this.mHelper.getEventInterceptor().onKeyboardChangeResult(i2, z, this.offset)) == 0)) {
                    this.offset = onKeyboardChangeResult;
                }
                if (this.mHelper.isOutSideTouchable()) {
                    ValueAnimator valueAnimator = this.valueAnimator;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    int[] iArr = new int[2];
                    iArr[0] = i3;
                    iArr[1] = z ? i3 - this.offset : this.originY;
                    this.valueAnimator = ValueAnimator.ofInt(iArr);
                    this.valueAnimator.setDuration(300L);
                    this.valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: razerdp.basepopup.PopupDecorViewProxy.3
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                            ViewGroup.LayoutParams layoutParams2 = layoutParams;
                            if (layoutParams2 instanceof WindowManager.LayoutParams) {
                                ((WindowManager.LayoutParams) layoutParams2).y = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                                PopupDecorViewProxy.this.mWindowManagerProxy.updateViewLayoutOriginal(PopupDecorViewProxy.this, layoutParams);
                            }
                        }
                    });
                    this.valueAnimator.start();
                } else {
                    this.mTarget.animate().cancel();
                    this.mTarget.animate().translationY(-this.offset).setDuration(300L).start();
                    PopupLog.i("onKeyboardChange", Boolean.valueOf(z), Integer.valueOf(i2), Integer.valueOf(this.offset));
                }
                this.lastVisibleState = z;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static class Flag {
        int flag;

        Flag() {
        }
    }
}
