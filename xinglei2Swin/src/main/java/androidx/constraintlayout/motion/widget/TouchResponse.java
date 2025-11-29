package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.R;
import androidx.core.widget.NestedScrollView;
import androidx.core.widget.NestedScrollView.OnScrollChangeListener;
import org.xmlpull.v1.XmlPullParser;

class TouchResponse {
    private static final boolean DEBUG = false;
    static final int FLAG_DISABLE_SCROLL = 1;
    private static final int SIDE_BOTTOM = 3;
    private static final int SIDE_END = 6;
    private static final int SIDE_LEFT = 1;
    private static final int SIDE_MIDDLE = 4;
    private static final int SIDE_RIGHT = 2;
    private static final int SIDE_START = 5;
    private static final int SIDE_TOP = 0;
    private static final String TAG = "TouchResponse";
    private static final float[][] TOUCH_DIRECTION = new float[][]{new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};
    private static final int TOUCH_DOWN = 1;
    private static final int TOUCH_END = 5;
    private static final int TOUCH_LEFT = 2;
    private static final int TOUCH_RIGHT = 3;
    private static final float[][] TOUCH_SIDES = new float[][]{new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
    private static final int TOUCH_START = 4;
    private static final int TOUCH_UP = 0;
    private float[] mAnchorDpDt = new float[2];
    private float mDragScale = 1.0f;
    private boolean mDragStarted = false;
    private int mFlags = 0;
    private float mLastTouchX;
    private float mLastTouchY;
    private float mMaxAcceleration = 1.2f;
    private float mMaxVelocity = 4.0f;
    private final MotionLayout mMotionLayout;
    private boolean mMoveWhenScrollAtTop = true;
    private int mOnTouchUp = 0;
    private int mTouchAnchorId = -1;
    private int mTouchAnchorSide = 0;
    private float mTouchAnchorX = 0.5f;
    private float mTouchAnchorY = 0.5f;
    private float mTouchDirectionX = 0.0f;
    private float mTouchDirectionY = 1.0f;
    private int mTouchRegionId = -1;
    private int mTouchSide = 0;

    TouchResponse(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.mMotionLayout = motionLayout;
        fillFromAttributeList(context, Xml.asAttributeSet(xmlPullParser));
    }

    public void setRTL(boolean z) {
        if (z) {
            z = TOUCH_DIRECTION;
            z[4] = z[3];
            z[5] = z[2];
            z = TOUCH_SIDES;
            z[5] = z[2];
            z[6] = z[1];
        } else {
            z = TOUCH_DIRECTION;
            z[4] = z[2];
            z[5] = z[3];
            z = TOUCH_SIDES;
            z[5] = z[1];
            z[6] = z[2];
        }
        z = TOUCH_SIDES;
        int i = this.mTouchAnchorSide;
        this.mTouchAnchorX = z[i][0];
        this.mTouchAnchorY = z[i][1];
        z = TOUCH_DIRECTION;
        i = this.mTouchSide;
        this.mTouchDirectionX = z[i][0];
        this.mTouchDirectionY = z[i][1];
    }

    private void fillFromAttributeList(Context context, AttributeSet attributeSet) {
        context = context.obtainStyledAttributes(attributeSet, R.styleable.OnSwipe);
        fill(context);
        context.recycle();
    }

    private void fill(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            if (index == R.styleable.OnSwipe_touchAnchorId) {
                this.mTouchAnchorId = typedArray.getResourceId(index, this.mTouchAnchorId);
            } else if (index == R.styleable.OnSwipe_touchAnchorSide) {
                this.mTouchAnchorSide = typedArray.getInt(index, this.mTouchAnchorSide);
                r3 = TOUCH_SIDES;
                r4 = this.mTouchAnchorSide;
                this.mTouchAnchorX = r3[r4][0];
                this.mTouchAnchorY = r3[r4][1];
            } else if (index == R.styleable.OnSwipe_dragDirection) {
                this.mTouchSide = typedArray.getInt(index, this.mTouchSide);
                r3 = TOUCH_DIRECTION;
                r4 = this.mTouchSide;
                this.mTouchDirectionX = r3[r4][0];
                this.mTouchDirectionY = r3[r4][1];
            } else if (index == R.styleable.OnSwipe_maxVelocity) {
                this.mMaxVelocity = typedArray.getFloat(index, this.mMaxVelocity);
            } else if (index == R.styleable.OnSwipe_maxAcceleration) {
                this.mMaxAcceleration = typedArray.getFloat(index, this.mMaxAcceleration);
            } else if (index == R.styleable.OnSwipe_moveWhenScrollAtTop) {
                this.mMoveWhenScrollAtTop = typedArray.getBoolean(index, this.mMoveWhenScrollAtTop);
            } else if (index == R.styleable.OnSwipe_dragScale) {
                this.mDragScale = typedArray.getFloat(index, this.mDragScale);
            } else if (index == R.styleable.OnSwipe_touchRegionId) {
                this.mTouchRegionId = typedArray.getResourceId(index, this.mTouchRegionId);
            } else if (index == R.styleable.OnSwipe_onTouchUp) {
                this.mOnTouchUp = typedArray.getInt(index, this.mOnTouchUp);
            } else if (index == R.styleable.OnSwipe_nestedScrollFlags) {
                this.mFlags = typedArray.getInteger(index, 0);
            }
        }
    }

    void setUpTouchEvent(float f, float f2) {
        this.mLastTouchX = f;
        this.mLastTouchY = f2;
        this.mDragStarted = false;
    }

    void processTouchEvent(MotionEvent motionEvent, MotionTracker motionTracker, int i, MotionScene motionScene) {
        TouchResponse touchResponse = this;
        MotionTracker motionTracker2 = motionTracker;
        motionTracker2.addMovement(motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            float f = 1.0f;
            float progress;
            float min;
            float f2;
            if (action == 1) {
                float[] fArr;
                touchResponse.mDragStarted = false;
                motionTracker2.computeCurrentVelocity(1000);
                float xVelocity = motionTracker.getXVelocity();
                float yVelocity = motionTracker.getYVelocity();
                progress = touchResponse.mMotionLayout.getProgress();
                int i2 = touchResponse.mTouchAnchorId;
                if (i2 != -1) {
                    touchResponse.mMotionLayout.getAnchorDpDt(i2, progress, touchResponse.mTouchAnchorX, touchResponse.mTouchAnchorY, touchResponse.mAnchorDpDt);
                } else {
                    min = (float) Math.min(touchResponse.mMotionLayout.getWidth(), touchResponse.mMotionLayout.getHeight());
                    fArr = touchResponse.mAnchorDpDt;
                    fArr[1] = touchResponse.mTouchDirectionY * min;
                    fArr[0] = min * touchResponse.mTouchDirectionX;
                }
                min = touchResponse.mTouchDirectionX;
                fArr = touchResponse.mAnchorDpDt;
                f2 = fArr[0];
                f2 = fArr[1];
                if (min != 0.0f) {
                    xVelocity /= fArr[0];
                } else {
                    xVelocity = yVelocity / fArr[1];
                }
                if (!Float.isNaN(xVelocity)) {
                    progress += xVelocity / 3.0f;
                }
                if (progress != 0.0f && progress != 1.0f) {
                    int i3 = touchResponse.mOnTouchUp;
                    if (i3 != 3) {
                        MotionLayout motionLayout = touchResponse.mMotionLayout;
                        if (((double) progress) < 0.5d) {
                            f = 0.0f;
                        }
                        motionLayout.touchAnimateTo(i3, f, xVelocity);
                        return;
                    }
                    return;
                }
                return;
            } else if (action == 2) {
                progress = motionEvent.getRawY() - touchResponse.mLastTouchY;
                f2 = motionEvent.getRawX() - touchResponse.mLastTouchX;
                if (Math.abs((touchResponse.mTouchDirectionX * f2) + (touchResponse.mTouchDirectionY * progress)) > 10.0f || touchResponse.mDragStarted) {
                    float[] fArr2;
                    float progress2 = touchResponse.mMotionLayout.getProgress();
                    if (!touchResponse.mDragStarted) {
                        touchResponse.mDragStarted = true;
                        touchResponse.mMotionLayout.setProgress(progress2);
                    }
                    int i4 = touchResponse.mTouchAnchorId;
                    if (i4 != -1) {
                        touchResponse.mMotionLayout.getAnchorDpDt(i4, progress2, touchResponse.mTouchAnchorX, touchResponse.mTouchAnchorY, touchResponse.mAnchorDpDt);
                    } else {
                        min = (float) Math.min(touchResponse.mMotionLayout.getWidth(), touchResponse.mMotionLayout.getHeight());
                        fArr2 = touchResponse.mAnchorDpDt;
                        fArr2[1] = touchResponse.mTouchDirectionY * min;
                        fArr2[0] = min * touchResponse.mTouchDirectionX;
                    }
                    min = touchResponse.mTouchDirectionX;
                    fArr2 = touchResponse.mAnchorDpDt;
                    if (((double) Math.abs(((min * fArr2[0]) + (touchResponse.mTouchDirectionY * fArr2[1])) * touchResponse.mDragScale)) < 0.01d) {
                        float[] fArr3 = touchResponse.mAnchorDpDt;
                        fArr3[0] = 0.01f;
                        fArr3[1] = 0.01f;
                    }
                    if (touchResponse.mTouchDirectionX != 0.0f) {
                        f2 /= touchResponse.mAnchorDpDt[0];
                    } else {
                        f2 = progress / touchResponse.mAnchorDpDt[1];
                    }
                    progress = Math.max(Math.min(progress2 + f2, 1.0f), 0.0f);
                    if (progress != touchResponse.mMotionLayout.getProgress()) {
                        touchResponse.mMotionLayout.setProgress(progress);
                        motionTracker2.computeCurrentVelocity(1000);
                        touchResponse.mMotionLayout.mLastVelocity = touchResponse.mTouchDirectionX != 0.0f ? motionTracker.getXVelocity() / touchResponse.mAnchorDpDt[0] : motionTracker.getYVelocity() / touchResponse.mAnchorDpDt[1];
                    } else {
                        touchResponse.mMotionLayout.mLastVelocity = 0.0f;
                    }
                    touchResponse.mLastTouchX = motionEvent.getRawX();
                    touchResponse.mLastTouchY = motionEvent.getRawY();
                    return;
                }
                return;
            } else {
                return;
            }
        }
        touchResponse.mLastTouchX = motionEvent.getRawX();
        touchResponse.mLastTouchY = motionEvent.getRawY();
        touchResponse.mDragStarted = false;
    }

    void setDown(float f, float f2) {
        this.mLastTouchX = f;
        this.mLastTouchY = f2;
    }

    float getProgressDirection(float f, float f2) {
        this.mMotionLayout.getAnchorDpDt(this.mTouchAnchorId, this.mMotionLayout.getProgress(), this.mTouchAnchorX, this.mTouchAnchorY, this.mAnchorDpDt);
        if (this.mTouchDirectionX != 0.0f) {
            f2 = this.mAnchorDpDt;
            if (f2[0] == 0.0f) {
                f2[0] = 869711765;
            }
            return (f * this.mTouchDirectionX) / this.mAnchorDpDt[0];
        }
        f = this.mAnchorDpDt;
        if (f[1] == 0.0f) {
            f[1] = 869711765;
        }
        return (f2 * this.mTouchDirectionY) / this.mAnchorDpDt[1];
    }

    void scrollUp(float f, float f2) {
        int i = 0;
        this.mDragStarted = false;
        float progress = this.mMotionLayout.getProgress();
        this.mMotionLayout.getAnchorDpDt(this.mTouchAnchorId, progress, this.mTouchAnchorX, this.mTouchAnchorY, this.mAnchorDpDt);
        float f3 = this.mTouchDirectionX;
        float[] fArr = this.mAnchorDpDt;
        float f4 = fArr[0];
        f4 = this.mTouchDirectionY;
        float f5 = fArr[1];
        if (f3 != 0.0f) {
            f = (f * f3) / fArr[0];
        } else {
            f = (f2 * f4) / fArr[1];
        }
        if (Float.isNaN(f) == null) {
            progress += f / 3.0f;
        }
        if (progress != 0.0f) {
            f2 = 1.0f;
            int i2 = progress != 1.0f ? 1 : 0;
            if (this.mOnTouchUp != 3) {
                i = 1;
            }
            if ((i & i2) != 0) {
                MotionLayout motionLayout = this.mMotionLayout;
                i2 = this.mOnTouchUp;
                if (((double) progress) < 0.5d) {
                    f2 = 0.0f;
                }
                motionLayout.touchAnimateTo(i2, f2, f);
            }
        }
    }

    void scrollMove(float f, float f2) {
        float progress = this.mMotionLayout.getProgress();
        if (!this.mDragStarted) {
            this.mDragStarted = true;
            this.mMotionLayout.setProgress(progress);
        }
        this.mMotionLayout.getAnchorDpDt(this.mTouchAnchorId, progress, this.mTouchAnchorX, this.mTouchAnchorY, this.mAnchorDpDt);
        float f3 = this.mTouchDirectionX;
        float[] fArr = this.mAnchorDpDt;
        if (((double) Math.abs((f3 * fArr[0]) + (this.mTouchDirectionY * fArr[1]))) < 0.01d) {
            float[] fArr2 = this.mAnchorDpDt;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        f3 = this.mTouchDirectionX;
        if (f3 != 0.0f) {
            f = (f * f3) / this.mAnchorDpDt[0];
        } else {
            f = (f2 * this.mTouchDirectionY) / this.mAnchorDpDt[1];
        }
        f = Math.max(Math.min(progress + f, 1.0f), 0.0f);
        if (f != this.mMotionLayout.getProgress()) {
            this.mMotionLayout.setProgress(f);
        }
    }

    void setupTouch() {
        View findViewById = this.mMotionLayout.findViewById(this.mTouchAnchorId);
        if (findViewById == null) {
            Log.w(TAG, " cannot find view to handle touch");
        }
        if (findViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) findViewById;
            nestedScrollView.setOnTouchListener(new OnTouchListener() {
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    return false;
                }
            });
            nestedScrollView.setOnScrollChangeListener(new OnScrollChangeListener() {
                public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                }
            });
        }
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

    float getMaxAcceleration() {
        return this.mMaxAcceleration;
    }

    public float getMaxVelocity() {
        return this.mMaxVelocity;
    }

    boolean getMoveWhenScrollAtTop() {
        return this.mMoveWhenScrollAtTop;
    }

    RectF getTouchRegion(ViewGroup viewGroup, RectF rectF) {
        int i = this.mTouchRegionId;
        if (i == -1) {
            return null;
        }
        viewGroup = viewGroup.findViewById(i);
        if (viewGroup == null) {
            return null;
        }
        rectF.set((float) viewGroup.getLeft(), (float) viewGroup.getTop(), (float) viewGroup.getRight(), (float) viewGroup.getBottom());
        return rectF;
    }

    int getTouchRegionId() {
        return this.mTouchRegionId;
    }

    float dot(float f, float f2) {
        return (f * this.mTouchDirectionX) + (f2 * this.mTouchDirectionY);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mTouchDirectionX);
        stringBuilder.append(" , ");
        stringBuilder.append(this.mTouchDirectionY);
        return stringBuilder.toString();
    }

    public int getFlags() {
        return this.mFlags;
    }
}
