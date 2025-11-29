package android.support.constraint.motion;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.support.constraint.R;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import org.xmlpull.v1.XmlPullParser;

/*  JADX ERROR: NullPointerException in pass: ExtractFieldInit
    java.lang.NullPointerException
    */
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class TouchResponse {
    private static final boolean DEBUG = false;
    static final int FLAG_DISABLE_POST_SCROLL = 1;
    static final int FLAG_DISABLE_SCROLL = 2;
    private static final int SIDE_BOTTOM = 3;
    private static final int SIDE_END = 6;
    private static final int SIDE_LEFT = 1;
    private static final int SIDE_MIDDLE = 4;
    private static final int SIDE_RIGHT = 2;
    private static final int SIDE_START = 5;
    private static final int SIDE_TOP = 0;
    private static final String TAG = "TouchResponse";
    private static final float[][] TOUCH_DIRECTION = null;
    private static final int TOUCH_DOWN = 1;
    private static final int TOUCH_END = 5;
    private static final int TOUCH_LEFT = 2;
    private static final int TOUCH_RIGHT = 3;
    private static final float[][] TOUCH_SIDES = null;
    private static final int TOUCH_START = 4;
    private static final int TOUCH_UP = 0;
    private float[] mAnchorDpDt;
    private float mDragScale;
    private boolean mDragStarted;
    private float mDragThreshold;
    private int mFlags;
    private float mLastTouchX;
    private float mLastTouchY;
    private int mLimitBoundsTo;
    private float mMaxAcceleration;
    private float mMaxVelocity;
    private final MotionLayout mMotionLayout;
    private boolean mMoveWhenScrollAtTop;
    private int mOnTouchUp;
    private int mTouchAnchorId;
    private int mTouchAnchorSide;
    private float mTouchAnchorX;
    private float mTouchAnchorY;
    private float mTouchDirectionX;
    private float mTouchDirectionY;
    private int mTouchRegionId;
    private int mTouchSide;

    static {
        TOUCH_SIDES = new float[][]{new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
        TOUCH_DIRECTION = new float[][]{new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TouchResponse(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.mTouchAnchorSide = 0;
        this.mTouchSide = 0;
        this.mOnTouchUp = 0;
        this.mTouchAnchorId = -1;
        this.mTouchRegionId = -1;
        this.mLimitBoundsTo = -1;
        this.mTouchAnchorY = 0.5f;
        this.mTouchAnchorX = 0.5f;
        this.mTouchDirectionX = 0.0f;
        this.mTouchDirectionY = 1.0f;
        this.mDragStarted = false;
        this.mAnchorDpDt = new float[2];
        this.mMaxVelocity = 4.0f;
        this.mMaxAcceleration = 1.2f;
        this.mMoveWhenScrollAtTop = true;
        this.mDragScale = 1.0f;
        this.mFlags = 0;
        this.mDragThreshold = 10.0f;
        this.mMotionLayout = motionLayout;
        fillFromAttributeList(context, Xml.asAttributeSet(xmlPullParser));
    }

    public void setRTL(boolean z) {
        if (z) {
            float[][] fArr = TOUCH_DIRECTION;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = TOUCH_SIDES;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
            float[][] fArr3 = TOUCH_SIDES;
            int i = this.mTouchAnchorSide;
            this.mTouchAnchorX = fArr3[i][0];
            this.mTouchAnchorY = fArr3[i][1];
            float[][] fArr4 = TOUCH_DIRECTION;
            int i2 = this.mTouchSide;
            this.mTouchDirectionX = fArr4[i2][0];
            this.mTouchDirectionY = fArr4[i2][1];
        } else {
            float[][] fArr5 = TOUCH_DIRECTION;
            fArr5[4] = fArr5[2];
            fArr5[5] = fArr5[3];
            float[][] fArr6 = TOUCH_SIDES;
            fArr6[5] = fArr6[1];
            fArr6[6] = fArr6[2];
            float[][] fArr7 = TOUCH_SIDES;
            int i3 = this.mTouchAnchorSide;
            this.mTouchAnchorX = fArr7[i3][0];
            this.mTouchAnchorY = fArr7[i3][1];
            float[][] fArr8 = TOUCH_DIRECTION;
            int i4 = this.mTouchSide;
            this.mTouchDirectionX = fArr8[i4][0];
            this.mTouchDirectionY = fArr8[i4][1];
        }
    }

    private void fillFromAttributeList(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.OnSwipe);
        fill(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    private void fill(android.content.res.TypedArray r8) {
        /*
            r7 = this;
            int r0 = r8.getIndexCount()
            r1 = 0
            r2 = 0
        L6:
            if (r2 >= r0) goto Lcb
            int r3 = r8.getIndex(r2)
            int r4 = android.support.constraint.R.styleable.OnSwipe_touchAnchorId
            if (r3 != r4) goto L1a
            int r4 = r7.mTouchAnchorId
            int r3 = r8.getResourceId(r3, r4)
            r7.mTouchAnchorId = r3
            goto Lc7
        L1a:
            int r4 = android.support.constraint.R.styleable.OnSwipe_touchAnchorSide
            r5 = 1
            if (r3 != r4) goto L39
            int r4 = r7.mTouchAnchorSide
            int r3 = r8.getInt(r3, r4)
            r7.mTouchAnchorSide = r3
            float[][] r3 = android.support.constraint.motion.TouchResponse.TOUCH_SIDES
            int r4 = r7.mTouchAnchorSide
            r6 = r3[r4]
            r6 = r6[r1]
            r7.mTouchAnchorX = r6
            r3 = r3[r4]
            r3 = r3[r5]
            r7.mTouchAnchorY = r3
            goto Lc7
        L39:
            int r4 = android.support.constraint.R.styleable.OnSwipe_dragDirection
            if (r3 != r4) goto L57
            int r4 = r7.mTouchSide
            int r3 = r8.getInt(r3, r4)
            r7.mTouchSide = r3
            float[][] r3 = android.support.constraint.motion.TouchResponse.TOUCH_DIRECTION
            int r4 = r7.mTouchSide
            r6 = r3[r4]
            r6 = r6[r1]
            r7.mTouchDirectionX = r6
            r3 = r3[r4]
            r3 = r3[r5]
            r7.mTouchDirectionY = r3
            goto Lc7
        L57:
            int r4 = android.support.constraint.R.styleable.OnSwipe_maxVelocity
            if (r3 != r4) goto L64
            float r4 = r7.mMaxVelocity
            float r3 = r8.getFloat(r3, r4)
            r7.mMaxVelocity = r3
            goto Lc7
        L64:
            int r4 = android.support.constraint.R.styleable.OnSwipe_maxAcceleration
            if (r3 != r4) goto L71
            float r4 = r7.mMaxAcceleration
            float r3 = r8.getFloat(r3, r4)
            r7.mMaxAcceleration = r3
            goto Lc7
        L71:
            int r4 = android.support.constraint.R.styleable.OnSwipe_moveWhenScrollAtTop
            if (r3 != r4) goto L7e
            boolean r4 = r7.mMoveWhenScrollAtTop
            boolean r3 = r8.getBoolean(r3, r4)
            r7.mMoveWhenScrollAtTop = r3
            goto Lc7
        L7e:
            int r4 = android.support.constraint.R.styleable.OnSwipe_dragScale
            if (r3 != r4) goto L8b
            float r4 = r7.mDragScale
            float r3 = r8.getFloat(r3, r4)
            r7.mDragScale = r3
            goto Lc7
        L8b:
            int r4 = android.support.constraint.R.styleable.OnSwipe_dragThreshold
            if (r3 != r4) goto L98
            float r4 = r7.mDragThreshold
            float r3 = r8.getFloat(r3, r4)
            r7.mDragThreshold = r3
            goto Lc7
        L98:
            int r4 = android.support.constraint.R.styleable.OnSwipe_touchRegionId
            if (r3 != r4) goto La5
            int r4 = r7.mTouchRegionId
            int r3 = r8.getResourceId(r3, r4)
            r7.mTouchRegionId = r3
            goto Lc7
        La5:
            int r4 = android.support.constraint.R.styleable.OnSwipe_onTouchUp
            if (r3 != r4) goto Lb2
            int r4 = r7.mOnTouchUp
            int r3 = r8.getInt(r3, r4)
            r7.mOnTouchUp = r3
            goto Lc7
        Lb2:
            int r4 = android.support.constraint.R.styleable.OnSwipe_nestedScrollFlags
            if (r3 != r4) goto Lbd
            int r3 = r8.getInteger(r3, r1)
            r7.mFlags = r3
            goto Lc7
        Lbd:
            int r4 = android.support.constraint.R.styleable.OnSwipe_limitBoundsTo
            if (r3 != r4) goto Lc7
            int r3 = r8.getResourceId(r3, r1)
            r7.mLimitBoundsTo = r3
        Lc7:
            int r2 = r2 + 1
            goto L6
        Lcb:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.TouchResponse.fill(android.content.res.TypedArray):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setUpTouchEvent(float f, float f2) {
        this.mLastTouchX = f;
        this.mLastTouchY = f2;
        this.mDragStarted = false;
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    void processTouchEvent(android.view.MotionEvent r19, android.support.constraint.motion.MotionLayout.MotionTracker r20, int r21, android.support.constraint.motion.MotionScene r22) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.TouchResponse.processTouchEvent(android.view.MotionEvent, android.support.constraint.motion.MotionLayout$MotionTracker, int, android.support.constraint.motion.MotionScene):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDown(float f, float f2) {
        this.mLastTouchX = f;
        this.mLastTouchY = f2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float getProgressDirection(float f, float f2) {
        this.mMotionLayout.getAnchorDpDt(this.mTouchAnchorId, this.mMotionLayout.getProgress(), this.mTouchAnchorX, this.mTouchAnchorY, this.mAnchorDpDt);
        if (this.mTouchDirectionX != 0.0f) {
            float[] fArr = this.mAnchorDpDt;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f * this.mTouchDirectionX) / this.mAnchorDpDt[0];
        }
        float[] fArr2 = this.mAnchorDpDt;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f2 * this.mTouchDirectionY) / this.mAnchorDpDt[1];
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    void scrollUp(float r10, float r11) {
        /*
            r9 = this;
            r0 = 0
            r9.mDragStarted = r0
            android.support.constraint.motion.MotionLayout r1 = r9.mMotionLayout
            float r1 = r1.getProgress()
            android.support.constraint.motion.MotionLayout r2 = r9.mMotionLayout
            int r3 = r9.mTouchAnchorId
            float r5 = r9.mTouchAnchorX
            float r6 = r9.mTouchAnchorY
            float[] r7 = r9.mAnchorDpDt
            r4 = r1
            r2.getAnchorDpDt(r3, r4, r5, r6, r7)
            float r2 = r9.mTouchDirectionX
            float[] r3 = r9.mAnchorDpDt
            r4 = r3[r0]
            float r4 = r9.mTouchDirectionY
            r5 = 1
            r6 = r3[r5]
            r6 = 0
            int r7 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r7 == 0) goto L2d
            float r10 = r10 * r2
            r11 = r3[r0]
            float r10 = r10 / r11
            goto L33
        L2d:
            float r11 = r11 * r4
            r10 = r3[r5]
            float r10 = r11 / r10
        L33:
            boolean r11 = java.lang.Float.isNaN(r10)
            if (r11 != 0) goto L3e
            r11 = 1077936128(0x40400000, float:3.0)
            float r11 = r10 / r11
            float r1 = r1 + r11
        L3e:
            int r11 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r11 == 0) goto L63
            r11 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r2 == 0) goto L4a
            r2 = 1
            goto L4b
        L4a:
            r2 = 0
        L4b:
            int r3 = r9.mOnTouchUp
            r4 = 3
            if (r3 == r4) goto L51
            r0 = 1
        L51:
            r0 = r0 & r2
            if (r0 == 0) goto L63
            android.support.constraint.motion.MotionLayout r0 = r9.mMotionLayout
            int r2 = r9.mOnTouchUp
            double r3 = (double) r1
            r7 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r1 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r1 >= 0) goto L60
            r11 = 0
        L60:
            r0.touchAnimateTo(r2, r11, r10)
        L63:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.TouchResponse.scrollUp(float, float):void");
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    void scrollMove(float r9, float r10) {
        /*
            r8 = this;
            android.support.constraint.motion.MotionLayout r0 = r8.mMotionLayout
            float r0 = r0.getProgress()
            boolean r1 = r8.mDragStarted
            r7 = 1
            if (r1 != 0) goto L12
            r8.mDragStarted = r7
            android.support.constraint.motion.MotionLayout r1 = r8.mMotionLayout
            r1.setProgress(r0)
        L12:
            android.support.constraint.motion.MotionLayout r1 = r8.mMotionLayout
            int r2 = r8.mTouchAnchorId
            float r4 = r8.mTouchAnchorX
            float r5 = r8.mTouchAnchorY
            float[] r6 = r8.mAnchorDpDt
            r3 = r0
            r1.getAnchorDpDt(r2, r3, r4, r5, r6)
            float r1 = r8.mTouchDirectionX
            float[] r2 = r8.mAnchorDpDt
            r3 = 0
            r4 = r2[r3]
            float r1 = r1 * r4
            float r4 = r8.mTouchDirectionY
            r2 = r2[r7]
            float r4 = r4 * r2
            float r1 = r1 + r4
            float r1 = java.lang.Math.abs(r1)
            double r1 = (double) r1
            r4 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            int r6 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r6 >= 0) goto L47
            float[] r1 = r8.mAnchorDpDt
            r2 = 1008981770(0x3c23d70a, float:0.01)
            r1[r3] = r2
            r1[r7] = r2
        L47:
            float r1 = r8.mTouchDirectionX
            r2 = 0
            int r4 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r4 == 0) goto L56
            float r9 = r9 * r1
            float[] r10 = r8.mAnchorDpDt
            r10 = r10[r3]
            float r9 = r9 / r10
            goto L60
        L56:
            float r9 = r8.mTouchDirectionY
            float r10 = r10 * r9
            float[] r9 = r8.mAnchorDpDt
            r9 = r9[r7]
            float r9 = r10 / r9
        L60:
            float r0 = r0 + r9
            r9 = 1065353216(0x3f800000, float:1.0)
            float r9 = java.lang.Math.min(r0, r9)
            float r9 = java.lang.Math.max(r9, r2)
            android.support.constraint.motion.MotionLayout r10 = r8.mMotionLayout
            float r10 = r10.getProgress()
            int r10 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r10 == 0) goto L7a
            android.support.constraint.motion.MotionLayout r10 = r8.mMotionLayout
            r10.setProgress(r9)
        L7a:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.TouchResponse.scrollMove(float, float):void");
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    void setupTouch() {
        /*
            r4 = this;
            int r0 = r4.mTouchAnchorId
            r1 = -1
            if (r0 == r1) goto L32
            android.support.constraint.motion.MotionLayout r1 = r4.mMotionLayout
            android.view.View r0 = r1.findViewById(r0)
            if (r0 != 0) goto L33
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot find TouchAnchorId @id/"
            r1.append(r2)
            android.support.constraint.motion.MotionLayout r2 = r4.mMotionLayout
            android.content.Context r2 = r2.getContext()
            int r3 = r4.mTouchAnchorId
            java.lang.String r2 = android.support.constraint.motion.Debug.getName(r2, r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "TouchResponse"
            android.util.Log.e(r2, r1)
            goto L33
        L32:
            r0 = 0
        L33:
            boolean r1 = r0 instanceof android.support.v4.widget.NestedScrollView
            if (r1 == 0) goto L49
            android.support.v4.widget.NestedScrollView r0 = (android.support.v4.widget.NestedScrollView) r0
            android.support.constraint.motion.TouchResponse$1 r1 = new android.support.constraint.motion.TouchResponse$1
            r1.<init>(r4)
            r0.setOnTouchListener(r1)
            android.support.constraint.motion.TouchResponse$2 r1 = new android.support.constraint.motion.TouchResponse$2
            r1.<init>()
            r0.setOnScrollChangeListener(r1)
        L49:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.TouchResponse.setupTouch():void");
    }

    public void setAnchorId(int i) {
        this.mTouchAnchorId = i;
    }

    public int getAnchorId() {
        return this.mTouchAnchorId;
    }

    public void setTouchAnchorLocation(float f, float f2) {
        this.mTouchAnchorX = f;
        this.mTouchAnchorY = f2;
    }

    public void setMaxVelocity(float f) {
        this.mMaxVelocity = f;
    }

    public void setMaxAcceleration(float f) {
        this.mMaxAcceleration = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float getMaxAcceleration() {
        return this.mMaxAcceleration;
    }

    public float getMaxVelocity() {
        return this.mMaxVelocity;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean getMoveWhenScrollAtTop() {
        return this.mMoveWhenScrollAtTop;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RectF getTouchRegion(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i = this.mTouchRegionId;
        if (i == -1 || (findViewById = viewGroup.findViewById(i)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getTouchRegionId() {
        return this.mTouchRegionId;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RectF getLimitBoundsTo(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i = this.mLimitBoundsTo;
        if (i == -1 || (findViewById = viewGroup.findViewById(i)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    int getLimitBoundsToId() {
        return this.mLimitBoundsTo;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float dot(float f, float f2) {
        return (f * this.mTouchDirectionX) + (f2 * this.mTouchDirectionY);
    }

    public String toString() {
        return this.mTouchDirectionX + " , " + this.mTouchDirectionY;
    }

    public int getFlags() {
        return this.mFlags;
    }
}
