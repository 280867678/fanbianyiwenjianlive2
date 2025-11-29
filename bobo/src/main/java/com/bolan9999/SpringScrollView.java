package com.bolan9999;

import android.content.Context;
import android.os.Build;
import android.support.annotation.NonNull;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.NativeGestureUtil;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.events.TouchesHelper;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.facebook.react.views.view.ReactViewGroup;
import com.gg.ssp.video.a.x;

public class SpringScrollView extends ReactViewGroup implements View.OnTouchListener, View.OnLayoutChangeListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private Point beginPoint = new Point();
    private boolean bounces;
    private EdgeInsets contentInsets = new EdgeInsets();
    private Offset contentOffset = new Offset();
    private Size contentSize = new Size();
    private boolean directionalLockEnabled;
    private boolean dragging;
    private String draggingDirection;
    private DecelerateAnimation horizontalAnimation;
    private Offset initContentOffset = new Offset();
    private boolean inverted;
    private Point lastPoint = new Point();
    private float loadingFooterHeight;
    private String loadingStatus = "waiting";
    private boolean momentumScrolling;
    private float refreshHeaderHeight;
    private String refreshStatus = "waiting";
    private boolean scrollEnabled;
    private Size size = new Size();
    private VelocityTracker tracker;
    private DecelerateAnimation verticalAnimation;

    public SpringScrollView(@NonNull Context context) {
        super(context);
        setClipChildren(false);
        if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(true);
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.facebook.react.views.view.ReactViewGroup
    public void onAttachedToWindow() {
        setOnTouchListener(this);
        addOnLayoutChangeListener(this);
        ViewGroup viewGroup = (ViewGroup) getChildAt(0);
        if (viewGroup != null) {
            if (this.initContentOffset.y != 0.0f) {
                setContentOffset(this.initContentOffset.x, this.initContentOffset.y);
            }
            viewGroup.addOnLayoutChangeListener(this);
            viewGroup.setClipChildren(false);
        }
        super.onAttachedToWindow();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        setOnTouchListener(null);
        removeOnLayoutChangeListener(this);
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.removeOnLayoutChangeListener(this);
        }
        super.onDetachedFromWindow();
    }

    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this == view) {
            Size size2 = this.size;
            size2.width = (float) (i3 - i);
            size2.height = (float) (i4 - i2);
            return;
        }
        setContentSize((float) (i3 - i), (float) (i4 - i2));
    }

    @Override // com.facebook.react.views.view.ReactViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            onDown(motionEvent);
            return false;
        } else if (action != 2 || !shouldDrag(motionEvent)) {
            return this.dragging;
        } else {
            this.dragging = true;
            requestDisallowInterceptTouchEvent(true);
            NativeGestureUtil.notifyNativeGestureStarted(this, motionEvent);
            ReactScrollViewHelper.emitScrollBeginDragEvent(this);
            return true;
        }
    }

    private boolean shouldDrag(MotionEvent motionEvent) {
        return this.dragging || (canHorizontalScroll() && Math.abs(motionEvent.getX() - this.beginPoint.x) > PixelUtil.toPixelFromDIP(10.0f)) || (this.scrollEnabled && Math.abs(motionEvent.getY() - this.beginPoint.y) > PixelUtil.toPixelFromDIP(5.0f));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000d, code lost:
        if (r3 != 3) goto L_0x0017;
     */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action != 1) {
            if (action == 2) {
                onMove(motionEvent);
            }
            return true;
        }
        onUp(motionEvent);
        return true;
    }

    private void onDown(MotionEvent motionEvent) {
        Point point = this.beginPoint;
        Point point2 = this.lastPoint;
        float x = motionEvent.getX();
        point2.x = x;
        point.x = x;
        Point point3 = this.beginPoint;
        Point point4 = this.lastPoint;
        float y = motionEvent.getY();
        point4.y = y;
        point3.y = y;
        cancelAllAnimations();
        if (this.momentumScrolling) {
            this.momentumScrolling = false;
            sendEvent("onMomentumScrollEnd", null);
        }
        sendEvent("onTouchBegin", null);
        this.tracker = VelocityTracker.obtain();
    }

    private void onMove(MotionEvent motionEvent) {
        if (this.scrollEnabled) {
            drag(this.lastPoint.x - motionEvent.getX(), this.lastPoint.y - motionEvent.getY());
            this.lastPoint.x = motionEvent.getX();
            this.lastPoint.y = motionEvent.getY();
            this.tracker.addMovement(motionEvent);
        }
    }

    private void onUp(MotionEvent motionEvent) {
        onMove(motionEvent);
        this.dragging = false;
        this.tracker.computeCurrentVelocity(1);
        float yVelocity = this.tracker.getYVelocity();
        float xVelocity = this.tracker.getXVelocity();
        if (this.inverted && Build.VERSION.SDK_INT >= 28) {
            xVelocity = -xVelocity;
            yVelocity = -yVelocity;
        }
        String str = this.draggingDirection;
        if (str == null || !str.equals("h")) {
            String str2 = this.draggingDirection;
            if (str2 != null && str2.equals("v")) {
                xVelocity = 0.0f;
            }
        } else {
            yVelocity = 0.0f;
        }
        this.draggingDirection = null;
        this.tracker.clear();
        WritableMap createMap = Arguments.createMap();
        createMap.putArray(TouchesHelper.TOUCHES_KEY, Arguments.createArray());
        sendEvent("onTouchEnd", createMap);
        if (!this.momentumScrolling) {
            this.momentumScrolling = true;
            sendEvent("onMomentumScrollBegin", null);
        }
        if (shouldRefresh()) {
            this.refreshStatus = "refreshing";
            this.contentInsets.top = this.refreshHeaderHeight;
        }
        if (shouldLoad()) {
            this.loadingStatus = "loading";
            this.contentInsets.bottom = this.loadingFooterHeight;
        }
        requestDisallowInterceptTouchEvent(false);
        if (this.scrollEnabled) {
            if (overshootVertical()) {
                beginOuterAnimation(yVelocity);
            } else {
                beginInnerAnimation(yVelocity);
            }
            if (this.contentSize.width > this.size.width) {
                if (overshootHorizontal()) {
                    beginOuterHorizontalAnimation(xVelocity);
                } else {
                    beginInnerHorizontalAnimation(xVelocity);
                }
            }
        }
    }

    private void beginInnerHorizontalAnimation(final float f) {
        if (Math.abs(f) >= 0.1f) {
            final long currentTimeMillis = System.currentTimeMillis();
            this.horizontalAnimation = new DecelerateAnimation(this.contentOffset.x, 0.997f, f) {
                /* class com.bolan9999.SpringScrollView.AnonymousClass1 */

                /* access modifiers changed from: protected */
                @Override // com.bolan9999.DecelerateAnimation
                public void onEnd() {
                    if (SpringScrollView.this.momentumScrolling) {
                        SpringScrollView.this.momentumScrolling = false;
                        SpringScrollView.this.sendEvent("onMomentumScrollEnd", null);
                    }
                }

                /* access modifiers changed from: protected */
                @Override // com.bolan9999.DecelerateAnimation
                public void onUpdate(float f) {
                    SpringScrollView springScrollView = SpringScrollView.this;
                    springScrollView.setContentOffset(f, springScrollView.contentOffset.y);
                    if (SpringScrollView.this.overshootHorizontal()) {
                        long currentTimeMillis = System.currentTimeMillis() - currentTimeMillis;
                        float f2 = f;
                        while (true) {
                            long j = currentTimeMillis - 1;
                            if (currentTimeMillis > 0) {
                                f2 *= 0.997f;
                                currentTimeMillis = j;
                            } else {
                                this.animator.cancel();
                                SpringScrollView.this.horizontalAnimation = null;
                                SpringScrollView.this.beginOuterHorizontalAnimation(f2);
                                return;
                            }
                        }
                    }
                }
            };
            this.horizontalAnimation.start();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void beginOuterHorizontalAnimation(float f) {
        if (Math.abs(f) < 0.1f) {
            beginHorizontalReboundAnimation();
            return;
        }
        if (f > 15.0f) {
            f = 15.0f;
        }
        if (f < -15.0f) {
            f = -15.0f;
        }
        this.horizontalAnimation = new DecelerateAnimation(this.contentOffset.x, f, 0.9f) {
            /* class com.bolan9999.SpringScrollView.AnonymousClass2 */

            /* access modifiers changed from: protected */
            @Override // com.bolan9999.DecelerateAnimation
            public void onEnd() {
                SpringScrollView.this.beginHorizontalReboundAnimation();
            }

            /* access modifiers changed from: protected */
            @Override // com.bolan9999.DecelerateAnimation
            public void onUpdate(float f) {
                if (!SpringScrollView.this.bounces) {
                    SpringScrollView.this.contentOffset.x = f;
                    if (SpringScrollView.this.overshootLeft()) {
                        f = -SpringScrollView.this.contentInsets.left;
                        SpringScrollView.this.horizontalAnimation.cancel();
                    } else if (SpringScrollView.this.overshootRight()) {
                        f = (SpringScrollView.this.contentSize.width - SpringScrollView.this.size.width) + SpringScrollView.this.contentInsets.right;
                        SpringScrollView.this.horizontalAnimation.cancel();
                    }
                }
                SpringScrollView springScrollView = SpringScrollView.this;
                springScrollView.setContentOffset(f, springScrollView.contentOffset.y);
            }
        };
        this.horizontalAnimation.start();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void beginHorizontalReboundAnimation() {
        float f;
        if (overshootHorizontal() && this.bounces) {
            if (overshootLeft()) {
                f = -this.contentInsets.left;
            } else {
                f = (this.contentSize.width - this.size.width) + this.contentInsets.right;
            }
            this.horizontalAnimation = new DecelerateAnimation(this.contentOffset.x, f, 500) {
                /* class com.bolan9999.SpringScrollView.AnonymousClass3 */

                /* access modifiers changed from: protected */
                @Override // com.bolan9999.DecelerateAnimation
                public void onEnd() {
                    if (SpringScrollView.this.momentumScrolling) {
                        SpringScrollView.this.momentumScrolling = false;
                        SpringScrollView.this.sendEvent("onMomentumScrollEnd", null);
                    }
                }

                /* access modifiers changed from: protected */
                @Override // com.bolan9999.DecelerateAnimation
                public void onUpdate(float f) {
                    SpringScrollView springScrollView = SpringScrollView.this;
                    springScrollView.setContentOffset(f, springScrollView.contentOffset.y);
                }
            };
            this.horizontalAnimation.start();
        }
    }

    private void beginInnerAnimation(final float f) {
        if (Math.abs(f) >= 0.1f) {
            final long currentTimeMillis = System.currentTimeMillis();
            this.verticalAnimation = new DecelerateAnimation(this.contentOffset.y, 0.997f, f) {
                /* class com.bolan9999.SpringScrollView.AnonymousClass4 */

                /* access modifiers changed from: protected */
                @Override // com.bolan9999.DecelerateAnimation
                public void onEnd() {
                    if (SpringScrollView.this.momentumScrolling) {
                        SpringScrollView.this.momentumScrolling = false;
                        SpringScrollView.this.sendEvent("onMomentumScrollEnd", null);
                    }
                }

                /* access modifiers changed from: protected */
                @Override // com.bolan9999.DecelerateAnimation
                public void onUpdate(float f) {
                    SpringScrollView springScrollView = SpringScrollView.this;
                    springScrollView.setContentOffset(springScrollView.contentOffset.x, f);
                    if (SpringScrollView.this.overshootHead() || SpringScrollView.this.overshootFooter()) {
                        long currentTimeMillis = System.currentTimeMillis() - currentTimeMillis;
                        float f2 = f;
                        while (true) {
                            long j = currentTimeMillis - 1;
                            if (currentTimeMillis > 0) {
                                f2 *= 0.997f;
                                currentTimeMillis = j;
                            } else {
                                this.animator.cancel();
                                SpringScrollView.this.beginOuterAnimation(f2);
                                return;
                            }
                        }
                    }
                }
            };
            this.verticalAnimation.start();
        } else if (this.momentumScrolling) {
            this.momentumScrolling = false;
            sendEvent("onMomentumScrollEnd", null);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void beginOuterAnimation(float f) {
        if (Math.abs(f) < 0.1f) {
            beginReboundAnimation();
            return;
        }
        if (f > 15.0f) {
            f = 15.0f;
        }
        if (f < -15.0f) {
            f = -15.0f;
        }
        this.verticalAnimation = new DecelerateAnimation(this.contentOffset.y, f, 0.9f) {
            /* class com.bolan9999.SpringScrollView.AnonymousClass5 */

            /* access modifiers changed from: protected */
            @Override // com.bolan9999.DecelerateAnimation
            public void onEnd() {
                SpringScrollView.this.beginReboundAnimation();
            }

            /* access modifiers changed from: protected */
            @Override // com.bolan9999.DecelerateAnimation
            public void onUpdate(float f) {
                if (!SpringScrollView.this.bounces) {
                    SpringScrollView.this.contentOffset.y = f;
                    if (SpringScrollView.this.overshootHead()) {
                        f = -SpringScrollView.this.contentInsets.top;
                        SpringScrollView.this.verticalAnimation.cancel();
                    } else if (SpringScrollView.this.overshootFooter()) {
                        f = (SpringScrollView.this.contentSize.height - SpringScrollView.this.size.height) + SpringScrollView.this.contentInsets.bottom;
                        SpringScrollView.this.verticalAnimation.cancel();
                    }
                }
                SpringScrollView springScrollView = SpringScrollView.this;
                springScrollView.setContentOffset(springScrollView.contentOffset.x, f);
            }
        };
        this.verticalAnimation.start();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void beginReboundAnimation() {
        float f;
        if (overshootVertical() && this.bounces) {
            if (overshootHead()) {
                f = -this.contentInsets.top;
            } else {
                f = (this.contentSize.height - this.size.height) + this.contentInsets.bottom;
            }
            this.verticalAnimation = new DecelerateAnimation(this.contentOffset.y, f, 500) {
                /* class com.bolan9999.SpringScrollView.AnonymousClass6 */

                /* access modifiers changed from: protected */
                @Override // com.bolan9999.DecelerateAnimation
                public void onEnd() {
                    if (SpringScrollView.this.momentumScrolling) {
                        SpringScrollView.this.momentumScrolling = false;
                        SpringScrollView.this.sendEvent("onMomentumScrollEnd", null);
                    }
                }

                /* access modifiers changed from: protected */
                @Override // com.bolan9999.DecelerateAnimation
                public void onUpdate(float f) {
                    SpringScrollView springScrollView = SpringScrollView.this;
                    springScrollView.setContentOffset(springScrollView.contentOffset.x, f);
                }
            };
            this.verticalAnimation.start();
        }
    }

    private void cancelAllAnimations() {
        DecelerateAnimation decelerateAnimation = this.verticalAnimation;
        if (decelerateAnimation != null) {
            decelerateAnimation.cancel();
            this.verticalAnimation = null;
        }
        DecelerateAnimation decelerateAnimation2 = this.horizontalAnimation;
        if (decelerateAnimation2 != null) {
            decelerateAnimation2.cancel();
            this.horizontalAnimation = null;
        }
    }

    private void drag(float f, float f2) {
        float yDampingCoefficient = f2 * getYDampingCoefficient();
        float xDampingCoefficient = f * getXDampingCoefficient();
        if (this.directionalLockEnabled) {
            if (this.draggingDirection == null) {
                if (Math.abs(xDampingCoefficient) > Math.abs(yDampingCoefficient)) {
                    this.draggingDirection = "h";
                } else {
                    this.draggingDirection = "v";
                }
            }
            if (this.draggingDirection.equals("h")) {
                yDampingCoefficient = 0.0f;
            }
            if (this.draggingDirection.equals("v")) {
                xDampingCoefficient = 0.0f;
            }
        }
        moveToOffset(this.contentOffset.x + xDampingCoefficient, this.contentOffset.y + yDampingCoefficient);
    }

    private float getYDampingCoefficient() {
        if (!overshootVertical()) {
            return 1.0f;
        }
        float f = overshootHead() ? -this.contentOffset.y : (this.contentOffset.y - this.contentSize.height) + this.size.height;
        return (((0.8f / (this.size.height * this.size.height)) * (f * f)) - ((1.6f / this.size.height) * f)) + 0.8f;
    }

    private float getXDampingCoefficient() {
        float f;
        if (overshootLeft()) {
            f = -this.contentOffset.x;
        } else if (!overshootRight()) {
            return 1.0f;
        } else {
            f = (this.contentOffset.x - this.contentSize.width) + this.size.width;
        }
        return (((0.8f / (this.size.width * this.size.width)) * (f * f)) - ((1.6f / this.size.width) * f)) + 0.8f;
    }

    private void moveToOffset(float f, float f2) {
        if (this.scrollEnabled) {
            if (!this.bounces) {
                if (f2 < (-this.contentInsets.top)) {
                    f2 = -this.contentInsets.top;
                }
                if (f2 > (this.contentSize.height - this.size.height) + this.contentInsets.bottom) {
                    f2 = (this.contentSize.height - this.size.height) + this.contentInsets.bottom;
                }
            }
            if (this.contentSize.width <= this.size.width || !this.bounces) {
                if (f < (-this.contentInsets.left)) {
                    f = -this.contentInsets.left;
                }
                if (f > (this.contentSize.width - this.size.width) + this.contentInsets.right) {
                    f = (this.contentSize.width - this.size.width) + this.contentInsets.right;
                }
            }
            if (this.contentOffset.y != f2 || this.contentOffset.x != f) {
                if (shouldPulling()) {
                    this.refreshStatus = "pulling";
                } else if (shouldPullingEnough()) {
                    this.refreshStatus = "pullingEnough";
                } else if (shouldPullingCancel()) {
                    this.refreshStatus = "pullingCancel";
                } else if (shouldWaiting()) {
                    this.refreshStatus = "waiting";
                }
                if (shouldDragging()) {
                    this.loadingStatus = "dragging";
                } else if (shouldDraggingEnough()) {
                    this.loadingStatus = "draggingEnough";
                } else if (shouldDraggingCancel()) {
                    this.loadingStatus = "draggingCancel";
                } else if (shouldFooterWaiting()) {
                    this.loadingStatus = "waiting";
                }
                setContentOffset(f, f2);
            }
        }
    }

    public void setContentOffset(float f, float f2) {
        Offset offset = this.contentOffset;
        offset.x = f;
        offset.y = f2;
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setTranslationX(-this.contentOffset.x);
            childAt.setTranslationY(-this.contentOffset.y);
        }
        WritableMap createMap = Arguments.createMap();
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putDouble(x.a, (double) PixelUtil.toDIPFromPixel(this.contentOffset.x));
        createMap2.putDouble("y", (double) PixelUtil.toDIPFromPixel(this.contentOffset.y));
        createMap.putMap("contentOffset", createMap2);
        createMap.putString("refreshStatus", this.refreshStatus);
        createMap.putString("loadingStatus", this.loadingStatus);
        sendOnScrollEvent(createMap);
    }

    private boolean overshootVertical() {
        return overshootHead() || overshootFooter();
    }

    /* access modifiers changed from: protected */
    @Override // com.facebook.react.views.view.ReactViewGroup
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View childAt = getChildAt(0);
        this.size.width = (float) getWidth();
        this.size.height = (float) getHeight();
        setContentSize((float) childAt.getMeasuredWidth(), (float) childAt.getMeasuredHeight());
    }

    private void setContentSize(float f, float f2) {
        if (f2 < this.size.height) {
            f2 = this.size.height;
        }
        if (f < this.size.width) {
            f = this.size.width;
        }
        Size size2 = this.contentSize;
        size2.width = f;
        size2.height = f2;
    }

    public void setRefreshHeaderHeight(float f) {
        this.refreshHeaderHeight = f;
    }

    public void setLoadingFooterHeight(float f) {
        this.loadingFooterHeight = f;
    }

    private void sendOnScrollEvent(WritableMap writableMap) {
        if (writableMap == null) {
            writableMap = Arguments.createMap();
        }
        ((UIManagerModule) ((ReactContext) getContext()).getNativeModule(UIManagerModule.class)).getEventDispatcher().dispatchEvent(ScrollEvent.obtain(getId(), "onScroll", writableMap));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendEvent(String str, WritableMap writableMap) {
        if (writableMap == null) {
            writableMap = Arguments.createMap();
        }
        ((RCTEventEmitter) ((ReactContext) getContext()).getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), str, writableMap);
    }

    public void endRefresh() {
        if (this.refreshStatus.equals("refreshing")) {
            this.refreshStatus = "rebound";
            this.verticalAnimation = new DecelerateAnimation(this.contentOffset.y, 0.0f, 500) {
                /* class com.bolan9999.SpringScrollView.AnonymousClass7 */

                /* access modifiers changed from: protected */
                @Override // com.bolan9999.DecelerateAnimation
                public void onEnd() {
                    SpringScrollView.this.contentInsets.top = 0.0f;
                }

                /* access modifiers changed from: protected */
                @Override // com.bolan9999.DecelerateAnimation
                public void onUpdate(float f) {
                    SpringScrollView springScrollView = SpringScrollView.this;
                    springScrollView.setContentOffset(springScrollView.contentOffset.x, f);
                }
            };
            this.verticalAnimation.start();
        }
    }

    public void endLoading() {
        if (this.loadingStatus.equals("loading")) {
            this.loadingStatus = "rebound";
            this.verticalAnimation = new DecelerateAnimation(this.contentOffset.y, this.contentSize.height - this.size.height, 500) {
                /* class com.bolan9999.SpringScrollView.AnonymousClass8 */

                /* access modifiers changed from: protected */
                @Override // com.bolan9999.DecelerateAnimation
                public void onEnd() {
                    SpringScrollView.this.contentInsets.bottom = 0.0f;
                }

                /* access modifiers changed from: protected */
                @Override // com.bolan9999.DecelerateAnimation
                public void onUpdate(float f) {
                    SpringScrollView springScrollView = SpringScrollView.this;
                    springScrollView.setContentOffset(springScrollView.contentOffset.x, f);
                }
            };
            this.verticalAnimation.start();
        }
    }

    public void setAllLoaded(boolean z) {
        this.loadingStatus = z ? "allLoaded" : "waiting";
        if (z) {
            this.contentInsets.bottom = 0.0f;
        }
    }

    public void scrollTo(float f, float f2, boolean z) {
        cancelAllAnimations();
        if (!z) {
            moveToOffset(f, f2);
            return;
        }
        this.verticalAnimation = new DecelerateAnimation(this.contentOffset.y, f2, 500) {
            /* class com.bolan9999.SpringScrollView.AnonymousClass9 */

            /* access modifiers changed from: protected */
            @Override // com.bolan9999.DecelerateAnimation
            public void onEnd() {
            }

            /* access modifiers changed from: protected */
            @Override // com.bolan9999.DecelerateAnimation
            public void onUpdate(float f) {
                SpringScrollView springScrollView = SpringScrollView.this;
                springScrollView.setContentOffset(springScrollView.contentOffset.x, f);
            }
        };
        this.verticalAnimation.start();
        if (f != this.contentOffset.x) {
            this.verticalAnimation = new DecelerateAnimation(this.contentOffset.x, f, 500) {
                /* class com.bolan9999.SpringScrollView.AnonymousClass10 */

                /* access modifiers changed from: protected */
                @Override // com.bolan9999.DecelerateAnimation
                public void onEnd() {
                }

                /* access modifiers changed from: protected */
                @Override // com.bolan9999.DecelerateAnimation
                public void onUpdate(float f) {
                    SpringScrollView springScrollView = SpringScrollView.this;
                    springScrollView.setContentOffset(f, springScrollView.contentOffset.y);
                }
            };
            this.verticalAnimation.start();
        }
    }

    public void setBounces(boolean z) {
        this.bounces = z;
    }

    public void setScrollEnabled(boolean z) {
        this.scrollEnabled = z;
    }

    public void setInitContentOffset(float f, float f2) {
        Offset offset = this.initContentOffset;
        offset.x = f;
        offset.y = f2;
    }

    public void setInverted(boolean z) {
        this.inverted = z;
    }

    public void setDirectionalLockEnabled(boolean z) {
        this.directionalLockEnabled = z;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean overshootHead() {
        return this.contentOffset.y < (-this.contentInsets.top);
    }

    private boolean overshootRefresh() {
        return this.contentOffset.y < (-this.contentInsets.top) - this.refreshHeaderHeight;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean overshootFooter() {
        return this.contentOffset.y > this.contentSize.height - this.size.height;
    }

    private boolean overshootLoading() {
        return this.contentOffset.y > ((-this.size.height) + this.contentSize.height) + this.loadingFooterHeight;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean overshootLeft() {
        return this.contentOffset.x < (-this.contentInsets.left);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean overshootRight() {
        return this.contentOffset.x > (this.contentInsets.right + this.contentSize.width) - this.size.width;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean overshootHorizontal() {
        return overshootLeft() || overshootRight();
    }

    private boolean shouldPulling() {
        return this.refreshHeaderHeight > 0.0f && overshootHead() && (this.refreshStatus.equals("waiting") || this.refreshStatus.equals("pullingCancel"));
    }

    private boolean shouldPullingEnough() {
        return this.refreshHeaderHeight > 0.0f && overshootRefresh() && this.refreshStatus.equals("pulling");
    }

    private boolean shouldRefresh() {
        return this.refreshHeaderHeight > 0.0f && overshootRefresh() && this.refreshStatus.equals("pullingEnough");
    }

    private boolean shouldPullingCancel() {
        return this.refreshHeaderHeight > 0.0f && this.refreshStatus.equals("pullingEnough") && overshootHead() && !overshootRefresh();
    }

    private boolean shouldWaiting() {
        return this.refreshHeaderHeight > 0.0f && !overshootHead() && (this.refreshStatus.equals("rebound") || this.refreshStatus.equals("pullingCancel"));
    }

    private boolean shouldDragging() {
        return this.loadingFooterHeight > 0.0f && overshootFooter() && (this.loadingStatus.equals("waiting") || this.loadingStatus.equals("draggingCancel"));
    }

    private boolean shouldDraggingEnough() {
        return this.loadingFooterHeight > 0.0f && overshootLoading() && this.loadingStatus.equals("dragging");
    }

    private boolean shouldLoad() {
        return this.loadingFooterHeight > 0.0f && overshootLoading() && this.loadingStatus.equals("draggingEnough");
    }

    private boolean shouldDraggingCancel() {
        return this.loadingFooterHeight > 0.0f && this.loadingStatus.equals("draggingEnough") && overshootFooter() && !overshootLoading();
    }

    private boolean shouldFooterWaiting() {
        return this.loadingFooterHeight > 0.0f && !overshootFooter() && (this.loadingStatus.equals("rebound") || this.loadingStatus.equals("draggingCancel"));
    }

    private boolean canHorizontalScroll() {
        return this.scrollEnabled && this.contentSize.width > this.size.width;
    }
}
