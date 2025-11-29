package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Message;
import android.view.KeyEvent;
import android.view.KeyEvent.DispatcherState;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.blankj.utilcode.util.ScreenUtils;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupEvent.EventObserver;
import com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils;
import com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils.OnKeyboardChangeListener;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUiUtils;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;

final class PopupDecorViewProxy extends ViewGroup implements OnKeyboardChangeListener, EventObserver, ClearMemoryObject {
    private static final String TAG = "PopupDecorViewProxy";
    private Rect anchorRect;
    private int childBottomMargin;
    private int childLeftMargin;
    private int childRightMargin;
    private int childTopMargin;
    private Rect contentBounds;
    private Rect contentRect;
    private OnClickListener emptyInterceptClickListener;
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
        this.emptyInterceptClickListener = new OnClickListener() {
            public void onClick(View view) {
            }
        };
        this.isStatusBarVisible = true;
        this.keyboardVisibleCache = null;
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
        basePopupHelper = this.mHelper;
        basePopupHelper.mKeyboardStateChangeListener = this;
        setClipChildren(basePopupHelper.isClipChildren());
        this.mMaskLayout = new PopupMaskLayout(getContext(), this.mHelper);
        setLayoutParams(new LayoutParams(-1, -1));
        addViewInLayout(this.mMaskLayout, -1, new LayoutParams(-1, -1));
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
            LayoutParams layoutParams2 = new WindowManager.LayoutParams();
            layoutParams2.copyFrom(layoutParams);
            layoutParams2.x = 0;
            layoutParams2.y = 0;
            layoutParams = view.findViewById(this.mHelper.contentRootId);
            if (layoutParams != null) {
                LayoutParams layoutParams3 = layoutParams.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = new FrameLayout.LayoutParams(this.mHelper.getLayoutParams());
                } else {
                    layoutParams3.width = this.mHelper.getLayoutParams().width;
                    layoutParams3.height = this.mHelper.getLayoutParams().height;
                    if (layoutParams3 instanceof MarginLayoutParams) {
                        MarginLayoutParams marginLayoutParams = (MarginLayoutParams) layoutParams3;
                        marginLayoutParams.leftMargin = this.mHelper.getLayoutParams().leftMargin;
                        marginLayoutParams.topMargin = this.mHelper.getLayoutParams().topMargin;
                        marginLayoutParams.rightMargin = this.mHelper.getLayoutParams().rightMargin;
                        marginLayoutParams.bottomMargin = this.mHelper.getLayoutParams().bottomMargin;
                    }
                }
                View view2 = (View) layoutParams.getParent();
                if (PopupUiUtils.isPopupBackgroundView(view2)) {
                    LayoutParams layoutParams4 = view2.getLayoutParams();
                    if (layoutParams4 == null) {
                        layoutParams4 = new LayoutParams(layoutParams3);
                    } else {
                        layoutParams4.height = -1;
                        layoutParams4.width = -1;
                    }
                    view2.setLayoutParams(layoutParams4);
                }
                layoutParams.setLayoutParams(layoutParams3);
                if (layoutParams.isFocusable()) {
                    if (layoutParams instanceof ViewGroup) {
                        ((ViewGroup) layoutParams).setDescendantFocusability(262144);
                    }
                    PopupUiUtils.requestFocus(layoutParams);
                }
                if (this.mHelper.isAutoShowInputMethod()) {
                    EditText editText = this.mHelper.mAutoShowInputEdittext;
                    if (editText == null) {
                        editText = layoutParams.findFocus();
                    }
                    if (editText != null) {
                        layoutParams = editText;
                    }
                    KeyboardUtils.open(layoutParams, 350);
                }
            }
            layoutParams2.width = this.mHelper.getLayoutParams().width;
            layoutParams2.height = this.mHelper.getLayoutParams().height;
            this.childLeftMargin = this.mHelper.getLayoutParams().leftMargin;
            this.childTopMargin = this.mHelper.getLayoutParams().topMargin;
            this.childRightMargin = this.mHelper.getLayoutParams().rightMargin;
            this.childBottomMargin = this.mHelper.getLayoutParams().bottomMargin;
            this.mHelper.refreshNavigationBarBounds();
            if (layoutParams2.width > null) {
                layoutParams2.width += this.childLeftMargin + this.childRightMargin;
            }
            if (layoutParams2.height > null) {
                layoutParams2.height += this.childTopMargin + this.childBottomMargin;
            }
            addView(view, layoutParams2);
        }
    }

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
        int size = MeasureSpec.getSize(i);
        i = MeasureSpec.getMode(i);
        BasePopupHelper basePopupHelper = this.mHelper;
        if ((i2 & basePopupHelper.overlayNavigationBarMode) == 0) {
            i2 = basePopupHelper.getNavigationBarGravity();
            int navigationBarSize = this.mHelper.getNavigationBarSize();
            if (i2 == 3 || i2 == 5) {
                size -= navigationBarSize;
            }
        }
        return MeasureSpec.makeMeasureSpec(size, i);
    }

    private int adjustHeightMeasureSpec(int i, int i2) {
        if ((805306368 & i2) == 0) {
            return i;
        }
        int size = MeasureSpec.getSize(i);
        i = MeasureSpec.getMode(i);
        if ((this.mHelper.overlayStatusBarMode & i2) == 0 && this.isStatusBarVisible) {
            size -= PopupUiUtils.getStatusBarHeight();
        }
        BasePopupHelper basePopupHelper = this.mHelper;
        if ((i2 & basePopupHelper.overlayNavigationBarMode) == 0) {
            i2 = basePopupHelper.getNavigationBarGravity();
            int navigationBarSize = this.mHelper.getNavigationBarSize();
            if (i2 == 48 || i2 == 80) {
                size -= navigationBarSize;
            }
        }
        return MeasureSpec.makeMeasureSpec(size, i);
    }

    private void measureWrappedDecorView(View view, int i, int i2) {
        PopupDecorViewProxy popupDecorViewProxy = this;
        View view2 = view;
        if (view2 == null) {
            return;
        }
        if (view.getVisibility() != 8) {
            int i3;
            LayoutParams layoutParams = view.getLayoutParams();
            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, 0, layoutParams.width);
            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, 0, layoutParams.height);
            int size = MeasureSpec.getSize(childMeasureSpec);
            int size2 = MeasureSpec.getSize(childMeasureSpec2);
            childMeasureSpec = MeasureSpec.getMode(childMeasureSpec);
            childMeasureSpec2 = MeasureSpec.getMode(childMeasureSpec2);
            int popupGravity = popupDecorViewProxy.mHelper.getPopupGravity();
            int navigationBarGravity = popupDecorViewProxy.mHelper.getNavigationBarGravity();
            int navigationBarSize = popupDecorViewProxy.mHelper.getNavigationBarSize();
            if (popupDecorViewProxy.mHelper.isWithAnchor()) {
                Rect anchorViewBound = popupDecorViewProxy.mHelper.getAnchorViewBound();
                int i4 = anchorViewBound.left;
                int i5 = anchorViewBound.top;
                int i6 = anchorViewBound.right;
                int i7 = size - i6;
                int i8 = size2 - anchorViewBound.bottom;
                i = childMeasureSpec;
                i2 = childMeasureSpec2;
                if (popupDecorViewProxy.mHelper.horizontalGravityMode == BasePopupWindow$GravityMode.ALIGN_TO_ANCHOR_SIDE) {
                    i4 = size - i4;
                } else {
                    i6 = i7;
                }
                if (popupDecorViewProxy.mHelper.verticalGravityMode == BasePopupWindow$GravityMode.ALIGN_TO_ANCHOR_SIDE) {
                    i5 = size2 - anchorViewBound.top;
                    i8 = anchorViewBound.bottom;
                }
                if ((popupDecorViewProxy.mHelper.overlayNavigationBarMode & 536870912) == 0) {
                    if (navigationBarGravity == 3) {
                        i4 -= navigationBarSize;
                    } else if (navigationBarGravity == 5) {
                        i6 -= navigationBarSize;
                    } else if (navigationBarGravity == 48) {
                        i5 -= navigationBarSize;
                    } else if (navigationBarGravity == 80) {
                        i8 -= navigationBarSize;
                    }
                }
                childMeasureSpec = popupGravity & 7;
                if (childMeasureSpec == 3) {
                    if (layoutParams.width == -1) {
                        size = i4;
                    }
                    if (popupDecorViewProxy.mHelper.isFitsizable()) {
                        size = Math.min(size, i4);
                    }
                } else if (childMeasureSpec == 5) {
                    if (layoutParams.width == -1) {
                        size = i6;
                    }
                    if (popupDecorViewProxy.mHelper.isFitsizable()) {
                        size = Math.min(size, i6);
                    }
                }
                childMeasureSpec = popupGravity & 112;
                if (childMeasureSpec == 48) {
                    if (layoutParams.height == -1) {
                        size2 = i5;
                    }
                    if (popupDecorViewProxy.mHelper.isFitsizable()) {
                        size2 = Math.min(size2, i5);
                    }
                } else if (childMeasureSpec == 80) {
                    if (layoutParams.height == -1) {
                        size2 = i8;
                    }
                    if (popupDecorViewProxy.mHelper.isFitsizable()) {
                        size2 = Math.min(size2, i8);
                    }
                }
            } else {
                i = childMeasureSpec;
                i2 = childMeasureSpec2;
            }
            childMeasureSpec = 1073741824;
            if (popupDecorViewProxy.mHelper.isAlignAnchorWidth()) {
                size = popupDecorViewProxy.mHelper.getAnchorViewBound().width();
                i3 = 1073741824;
            } else {
                i3 = i;
            }
            if (popupDecorViewProxy.mHelper.isAlignAnchorHeight()) {
                size2 = popupDecorViewProxy.mHelper.getAnchorViewBound().height();
                childMeasureSpec2 = 1073741824;
            } else {
                childMeasureSpec2 = i2;
            }
            if (popupDecorViewProxy.mHelper.getMinWidth() > 0 && r5 < popupDecorViewProxy.mHelper.getMinWidth()) {
                size = popupDecorViewProxy.mHelper.getMinWidth();
                i3 = 1073741824;
            }
            if (popupDecorViewProxy.mHelper.getMaxWidth() > 0 && r5 > popupDecorViewProxy.mHelper.getMaxWidth()) {
                size = popupDecorViewProxy.mHelper.getMaxWidth();
                i3 = 1073741824;
            }
            if (popupDecorViewProxy.mHelper.getMinHeight() > 0 && r6 < popupDecorViewProxy.mHelper.getMinHeight()) {
                size2 = popupDecorViewProxy.mHelper.getMinHeight();
                childMeasureSpec2 = 1073741824;
            }
            if (popupDecorViewProxy.mHelper.getMaxHeight() <= 0 || r6 <= popupDecorViewProxy.mHelper.getMaxHeight()) {
                childMeasureSpec = childMeasureSpec2;
            } else {
                size2 = popupDecorViewProxy.mHelper.getMaxHeight();
            }
            view2.measure(MeasureSpec.makeMeasureSpec(size, i3), MeasureSpec.makeMeasureSpec(size2, childMeasureSpec));
        }
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        getLocationOnScreen(this.location);
        layoutInternal(i, i2, i3, i4);
    }

    @SuppressLint({"RtlHardcoded"})
    private void layoutInternal(int i, int i2, int i3, int i4) {
        ViewGroup viewGroup = this;
        int i5 = i4;
        int childCount = getChildCount();
        int i6 = 0;
        int i7 = i2;
        int i8 = 0;
        while (i8 < childCount) {
            int i9;
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() == 8) {
                i9 = childCount;
            } else {
                int i10;
                PopupLog.i("lllay", childAt, Integer.valueOf(i7));
                int i11 = 536870912;
                if ((viewGroup.mHelper.overlayStatusBarMode & (childAt == viewGroup.mMaskLayout ? 268435456 : 536870912)) != 0) {
                    i7 = 0;
                } else if (i7 == 0) {
                    i7 += PopupUiUtils.getStatusBarHeight();
                }
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                viewGroup.contentBounds.set(i, i7, i3, i5);
                int navigationBarGravity = viewGroup.mHelper.getNavigationBarGravity();
                int i12 = viewGroup.mHelper.overlayNavigationBarMode;
                if (childAt == viewGroup.mMaskLayout) {
                    i11 = 268435456;
                }
                int navigationBarSize = (i12 & i11) == 0 ? viewGroup.mHelper.getNavigationBarSize() : 0;
                Rect rect;
                if (navigationBarGravity == 3) {
                    rect = viewGroup.contentBounds;
                    rect.left += navigationBarSize;
                } else if (navigationBarGravity == 5) {
                    rect = viewGroup.contentBounds;
                    rect.right -= navigationBarSize;
                } else if (navigationBarGravity == 48) {
                    rect = viewGroup.contentBounds;
                    rect.top += navigationBarSize;
                } else if (navigationBarGravity == 80) {
                    Rect rect2 = viewGroup.contentBounds;
                    rect2.bottom -= navigationBarSize;
                }
                navigationBarSize = viewGroup.mHelper.getPopupGravity();
                i11 = viewGroup.mHelper.getOffsetX();
                navigationBarGravity = viewGroup.mHelper.getOffsetY();
                Object obj = (!viewGroup.mHelper.isAlignBackground() || viewGroup.mHelper.getAlignBackgroundGravity() == 0) ? null : 1;
                Rect rect3;
                if (childAt == viewGroup.mMaskLayout) {
                    rect3 = viewGroup.contentBounds;
                    BasePopupHelper basePopupHelper = viewGroup.mHelper;
                    rect3.offset(basePopupHelper.maskOffsetX, basePopupHelper.maskOffsetY);
                    rect3 = viewGroup.contentBounds;
                    measuredWidth = rect3.left;
                    childAt.layout(measuredWidth, rect3.top, getMeasuredWidth() + measuredWidth, viewGroup.contentBounds.top + getMeasuredHeight());
                    i9 = childCount;
                    i10 = i7;
                } else {
                    Rect rect4;
                    int i13;
                    PopupMaskLayout popupMaskLayout;
                    viewGroup.anchorRect.set(viewGroup.mHelper.getAnchorViewBound());
                    Rect rect5 = viewGroup.anchorRect;
                    int[] iArr = viewGroup.location;
                    i9 = childCount;
                    rect5.offset(-iArr[0], -iArr[1]);
                    boolean isWithAnchor = viewGroup.mHelper.isWithAnchor();
                    Object obj2 = viewGroup.mHelper.horizontalGravityMode == BasePopupWindow$GravityMode.ALIGN_TO_ANCHOR_SIDE ? 1 : null;
                    i10 = i7;
                    Object obj3 = viewGroup.mHelper.verticalGravityMode == BasePopupWindow$GravityMode.ALIGN_TO_ANCHOR_SIDE ? 1 : null;
                    if (viewGroup.mHelper.layoutDirection == 1) {
                        i11 = (i11 ^ -1) + 1;
                    }
                    i12 = navigationBarSize & 7;
                    if (i12 != 1) {
                        if (i12 != 3) {
                            if (i12 != 5) {
                                if (isWithAnchor) {
                                    viewGroup.contentRect.left = viewGroup.anchorRect.left;
                                } else {
                                    viewGroup.contentRect.left = viewGroup.contentBounds.left;
                                }
                            } else if (isWithAnchor) {
                                viewGroup.contentRect.left = obj2 != null ? viewGroup.anchorRect.right - measuredWidth : viewGroup.anchorRect.right;
                            } else {
                                viewGroup.contentRect.left = viewGroup.contentBounds.right - measuredWidth;
                            }
                        } else if (isWithAnchor) {
                            viewGroup.contentRect.left = obj2 != null ? viewGroup.anchorRect.left : viewGroup.anchorRect.left - measuredWidth;
                        } else {
                            viewGroup.contentRect.left = viewGroup.contentBounds.left;
                        }
                    } else if (isWithAnchor) {
                        rect5 = viewGroup.contentRect;
                        rect4 = viewGroup.anchorRect;
                        rect5.left = rect4.left;
                        i11 += rect4.centerX() - (viewGroup.contentRect.left + (measuredWidth >> 1));
                    } else {
                        rect5 = viewGroup.contentRect;
                        rect4 = viewGroup.contentBounds;
                        rect5.left = rect4.left + ((rect4.width() - measuredWidth) >> 1);
                    }
                    rect5 = viewGroup.contentRect;
                    rect5.left += viewGroup.childLeftMargin - viewGroup.childRightMargin;
                    navigationBarSize &= 112;
                    if (navigationBarSize != 16) {
                        int i14;
                        if (navigationBarSize != 48) {
                            if (navigationBarSize != 80) {
                                if (isWithAnchor) {
                                    rect5.top = viewGroup.anchorRect.bottom;
                                } else {
                                    rect5.top = viewGroup.contentBounds.top;
                                }
                            } else if (isWithAnchor) {
                                i14 = viewGroup.anchorRect.bottom;
                                if (obj3 != null) {
                                    i14 -= measuredHeight;
                                }
                                rect5.top = i14;
                            } else {
                                rect5.top = viewGroup.contentBounds.bottom - measuredHeight;
                            }
                        } else if (isWithAnchor) {
                            i14 = viewGroup.anchorRect.top;
                            if (obj3 == null) {
                                i14 -= measuredHeight;
                            }
                            rect5.top = i14;
                        } else {
                            rect5.top = viewGroup.contentBounds.top;
                        }
                    } else if (isWithAnchor) {
                        rect4 = viewGroup.anchorRect;
                        rect5.top = rect4.bottom;
                        navigationBarGravity += rect4.centerY() - (viewGroup.contentRect.top + (measuredHeight >> 1));
                    } else {
                        rect4 = viewGroup.contentBounds;
                        rect5.top = rect4.top + ((rect4.height() - measuredHeight) >> 1);
                    }
                    rect5 = viewGroup.contentRect;
                    rect5.top = (rect5.top + viewGroup.childTopMargin) - viewGroup.childBottomMargin;
                    if (viewGroup.mHelper.isAutoLocatePopup() && viewGroup.mHelper.isWithAnchor()) {
                        i13 = (viewGroup.contentRect.top + measuredHeight) + navigationBarGravity;
                        if (navigationBarSize != 48) {
                            if (obj3 != null) {
                                navigationBarSize = viewGroup.anchorRect.bottom;
                            } else {
                                navigationBarSize = viewGroup.contentBounds.height() - viewGroup.anchorRect.bottom;
                            }
                            if (measuredHeight > navigationBarSize) {
                                if (obj3 != null) {
                                    i7 = 0;
                                } else {
                                    i7 = i13 - viewGroup.anchorRect.top;
                                }
                                navigationBarGravity -= i7;
                            }
                        } else {
                            i13 = viewGroup.anchorRect.top;
                            if (obj3 != null) {
                                i13 = i5 - i13;
                            }
                            if (measuredHeight > i13) {
                                if (obj3 != null) {
                                    i7 = 0;
                                } else {
                                    i7 = viewGroup.anchorRect.bottom - viewGroup.contentRect.top;
                                }
                                navigationBarGravity += i7;
                            }
                        }
                    }
                    Rect rect6 = viewGroup.contentRect;
                    i13 = rect6.left;
                    navigationBarSize = rect6.top;
                    rect6.set(i13, navigationBarSize, measuredWidth + i13, measuredHeight + navigationBarSize);
                    viewGroup.contentRect.offset(i11, navigationBarGravity);
                    if ((viewGroup.contentBounds.contains(viewGroup.contentRect) ^ 1) != 0) {
                        rect6 = viewGroup.contentRect;
                        measuredWidth = rect6.left;
                        measuredHeight = viewGroup.contentBounds.left;
                        if (measuredWidth < measuredHeight) {
                            rect6.offsetTo(measuredHeight, rect6.top);
                        }
                        rect6 = viewGroup.contentRect;
                        measuredWidth = rect6.right;
                        Rect rect7 = viewGroup.contentBounds;
                        i13 = rect7.right;
                        if (measuredWidth > i13) {
                            measuredWidth -= i13;
                            i13 = rect6.left;
                            measuredHeight = rect7.left;
                            if (measuredWidth > i13 - measuredHeight) {
                                rect6.offsetTo(measuredHeight, rect6.top);
                                viewGroup.contentRect.right = viewGroup.contentBounds.right;
                            } else {
                                rect6.offset(-measuredWidth, 0);
                            }
                        }
                        rect6 = viewGroup.contentRect;
                        measuredWidth = rect6.top;
                        measuredHeight = viewGroup.contentBounds.top;
                        if (measuredWidth < measuredHeight) {
                            rect6.offsetTo(rect6.left, measuredHeight);
                        }
                        rect6 = viewGroup.contentRect;
                        measuredWidth = rect6.bottom;
                        rect7 = viewGroup.contentBounds;
                        i13 = rect7.bottom;
                        if (measuredWidth > i13) {
                            navigationBarSize = measuredWidth - i13;
                            if (navigationBarSize > measuredWidth - i13) {
                                rect6.offsetTo(rect6.left, rect7.top);
                                viewGroup.contentRect.bottom = viewGroup.contentBounds.bottom;
                            } else {
                                rect6.offset(0, -navigationBarSize);
                                viewGroup.touchableRect.set(viewGroup.contentRect);
                                rect6 = viewGroup.touchableRect;
                                rect6.left += viewGroup.childLeftMargin;
                                rect6.top += viewGroup.childTopMargin;
                                rect6.right -= viewGroup.childRightMargin;
                                rect6.bottom -= viewGroup.childBottomMargin;
                                rect6 = viewGroup.contentRect;
                                childAt.layout(rect6.left, rect6.top, rect6.right, rect6.bottom);
                                if (obj != null) {
                                    popupMaskLayout = viewGroup.mMaskLayout;
                                    navigationBarGravity = viewGroup.mHelper.getAlignBackgroundGravity();
                                    rect3 = viewGroup.contentRect;
                                    popupMaskLayout.handleAlignBackground(navigationBarGravity, rect3.left, rect3.top, rect3.right, rect3.bottom);
                                }
                                if (isWithAnchor) {
                                    viewGroup.popupRect.set(viewGroup.contentRect);
                                    viewGroup.mHelper.onPopupLayout(viewGroup.popupRect, viewGroup.anchorRect);
                                }
                            }
                        }
                    }
                    viewGroup.touchableRect.set(viewGroup.contentRect);
                    rect6 = viewGroup.touchableRect;
                    rect6.left += viewGroup.childLeftMargin;
                    rect6.top += viewGroup.childTopMargin;
                    rect6.right -= viewGroup.childRightMargin;
                    rect6.bottom -= viewGroup.childBottomMargin;
                    rect6 = viewGroup.contentRect;
                    childAt.layout(rect6.left, rect6.top, rect6.right, rect6.bottom);
                    if (obj != null) {
                        popupMaskLayout = viewGroup.mMaskLayout;
                        navigationBarGravity = viewGroup.mHelper.getAlignBackgroundGravity();
                        rect3 = viewGroup.contentRect;
                        popupMaskLayout.handleAlignBackground(navigationBarGravity, rect3.left, rect3.top, rect3.right, rect3.bottom);
                    }
                    if (isWithAnchor) {
                        viewGroup.popupRect.set(viewGroup.contentRect);
                        viewGroup.mHelper.onPopupLayout(viewGroup.popupRect, viewGroup.anchorRect);
                    }
                }
                i7 = i10;
            }
            i8++;
            childCount = i9;
            i6 = 0;
        }
    }

    protected void onAttachedToWindow() {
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
        Object obj = (basePopupHelper == null || !basePopupHelper.onInterceptTouchEvent(motionEvent)) ? null : 1;
        if (obj != null) {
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
        BasePopupHelper basePopupHelper = this.mHelper;
        Object obj = (basePopupHelper == null || !basePopupHelper.onDispatchKeyEvent(keyEvent)) ? null : 1;
        if (obj != null) {
            return true;
        }
        if (keyEvent.getKeyCode() != 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (getKeyDispatcherState() == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        DispatcherState keyDispatcherState;
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState != null) {
                keyDispatcherState.startTracking(keyEvent, this);
            }
            return true;
        }
        if (keyEvent.getAction() == 1) {
            keyDispatcherState = getKeyDispatcherState();
            if (!(keyDispatcherState == null || !keyDispatcherState.isTracking(keyEvent) || keyEvent.isCanceled() || this.mHelper == null)) {
                PopupLog.i(TAG, new Object[]{"dispatchKeyEvent: >>> onBackPressed"});
                return this.mHelper.onBackPressed();
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null && basePopupHelper.onTouchEvent(motionEvent)) {
            return true;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        String str = TAG;
        if (action != 0 || (x >= 0 && x < getWidth() && y >= 0 && y < getHeight())) {
            if (motionEvent.getAction() == 4 && this.mHelper != null) {
                PopupLog.i(str, new Object[]{"onTouchEvent:[ACTION_OUTSIDE] >>> onOutSideTouch"});
                return this.mHelper.onOutSideTouch();
            }
        } else if (this.mHelper != null) {
            PopupLog.i(str, new Object[]{"onTouchEvent:[ACTION_DOWN] >>> onOutSideTouch"});
            return this.mHelper.onOutSideTouch();
        }
        return super.onTouchEvent(motionEvent);
    }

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

    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ((getContext() instanceof Activity) != null ? ((Activity) getContext()).getWindow().getDecorView() : this).post(new Runnable() {
            public void run() {
                PopupDecorViewProxy.this.updateLayout();
            }
        });
    }

    public void onEvent(Message message) {
        if (message.what == 3) {
            message = this.keyboardBoundsCache;
            if (message != null) {
                onKeyboardChange(message, this.keyboardVisibleCache);
            }
        }
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null) {
            BasePopupWindow basePopupWindow = basePopupHelper.mPopupWindow;
            if (basePopupWindow != null) {
                basePopupWindow.onWindowFocusChanged(this, z);
            }
        }
    }

    public void onKeyboardChange(Rect rect, boolean z) {
        if (!this.mHelper.isOutSideTouchable() || this.mHelper.isOverlayStatusbar()) {
            Object obj;
            BasePopupHelper basePopupHelper;
            View view;
            int i;
            int height;
            int i2;
            int i3;
            View view2;
            int i4 = 0;
            if (((this.mHelper.flag & 1048576) != 0 ? 1 : null) == null) {
                if (!ScreenUtils.isLandscape()) {
                    if (this.mHelper.getSoftInputMode() != 32) {
                        if (this.mHelper.getSoftInputMode() == 16) {
                        }
                    }
                }
                obj = null;
                if (obj == null) {
                    if (this.keyboardBoundsCache == null) {
                        this.keyboardBoundsCache = new Rect();
                    }
                    this.keyboardBoundsCache.set(rect);
                    this.keyboardVisibleCache = z;
                    basePopupHelper = this.mHelper;
                    view = basePopupHelper.keybaordAlignView;
                    if ((basePopupHelper.flag & 65536) != 0) {
                        i = basePopupHelper.keybaordAlignViewId;
                        if (i != 0) {
                            view = this.mTarget.findViewById(i);
                        }
                    }
                    if ((this.mHelper.flag & 131072) != 0 || r3 == null) {
                        view = this.mTarget;
                    }
                    obj = (this.mHelper.flag & 524288) == 0 ? 1 : null;
                    view.getLocationOnScreen(this.location);
                    height = this.location[1] + view.getHeight();
                    if (z && rect.height() > 0) {
                        i2 = rect.top;
                        i3 = i2 - height;
                        if (height <= i2 || (this.mHelper.flag & 262144) == 0 || !this.lastKeyboardBounds.isEmpty()) {
                            i4 = (this.mHelper.isWithAnchor() || (PopupUiUtils.computeGravity(this.popupRect, this.anchorRect) & 112) != 48) ? i3 : i3 - this.mHelper.getAnchorViewBound().height();
                        }
                    }
                    if (obj == null) {
                        animateTranslate(this.mTarget, z, i4);
                    } else {
                        view2 = this.mTarget;
                        view2.setTranslationY(z ? view2.getTranslationY() + ((float) i4) : 0.0f);
                    }
                    if (z) {
                        this.lastKeyboardBounds.setEmpty();
                    } else {
                        this.lastKeyboardBounds.set(rect);
                    }
                }
            }
            obj = 1;
            if (obj == null) {
                if (this.keyboardBoundsCache == null) {
                    this.keyboardBoundsCache = new Rect();
                }
                this.keyboardBoundsCache.set(rect);
                this.keyboardVisibleCache = z;
                basePopupHelper = this.mHelper;
                view = basePopupHelper.keybaordAlignView;
                if ((basePopupHelper.flag & 65536) != 0) {
                    i = basePopupHelper.keybaordAlignViewId;
                    if (i != 0) {
                        view = this.mTarget.findViewById(i);
                    }
                }
                view = this.mTarget;
                if ((this.mHelper.flag & 524288) == 0) {
                }
                view.getLocationOnScreen(this.location);
                height = this.location[1] + view.getHeight();
                i2 = rect.top;
                i3 = i2 - height;
                if (height <= i2) {
                }
                if (this.mHelper.isWithAnchor()) {
                }
                if (obj == null) {
                    view2 = this.mTarget;
                    if (z) {
                    }
                    view2.setTranslationY(z ? view2.getTranslationY() + ((float) i4) : 0.0f);
                } else {
                    animateTranslate(this.mTarget, z, i4);
                }
                if (z) {
                    this.lastKeyboardBounds.setEmpty();
                } else {
                    this.lastKeyboardBounds.set(rect);
                }
            }
        }
    }

    private void animateTranslate(View view, boolean z, int i) {
        view.animate().cancel();
        if (z) {
            view.animate().translationYBy((float) i).setDuration(true).start();
        } else {
            view.animate().translationY(false).setDuration(true).start();
        }
    }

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
        z = this.mTarget;
        if (z) {
            z.setOnClickListener(null);
        }
        this.mHelper = null;
        this.mTarget = null;
    }
}
