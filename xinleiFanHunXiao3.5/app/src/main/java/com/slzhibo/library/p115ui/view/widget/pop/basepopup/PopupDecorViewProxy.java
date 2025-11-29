package com.slzhibo.library.p115ui.view.widget.pop.basepopup;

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
import com.slzhibo.library.p115ui.view.widget.pop.basepopup.BasePopupEvent;
import com.slzhibo.library.p115ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.p115ui.view.widget.pop.util.KeyboardUtils;
import com.slzhibo.library.p115ui.view.widget.pop.util.PopupUiUtils;
import com.slzhibo.library.p115ui.view.widget.pop.util.log.PopupLog;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.PopupDecorViewProxy */
/* loaded from: classes6.dex */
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

    @Override // android.view.ViewGroup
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
        this.emptyInterceptClickListener = new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.widget.pop.basepopup.PopupDecorViewProxy.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        };
        this.isStatusBarVisible = true;
        this.keyboardVisibleCache = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PopupDecorViewProxy(Context context, BasePopupHelper basePopupHelper) {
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
                    KeyboardUtils.open(findViewById, 350L);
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

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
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
        BasePopupHelper basePopupHelper = this.mHelper;
        if ((i2 & basePopupHelper.overlayNavigationBarMode) == 0) {
            int navigationBarGravity = basePopupHelper.getNavigationBarGravity();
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
        BasePopupHelper basePopupHelper = this.mHelper;
        if ((i2 & basePopupHelper.overlayNavigationBarMode) == 0) {
            int navigationBarGravity = basePopupHelper.getNavigationBarGravity();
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
            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, 0, layoutParams.width);
            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, 0, layoutParams.height);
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
                int i7 = anchorViewBound.right;
                i7 = size - i7;
                int i8 = size2 - anchorViewBound.bottom;
                i4 = mode;
                i3 = mode2;
                if (this.mHelper.horizontalGravityMode == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE) {
                    i5 = size - i5;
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
                i4 = mode;
                i3 = mode2;
            }
            i3 = 1073741824;
            if (this.mHelper.isAlignAnchorWidth()) {
                size = this.mHelper.getAnchorViewBound().width();
                i4 = 1073741824;
            }
            if (this.mHelper.isAlignAnchorHeight()) {
                size2 = this.mHelper.getAnchorViewBound().height();
                i3 = 1073741824;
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
                i3 = 1073741824;
            }
            if (this.mHelper.getMaxHeight() > 0 && size2 > this.mHelper.getMaxHeight()) {
                size2 = this.mHelper.getMaxHeight();
            }
            view.measure(View.MeasureSpec.makeMeasureSpec(size, i4), View.MeasureSpec.makeMeasureSpec(size2, i3));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        getLocationOnScreen(this.location);
        layoutInternal(i, i2, i3, i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0366  */
    @SuppressLint({"RtlHardcoded"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void layoutInternal(int i, int i2, int i3, int i4) {
        int i5;
        int childCount = getChildCount();
        char c = 0;
        int i6 = i2;
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() == 8) {
                childCount = childCount;
            } else {
                Object[] objArr = new Object[2];
                objArr[c] = childAt;
                objArr[1] = Integer.valueOf(i6);
                PopupLog.m1211i("lllay", objArr);
                int i8 = 536870912;
                if ((this.mHelper.overlayStatusBarMode & (childAt == this.mMaskLayout ? 268435456 : 536870912)) != 0) {
                    i6 = 0;
                } else if (i6 == 0) {
                    i6 += PopupUiUtils.getStatusBarHeight();
                }
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                this.contentBounds.set(i, i6, i3, i4);
                int navigationBarGravity = this.mHelper.getNavigationBarGravity();
                int i9 = this.mHelper.overlayNavigationBarMode;
                if (childAt == this.mMaskLayout) {
                    i8 = 268435456;
                }
                int navigationBarSize = (i9 & i8) == 0 ? this.mHelper.getNavigationBarSize() : 0;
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
                    Rect rect = this.contentBounds;
                    BasePopupHelper basePopupHelper = this.mHelper;
                    rect.offset(basePopupHelper.maskOffsetX, basePopupHelper.maskOffsetY);
                    Rect rect2 = this.contentBounds;
                    int i10 = rect2.left;
                    childAt.layout(i10, rect2.top, getMeasuredWidth() + i10, this.contentBounds.top + getMeasuredHeight());
                    childCount = childCount;
                    i6 = i6;
                } else {
                    this.anchorRect.set(this.mHelper.getAnchorViewBound());
                    Rect rect3 = this.anchorRect;
                    int[] iArr = this.location;
                    childCount = childCount;
                    rect3.offset(-iArr[0], -iArr[1]);
                    boolean isWithAnchor = this.mHelper.isWithAnchor();
                    boolean z2 = this.mHelper.horizontalGravityMode == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE;
                    i6 = i6;
                    boolean z3 = this.mHelper.verticalGravityMode == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE;
                    if (this.mHelper.layoutDirection == 1) {
                        offsetX = (offsetX ^ (-1)) + 1;
                    }
                    int i11 = popupGravity & 7;
                    if (i11 != 1) {
                        if (i11 != 3) {
                            if (i11 != 5) {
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
                        Rect rect4 = this.contentRect;
                        Rect rect5 = this.anchorRect;
                        rect4.left = rect5.left;
                        offsetX += rect5.centerX() - (this.contentRect.left + (measuredWidth >> 1));
                    } else {
                        Rect rect6 = this.contentRect;
                        Rect rect7 = this.contentBounds;
                        rect6.left = rect7.left + ((rect7.width() - measuredWidth) >> 1);
                    }
                    Rect rect8 = this.contentRect;
                    rect8.left += this.childLeftMargin - this.childRightMargin;
                    int i12 = popupGravity & 112;
                    if (i12 != 16) {
                        if (i12 != 48) {
                            if (i12 != 80) {
                                if (isWithAnchor) {
                                    rect8.top = this.anchorRect.bottom;
                                } else {
                                    rect8.top = this.contentBounds.top;
                                }
                            } else if (isWithAnchor) {
                                int i13 = this.anchorRect.bottom;
                                if (z3) {
                                    i13 -= measuredHeight;
                                }
                                rect8.top = i13;
                            } else {
                                rect8.top = this.contentBounds.bottom - measuredHeight;
                            }
                        } else if (isWithAnchor) {
                            int i14 = this.anchorRect.top;
                            if (!z3) {
                                i14 -= measuredHeight;
                            }
                            rect8.top = i14;
                        } else {
                            rect8.top = this.contentBounds.top;
                        }
                    } else if (isWithAnchor) {
                        Rect rect9 = this.anchorRect;
                        rect8.top = rect9.bottom;
                        offsetY += rect9.centerY() - (this.contentRect.top + (measuredHeight >> 1));
                    } else {
                        Rect rect10 = this.contentBounds;
                        rect8.top = rect10.top + ((rect10.height() - measuredHeight) >> 1);
                    }
                    Rect rect11 = this.contentRect;
                    rect11.top = (rect11.top + this.childTopMargin) - this.childBottomMargin;
                    if (this.mHelper.isAutoLocatePopup() && this.mHelper.isWithAnchor()) {
                        int i15 = this.contentRect.top + measuredHeight + offsetY;
                        if (i12 != 48) {
                            if (z3) {
                                i5 = this.anchorRect.bottom;
                            } else {
                                i5 = this.contentBounds.height() - this.anchorRect.bottom;
                            }
                            if (measuredHeight > i5) {
                                offsetY -= z3 ? 0 : i15 - this.anchorRect.top;
                            }
                        } else {
                            int i16 = this.anchorRect.top;
                            if (z3) {
                                i16 = i4 - i16;
                            }
                            if (measuredHeight > i16) {
                                offsetY += z3 ? 0 : this.anchorRect.bottom - this.contentRect.top;
                            }
                        }
                    }
                    Rect rect12 = this.contentRect;
                    int i17 = rect12.left;
                    int i18 = rect12.top;
                    rect12.set(i17, i18, measuredWidth + i17, measuredHeight + i18);
                    this.contentRect.offset(offsetX, offsetY);
                    if (!this.contentBounds.contains(this.contentRect)) {
                        Rect rect13 = this.contentRect;
                        int i19 = rect13.left;
                        int i20 = this.contentBounds.left;
                        if (i19 < i20) {
                            rect13.offsetTo(i20, rect13.top);
                        }
                        Rect rect14 = this.contentRect;
                        int i21 = rect14.right;
                        Rect rect15 = this.contentBounds;
                        int i22 = rect15.right;
                        if (i21 > i22) {
                            int i23 = i21 - i22;
                            int i24 = rect14.left;
                            int i25 = rect15.left;
                            if (i23 > i24 - i25) {
                                rect14.offsetTo(i25, rect14.top);
                                this.contentRect.right = this.contentBounds.right;
                            } else {
                                rect14.offset(-i23, 0);
                            }
                        }
                        Rect rect16 = this.contentRect;
                        int i26 = rect16.top;
                        int i27 = this.contentBounds.top;
                        if (i26 < i27) {
                            rect16.offsetTo(rect16.left, i27);
                        }
                        Rect rect17 = this.contentRect;
                        int i28 = rect17.bottom;
                        Rect rect18 = this.contentBounds;
                        int i29 = rect18.bottom;
                        if (i28 > i29) {
                            int i30 = i28 - i29;
                            if (i30 > i28 - i29) {
                                rect17.offsetTo(rect17.left, rect18.top);
                                this.contentRect.bottom = this.contentBounds.bottom;
                            } else {
                                rect17.offset(0, -i30);
                                this.touchableRect.set(this.contentRect);
                                Rect rect19 = this.touchableRect;
                                rect19.left += this.childLeftMargin;
                                rect19.top += this.childTopMargin;
                                rect19.right -= this.childRightMargin;
                                rect19.bottom -= this.childBottomMargin;
                                Rect rect20 = this.contentRect;
                                childAt.layout(rect20.left, rect20.top, rect20.right, rect20.bottom);
                                if (z) {
                                    PopupMaskLayout popupMaskLayout = this.mMaskLayout;
                                    int alignBackgroundGravity = this.mHelper.getAlignBackgroundGravity();
                                    Rect rect21 = this.contentRect;
                                    popupMaskLayout.handleAlignBackground(alignBackgroundGravity, rect21.left, rect21.top, rect21.right, rect21.bottom);
                                }
                                if (isWithAnchor) {
                                    this.popupRect.set(this.contentRect);
                                    this.mHelper.onPopupLayout(this.popupRect, this.anchorRect);
                                }
                            }
                        }
                    }
                    this.touchableRect.set(this.contentRect);
                    Rect rect192 = this.touchableRect;
                    rect192.left += this.childLeftMargin;
                    rect192.top += this.childTopMargin;
                    rect192.right -= this.childRightMargin;
                    rect192.bottom -= this.childBottomMargin;
                    Rect rect202 = this.contentRect;
                    childAt.layout(rect202.left, rect202.top, rect202.right, rect202.bottom);
                    if (z) {
                    }
                    if (isWithAnchor) {
                    }
                }
            }
            i7++;
            c = 0;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        PopupMaskLayout popupMaskLayout = this.mMaskLayout;
        if (popupMaskLayout != null) {
            popupMaskLayout.handleStart(-2L);
        }
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null) {
            basePopupHelper.onAttachToWindow();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null && basePopupHelper.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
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
            PopupLog.m1211i(TAG, "dispatchKeyEvent: >>> onBackPressed");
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
                PopupLog.m1211i(TAG, "onTouchEvent:[ACTION_OUTSIDE] >>> onOutSideTouch");
                return this.mHelper.onOutSideTouch();
            }
        } else if (this.mHelper != null) {
            PopupLog.m1211i(TAG, "onTouchEvent:[ACTION_DOWN] >>> onOutSideTouch");
            return this.mHelper.onOutSideTouch();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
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

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        (getContext() instanceof Activity ? ((Activity) getContext()).getWindow().getDecorView() : this).post(new Runnable() { // from class: com.slzhibo.library.ui.view.widget.pop.basepopup.PopupDecorViewProxy.2
            @Override // java.lang.Runnable
            public void run() {
                PopupDecorViewProxy.this.updateLayout();
            }
        });
    }

    @Override // com.slzhibo.library.p115ui.view.widget.pop.basepopup.BasePopupEvent.EventObserver
    public void onEvent(Message message) {
        Rect rect;
        if (message.what == 3 && (rect = this.keyboardBoundsCache) != null) {
            onKeyboardChange(rect, this.keyboardVisibleCache);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        BasePopupWindow basePopupWindow;
        super.onWindowFocusChanged(z);
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null && (basePopupWindow = basePopupHelper.mPopupWindow) != null) {
            basePopupWindow.onWindowFocusChanged(this, z);
        }
    }

    @Override // com.slzhibo.library.p115ui.view.widget.pop.util.KeyboardUtils.OnKeyboardChangeListener
    public void onKeyboardChange(Rect rect, boolean z) {
        int i;
        if (!this.mHelper.isOutSideTouchable() || this.mHelper.isOverlayStatusbar()) {
            int i2 = 0;
            if (((this.mHelper.flag & 1048576) != 0) || (!ScreenUtils.isLandscape() && (this.mHelper.getSoftInputMode() == 32 || this.mHelper.getSoftInputMode() == 16))) {
                if (this.keyboardBoundsCache == null) {
                    this.keyboardBoundsCache = new Rect();
                }
                this.keyboardBoundsCache.set(rect);
                this.keyboardVisibleCache = z;
                BasePopupHelper basePopupHelper = this.mHelper;
                View view = basePopupHelper.keybaordAlignView;
                if (!((basePopupHelper.flag & 65536) == 0 || (i = basePopupHelper.keybaordAlignViewId) == 0)) {
                    view = this.mTarget.findViewById(i);
                }
                if ((this.mHelper.flag & 131072) != 0 || view == null) {
                    view = this.mTarget;
                }
                boolean z2 = (this.mHelper.flag & 524288) != 0;
                view.getLocationOnScreen(this.location);
                int height = this.location[1] + view.getHeight();
                if (z && rect.height() > 0) {
                    int i3 = rect.top;
                    int i4 = i3 - height;
                    if (height > i3 || (this.mHelper.flag & 262144) == 0 || !this.lastKeyboardBounds.isEmpty()) {
                        i2 = (!this.mHelper.isWithAnchor() || (PopupUiUtils.computeGravity(this.popupRect, this.anchorRect) & 112) != 48) ? i4 : i4 - this.mHelper.getAnchorViewBound().height();
                    }
                }
                if (z2) {
                    animateTranslate(this.mTarget, z, i2);
                } else {
                    View view2 = this.mTarget;
                    view2.setTranslationY(z ? view2.getTranslationY() + i2 : 0.0f);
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
            view.animate().translationYBy(i).setDuration(300L).start();
        } else {
            view.animate().translationY(0.0f).setDuration(200L).start();
        }
    }

    @Override // com.slzhibo.library.p115ui.view.widget.pop.basepopup.ClearMemoryObject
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
