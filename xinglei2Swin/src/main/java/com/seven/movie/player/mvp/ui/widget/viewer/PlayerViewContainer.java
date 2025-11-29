package com.seven.movie.player.mvp.ui.widget.viewer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import androidx.customview.widget.ViewDragHelper.Callback;
import androidx.viewpager.widget.ViewPager;
import com.lxj.xpopup.interfaces.OnDragChangeListener;
import com.seven.movie.player.R;

public class PlayerViewContainer extends FrameLayout {
    private static final String TAG = "PhotoViewContainer";
    private int HideTopThreshold;
    Callback cb;
    private OnDragChangeListener dragChangeListener;
    private ViewDragHelper dragHelper;
    public boolean isReleasing;
    boolean isVertical;
    private int maxOffset;
    private float touchX;
    private float touchY;
    public ViewPager viewPager;

    public PlayerViewContainer(@NonNull Context context) {
        this(context, null);
    }

    public PlayerViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlayerViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.HideTopThreshold = 80;
        this.isReleasing = false;
        this.isVertical = false;
        this.cb = new Callback() {
            public int getViewVerticalDragRange(@NonNull View view) {
                return 1;
            }

            public boolean tryCaptureView(@NonNull View view, int i) {
                return PlayerViewContainer.this.isReleasing ^ 1;
            }

            public int clampViewPositionVertical(@NonNull View view, int i, int i2) {
                view = PlayerViewContainer.this.viewPager.getTop() + (i2 / 2);
                if (view >= null) {
                    return Math.min(view, PlayerViewContainer.this.maxOffset);
                }
                return -Math.min(-view, PlayerViewContainer.this.maxOffset);
            }

            public void onViewPositionChanged(@NonNull View view, int i, int i2, int i3, int i4) {
                super.onViewPositionChanged(view, i, i2, i3, i4);
                i = PlayerViewContainer.this.viewPager;
                if (view != i) {
                    i.offsetTopAndBottom(i4);
                }
                i = (((float) Math.abs(i2)) * 1065353216) / ((float) PlayerViewContainer.this.maxOffset);
                i2 = 1065353216 - (1045220557 * i);
                PlayerViewContainer.this.viewPager.setScaleX(i2);
                PlayerViewContainer.this.viewPager.setScaleY(i2);
                view.setScaleX(i2);
                view.setScaleY(i2);
                if (PlayerViewContainer.this.dragChangeListener != null) {
                    PlayerViewContainer.this.dragChangeListener.onDragChange(i4, i2, i);
                }
            }

            public void onViewReleased(@NonNull View view, float f, float f2) {
                super.onViewReleased(view, f, f2);
                if (Math.abs(view.getTop()) <= PlayerViewContainer.this.HideTopThreshold) {
                    PlayerViewContainer.this.dragHelper.smoothSlideViewTo(PlayerViewContainer.this.viewPager, 0, 0);
                    PlayerViewContainer.this.dragHelper.smoothSlideViewTo(view, 0, 0);
                    ViewCompat.postInvalidateOnAnimation(PlayerViewContainer.this);
                } else if (PlayerViewContainer.this.dragChangeListener != null) {
                    PlayerViewContainer.this.dragChangeListener.onRelease();
                }
            }
        };
        init();
    }

    private void init() {
        this.HideTopThreshold = dip2px((float) this.HideTopThreshold);
        this.dragHelper = ViewDragHelper.create(this, this.cb);
        setBackgroundColor(0);
    }

    protected void onFinishInflate() {
        super.onFinishInflate();
        this.viewPager = (ViewPager) getChildAt(0);
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.maxOffset = getHeight() / 3;
    }

    public boolean dispatchTouchEvent(android.view.MotionEvent r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r4 = this;
        r0 = r5.getPointerCount();
        r1 = 1;
        if (r0 <= r1) goto L_0x000c;
    L_0x0007:
        r5 = super.dispatchTouchEvent(r5);
        return r5;
    L_0x000c:
        r0 = r5.getAction();	 Catch:{ Exception -> 0x0061 }
        if (r0 == 0) goto L_0x0055;	 Catch:{ Exception -> 0x0061 }
    L_0x0012:
        if (r0 == r1) goto L_0x004c;	 Catch:{ Exception -> 0x0061 }
    L_0x0014:
        r2 = 2;	 Catch:{ Exception -> 0x0061 }
        if (r0 == r2) goto L_0x001b;	 Catch:{ Exception -> 0x0061 }
    L_0x0017:
        r1 = 3;	 Catch:{ Exception -> 0x0061 }
        if (r0 == r1) goto L_0x004c;	 Catch:{ Exception -> 0x0061 }
    L_0x001a:
        goto L_0x0061;	 Catch:{ Exception -> 0x0061 }
    L_0x001b:
        r0 = r5.getX();	 Catch:{ Exception -> 0x0061 }
        r2 = r4.touchX;	 Catch:{ Exception -> 0x0061 }
        r0 = r0 - r2;	 Catch:{ Exception -> 0x0061 }
        r2 = r5.getY();	 Catch:{ Exception -> 0x0061 }
        r3 = r4.touchY;	 Catch:{ Exception -> 0x0061 }
        r2 = r2 - r3;	 Catch:{ Exception -> 0x0061 }
        r3 = r4.viewPager;	 Catch:{ Exception -> 0x0061 }
        r3.dispatchTouchEvent(r5);	 Catch:{ Exception -> 0x0061 }
        r2 = java.lang.Math.abs(r2);	 Catch:{ Exception -> 0x0061 }
        r0 = java.lang.Math.abs(r0);	 Catch:{ Exception -> 0x0061 }
        r2 = r2 - r0;	 Catch:{ Exception -> 0x0061 }
        r0 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;	 Catch:{ Exception -> 0x0061 }
        r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1));	 Catch:{ Exception -> 0x0061 }
        if (r0 <= 0) goto L_0x003f;	 Catch:{ Exception -> 0x0061 }
    L_0x003d:
        r4.isVertical = r1;	 Catch:{ Exception -> 0x0061 }
    L_0x003f:
        r0 = r5.getX();	 Catch:{ Exception -> 0x0061 }
        r4.touchX = r0;	 Catch:{ Exception -> 0x0061 }
        r0 = r5.getY();	 Catch:{ Exception -> 0x0061 }
        r4.touchY = r0;	 Catch:{ Exception -> 0x0061 }
        goto L_0x0061;	 Catch:{ Exception -> 0x0061 }
    L_0x004c:
        r0 = 0;	 Catch:{ Exception -> 0x0061 }
        r4.touchX = r0;	 Catch:{ Exception -> 0x0061 }
        r4.touchY = r0;	 Catch:{ Exception -> 0x0061 }
        r0 = 0;	 Catch:{ Exception -> 0x0061 }
        r4.isVertical = r0;	 Catch:{ Exception -> 0x0061 }
        goto L_0x0061;	 Catch:{ Exception -> 0x0061 }
    L_0x0055:
        r0 = r5.getX();	 Catch:{ Exception -> 0x0061 }
        r4.touchX = r0;	 Catch:{ Exception -> 0x0061 }
        r0 = r5.getY();	 Catch:{ Exception -> 0x0061 }
        r4.touchY = r0;	 Catch:{ Exception -> 0x0061 }
    L_0x0061:
        r5 = super.dispatchTouchEvent(r5);
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.player.mvp.ui.widget.viewer.PlayerViewContainer.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    private PreVideoView getCurrentPreVideoView() {
        ViewGroup viewGroup = this.viewPager;
        return (PreVideoView) viewGroup.getChildAt(viewGroup.getCurrentItem()).findViewById(R.id.pre_video_view);
    }

    private boolean isTouchPointInView(View view, int i, int i2) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        int measuredWidth = view.getMeasuredWidth() + i3;
        view = view.getMeasuredHeight() + i4;
        if (i2 < i4 || i2 > view || i < i3 || i > measuredWidth) {
            return false;
        }
        return true;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean shouldInterceptTouchEvent = this.dragHelper.shouldInterceptTouchEvent(motionEvent);
        boolean z = false;
        if (motionEvent.getPointerCount() > 1 && motionEvent.getAction() == 2) {
            return false;
        }
        if (isTouchPointInView(getCurrentPreVideoView(), (int) motionEvent.getRawX(), (int) motionEvent.getRawY()) != null) {
            return false;
        }
        motionEvent = this.isVertical;
        if (motionEvent != null) {
            return true;
        }
        if (shouldInterceptTouchEvent && motionEvent != null) {
            z = true;
        }
        return z;
    }

    public boolean onTouchEvent(android.view.MotionEvent r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r0 = r4.getPointerCount();
        r1 = 0;
        r2 = 1;
        if (r0 <= r2) goto L_0x0009;
    L_0x0008:
        return r1;
    L_0x0009:
        r0 = r3.dragHelper;	 Catch:{ Exception -> 0x000e }
        r0.processTouchEvent(r4);	 Catch:{ Exception -> 0x000e }
    L_0x000e:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.player.mvp.ui.widget.viewer.PlayerViewContainer.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void computeScroll() {
        super.computeScroll();
        if (this.dragHelper.continueSettling(false)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public int dip2px(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setOnDragChangeListener(OnDragChangeListener onDragChangeListener) {
        this.dragChangeListener = onDragChangeListener;
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isReleasing = false;
    }
}
