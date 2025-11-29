package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.StateSet;
import com.amazonaws.services.s3.internal.Constants;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import org.xmlpull.v1.XmlPullParser;

public class MotionScene {
    static final int ANTICIPATE = 4;
    static final int BOUNCE = 5;
    private static final boolean DEBUG = false;
    static final int EASE_IN = 1;
    static final int EASE_IN_OUT = 0;
    static final int EASE_OUT = 2;
    private static final int INTERPOLATOR_REFRENCE_ID = -2;
    public static final int LAYOUT_HONOR_REQUEST = 1;
    public static final int LAYOUT_IGNORE_REQUEST = 0;
    static final int LINEAR = 3;
    private static final int SPLINE_STRING = -1;
    public static final String TAG = "MotionScene";
    static final int TRANSITION_BACKWARD = 0;
    static final int TRANSITION_FORWARD = 1;
    public static final int UNSET = -1;
    private boolean DEBUG_DESKTOP = false;
    private ArrayList<Transition> mAbstractTransitionList = new ArrayList();
    private HashMap<String, Integer> mConstraintSetIdMap = new HashMap();
    private SparseArray<ConstraintSet> mConstraintSetMap = new SparseArray();
    Transition mCurrentTransition = null;
    private int mDefaultDuration = 100;
    private Transition mDefaultTransition = null;
    private SparseIntArray mDeriveMap = new SparseIntArray();
    private boolean mDisableAutoTransition = false;
    private MotionEvent mLastTouchDown;
    float mLastTouchX;
    float mLastTouchY;
    private int mLayoutDuringTransition = 0;
    private final MotionLayout mMotionLayout;
    private boolean mMotionOutsideRegion = false;
    private boolean mRtl;
    StateSet mStateSet = null;
    private ArrayList<Transition> mTransitionList = new ArrayList();
    private MotionTracker mVelocityTracker;

    public static class Transition {
        public static final int AUTO_ANIMATE_TO_END = 4;
        public static final int AUTO_ANIMATE_TO_START = 3;
        public static final int AUTO_JUMP_TO_END = 2;
        public static final int AUTO_JUMP_TO_START = 1;
        public static final int AUTO_NONE = 0;
        private int mAutoTransition = 0;
        private int mConstraintSetEnd = -1;
        private int mConstraintSetStart = -1;
        private int mDefaultInterpolator = 0;
        private int mDefaultInterpolatorID = -1;
        private String mDefaultInterpolatorString = null;
        private boolean mDisable = false;
        private int mDuration = 400;
        private int mId = -1;
        private boolean mIsAbstract = false;
        private ArrayList<KeyFrames> mKeyFramesList = new ArrayList();
        private int mLayoutDuringTransition = 0;
        private final MotionScene mMotionScene;
        private ArrayList<TransitionOnClick> mOnClicks = new ArrayList();
        private int mPathMotionArc = -1;
        private float mStagger = 0.0f;
        private TouchResponse mTouchResponse = null;

        static class TransitionOnClick implements OnClickListener {
            public static final int ANIM_TOGGLE = 17;
            public static final int ANIM_TO_END = 1;
            public static final int ANIM_TO_START = 16;
            public static final int JUMP_TO_END = 256;
            public static final int JUMP_TO_START = 4096;
            int mMode = 17;
            int mTargetId = -1;
            private final Transition mTransition;

            public TransitionOnClick(Context context, Transition transition, XmlPullParser xmlPullParser) {
                this.mTransition = transition;
                context = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.OnClick);
                XmlPullParser indexCount = context.getIndexCount();
                for (xmlPullParser = null; xmlPullParser < indexCount; xmlPullParser++) {
                    int index = context.getIndex(xmlPullParser);
                    if (index == R.styleable.OnClick_targetId) {
                        this.mTargetId = context.getResourceId(index, this.mTargetId);
                    } else if (index == R.styleable.OnClick_clickAction) {
                        this.mMode = context.getInt(index, this.mMode);
                    }
                }
                context.recycle();
            }

            public void addOnClickListeners(MotionLayout motionLayout, int i, Transition transition) {
                int i2 = this.mTargetId;
                if (i2 != -1) {
                    motionLayout = motionLayout.findViewById(i2);
                }
                if (motionLayout == null) {
                    motionLayout = new StringBuilder();
                    motionLayout.append(" (*)  could not find id ");
                    motionLayout.append(this.mTargetId);
                    Log.e(MotionScene.TAG, motionLayout.toString());
                    return;
                }
                i2 = transition.mConstraintSetStart;
                transition = transition.mConstraintSetEnd;
                int i3 = 1;
                int i4 = ((this.mMode & 1) == 0 || i != i2) ? 0 : 1;
                int i5 = ((this.mMode & 256) == 0 || i != i2) ? 0 : 1;
                i4 |= i5;
                i2 = ((this.mMode & 1) == 0 || i != i2) ? 0 : 1;
                i2 |= i4;
                i4 = ((this.mMode & 16) == 0 || i != transition) ? 0 : 1;
                i2 |= i4;
                if ((this.mMode & 4096) == 0 || i != transition) {
                    i3 = 0;
                }
                if ((i2 | i3) != 0) {
                    motionLayout.setOnClickListener(this);
                }
            }

            public void removeOnClickListeners(MotionLayout motionLayout) {
                motionLayout = motionLayout.findViewById(this.mTargetId);
                if (motionLayout == null) {
                    motionLayout = new StringBuilder();
                    motionLayout.append(" (*)  could not find id ");
                    motionLayout.append(this.mTargetId);
                    Log.e(MotionScene.TAG, motionLayout.toString());
                    return;
                }
                motionLayout.setOnClickListener(null);
            }

            boolean isTransitionViable(Transition transition, MotionLayout motionLayout) {
                Transition transition2 = this.mTransition;
                boolean z = true;
                if (transition2 == transition) {
                    return true;
                }
                MotionLayout access$000 = transition2.mConstraintSetEnd;
                int access$100 = this.mTransition.mConstraintSetStart;
                motionLayout = motionLayout.mCurrentState;
                if (motionLayout != access$100) {
                    if (motionLayout != access$000) {
                        z = false;
                    }
                }
                return z;
            }

            public void onClick(View view) {
                view = this.mTransition.mMotionScene.mMotionLayout;
                if (view.isInteractionEnabled()) {
                    Object obj;
                    int i;
                    Object obj2;
                    Object obj3;
                    Transition transition;
                    Transition transition2;
                    Transition transition3 = this.mTransition.mMotionScene.mCurrentTransition;
                    int i2 = this.mMode;
                    if ((i2 & 1) == 0) {
                        if ((i2 & 256) == 0) {
                            obj = null;
                            i = this.mMode;
                            if ((i & 16) == 0) {
                                if ((i & 4096) != 0) {
                                    obj2 = null;
                                    obj3 = (obj != null || obj2 == null) ? null : 1;
                                    if (obj3 != null) {
                                        transition = this.mTransition.mMotionScene.mCurrentTransition;
                                        transition2 = this.mTransition;
                                        if (transition != transition2) {
                                            view.setTransition(transition2);
                                        }
                                        if (view.getCurrentState() != view.getEndState()) {
                                            if (view.getProgress() <= 0.5f) {
                                                obj2 = null;
                                            }
                                        }
                                        obj = null;
                                    }
                                    if (isTransitionViable(transition3, view)) {
                                        if (obj == null && (this.mMode & 1) != 0) {
                                            view.setTransition(this.mTransition);
                                            view.transitionToEnd();
                                        } else if (!(obj2 == null || (this.mMode & 16) == 0)) {
                                            view.setTransition(this.mTransition);
                                            view.transitionToStart();
                                        }
                                    }
                                }
                            }
                            obj2 = 1;
                            if (obj != null) {
                            }
                            if (obj3 != null) {
                                transition = this.mTransition.mMotionScene.mCurrentTransition;
                                transition2 = this.mTransition;
                                if (transition != transition2) {
                                    view.setTransition(transition2);
                                }
                                if (view.getCurrentState() != view.getEndState()) {
                                    if (view.getProgress() <= 0.5f) {
                                        obj2 = null;
                                    }
                                }
                                obj = null;
                            }
                            if (isTransitionViable(transition3, view)) {
                                if (obj == null) {
                                }
                                view.setTransition(this.mTransition);
                                view.transitionToStart();
                            }
                        }
                    }
                    obj = 1;
                    i = this.mMode;
                    if ((i & 16) == 0) {
                        if ((i & 4096) != 0) {
                            obj2 = null;
                            if (obj != null) {
                            }
                            if (obj3 != null) {
                                transition = this.mTransition.mMotionScene.mCurrentTransition;
                                transition2 = this.mTransition;
                                if (transition != transition2) {
                                    view.setTransition(transition2);
                                }
                                if (view.getCurrentState() != view.getEndState()) {
                                    if (view.getProgress() <= 0.5f) {
                                        obj2 = null;
                                    }
                                }
                                obj = null;
                            }
                            if (isTransitionViable(transition3, view)) {
                                if (obj == null) {
                                }
                                view.setTransition(this.mTransition);
                                view.transitionToStart();
                            }
                        }
                    }
                    obj2 = 1;
                    if (obj != null) {
                    }
                    if (obj3 != null) {
                        transition = this.mTransition.mMotionScene.mCurrentTransition;
                        transition2 = this.mTransition;
                        if (transition != transition2) {
                            view.setTransition(transition2);
                        }
                        if (view.getCurrentState() != view.getEndState()) {
                            if (view.getProgress() <= 0.5f) {
                                obj2 = null;
                            }
                        }
                        obj = null;
                    }
                    if (isTransitionViable(transition3, view)) {
                        if (obj == null) {
                        }
                        view.setTransition(this.mTransition);
                        view.transitionToStart();
                    }
                }
            }
        }

        public int getLayoutDuringTransition() {
            return this.mLayoutDuringTransition;
        }

        public void addOnClick(Context context, XmlPullParser xmlPullParser) {
            this.mOnClicks.add(new TransitionOnClick(context, this, xmlPullParser));
        }

        public int getEndConstraintSetId() {
            return this.mConstraintSetEnd;
        }

        public int getStartConstraintSetId() {
            return this.mConstraintSetStart;
        }

        public void setDuration(int i) {
            this.mDuration = i;
        }

        public int getDuration() {
            return this.mDuration;
        }

        public float getStagger() {
            return this.mStagger;
        }

        public List<KeyFrames> getKeyFrameList() {
            return this.mKeyFramesList;
        }

        public List<TransitionOnClick> getOnClickList() {
            return this.mOnClicks;
        }

        public TouchResponse getTouchResponse() {
            return this.mTouchResponse;
        }

        public void setStagger(float f) {
            this.mStagger = f;
        }

        public void setPathMotionArc(int i) {
            this.mPathMotionArc = i;
        }

        public int getPathMotionArc() {
            return this.mPathMotionArc;
        }

        public boolean isEnabled() {
            return this.mDisable ^ 1;
        }

        public void setEnable(boolean z) {
            this.mDisable = z ^ 1;
        }

        public String debugString(Context context) {
            String str;
            if (this.mConstraintSetStart == -1) {
                str = Constants.NULL_VERSION_ID;
            } else {
                str = context.getResources().getResourceEntryName(this.mConstraintSetStart);
            }
            if (this.mConstraintSetEnd == -1) {
                context = new StringBuilder();
                context.append(str);
                context.append(" -> null");
                return context.toString();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(" -> ");
            stringBuilder.append(context.getResources().getResourceEntryName(this.mConstraintSetEnd));
            return stringBuilder.toString();
        }

        Transition(MotionScene motionScene, Transition transition) {
            this.mMotionScene = motionScene;
            if (transition != null) {
                this.mPathMotionArc = transition.mPathMotionArc;
                this.mDefaultInterpolator = transition.mDefaultInterpolator;
                this.mDefaultInterpolatorString = transition.mDefaultInterpolatorString;
                this.mDefaultInterpolatorID = transition.mDefaultInterpolatorID;
                this.mDuration = transition.mDuration;
                this.mKeyFramesList = transition.mKeyFramesList;
                this.mStagger = transition.mStagger;
                this.mLayoutDuringTransition = transition.mLayoutDuringTransition;
            }
        }

        public Transition(int i, MotionScene motionScene, int i2, int i3) {
            this.mId = i;
            this.mMotionScene = motionScene;
            this.mConstraintSetStart = i2;
            this.mConstraintSetEnd = i3;
            this.mDuration = motionScene.mDefaultDuration;
            this.mLayoutDuringTransition = motionScene.mLayoutDuringTransition;
        }

        Transition(MotionScene motionScene, Context context, XmlPullParser xmlPullParser) {
            this.mDuration = motionScene.mDefaultDuration;
            this.mLayoutDuringTransition = motionScene.mLayoutDuringTransition;
            this.mMotionScene = motionScene;
            fillFromAttributeList(motionScene, context, Xml.asAttributeSet(xmlPullParser));
        }

        private void fillFromAttributeList(MotionScene motionScene, Context context, AttributeSet attributeSet) {
            attributeSet = context.obtainStyledAttributes(attributeSet, R.styleable.Transition);
            fill(motionScene, context, attributeSet);
            attributeSet.recycle();
        }

        private void fill(MotionScene motionScene, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                int i2 = R.styleable.Transition_constraintSetEnd;
                String str = TtmlNode.TAG_LAYOUT;
                ConstraintSet constraintSet;
                if (index == i2) {
                    this.mConstraintSetEnd = typedArray.getResourceId(index, this.mConstraintSetEnd);
                    if (str.equals(context.getResources().getResourceTypeName(this.mConstraintSetEnd))) {
                        constraintSet = new ConstraintSet();
                        constraintSet.load(context, this.mConstraintSetEnd);
                        motionScene.mConstraintSetMap.append(this.mConstraintSetEnd, constraintSet);
                    }
                } else if (index == R.styleable.Transition_constraintSetStart) {
                    this.mConstraintSetStart = typedArray.getResourceId(index, this.mConstraintSetStart);
                    if (str.equals(context.getResources().getResourceTypeName(this.mConstraintSetStart))) {
                        constraintSet = new ConstraintSet();
                        constraintSet.load(context, this.mConstraintSetStart);
                        motionScene.mConstraintSetMap.append(this.mConstraintSetStart, constraintSet);
                    }
                } else if (index == R.styleable.Transition_motionInterpolator) {
                    i2 = typedArray.peekValue(index).type;
                    if (i2 == 1) {
                        this.mDefaultInterpolatorID = typedArray.getResourceId(index, -1);
                        if (this.mDefaultInterpolatorID != -1) {
                            this.mDefaultInterpolator = -2;
                        }
                    } else if (i2 == 3) {
                        this.mDefaultInterpolatorString = typedArray.getString(index);
                        if (this.mDefaultInterpolatorString.indexOf("/") > 0) {
                            this.mDefaultInterpolatorID = typedArray.getResourceId(index, -1);
                            this.mDefaultInterpolator = -2;
                        } else {
                            this.mDefaultInterpolator = -1;
                        }
                    } else {
                        this.mDefaultInterpolator = typedArray.getInteger(index, this.mDefaultInterpolator);
                    }
                } else if (index == R.styleable.Transition_duration) {
                    this.mDuration = typedArray.getInt(index, this.mDuration);
                } else if (index == R.styleable.Transition_staggered) {
                    this.mStagger = typedArray.getFloat(index, this.mStagger);
                } else if (index == R.styleable.Transition_autoTransition) {
                    this.mAutoTransition = typedArray.getInteger(index, this.mAutoTransition);
                } else if (index == R.styleable.Transition_android_id) {
                    this.mId = typedArray.getResourceId(index, this.mId);
                } else if (index == R.styleable.Transition_transitionDisable) {
                    this.mDisable = typedArray.getBoolean(index, this.mDisable);
                } else if (index == R.styleable.Transition_pathMotionArc) {
                    this.mPathMotionArc = typedArray.getInteger(index, -1);
                } else if (index == R.styleable.Transition_layoutDuringTransition) {
                    this.mLayoutDuringTransition = typedArray.getInteger(index, 0);
                }
            }
            if (this.mConstraintSetStart == -1) {
                this.mIsAbstract = true;
            }
        }
    }

    public float getPathPercent(View view, int i) {
        return 0.0f;
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    void setTransition(int i, int i2) {
        int stateGetConstraintID;
        int stateGetConstraintID2;
        Iterator it;
        Transition transition;
        StateSet stateSet = this.mStateSet;
        if (stateSet != null) {
            stateGetConstraintID = stateSet.stateGetConstraintID(i, -1, -1);
            if (stateGetConstraintID == -1) {
                stateGetConstraintID = i;
            }
            stateGetConstraintID2 = this.mStateSet.stateGetConstraintID(i2, -1, -1);
            if (stateGetConstraintID2 != -1) {
                it = this.mTransitionList.iterator();
                while (it.hasNext()) {
                    transition = (Transition) it.next();
                    if ((transition.mConstraintSetEnd != stateGetConstraintID2 && transition.mConstraintSetStart == stateGetConstraintID) || (transition.mConstraintSetEnd == i2 && transition.mConstraintSetStart == i)) {
                        this.mCurrentTransition = transition;
                        i = this.mCurrentTransition;
                        if (!(i == 0 || i.mTouchResponse == 0)) {
                            this.mCurrentTransition.mTouchResponse.setRTL(this.mRtl);
                        }
                        return;
                    }
                }
                i = this.mDefaultTransition;
                it = this.mAbstractTransitionList.iterator();
                while (it.hasNext()) {
                    transition = (Transition) it.next();
                    if (transition.mConstraintSetEnd == i2) {
                        i = transition;
                    }
                }
                i2 = new Transition(this, i);
                i2.mConstraintSetStart = stateGetConstraintID;
                i2.mConstraintSetEnd = stateGetConstraintID2;
                if (stateGetConstraintID != -1) {
                    this.mTransitionList.add(i2);
                }
                this.mCurrentTransition = i2;
            }
        }
        stateGetConstraintID = i;
        stateGetConstraintID2 = i2;
        it = this.mTransitionList.iterator();
        while (it.hasNext()) {
            transition = (Transition) it.next();
            if (transition.mConstraintSetEnd != stateGetConstraintID2) {
            }
        }
        i = this.mDefaultTransition;
        it = this.mAbstractTransitionList.iterator();
        while (it.hasNext()) {
            transition = (Transition) it.next();
            if (transition.mConstraintSetEnd == i2) {
                i = transition;
            }
        }
        i2 = new Transition(this, i);
        i2.mConstraintSetStart = stateGetConstraintID;
        i2.mConstraintSetEnd = stateGetConstraintID2;
        if (stateGetConstraintID != -1) {
            this.mTransitionList.add(i2);
        }
        this.mCurrentTransition = i2;
    }

    public void addTransition(Transition transition) {
        int index = getIndex(transition);
        if (index == -1) {
            this.mTransitionList.add(transition);
        } else {
            this.mTransitionList.set(index, transition);
        }
    }

    public void removeTransition(Transition transition) {
        transition = getIndex(transition);
        if (transition != -1) {
            this.mTransitionList.remove(transition);
        }
    }

    private int getIndex(Transition transition) {
        transition = transition.mId;
        if (transition != -1) {
            for (int i = 0; i < this.mTransitionList.size(); i++) {
                if (((Transition) this.mTransitionList.get(i)).mId == transition) {
                    return i;
                }
            }
            return -1;
        }
        throw new IllegalArgumentException("The transition must have an id");
    }

    public boolean validateLayout(MotionLayout motionLayout) {
        return (motionLayout == this.mMotionLayout && motionLayout.mScene == this) ? true : null;
    }

    public void setTransition(Transition transition) {
        this.mCurrentTransition = transition;
        transition = this.mCurrentTransition;
        if (transition != null && transition.mTouchResponse != null) {
            this.mCurrentTransition.mTouchResponse.setRTL(this.mRtl);
        }
    }

    private int getRealID(int i) {
        StateSet stateSet = this.mStateSet;
        if (stateSet != null) {
            int stateGetConstraintID = stateSet.stateGetConstraintID(i, -1, -1);
            if (stateGetConstraintID != -1) {
                return stateGetConstraintID;
            }
        }
        return i;
    }

    public List<Transition> getTransitionsWithState(int i) {
        i = getRealID(i);
        List arrayList = new ArrayList();
        Iterator it = this.mTransitionList.iterator();
        while (it.hasNext()) {
            Transition transition = (Transition) it.next();
            if (transition.mConstraintSetStart == i || transition.mConstraintSetEnd == i) {
                arrayList.add(transition);
            }
        }
        return arrayList;
    }

    public void addOnClickListeners(MotionLayout motionLayout, int i) {
        Iterator it = this.mTransitionList.iterator();
        while (it.hasNext()) {
            Transition transition = (Transition) it.next();
            if (transition.mOnClicks.size() > 0) {
                Iterator it2 = transition.mOnClicks.iterator();
                while (it2.hasNext()) {
                    ((TransitionOnClick) it2.next()).removeOnClickListeners(motionLayout);
                }
            }
        }
        it = this.mTransitionList.iterator();
        while (it.hasNext()) {
            transition = (Transition) it.next();
            if (transition.mOnClicks.size() > 0) {
                Iterator it3 = transition.mOnClicks.iterator();
                while (it3.hasNext()) {
                    ((TransitionOnClick) it3.next()).addOnClickListeners(motionLayout, i, transition);
                }
            }
        }
    }

    public Transition bestTransitionFor(int i, float f, float f2, MotionEvent motionEvent) {
        if (i == -1) {
            return this.mCurrentTransition;
        }
        List<Transition> transitionsWithState = getTransitionsWithState(i);
        float f3 = 0.0f;
        Transition transition = null;
        RectF rectF = new RectF();
        for (Transition transition2 : transitionsWithState) {
            if (!transition2.mDisable) {
                if (transition2.mTouchResponse != null) {
                    transition2.mTouchResponse.setRTL(this.mRtl);
                    RectF touchRegion = transition2.mTouchResponse.getTouchRegion(this.mMotionLayout, rectF);
                    if (touchRegion == null || touchRegion.contains(motionEvent.getX(), motionEvent.getY())) {
                        float dot = transition2.mTouchResponse.dot(f, f2) * (transition2.mConstraintSetEnd == i ? -1.0f : 1.1f);
                        if (dot > f3) {
                            transition = transition2;
                            f3 = dot;
                        }
                    }
                }
            }
        }
        return transition;
    }

    public ArrayList<Transition> getDefinedTransitions() {
        return this.mTransitionList;
    }

    public Transition getTransitionById(int i) {
        Iterator it = this.mTransitionList.iterator();
        while (it.hasNext()) {
            Transition transition = (Transition) it.next();
            if (transition.mId == i) {
                return transition;
            }
        }
        return 0;
    }

    public int[] getConstraintSetIds() {
        int[] iArr = new int[this.mConstraintSetMap.size()];
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = this.mConstraintSetMap.keyAt(i);
        }
        return iArr;
    }

    boolean autoTransition(MotionLayout motionLayout, int i) {
        if (isProcessingTouch() || this.mDisableAutoTransition) {
            return false;
        }
        Iterator it = this.mTransitionList.iterator();
        while (it.hasNext()) {
            Transition transition = (Transition) it.next();
            if (transition.mAutoTransition != 0) {
                if (i == transition.mConstraintSetStart && (transition.mAutoTransition == 4 || transition.mAutoTransition == 2)) {
                    motionLayout.setTransition(transition);
                    if (transition.mAutoTransition == 4) {
                        motionLayout.transitionToEnd();
                    } else {
                        motionLayout.setProgress(1065353216);
                    }
                    return true;
                } else if (i == transition.mConstraintSetEnd && (transition.mAutoTransition == 3 || transition.mAutoTransition == 1)) {
                    motionLayout.setTransition(transition);
                    if (transition.mAutoTransition == 3) {
                        motionLayout.transitionToStart();
                    } else {
                        motionLayout.setProgress(0);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isProcessingTouch() {
        return this.mVelocityTracker != null;
    }

    public void setRtl(boolean z) {
        this.mRtl = z;
        z = this.mCurrentTransition;
        if (z && z.mTouchResponse) {
            this.mCurrentTransition.mTouchResponse.setRTL(this.mRtl);
        }
    }

    public MotionScene(MotionLayout motionLayout) {
        this.mMotionLayout = motionLayout;
    }

    MotionScene(Context context, MotionLayout motionLayout, int i) {
        this.mMotionLayout = motionLayout;
        load(context, i);
        this.mConstraintSetMap.put(R.id.motion_base, new ConstraintSet());
        this.mConstraintSetIdMap.put("motion_base", Integer.valueOf(R.id.motion_base));
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void load(android.content.Context r10, int r11) {
        /*
        r9 = this;
        r0 = r10.getResources();
        r0 = r0.getXml(r11);
        r1 = 0;
        r2 = r0.getEventType();	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
    L_0x000d:
        r3 = 1;
        if (r2 == r3) goto L_0x0158;
    L_0x0010:
        if (r2 == 0) goto L_0x0146;
    L_0x0012:
        r4 = 3;
        r5 = 2;
        if (r2 == r5) goto L_0x0018;
    L_0x0016:
        goto L_0x0149;
    L_0x0018:
        r2 = r0.getName();	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r6 = r9.DEBUG_DESKTOP;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        if (r6 == 0) goto L_0x0036;
    L_0x0020:
        r6 = java.lang.System.out;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r7 = new java.lang.StringBuilder;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r7.<init>();	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r8 = "parsing = ";
        r7.append(r8);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r7.append(r2);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r7 = r7.toString();	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r6.println(r7);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
    L_0x0036:
        r6 = r2.hashCode();	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r7 = -1;
        r8 = "MotionScene";
        switch(r6) {
            case -1349929691: goto L_0x007a;
            case -1239391468: goto L_0x0070;
            case 269306229: goto L_0x0067;
            case 312750793: goto L_0x005d;
            case 327855227: goto L_0x0053;
            case 793277014: goto L_0x004b;
            case 1382829617: goto L_0x0041;
            default: goto L_0x0040;
        };
    L_0x0040:
        goto L_0x0084;
    L_0x0041:
        r3 = "StateSet";
        r3 = r2.equals(r3);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        if (r3 == 0) goto L_0x0084;
    L_0x0049:
        r3 = 4;
        goto L_0x0085;
    L_0x004b:
        r3 = r2.equals(r8);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        if (r3 == 0) goto L_0x0084;
    L_0x0051:
        r3 = 0;
        goto L_0x0085;
    L_0x0053:
        r3 = "OnSwipe";
        r3 = r2.equals(r3);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        if (r3 == 0) goto L_0x0084;
    L_0x005b:
        r3 = 2;
        goto L_0x0085;
    L_0x005d:
        r3 = "OnClick";
        r3 = r2.equals(r3);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        if (r3 == 0) goto L_0x0084;
    L_0x0065:
        r3 = 3;
        goto L_0x0085;
    L_0x0067:
        r4 = "Transition";
        r4 = r2.equals(r4);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        if (r4 == 0) goto L_0x0084;
    L_0x006f:
        goto L_0x0085;
    L_0x0070:
        r3 = "KeyFrameSet";
        r3 = r2.equals(r3);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        if (r3 == 0) goto L_0x0084;
    L_0x0078:
        r3 = 6;
        goto L_0x0085;
    L_0x007a:
        r3 = "ConstraintSet";
        r3 = r2.equals(r3);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        if (r3 == 0) goto L_0x0084;
    L_0x0082:
        r3 = 5;
        goto L_0x0085;
    L_0x0084:
        r3 = -1;
    L_0x0085:
        switch(r3) {
            case 0: goto L_0x012d;
            case 1: goto L_0x00e5;
            case 2: goto L_0x00ab;
            case 3: goto L_0x00a6;
            case 4: goto L_0x009d;
            case 5: goto L_0x0098;
            case 6: goto L_0x008a;
            default: goto L_0x0088;
        };	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
    L_0x0088:
        goto L_0x0131;
    L_0x008a:
        r2 = new androidx.constraintlayout.motion.widget.KeyFrames;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r2.<init>(r10, r0);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r3 = r1.mKeyFramesList;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r3.add(r2);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        goto L_0x0149;
    L_0x0098:
        r9.parseConstraintSet(r10, r0);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        goto L_0x0149;
    L_0x009d:
        r2 = new androidx.constraintlayout.widget.StateSet;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r2.<init>(r10, r0);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r9.mStateSet = r2;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        goto L_0x0149;
    L_0x00a6:
        r1.addOnClick(r10, r0);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        goto L_0x0149;
    L_0x00ab:
        if (r1 != 0) goto L_0x00da;
    L_0x00ad:
        r2 = r10.getResources();	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r2 = r2.getResourceEntryName(r11);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r3 = r0.getLineNumber();	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r4 = new java.lang.StringBuilder;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r4.<init>();	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r5 = " OnSwipe (";
        r4.append(r5);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r4.append(r2);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r2 = ".xml:";
        r4.append(r2);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r4.append(r3);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r2 = ")";
        r4.append(r2);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r2 = r4.toString();	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        android.util.Log.v(r8, r2);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
    L_0x00da:
        r2 = new androidx.constraintlayout.motion.widget.TouchResponse;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r3 = r9.mMotionLayout;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r2.<init>(r10, r3, r0);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r1.mTouchResponse = r2;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        goto L_0x0149;
    L_0x00e5:
        r1 = r9.mTransitionList;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r2 = new androidx.constraintlayout.motion.widget.MotionScene$Transition;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r2.<init>(r9, r10, r0);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r1.add(r2);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r1 = r9.mCurrentTransition;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        if (r1 != 0) goto L_0x0112;
    L_0x00f3:
        r1 = r2.mIsAbstract;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        if (r1 != 0) goto L_0x0112;
    L_0x00f9:
        r9.mCurrentTransition = r2;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r1 = r9.mCurrentTransition;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        if (r1 == 0) goto L_0x0112;
    L_0x00ff:
        r1 = r9.mCurrentTransition;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r1 = r1.mTouchResponse;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        if (r1 == 0) goto L_0x0112;
    L_0x0107:
        r1 = r9.mCurrentTransition;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r1 = r1.mTouchResponse;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r3 = r9.mRtl;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r1.setRTL(r3);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
    L_0x0112:
        r1 = r2.mIsAbstract;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        if (r1 == 0) goto L_0x012b;
    L_0x0118:
        r1 = r2.mConstraintSetEnd;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        if (r1 != r7) goto L_0x0121;
    L_0x011e:
        r9.mDefaultTransition = r2;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        goto L_0x0126;
    L_0x0121:
        r1 = r9.mAbstractTransitionList;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r1.add(r2);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
    L_0x0126:
        r1 = r9.mTransitionList;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r1.remove(r2);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
    L_0x012b:
        r1 = r2;
        goto L_0x0149;
    L_0x012d:
        r9.parseMotionSceneTags(r10, r0);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        goto L_0x0149;
    L_0x0131:
        r3 = new java.lang.StringBuilder;	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r3.<init>();	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r4 = "WARNING UNKNOWN ATTRIBUTE ";
        r3.append(r4);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r3.append(r2);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        r2 = r3.toString();	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        android.util.Log.v(r8, r2);	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        goto L_0x0149;
    L_0x0146:
        r0.getName();	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
    L_0x0149:
        r2 = r0.next();	 Catch:{ XmlPullParserException -> 0x0154, IOException -> 0x014f }
        goto L_0x000d;
    L_0x014f:
        r10 = move-exception;
        r10.printStackTrace();
        goto L_0x0158;
    L_0x0154:
        r10 = move-exception;
        r10.printStackTrace();
    L_0x0158:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionScene.load(android.content.Context, int):void");
    }

    private void parseMotionSceneTags(Context context, XmlPullParser xmlPullParser) {
        context = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.MotionScene);
        xmlPullParser = context.getIndexCount();
        for (int i = 0; i < xmlPullParser; i++) {
            int index = context.getIndex(i);
            if (index == R.styleable.MotionScene_defaultDuration) {
                this.mDefaultDuration = context.getInt(index, this.mDefaultDuration);
            } else if (index == R.styleable.MotionScene_layoutDuringTransition) {
                this.mLayoutDuringTransition = context.getInteger(index, 0);
            }
        }
        context.recycle();
    }

    private int getId(Context context, String str) {
        if (str.contains("/")) {
            context = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
            if (this.DEBUG_DESKTOP) {
                PrintStream printStream = System.out;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("id getMap res = ");
                stringBuilder.append(context);
                printStream.println(stringBuilder.toString());
            }
        } else {
            context = -1;
        }
        if (context != -1) {
            return context;
        }
        if (str != null && str.length() > 1) {
            return Integer.parseInt(str.substring(1));
        }
        Log.e(TAG, "error in parsing id");
        return context;
    }

    private void parseConstraintSet(Context context, XmlPullParser xmlPullParser) {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.setForceId(false);
        int attributeCount = xmlPullParser.getAttributeCount();
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < attributeCount; i3++) {
            Object obj;
            String attributeName = xmlPullParser.getAttributeName(i3);
            String attributeValue = xmlPullParser.getAttributeValue(i3);
            if (this.DEBUG_DESKTOP) {
                PrintStream printStream = System.out;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("id string = ");
                stringBuilder.append(attributeValue);
                printStream.println(stringBuilder.toString());
            }
            int hashCode = attributeName.hashCode();
            if (hashCode != -1496482599) {
                if (hashCode == 3355) {
                    if (attributeName.equals("id")) {
                        obj = null;
                        if (obj != null) {
                            i = getId(context, attributeValue);
                            this.mConstraintSetIdMap.put(stripID(attributeValue), Integer.valueOf(i));
                        } else if (obj != 1) {
                            i2 = getId(context, attributeValue);
                        }
                    }
                }
            } else if (attributeName.equals("deriveConstraintsFrom")) {
                obj = 1;
                if (obj != null) {
                    i = getId(context, attributeValue);
                    this.mConstraintSetIdMap.put(stripID(attributeValue), Integer.valueOf(i));
                } else if (obj != 1) {
                    i2 = getId(context, attributeValue);
                }
            }
            obj = -1;
            if (obj != null) {
                i = getId(context, attributeValue);
                this.mConstraintSetIdMap.put(stripID(attributeValue), Integer.valueOf(i));
            } else if (obj != 1) {
                i2 = getId(context, attributeValue);
            }
        }
        if (i != -1) {
            if (this.mMotionLayout.mDebugPath != 0) {
                constraintSet.setValidateOnParse(true);
            }
            constraintSet.load(context, xmlPullParser);
            if (i2 != -1) {
                this.mDeriveMap.put(i, i2);
            }
            this.mConstraintSetMap.put(i, constraintSet);
        }
    }

    public ConstraintSet getConstraintSet(Context context, String str) {
        if (this.DEBUG_DESKTOP) {
            PrintStream printStream = System.out;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("id ");
            stringBuilder.append(str);
            printStream.println(stringBuilder.toString());
            printStream = System.out;
            stringBuilder = new StringBuilder();
            stringBuilder.append("size ");
            stringBuilder.append(this.mConstraintSetMap.size());
            printStream.println(stringBuilder.toString());
        }
        for (int i = 0; i < this.mConstraintSetMap.size(); i++) {
            int keyAt = this.mConstraintSetMap.keyAt(i);
            String resourceName = context.getResources().getResourceName(keyAt);
            if (this.DEBUG_DESKTOP) {
                PrintStream printStream2 = System.out;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Id for <");
                stringBuilder2.append(i);
                stringBuilder2.append("> is <");
                stringBuilder2.append(resourceName);
                stringBuilder2.append("> looking for <");
                stringBuilder2.append(str);
                stringBuilder2.append(">");
                printStream2.println(stringBuilder2.toString());
            }
            if (str.equals(resourceName)) {
                return (ConstraintSet) this.mConstraintSetMap.get(keyAt);
            }
        }
        return null;
    }

    ConstraintSet getConstraintSet(int i) {
        return getConstraintSet(i, -1, -1);
    }

    ConstraintSet getConstraintSet(int i, int i2, int i3) {
        if (this.DEBUG_DESKTOP) {
            PrintStream printStream = System.out;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("id ");
            stringBuilder.append(i);
            printStream.println(stringBuilder.toString());
            printStream = System.out;
            stringBuilder = new StringBuilder();
            stringBuilder.append("size ");
            stringBuilder.append(this.mConstraintSetMap.size());
            printStream.println(stringBuilder.toString());
        }
        StateSet stateSet = this.mStateSet;
        if (stateSet != null) {
            i2 = stateSet.stateGetConstraintID(i, i2, i3);
            if (i2 != -1) {
                i = i2;
            }
        }
        if (this.mConstraintSetMap.get(i) != 0) {
            return (ConstraintSet) this.mConstraintSetMap.get(i);
        }
        i2 = new StringBuilder();
        i2.append("Warning could not find ConstraintSet id/");
        i2.append(Debug.getName(this.mMotionLayout.getContext(), i));
        i2.append(" In MotionScene");
        Log.e(TAG, i2.toString());
        i = this.mConstraintSetMap;
        return (ConstraintSet) i.get(i.keyAt(0));
    }

    public void setConstraintSet(int i, ConstraintSet constraintSet) {
        this.mConstraintSetMap.put(i, constraintSet);
    }

    public void getKeyFrames(MotionController motionController) {
        Transition transition = this.mCurrentTransition;
        Iterator it;
        if (transition == null) {
            transition = this.mDefaultTransition;
            if (transition != null) {
                it = transition.mKeyFramesList.iterator();
                while (it.hasNext()) {
                    ((KeyFrames) it.next()).addFrames(motionController);
                }
            }
            return;
        }
        it = transition.mKeyFramesList.iterator();
        while (it.hasNext()) {
            ((KeyFrames) it.next()).addFrames(motionController);
        }
    }

    Key getKeyFrame(Context context, int i, int i2, int i3) {
        context = this.mCurrentTransition;
        if (context == null) {
            return null;
        }
        context = context.mKeyFramesList.iterator();
        while (context.hasNext()) {
            KeyFrames keyFrames = (KeyFrames) context.next();
            for (Integer num : keyFrames.getKeys()) {
                if (i2 == num.intValue()) {
                    Iterator it = keyFrames.getKeyFramesForView(num.intValue()).iterator();
                    while (it.hasNext()) {
                        Key key = (Key) it.next();
                        if (key.mFramePosition == i3 && key.mType == i) {
                            return key;
                        }
                    }
                    continue;
                }
            }
        }
        return null;
    }

    int getTransitionDirection(int i) {
        Iterator it = this.mTransitionList.iterator();
        while (it.hasNext()) {
            if (((Transition) it.next()).mConstraintSetStart == i) {
                return 0;
            }
        }
        return 1;
    }

    boolean hasKeyFramePosition(View view, int i) {
        Transition transition = this.mCurrentTransition;
        if (transition == null) {
            return false;
        }
        Iterator it = transition.mKeyFramesList.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((KeyFrames) it.next()).getKeyFramesForView(view.getId()).iterator();
            while (it2.hasNext()) {
                if (((Key) it2.next()).mFramePosition == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public void setKeyframe(View view, int i, String str, Object obj) {
        Transition transition = this.mCurrentTransition;
        if (transition != null) {
            Iterator it = transition.mKeyFramesList.iterator();
            while (it.hasNext()) {
                Iterator it2 = ((KeyFrames) it.next()).getKeyFramesForView(view.getId()).iterator();
                while (it2.hasNext()) {
                    if (((Key) it2.next()).mFramePosition == i) {
                        int i2 = ((obj != null ? ((Float) obj).floatValue() : 0.0f) > 0.0f ? 1 : ((obj != null ? ((Float) obj).floatValue() : 0.0f) == 0.0f ? 0 : -1));
                        str.equalsIgnoreCase("app:PerpendicularPath_percent");
                    }
                }
            }
        }
    }

    boolean supportTouch() {
        Iterator it = this.mTransitionList.iterator();
        do {
            boolean z = true;
            if (!it.hasNext()) {
                Transition transition = this.mCurrentTransition;
                if (transition == null || transition.mTouchResponse == null) {
                    z = false;
                }
                return z;
            }
        } while (((Transition) it.next()).mTouchResponse == null);
        return true;
    }

    void processTouchEvent(MotionEvent motionEvent, int i, MotionLayout motionLayout) {
        RectF rectF = new RectF();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = this.mMotionLayout.obtainVelocityTracker();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        if (i != -1) {
            int action = motionEvent.getAction();
            boolean z = false;
            if (action == 0) {
                this.mLastTouchX = motionEvent.getRawX();
                this.mLastTouchY = motionEvent.getRawY();
                this.mLastTouchDown = motionEvent;
                if (this.mCurrentTransition.mTouchResponse != null) {
                    motionEvent = this.mCurrentTransition.mTouchResponse.getTouchRegion(this.mMotionLayout, rectF);
                    if (motionEvent == null || motionEvent.contains(this.mLastTouchDown.getX(), this.mLastTouchDown.getY()) != null) {
                        this.mMotionOutsideRegion = false;
                    } else {
                        this.mMotionOutsideRegion = true;
                    }
                    this.mCurrentTransition.mTouchResponse.setDown(this.mLastTouchX, this.mLastTouchY);
                }
                return;
            } else if (action == 2) {
                float rawY = motionEvent.getRawY() - this.mLastTouchY;
                float rawX = motionEvent.getRawX() - this.mLastTouchX;
                if (!(((double) rawX) == 0.0d && ((double) rawY) == 0.0d)) {
                    MotionEvent motionEvent2 = this.mLastTouchDown;
                    if (motionEvent2 != null) {
                        Transition bestTransitionFor = bestTransitionFor(i, rawX, rawY, motionEvent2);
                        if (bestTransitionFor != null) {
                            motionLayout.setTransition(bestTransitionFor);
                            rectF = this.mCurrentTransition.mTouchResponse.getTouchRegion(this.mMotionLayout, rectF);
                            if (!(rectF == null || rectF.contains(this.mLastTouchDown.getX(), this.mLastTouchDown.getY()))) {
                                z = true;
                            }
                            this.mMotionOutsideRegion = z;
                            this.mCurrentTransition.mTouchResponse.setUpTouchEvent(this.mLastTouchX, this.mLastTouchY);
                        }
                    }
                }
                return;
            }
        }
        Transition transition = this.mCurrentTransition;
        if (!(transition == null || transition.mTouchResponse == null || this.mMotionOutsideRegion)) {
            this.mCurrentTransition.mTouchResponse.processTouchEvent(motionEvent, this.mVelocityTracker, i, this);
        }
        this.mLastTouchX = motionEvent.getRawX();
        this.mLastTouchY = motionEvent.getRawY();
        if (motionEvent.getAction() == 1) {
            motionEvent = this.mVelocityTracker;
            if (motionEvent != null) {
                motionEvent.recycle();
                this.mVelocityTracker = null;
                motionEvent = motionLayout.mCurrentState;
                if (motionEvent != -1) {
                    autoTransition(motionLayout, motionEvent);
                }
            }
        }
    }

    void processScrollMove(float f, float f2) {
        Transition transition = this.mCurrentTransition;
        if (transition != null && transition.mTouchResponse != null) {
            this.mCurrentTransition.mTouchResponse.scrollMove(f, f2);
        }
    }

    void processScrollUp(float f, float f2) {
        Transition transition = this.mCurrentTransition;
        if (transition != null && transition.mTouchResponse != null) {
            this.mCurrentTransition.mTouchResponse.scrollUp(f, f2);
        }
    }

    float getProgressDirection(float f, float f2) {
        Transition transition = this.mCurrentTransition;
        return (transition == null || transition.mTouchResponse == null) ? 0.0f : this.mCurrentTransition.mTouchResponse.getProgressDirection(f, f2);
    }

    int getStartId() {
        Transition transition = this.mCurrentTransition;
        if (transition == null) {
            return -1;
        }
        return transition.mConstraintSetStart;
    }

    int getEndId() {
        Transition transition = this.mCurrentTransition;
        if (transition == null) {
            return -1;
        }
        return transition.mConstraintSetEnd;
    }

    public Interpolator getInterpolator() {
        switch (this.mCurrentTransition.mDefaultInterpolator) {
            case -2:
                return AnimationUtils.loadInterpolator(this.mMotionLayout.getContext(), this.mCurrentTransition.mDefaultInterpolatorID);
            case -1:
                final Easing interpolator = Easing.getInterpolator(this.mCurrentTransition.mDefaultInterpolatorString);
                return new Interpolator() {
                    public float getInterpolation(float f) {
                        return (float) interpolator.get((double) f);
                    }
                };
            case 0:
                return new AccelerateDecelerateInterpolator();
            case 1:
                return new AccelerateInterpolator();
            case 2:
                return new DecelerateInterpolator();
            case 3:
                return null;
            case 4:
                return new AnticipateInterpolator();
            case 5:
                return new BounceInterpolator();
            default:
                return null;
        }
    }

    public int getDuration() {
        Transition transition = this.mCurrentTransition;
        if (transition != null) {
            return transition.mDuration;
        }
        return this.mDefaultDuration;
    }

    public void setDuration(int i) {
        Transition transition = this.mCurrentTransition;
        if (transition != null) {
            transition.setDuration(i);
        } else {
            this.mDefaultDuration = i;
        }
    }

    public int gatPathMotionArc() {
        Transition transition = this.mCurrentTransition;
        return transition != null ? transition.mPathMotionArc : -1;
    }

    public float getStaggered() {
        Transition transition = this.mCurrentTransition;
        return transition != null ? transition.mStagger : 0.0f;
    }

    float getMaxAcceleration() {
        Transition transition = this.mCurrentTransition;
        return (transition == null || transition.mTouchResponse == null) ? 0.0f : this.mCurrentTransition.mTouchResponse.getMaxAcceleration();
    }

    float getMaxVelocity() {
        Transition transition = this.mCurrentTransition;
        return (transition == null || transition.mTouchResponse == null) ? 0.0f : this.mCurrentTransition.mTouchResponse.getMaxVelocity();
    }

    void setupTouch() {
        Transition transition = this.mCurrentTransition;
        if (transition != null && transition.mTouchResponse != null) {
            this.mCurrentTransition.mTouchResponse.setupTouch();
        }
    }

    boolean getMoveWhenScrollAtTop() {
        Transition transition = this.mCurrentTransition;
        return (transition == null || transition.mTouchResponse == null) ? false : this.mCurrentTransition.mTouchResponse.getMoveWhenScrollAtTop();
    }

    void readFallback(MotionLayout motionLayout) {
        int i = 0;
        while (i < this.mConstraintSetMap.size()) {
            int keyAt = this.mConstraintSetMap.keyAt(i);
            if (hasCycleDependency(keyAt)) {
                Log.e(TAG, "Cannot be derived from yourself");
                return;
            } else {
                readConstraintChain(keyAt);
                i++;
            }
        }
        for (int i2 = 0; i2 < this.mConstraintSetMap.size(); i2++) {
            ((ConstraintSet) this.mConstraintSetMap.valueAt(i2)).readFallback((ConstraintLayout) motionLayout);
        }
    }

    private boolean hasCycleDependency(int i) {
        int i2 = this.mDeriveMap.get(i);
        int size = this.mDeriveMap.size();
        while (i2 > 0) {
            if (i2 == i) {
                return true;
            }
            int i3 = size - 1;
            if (size < 0) {
                return true;
            }
            i2 = this.mDeriveMap.get(i2);
            size = i3;
        }
        return false;
    }

    private void readConstraintChain(int i) {
        int i2 = this.mDeriveMap.get(i);
        if (i2 > 0) {
            readConstraintChain(this.mDeriveMap.get(i));
            ConstraintSet constraintSet = (ConstraintSet) this.mConstraintSetMap.get(i);
            ConstraintSet constraintSet2 = (ConstraintSet) this.mConstraintSetMap.get(i2);
            if (constraintSet2 == null) {
                Log.e(TAG, "invalid deriveConstraintsFrom id");
            }
            constraintSet.readFallback(constraintSet2);
            this.mDeriveMap.put(i, -1);
        }
    }

    public static String stripID(String str) {
        if (str == null) {
            return "";
        }
        int indexOf = str.indexOf(47);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(indexOf + 1);
    }

    public int lookUpConstraintId(String str) {
        return ((Integer) this.mConstraintSetIdMap.get(str)).intValue();
    }

    public String lookUpConstraintName(int i) {
        for (Entry entry : this.mConstraintSetIdMap.entrySet()) {
            if (((Integer) entry.getValue()).intValue() == i) {
                return (String) entry.getKey();
            }
        }
        return 0;
    }

    public void disableAutoTransition(boolean z) {
        this.mDisableAutoTransition = z;
    }
}
