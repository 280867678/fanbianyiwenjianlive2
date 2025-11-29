package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.blankj.utilcode.util.ScreenUtils;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupEvent;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUiUtils;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;

/* access modifiers changed from: package-private */
public final class PopupDecorViewProxy extends ViewGroup implements KeyboardUtils.OnKeyboardChangeListener, BasePopupEvent.EventObserver, ClearMemoryObject {
    private static final String TAG = "PopupDecorViewProxy";
    private Rect anchorRect;
    private int childBottomMargin;
    private int childLeftMargin;
    private int childRightMargin;
    private int childTopMargin;
    private Rect contentBounds;
    private Rect contentRect;
    private View.OnClickListener emptyInterceptClickListener;
    private boolean isStatusBarVisible;
    Rect keyboardBoundsCache;
    boolean keyboardVisibleCache;
    private Rect lastKeyboardBounds;
    private int[] location;
    private BasePopupHelper mHelper;
    private PopupMaskLayout mMaskLayout;
    private View mTarget;
    private Rect popupRect;
    private Rect touchableRect;

    public boolean shouldDelayChildPressedState() {
        return false;
    }

    private PopupDecorViewProxy(Context context) {
        super(context);
        this.popupRect = new Rect();
        this.anchorRect = new Rect();
        this.contentRect = new Rect();
        this.contentBounds = new Rect();
        this.touchableRect = new Rect();
        this.location = new int[2];
        this.lastKeyboardBounds = new Rect();
        this.emptyInterceptClickListener = new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.widget.pop.basepopup.PopupDecorViewProxy.AnonymousClass1 */

            public void onClick(View view) {
            }
        };
        this.isStatusBarVisible = true;
        this.keyboardVisibleCache = false;
    }

    PopupDecorViewProxy(Context context, BasePopupHelper basePopupHelper) {
        this(context);
        this.isStatusBarVisible = PopupUiUtils.isStatusBarVisible(context);
        init(basePopupHelper);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void init(BasePopupHelper basePopupHelper) {
        this.mHelper = basePopupHelper;
        this.mHelper.observerEvent(this, this);
        BasePopupHelper basePopupHelper2 = this.mHelper;
        basePopupHelper2.mKeyboardStateChangeListener = this;
        setClipChildren(basePopupHelper2.isClipChildren());
        this.mMaskLayout = new PopupMaskLayout(getContext(), this.mHelper);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        addViewInLayout(this.mMaskLayout, -1, new ViewGroup.LayoutParams(-1, -1));
    }

    public void wrapPopupDecorView(View view, WindowManager.LayoutParams layoutParams) {
        if (view == null) {
            throw new NullPointerException("contentView不能为空");
        } else if (view.getParent() == null) {
            int childCount = getChildCount();
            if (childCount >= 2) {
                removeViewsInLayout(1, childCount - 1);
            }
            this.mTarget = view;
            view.setOnClickListener(this.emptyInterceptClickListener);
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
            layoutParams2.copyFrom(layoutParams);
            layoutParams2.x = 0;
            layoutParams2.y = 0;
            View findViewById = view.findViewById(this.mHelper.contentRootId);
            if (findViewById != null) {
                ViewGroup.LayoutParams layoutParams3 = findViewById.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = new FrameLayout.LayoutParams(this.mHelper.getLayoutParams());
                } else {
                    layoutParams3.width = this.mHelper.getLayoutParams().width;
                    layoutParams3.height = this.mHelper.getLayoutParams().height;
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                        marginLayoutParams.leftMargin = this.mHelper.getLayoutParams().leftMargin;
                        marginLayoutParams.topMargin = this.mHelper.getLayoutParams().topMargin;
                        marginLayoutParams.rightMargin = this.mHelper.getLayoutParams().rightMargin;
                        marginLayoutParams.bottomMargin = this.mHelper.getLayoutParams().bottomMargin;
                    }
                }
                View view2 = (View) findViewById.getParent();
                if (PopupUiUtils.isPopupBackgroundView(view2)) {
                    ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
                    if (layoutParams4 == null) {
                        layoutParams4 = new ViewGroup.LayoutParams(layoutParams3);
                    } else {
                        layoutParams4.height = -1;
                        layoutParams4.width = -1;
                    }
                    view2.setLayoutParams(layoutParams4);
                }
                findViewById.setLayoutParams(layoutParams3);
                if (findViewById.isFocusable()) {
                    if (findViewById instanceof ViewGroup) {
                        ((ViewGroup) findViewById).setDescendantFocusability(262144);
                    }
                    PopupUiUtils.requestFocus(findViewById);
                }
                if (this.mHelper.isAutoShowInputMethod()) {
                    View view3 = this.mHelper.mAutoShowInputEdittext;
                    if (view3 == null) {
                        view3 = findViewById.findFocus();
                    }
                    if (view3 != null) {
                        findViewById = view3;
                    }
                    KeyboardUtils.open(findViewById, 350);
                }
            }
            layoutParams2.width = this.mHelper.getLayoutParams().width;
            layoutParams2.height = this.mHelper.getLayoutParams().height;
            this.childLeftMargin = this.mHelper.getLayoutParams().leftMargin;
            this.childTopMargin = this.mHelper.getLayoutParams().topMargin;
            this.childRightMargin = this.mHelper.getLayoutParams().rightMargin;
            this.childBottomMargin = this.mHelper.getLayoutParams().bottomMargin;
            this.mHelper.refreshNavigationBarBounds();
            if (layoutParams2.width > 0) {
                layoutParams2.width += this.childLeftMargin + this.childRightMargin;
            }
            if (layoutParams2.height > 0) {
                layoutParams2.height += this.childTopMargin + this.childBottomMargin;
            }
            addView(view, layoutParams2);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt == this.mMaskLayout) {
                measureChild(childAt, adjustWidthMeasureSpec(i, 268435456), adjustHeightMeasureSpec(i2, 268435456));
            } else {
                measureWrappedDecorView(childAt, adjustWidthMeasureSpec(i, 536870912), adjustHeightMeasureSpec(i2, 536870912));
            }
        }
        setMeasuredDimension(i, i2);
    }

    private int adjustWidthMeasureSpec(int i, int i2) {
        if ((805306368 & i2) == 0) {
            return i;
        }
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if ((i2 & this.mHelper.overlayNavigationBarMode) == 0) {
            int navigationBarGravity = this.mHelper.getNavigationBarGravity();
            int navigationBarSize = this.mHelper.getNavigationBarSize();
            if (navigationBarGravity == 3 || navigationBarGravity == 5) {
                size -= navigationBarSize;
            }
        }
        return View.MeasureSpec.makeMeasureSpec(size, mode);
    }

    private int adjustHeightMeasureSpec(int i, int i2) {
        if ((805306368 & i2) == 0) {
            return i;
        }
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if ((this.mHelper.overlayStatusBarMode & i2) == 0 && this.isStatusBarVisible) {
            size -= PopupUiUtils.getStatusBarHeight();
        }
        if ((i2 & this.mHelper.overlayNavigationBarMode) == 0) {
            int navigationBarGravity = this.mHelper.getNavigationBarGravity();
            int navigationBarSize = this.mHelper.getNavigationBarSize();
            if (navigationBarGravity == 48 || navigationBarGravity == 80) {
                size -= navigationBarSize;
            }
        }
        return View.MeasureSpec.makeMeasureSpec(size, mode);
    }

    private void measureWrappedDecorView(View view, int i, int i2) {
        int i3;
        int i4;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int childMeasureSpec = getChildMeasureSpec(i, 0, layoutParams.width);
            int childMeasureSpec2 = getChildMeasureSpec(i2, 0, layoutParams.height);
            int size = View.MeasureSpec.getSize(childMeasureSpec);
            int size2 = View.MeasureSpec.getSize(childMeasureSpec2);
            int mode = View.MeasureSpec.getMode(childMeasureSpec);
            int mode2 = View.MeasureSpec.getMode(childMeasureSpec2);
            int popupGravity = this.mHelper.getPopupGravity();
            int navigationBarGravity = this.mHelper.getNavigationBarGravity();
            int navigationBarSize = this.mHelper.getNavigationBarSize();
            if (this.mHelper.isWithAnchor()) {
                Rect anchorViewBound = this.mHelper.getAnchorViewBound();
                int i5 = anchorViewBound.left;
                int i6 = anchorViewBound.top;
                int i7 = size - anchorViewBound.right;
                int i8 = size2 - anchorViewBound.bottom;
                i3 = mode;
                if (this.mHelper.horizontalGravityMode == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE) {
                    i5 = size - anchorViewBound.left;
                    i7 = anchorViewBound.right;
                }
                if (this.mHelper.verticalGravityMode == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE) {
                    i6 = size2 - anchorViewBound.top;
                    i8 = anchorViewBound.bottom;
                }
                if ((this.mHelper.overlayNavigationBarMode & 536870912) == 0) {
                    if (navigationBarGravity == 3) {
                        i5 -= navigationBarSize;
                    } else if (navigationBarGravity == 5) {
                        i7 -= navigationBarSize;
                    } else if (navigationBarGravity == 48) {
                        i6 -= navigationBarSize;
                    } else if (navigationBarGravity == 80) {
                        i8 -= navigationBarSize;
                    }
                }
                int i9 = popupGravity & 7;
                if (i9 == 3) {
                    if (layoutParams.width == -1) {
                        size = i5;
                    }
                    if (this.mHelper.isFitsizable()) {
                        size = Math.min(size, i5);
                    }
                } else if (i9 == 5) {
                    if (layoutParams.width == -1) {
                        size = i7;
                    }
                    if (this.mHelper.isFitsizable()) {
                        size = Math.min(size, i7);
                    }
                }
                int i10 = popupGravity & 112;
                if (i10 == 48) {
                    if (layoutParams.height == -1) {
                        size2 = i6;
                    }
                    if (this.mHelper.isFitsizable()) {
                        size2 = Math.min(size2, i6);
                    }
                } else if (i10 == 80) {
                    if (layoutParams.height == -1) {
                        size2 = i8;
                    }
                    if (this.mHelper.isFitsizable()) {
                        size2 = Math.min(size2, i8);
                    }
                }
            } else {
                i3 = mode;
            }
            int i11 = 1073741824;
            if (this.mHelper.isAlignAnchorWidth()) {
                size = this.mHelper.getAnchorViewBound().width();
                i4 = 1073741824;
            } else {
                i4 = i3;
            }
            if (this.mHelper.isAlignAnchorHeight()) {
                size2 = this.mHelper.getAnchorViewBound().height();
                mode2 = 1073741824;
            }
            if (this.mHelper.getMinWidth() > 0 && size < this.mHelper.getMinWidth()) {
                size = this.mHelper.getMinWidth();
                i4 = 1073741824;
            }
            if (this.mHelper.getMaxWidth() > 0 && size > this.mHelper.getMaxWidth()) {
                size = this.mHelper.getMaxWidth();
                i4 = 1073741824;
            }
            if (this.mHelper.getMinHeight() > 0 && size2 < this.mHelper.getMinHeight()) {
                size2 = this.mHelper.getMinHeight();
                mode2 = 1073741824;
            }
            if (this.mHelper.getMaxHeight() <= 0 || size2 <= this.mHelper.getMaxHeight()) {
                i11 = mode2;
            } else {
                size2 = this.mHelper.getMaxHeight();
            }
            view.measure(View.MeasureSpec.makeMeasureSpec(size, i4), View.MeasureSpec.makeMeasureSpec(size2, i11));
        }
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        getLocationOnScreen(this.location);
        layoutInternal(i, i2, i3, i4);
    }

    /* JADX WARNING: Removed duplicated region for block: B:147:0x03cb  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x03ea  */
    @SuppressLint({"RtlHardcoded"})
    private void layoutInternal(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int childCount = getChildCount();
        char c = 0;
        int i10 = i2;
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 8) {
                i5 = childCount;
            } else {
                Object[] objArr = new Object[2];
                objArr[c] = childAt;
                objArr[1] = Integer.valueOf(i10);
                PopupLog.i("lllay", objArr);
                int i12 = 536870912;
                if ((this.mHelper.overlayStatusBarMode & (childAt == this.mMaskLayout ? 268435456 : 536870912)) != 0) {
                    i10 = 0;
                } else if (i10 == 0) {
                    i10 += PopupUiUtils.getStatusBarHeight();
                }
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                this.contentBounds.set(i, i10, i3, i4);
                int navigationBarGravity = this.mHelper.getNavigationBarGravity();
                int i13 = this.mHelper.overlayNavigationBarMode;
                if (childAt == this.mMaskLayout) {
                    i12 = 268435456;
                }
                int navigationBarSize = (i13 & i12) == 0 ? this.mHelper.getNavigationBarSize() : 0;
                if (navigationBarGravity == 3) {
                    this.contentBounds.left += navigationBarSize;
                } else if (navigationBarGravity == 5) {
                    this.contentBounds.right -= navigationBarSize;
                } else if (navigationBarGravity == 48) {
                    this.contentBounds.top += navigationBarSize;
                } else if (navigationBarGravity == 80) {
                    this.contentBounds.bottom -= navigationBarSize;
                }
                int popupGravity = this.mHelper.getPopupGravity();
                int offsetX = this.mHelper.getOffsetX();
                int offsetY = this.mHelper.getOffsetY();
                boolean z = this.mHelper.isAlignBackground() && this.mHelper.getAlignBackgroundGravity() != 0;
                if (childAt == this.mMaskLayout) {
                    this.contentBounds.offset(this.mHelper.maskOffsetX, this.mHelper.maskOffsetY);
                    childAt.layout(this.contentBounds.left, this.contentBounds.top, this.contentBounds.left + getMeasuredWidth(), this.contentBounds.top + getMeasuredHeight());
                    i5 = childCount;
                    i6 = i10;
                } else {
                    this.anchorRect.set(this.mHelper.getAnchorViewBound());
                    Rect rect = this.anchorRect;
                    int[] iArr = this.location;
                    i5 = childCount;
                    rect.offset(-iArr[0], -iArr[1]);
                    boolean isWithAnchor = this.mHelper.isWithAnchor();
                    boolean z2 = this.mHelper.horizontalGravityMode == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE;
                    i6 = i10;
                    boolean z3 = this.mHelper.verticalGravityMode == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE;
                    if (this.mHelper.layoutDirection == 1) {
                        offsetX = (offsetX ^ -1) + 1;
                    }
                    int i14 = popupGravity & 7;
                    if (i14 != 1) {
                        if (i14 != 3) {
                            if (i14 != 5) {
                                if (isWithAnchor) {
                                    this.contentRect.left = this.anchorRect.left;
                                } else {
                                    this.contentRect.left = this.contentBounds.left;
                                }
                            } else if (isWithAnchor) {
                                this.contentRect.left = z2 ? this.anchorRect.right - measuredWidth : this.anchorRect.right;
                            } else {
                                this.contentRect.left = this.contentBounds.right - measuredWidth;
                            }
                        } else if (isWithAnchor) {
                            this.contentRect.left = z2 ? this.anchorRect.left : this.anchorRect.left - measuredWidth;
                        } else {
                            this.contentRect.left = this.contentBounds.left;
                        }
                    } else if (isWithAnchor) {
                        this.contentRect.left = this.anchorRect.left;
                        offsetX += this.anchorRect.centerX() - (this.contentRect.left + (measuredWidth >> 1));
                    } else {
                        this.contentRect.left = this.contentBounds.left + ((this.contentBounds.width() - measuredWidth) >> 1);
                    }
                    this.contentRect.left += this.childLeftMargin - this.childRightMargin;
                    int i15 = popupGravity & 112;
                    if (i15 != 16) {
                        if (i15 != 48) {
                            if (i15 != 80) {
                                if (isWithAnchor) {
                                    this.contentRect.top = this.anchorRect.bottom;
                                } else {
                                    this.contentRect.top = this.contentBounds.top;
                                }
                            } else if (isWithAnchor) {
                                this.contentRect.top = z3 ? this.anchorRect.bottom - measuredHeight : this.anchorRect.bottom;
                            } else {
                                this.contentRect.top = this.contentBounds.bottom - measuredHeight;
                            }
                        } else if (isWithAnchor) {
                            this.contentRect.top = z3 ? this.anchorRect.top : this.anchorRect.top - measuredHeight;
                        } else {
                            this.contentRect.top = this.contentBounds.top;
                        }
                    } else if (isWithAnchor) {
                        this.contentRect.top = this.anchorRect.bottom;
                        offsetY += this.anchorRect.centerY() - (this.contentRect.top + (measuredHeight >> 1));
                    } else {
                        this.contentRect.top = this.contentBounds.top + ((this.contentBounds.height() - measuredHeight) >> 1);
                    }
                    Rect rect2 = this.contentRect;
                    rect2.top = (rect2.top + this.childTopMargin) - this.childBottomMargin;
                    if (this.mHelper.isAutoLocatePopup() && this.mHelper.isWithAnchor()) {
                        int i16 = this.contentRect.top + measuredHeight + offsetY;
                        if (i15 != 48) {
                            if (z3) {
                                i8 = this.anchorRect.bottom;
                            } else {
                                i8 = this.contentBounds.height() - this.anchorRect.bottom;
                            }
                            if (measuredHeight > i8) {
                                if (z3) {
                                    i9 = 0;
                                } else {
                                    i9 = i16 - this.anchorRect.top;
                                }
                                offsetY -= i9;
                            }
                        } else {
                            if (measuredHeight > (z3 ? i4 - this.anchorRect.top : this.anchorRect.top)) {
                                if (z3) {
                                    i7 = 0;
                                } else {
                                    i7 = this.anchorRect.bottom - this.contentRect.top;
                                }
                                offsetY += i7;
                            }
                        }
                    }
                    Rect rect3 = this.contentRect;
                    rect3.set(rect3.left, this.contentRect.top, this.contentRect.left + measuredWidth, this.contentRect.top + measuredHeight);
                    this.contentRect.offset(offsetX, offsetY);
                    if (!this.contentBounds.contains(this.contentRect)) {
                        if (this.contentRect.left < this.contentBounds.left) {
                            this.contentRect.offsetTo(this.contentBounds.left, this.contentRect.top);
                        }
                        if (this.contentRect.right > this.contentBounds.right) {
                            int i17 = this.contentRect.right - this.contentBounds.right;
                            if (i17 > this.contentRect.left - this.contentBounds.left) {
                                this.contentRect.offsetTo(this.contentBounds.left, this.contentRect.top);
                                this.contentRect.right = this.contentBounds.right;
                            } else {
                                this.contentRect.offset(-i17, 0);
                            }
                        }
                        if (this.contentRect.top < this.contentBounds.top) {
                            Rect rect4 = this.contentRect;
                            rect4.offsetTo(rect4.left, this.contentBounds.top);
                        }
                        if (this.contentRect.bottom > this.contentBounds.bottom) {
                            int i18 = this.contentRect.bottom - this.contentBounds.bottom;
                            if (i18 > this.contentRect.bottom - this.contentBounds.bottom) {
                                Rect rect5 = this.contentRect;
                                rect5.offsetTo(rect5.left, this.contentBounds.top);
                                this.contentRect.bottom = this.contentBounds.bottom;
                            } else {
                                this.contentRect.offset(0, -i18);
                                this.touchableRect.set(this.contentRect);
                                this.touchableRect.left += this.childLeftMargin;
                                this.touchableRect.top += this.childTopMargin;
                                this.touchableRect.right -= this.childRightMargin;
                                this.touchableRect.bottom -= this.childBottomMargin;
                                childAt.layout(this.contentRect.left, this.contentRect.top, this.contentRect.right, this.contentRect.bottom);
                                if (z) {
                                    this.mMaskLayout.handleAlignBackground(this.mHelper.getAlignBackgroundGravity(), this.contentRect.left, this.contentRect.top, this.contentRect.right, this.contentRect.bottom);
                                }
                                if (isWithAnchor) {
                                    this.popupRect.set(this.contentRect);
                                    this.mHelper.onPopupLayout(this.popupRect, this.anchorRect);
                                }
                            }
                        }
                    }
                    this.touchableRect.set(this.contentRect);
                    this.touchableRect.left += this.childLeftMargin;
                    this.touchableRect.top += this.childTopMargin;
                    this.touchableRect.right -= this.childRightMargin;
                    this.touchableRect.bottom -= this.childBottomMargin;
                    childAt.layout(this.contentRect.left, this.contentRect.top, this.contentRect.right, this.contentRect.bottom);
                    if (z) {
                    }
                    if (isWithAnchor) {
                    }
                }
                i10 = i6;
            }
            i11++;
            childCount = i5;
            c = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        PopupMaskLayout popupMaskLayout = this.mMaskLayout;
        if (popupMaskLayout != null) {
            popupMaskLayout.handleStart(-2);
        }
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null) {
            basePopupHelper.onAttachToWindow();
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null && basePopupHelper.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.childLeftMargin > 0 || this.childTopMargin > 0 || this.childRightMargin > 0 || this.childBottomMargin > 0) {
            if (this.mMaskLayout == null) {
                return super.dispatchTouchEvent(motionEvent);
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (this.contentRect.contains(x, y) && !this.touchableRect.contains(x, y)) {
                return this.mMaskLayout.dispatchTouchEvent(motionEvent);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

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
            PopupLog.i(TAG, "dispatchKeyEvent: >>> onBackPressed");
            return this.mHelper.onBackPressed();
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null && basePopupHelper.onTouchEvent(motionEvent)) {
            return true;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (motionEvent.getAction() != 0 || (x >= 0 && x < getWidth() && y >= 0 && y < getHeight())) {
            if (motionEvent.getAction() == 4 && this.mHelper != null) {
                PopupLog.i(TAG, "onTouchEvent:[ACTION_OUTSIDE] >>> onOutSideTouch");
                return this.mHelper.onOutSideTouch();
            }
        } else if (this.mHelper != null) {
            PopupLog.i(TAG, "onTouchEvent:[ACTION_DOWN] >>> onOutSideTouch");
            return this.mHelper.onOutSideTouch();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clear(true);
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
        requestLayout();
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        (getContext() instanceof Activity ? ((Activity) getContext()).getWindow().getDecorView() : this).post(new Runnable() {
            /* class com.slzhibo.library.ui.view.widget.pop.basepopup.PopupDecorViewProxy.AnonymousClass2 */

            public void run() {
                PopupDecorViewProxy.this.updateLayout();
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupEvent.EventObserver
    public void onEvent(Message message) {
        Rect rect;
        if (message.what == 3 && (rect = this.keyboardBoundsCache) != null) {
            onKeyboardChange(rect, this.keyboardVisibleCache);
        }
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null && basePopupHelper.mPopupWindow != null) {
            this.mHelper.mPopupWindow.onWindowFocusChanged(this, z);
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils.OnKeyboardChangeListener
    public void onKeyboardChange(Rect rect, boolean z) {
        if (!this.mHelper.isOutSideTouchable() || this.mHelper.isOverlayStatusbar()) {
            int i = 0;
            if (((this.mHelper.flag & 1048576) != 0) || (!ScreenUtils.isLandscape() && (this.mHelper.getSoftInputMode() == 32 || this.mHelper.getSoftInputMode() == 16))) {
                if (this.keyboardBoundsCache == null) {
                    this.keyboardBoundsCache = new Rect();
                }
                this.keyboardBoundsCache.set(rect);
                this.keyboardVisibleCache = z;
                View view = this.mHelper.keybaordAlignView;
                if (!((this.mHelper.flag & 65536) == 0 || this.mHelper.keybaordAlignViewId == 0)) {
                    view = this.mTarget.findViewById(this.mHelper.keybaordAlignViewId);
                }
                if ((this.mHelper.flag & 131072) != 0 || view == null) {
                    view = this.mTarget;
                }
                boolean z2 = (this.mHelper.flag & 524288) != 0;
                view.getLocationOnScreen(this.location);
                int height = this.location[1] + view.getHeight();
                if (z && rect.height() > 0) {
                    int i2 = rect.top - height;
                    if (height > rect.top || (this.mHelper.flag & 262144) == 0 || !this.lastKeyboardBounds.isEmpty()) {
                        i = (!this.mHelper.isWithAnchor() || (PopupUiUtils.computeGravity(this.popupRect, this.anchorRect) & 112) != 48) ? i2 : i2 - this.mHelper.getAnchorViewBound().height();
                    }
                }
                if (z2) {
                    animateTranslate(this.mTarget, z, i);
                } else {
                    View view2 = this.mTarget;
                    view2.setTranslationY(z ? view2.getTranslationY() + ((float) i) : 0.0f);
                }
                if (z) {
                    this.lastKeyboardBounds.set(rect);
                } else {
                    this.lastKeyboardBounds.setEmpty();
                }
            }
        }
    }

    private void animateTranslate(View view, boolean z, int i) {
        view.animate().cancel();
        if (z) {
            view.animate().translationYBy((float) i).setDuration(300).start();
        } else {
            view.animate().translationY(0.0f).setDuration(200).start();
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.ClearMemoryObject
    public void clear(boolean z) {
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null) {
            basePopupHelper.mKeyboardStateChangeListener = null;
            basePopupHelper.removeEventObserver(this);
        }
        PopupMaskLayout popupMaskLayout = this.mMaskLayout;
        if (popupMaskLayout != null) {
            popupMaskLayout.clear(z);
        }
        View view = this.mTarget;
        if (view != null) {
            view.setOnClickListener(null);
        }
        this.mHelper = null;
        this.mTarget = null;
    }
}
