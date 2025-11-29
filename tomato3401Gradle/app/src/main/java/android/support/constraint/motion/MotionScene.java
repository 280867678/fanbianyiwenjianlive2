package android.support.constraint.motion;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.support.constraint.ConstraintSet;
import android.support.constraint.R;
import android.support.constraint.StateSet;
import android.support.constraint.motion.MotionLayout;
import android.support.constraint.motion.utils.Easing;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.j256.ormlite.stmt.query.SimpleComparison;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;

/*  JADX ERROR: NullPointerException in pass: ClassModifier
    java.lang.NullPointerException
    	at jadx.core.dex.visitors.ClassModifier.getParentInsnSkipMove(ClassModifier.java:409)
    	at jadx.core.dex.visitors.ClassModifier.getArgsToFieldsMapping(ClassModifier.java:378)
    	at jadx.core.dex.visitors.ClassModifier.processAnonymousConstructor(ClassModifier.java:346)
    	at java.util.ArrayList.forEach(ArrayList.java:1257)
    	at jadx.core.dex.visitors.ClassModifier.visit(ClassModifier.java:63)
    	at jadx.core.dex.visitors.ClassModifier.visit(ClassModifier.java:54)
    */
/*  JADX ERROR: NullPointerException in pass: ExtractFieldInit
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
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
    private boolean DEBUG_DESKTOP;
    private ArrayList<Transition> mAbstractTransitionList;
    private HashMap<String, Integer> mConstraintSetIdMap;
    private SparseArray<ConstraintSet> mConstraintSetMap;
    Transition mCurrentTransition;
    private int mDefaultDuration;
    private Transition mDefaultTransition;
    private SparseIntArray mDeriveMap;
    private boolean mDisableAutoTransition;
    private MotionEvent mLastTouchDown;
    float mLastTouchX;
    float mLastTouchY;
    private int mLayoutDuringTransition;
    private final MotionLayout mMotionLayout;
    private boolean mMotionOutsideRegion;
    private boolean mRtl;
    StateSet mStateSet;
    private ArrayList<Transition> mTransitionList;
    private MotionLayout.MotionTracker mVelocityTracker;

    public float getPathPercent(View view, int i) {
        return 0.0f;
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    static /* synthetic */ int access$900(MotionScene motionScene) {
        return motionScene.mDefaultDuration;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0013, code lost:
        if (r2 != (-1)) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v9, types: [android.support.constraint.motion.TouchResponse] */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v3, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setTransition(int i, int i2) {
        int i3;
        int i4;
        Iterator<Transition> it2;
        StateSet stateSet = this.mStateSet;
        if (stateSet != null) {
            i4 = stateSet.stateGetConstraintID(i, -1, -1);
            if (i4 == -1) {
                i4 = i;
            }
            i3 = this.mStateSet.stateGetConstraintID(i2, -1, -1);
        } else {
            i4 = i;
        }
        i3 = i2;
        Iterator<Transition> it3 = this.mTransitionList.iterator();
        while (it3.hasNext()) {
            Transition next = it3.next();
            if ((Transition.access$000(next) == i3 && Transition.access$100(next) == i4) || (Transition.access$000(next) == i2 && Transition.access$100(next) == i)) {
                this.mCurrentTransition = next;
                Transition transition = this.mCurrentTransition;
                if (!(transition == null || Transition.access$200(transition) == null)) {
                    ?? access$200 = Transition.access$200(this.mCurrentTransition);
                    i2 = this.mRtl;
                    access$200.setRTL(i2);
                }
                Transition transition2 = this.mDefaultTransition;
                it2 = this.mAbstractTransitionList.iterator();
                while (it2.hasNext()) {
                    Transition next2 = it2.next();
                    if (Transition.access$000(next2) == i2) {
                        transition2 = next2;
                    }
                }
                Transition transition3 = new Transition(this, transition2);
                Transition.access$102(transition3, i4);
                Transition.access$002(transition3, i3);
                if (i4 == -1) {
                    this.mTransitionList.add(transition3);
                    this.mCurrentTransition = transition3;
                } else {
                    this.mCurrentTransition = transition3;
                }
            }
        }
        Transition transition22 = this.mDefaultTransition;
        it2 = this.mAbstractTransitionList.iterator();
        while (it2.hasNext()) {
        }
        Transition transition32 = new Transition(this, transition22);
        Transition.access$102(transition32, i4);
        Transition.access$002(transition32, i3);
        if (i4 == -1) {
        }
    }

    public void addTransition(Transition transition) {
        int index = getIndex(transition);
        if (index == -1) {
            this.mTransitionList.add(transition);
        } else {
            this.mTransitionList.set(index, transition);
        }
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    public void removeTransition(android.support.constraint.motion.MotionScene.Transition r2) {
        /*
            r1 = this;
            int r2 = r1.getIndex(r2)
            r0 = -1
            if (r2 == r0) goto Lc
            java.util.ArrayList<android.support.constraint.motion.MotionScene$Transition> r0 = r1.mTransitionList
            r0.remove(r2)
        Lc:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.removeTransition(android.support.constraint.motion.MotionScene$Transition):void");
    }

    private int getIndex(Transition transition) {
        int access$300 = Transition.access$300(transition);
        if (access$300 != -1) {
            for (int i = 0; i < this.mTransitionList.size(); i++) {
                if (Transition.access$300(this.mTransitionList.get(i)) == access$300) {
                    return i;
                }
            }
            return -1;
        }
        throw new IllegalArgumentException("The transition must have an id");
    }

    public boolean validateLayout(MotionLayout motionLayout) {
        return motionLayout == this.mMotionLayout && motionLayout.mScene == this;
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    public void setTransition(android.support.constraint.motion.MotionScene.Transition r2) {
        /*
            r1 = this;
            r1.mCurrentTransition = r2
            android.support.constraint.motion.MotionScene$Transition r2 = r1.mCurrentTransition
            if (r2 == 0) goto L17
            android.support.constraint.motion.TouchResponse r2 = android.support.constraint.motion.MotionScene.Transition.access$200(r2)
            if (r2 == 0) goto L17
            android.support.constraint.motion.MotionScene$Transition r2 = r1.mCurrentTransition
            android.support.constraint.motion.TouchResponse r2 = android.support.constraint.motion.MotionScene.Transition.access$200(r2)
            boolean r0 = r1.mRtl
            r2.setRTL(r0)
        L17:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.setTransition(android.support.constraint.motion.MotionScene$Transition):void");
    }

    private int getRealID(int i) {
        int stateGetConstraintID;
        StateSet stateSet = this.mStateSet;
        return (stateSet == null || (stateGetConstraintID = stateSet.stateGetConstraintID(i, -1, -1)) == -1) ? i : stateGetConstraintID;
    }

    public List<Transition> getTransitionsWithState(int i) {
        int realID = getRealID(i);
        ArrayList arrayList = new ArrayList();
        Iterator<Transition> it2 = this.mTransitionList.iterator();
        while (it2.hasNext()) {
            Transition next = it2.next();
            if (Transition.access$100(next) == realID || Transition.access$000(next) == realID) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    public void addOnClickListeners(android.support.constraint.motion.MotionLayout r5, int r6) {
        /*
            r4 = this;
            java.util.ArrayList<android.support.constraint.motion.MotionScene$Transition> r0 = r4.mTransitionList
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L34
            java.lang.Object r1 = r0.next()
            android.support.constraint.motion.MotionScene$Transition r1 = (android.support.constraint.motion.MotionScene.Transition) r1
            java.util.ArrayList r2 = android.support.constraint.motion.MotionScene.Transition.access$400(r1)
            int r2 = r2.size()
            if (r2 <= 0) goto L6
            java.util.ArrayList r1 = android.support.constraint.motion.MotionScene.Transition.access$400(r1)
            java.util.Iterator r1 = r1.iterator()
        L24:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L6
            java.lang.Object r2 = r1.next()
            android.support.constraint.motion.MotionScene$Transition$TransitionOnClick r2 = (android.support.constraint.motion.MotionScene.Transition.TransitionOnClick) r2
            r2.removeOnClickListeners(r5)
            goto L24
        L34:
            java.util.ArrayList<android.support.constraint.motion.MotionScene$Transition> r0 = r4.mAbstractTransitionList
            java.util.Iterator r0 = r0.iterator()
        L3a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L68
            java.lang.Object r1 = r0.next()
            android.support.constraint.motion.MotionScene$Transition r1 = (android.support.constraint.motion.MotionScene.Transition) r1
            java.util.ArrayList r2 = android.support.constraint.motion.MotionScene.Transition.access$400(r1)
            int r2 = r2.size()
            if (r2 <= 0) goto L3a
            java.util.ArrayList r1 = android.support.constraint.motion.MotionScene.Transition.access$400(r1)
            java.util.Iterator r1 = r1.iterator()
        L58:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3a
            java.lang.Object r2 = r1.next()
            android.support.constraint.motion.MotionScene$Transition$TransitionOnClick r2 = (android.support.constraint.motion.MotionScene.Transition.TransitionOnClick) r2
            r2.removeOnClickListeners(r5)
            goto L58
        L68:
            java.util.ArrayList<android.support.constraint.motion.MotionScene$Transition> r0 = r4.mTransitionList
            java.util.Iterator r0 = r0.iterator()
        L6e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L9c
            java.lang.Object r1 = r0.next()
            android.support.constraint.motion.MotionScene$Transition r1 = (android.support.constraint.motion.MotionScene.Transition) r1
            java.util.ArrayList r2 = android.support.constraint.motion.MotionScene.Transition.access$400(r1)
            int r2 = r2.size()
            if (r2 <= 0) goto L6e
            java.util.ArrayList r2 = android.support.constraint.motion.MotionScene.Transition.access$400(r1)
            java.util.Iterator r2 = r2.iterator()
        L8c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L6e
            java.lang.Object r3 = r2.next()
            android.support.constraint.motion.MotionScene$Transition$TransitionOnClick r3 = (android.support.constraint.motion.MotionScene.Transition.TransitionOnClick) r3
            r3.addOnClickListeners(r5, r6, r1)
            goto L8c
        L9c:
            java.util.ArrayList<android.support.constraint.motion.MotionScene$Transition> r0 = r4.mAbstractTransitionList
            java.util.Iterator r0 = r0.iterator()
        La2:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Ld0
            java.lang.Object r1 = r0.next()
            android.support.constraint.motion.MotionScene$Transition r1 = (android.support.constraint.motion.MotionScene.Transition) r1
            java.util.ArrayList r2 = android.support.constraint.motion.MotionScene.Transition.access$400(r1)
            int r2 = r2.size()
            if (r2 <= 0) goto La2
            java.util.ArrayList r2 = android.support.constraint.motion.MotionScene.Transition.access$400(r1)
            java.util.Iterator r2 = r2.iterator()
        Lc0:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto La2
            java.lang.Object r3 = r2.next()
            android.support.constraint.motion.MotionScene$Transition$TransitionOnClick r3 = (android.support.constraint.motion.MotionScene.Transition.TransitionOnClick) r3
            r3.addOnClickListeners(r5, r6, r1)
            goto Lc0
        Ld0:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.addOnClickListeners(android.support.constraint.motion.MotionLayout, int):void");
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
            if (!Transition.access$500(transition2) && Transition.access$200(transition2) != null) {
                Transition.access$200(transition2).setRTL(this.mRtl);
                RectF touchRegion = Transition.access$200(transition2).getTouchRegion(this.mMotionLayout, rectF);
                if (touchRegion == null || motionEvent == null || touchRegion.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF touchRegion2 = Transition.access$200(transition2).getTouchRegion(this.mMotionLayout, rectF);
                    if (touchRegion2 == null || motionEvent == null || touchRegion2.contains(motionEvent.getX(), motionEvent.getY())) {
                        float dot = Transition.access$200(transition2).dot(f, f2) * (Transition.access$000(transition2) == i ? -1.0f : 1.1f);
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
        Iterator<Transition> it2 = this.mTransitionList.iterator();
        while (it2.hasNext()) {
            Transition next = it2.next();
            if (Transition.access$300(next) == i) {
                return next;
            }
        }
        return null;
    }

    public int[] getConstraintSetIds() {
        int[] iArr = new int[this.mConstraintSetMap.size()];
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = this.mConstraintSetMap.keyAt(i);
        }
        return iArr;
    }

    public boolean autoTransition(MotionLayout motionLayout, int i) {
        if (isProcessingTouch() || this.mDisableAutoTransition) {
            return false;
        }
        Iterator<Transition> it2 = this.mTransitionList.iterator();
        while (it2.hasNext()) {
            Transition next = it2.next();
            if (Transition.access$600(next) != 0) {
                if (i == Transition.access$100(next) && (Transition.access$600(next) == 4 || Transition.access$600(next) == 2)) {
                    motionLayout.setState(MotionLayout.TransitionState.FINISHED);
                    motionLayout.setTransition(next);
                    if (Transition.access$600(next) == 4) {
                        motionLayout.transitionToEnd();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.evaluate(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(MotionLayout.TransitionState.FINISHED);
                    }
                    return true;
                } else if (i == Transition.access$000(next) && (Transition.access$600(next) == 3 || Transition.access$600(next) == 1)) {
                    motionLayout.setState(MotionLayout.TransitionState.FINISHED);
                    motionLayout.setTransition(next);
                    if (Transition.access$600(next) == 3) {
                        motionLayout.transitionToStart();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.evaluate(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(MotionLayout.TransitionState.FINISHED);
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

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    public void setRtl(boolean r2) {
        /*
            r1 = this;
            r1.mRtl = r2
            android.support.constraint.motion.MotionScene$Transition r2 = r1.mCurrentTransition
            if (r2 == 0) goto L17
            android.support.constraint.motion.TouchResponse r2 = android.support.constraint.motion.MotionScene.Transition.access$200(r2)
            if (r2 == 0) goto L17
            android.support.constraint.motion.MotionScene$Transition r2 = r1.mCurrentTransition
            android.support.constraint.motion.TouchResponse r2 = android.support.constraint.motion.MotionScene.Transition.access$200(r2)
            boolean r0 = r1.mRtl
            r2.setRTL(r0)
        L17:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.setRtl(boolean):void");
    }

    /*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
        java.lang.NullPointerException
        */
    /* loaded from: classes5.dex */
    public static class Transition {
        public static final int AUTO_ANIMATE_TO_END = 4;
        public static final int AUTO_ANIMATE_TO_START = 3;
        public static final int AUTO_JUMP_TO_END = 2;
        public static final int AUTO_JUMP_TO_START = 1;
        public static final int AUTO_NONE = 0;
        static final int TRANSITION_FLAG_FIRST_DRAW = 1;
        private int mAutoTransition;
        private int mConstraintSetEnd;
        private int mConstraintSetStart;
        private int mDefaultInterpolator;
        private int mDefaultInterpolatorID;
        private String mDefaultInterpolatorString;
        private boolean mDisable;
        private int mDuration;
        private int mId;
        private boolean mIsAbstract;
        private ArrayList<KeyFrames> mKeyFramesList;
        private int mLayoutDuringTransition;
        private final MotionScene mMotionScene;
        private ArrayList<TransitionOnClick> mOnClicks;
        private int mPathMotionArc;
        private float mStagger;
        private TouchResponse mTouchResponse;
        private int mTransitionFlags;

        /*  JADX ERROR: Failed to decode insn: 0x0004: UNKNOWN(0x40E6), method: android.support.constraint.motion.MotionScene.Transition.<init>(int, android.support.constraint.motion.MotionScene, int, int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0004: UNKNOWN(0x40E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x41EB), method: android.support.constraint.motion.MotionScene.Transition.<init>(int, android.support.constraint.motion.MotionScene, int, int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x41EB)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x000A: INSTANCE_OF r0, r0, method: android.support.constraint.motion.MotionScene.Transition.<init>(int, android.support.constraint.motion.MotionScene, int, int):void
            java.lang.IllegalArgumentException
            	at java.nio.Buffer.position(Buffer.java:244)
            	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
            	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
            	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
            	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:347)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x000C: FILLED_NEW_ARRAY , method: android.support.constraint.motion.MotionScene.Transition.<init>(int, android.support.constraint.motion.MotionScene, int, int):void
            java.lang.IllegalArgumentException
            	at java.nio.Buffer.position(Buffer.java:244)
            	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
            	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
            	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
            	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
            	at jadx.core.dex.instructions.InsnDecoder.filledNewArray(InsnDecoder.java:540)
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:470)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0010: UNKNOWN(0x42E8), method: android.support.constraint.motion.MotionScene.Transition.<init>(int, android.support.constraint.motion.MotionScene, int, int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0010: UNKNOWN(0x42E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0016: UNKNOWN(0x43E6), method: android.support.constraint.motion.MotionScene.Transition.<init>(int, android.support.constraint.motion.MotionScene, int, int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0016: UNKNOWN(0x43E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0019: UNKNOWN(0x43E6), method: android.support.constraint.motion.MotionScene.Transition.<init>(int, android.support.constraint.motion.MotionScene, int, int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0019: UNKNOWN(0x43E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0020: UNKNOWN(0x43E8), method: android.support.constraint.motion.MotionScene.Transition.<init>(int, android.support.constraint.motion.MotionScene, int, int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0020: UNKNOWN(0x43E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0022: UNKNOWN(0x42E8), method: android.support.constraint.motion.MotionScene.Transition.<init>(int, android.support.constraint.motion.MotionScene, int, int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0022: UNKNOWN(0x42E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x002D: UNKNOWN(0x41EB), method: android.support.constraint.motion.MotionScene.Transition.<init>(int, android.support.constraint.motion.MotionScene, int, int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002D: UNKNOWN(0x41EB)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0034: UNKNOWN(0x0040), method: android.support.constraint.motion.MotionScene.Transition.<init>(int, android.support.constraint.motion.MotionScene, int, int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0034: UNKNOWN(0x0040)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0035: UNKNOWN(0x45E6), method: android.support.constraint.motion.MotionScene.Transition.<init>(int, android.support.constraint.motion.MotionScene, int, int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0035: UNKNOWN(0x45E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0039: UNKNOWN(0x47E6), method: android.support.constraint.motion.MotionScene.Transition.<init>(int, android.support.constraint.motion.MotionScene, int, int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0039: UNKNOWN(0x47E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x003A: FILLED_NEW_ARRAY , method: android.support.constraint.motion.MotionScene.Transition.<init>(int, android.support.constraint.motion.MotionScene, int, int):void
            java.lang.IllegalArgumentException
            	at java.nio.Buffer.position(Buffer.java:244)
            	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
            	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
            	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
            	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
            	at jadx.core.dex.instructions.InsnDecoder.filledNewArray(InsnDecoder.java:540)
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:470)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0041: UNKNOWN(0x45E6), method: android.support.constraint.motion.MotionScene.Transition.<init>(int, android.support.constraint.motion.MotionScene, int, int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0041: UNKNOWN(0x45E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0047: UNKNOWN(0x45E6), method: android.support.constraint.motion.MotionScene.Transition.<init>(int, android.support.constraint.motion.MotionScene, int, int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0047: UNKNOWN(0x45E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public Transition(int r5, android.support.constraint.motion.MotionScene r6, int r7, int r8) {
            /*
                r4 = this;
                r4.<init>()
                r0 = -1
                // decode failed: Unknown instruction: '0x0004: UNKNOWN(0x40E6)'
                if (r0 < r0) goto L117
                // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x41EB)'
                char r0 = r230[r64]
                // decode failed: null
                // decode failed: null
                r2 = 0
                // decode failed: Unknown instruction: '0x0010: UNKNOWN(0x42E8)'
                r0 = r16614
                switch(r0) {
                // error: 0x0013: SWITCH  (r0 I:??)no payload
                // decode failed: Unknown instruction: '0x0016: UNKNOWN(0x43E6)'
                int r0 = (r18 > r3 ? 1 : (r18 == r3 ? 0 : -1))
                // decode failed: Unknown instruction: '0x0019: UNKNOWN(0x43E6)'
                r0 = r34[r3]
                android.support.constraint.solver.widgets.ConstraintWidget.mListDimensionBehaviors = r2
                long r15 = r3 & r0
                // decode failed: Unknown instruction: '0x0020: UNKNOWN(0x43E8)'
                r0 = move-result
                // decode failed: Unknown instruction: '0x0022: UNKNOWN(0x42E8)'
                r0 = 1125917980105441826(0xfa0107002690222, double:2.0209367355387436E-233)
                r0 = r17128
                r0 = 1851878(0x1c41e6, float:2.595034E-39)
                // decode failed: Unknown instruction: '0x002D: UNKNOWN(0x41EB)'
                r0 = r230[r64]
                if (r0 > 0) goto L4216
                if (r0 == 0) goto L4218
                // decode failed: Unknown instruction: '0x0034: UNKNOWN(0x0040)'
                // decode failed: Unknown instruction: '0x0035: UNKNOWN(0x45E6)'
                if (r0 < r0) goto L471e
                return r0
                // decode failed: Unknown instruction: '0x0039: UNKNOWN(0x47E6)'
                // decode failed: null
                android.support.constraint.motion.MotionScene.access$900(r6)
                r5 = move-result
                // decode failed: Unknown instruction: '0x0041: UNKNOWN(0x45E6)'
                int r0 = (r113 > r16 ? 1 : (r113 == r16 ? 0 : -1))
                android.graphics.Rect.left = r4
                r5 = move-result
                // decode failed: Unknown instruction: '0x0047: UNKNOWN(0x45E6)'
                if (r0 == 0) goto L56
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.<init>(int, android.support.constraint.motion.MotionScene, int, int):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0004: UNKNOWN(0x40E6), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.content.Context, org.xmlpull.v1.XmlPullParser):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0004: UNKNOWN(0x40E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x41EB), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.content.Context, org.xmlpull.v1.XmlPullParser):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x41EB)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x000A: INSTANCE_OF r0, r0, method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.content.Context, org.xmlpull.v1.XmlPullParser):void
            java.lang.IllegalArgumentException
            	at java.nio.Buffer.position(Buffer.java:244)
            	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
            	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
            	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
            	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:347)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x000C: FILLED_NEW_ARRAY , method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.content.Context, org.xmlpull.v1.XmlPullParser):void
            java.lang.IllegalArgumentException
            	at java.nio.Buffer.position(Buffer.java:244)
            	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
            	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
            	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
            	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
            	at jadx.core.dex.instructions.InsnDecoder.filledNewArray(InsnDecoder.java:540)
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:470)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0010: UNKNOWN(0x42E8), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.content.Context, org.xmlpull.v1.XmlPullParser):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0010: UNKNOWN(0x42E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0016: UNKNOWN(0x43E6), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.content.Context, org.xmlpull.v1.XmlPullParser):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0016: UNKNOWN(0x43E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0019: UNKNOWN(0x43E6), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.content.Context, org.xmlpull.v1.XmlPullParser):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0019: UNKNOWN(0x43E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0020: UNKNOWN(0x43E8), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.content.Context, org.xmlpull.v1.XmlPullParser):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0020: UNKNOWN(0x43E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0022: UNKNOWN(0x42E8), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.content.Context, org.xmlpull.v1.XmlPullParser):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0022: UNKNOWN(0x42E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x002D: UNKNOWN(0x41EB), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.content.Context, org.xmlpull.v1.XmlPullParser):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002D: UNKNOWN(0x41EB)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0034: UNKNOWN(0x0040), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.content.Context, org.xmlpull.v1.XmlPullParser):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0034: UNKNOWN(0x0040)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0039: UNKNOWN(0x40E6), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.content.Context, org.xmlpull.v1.XmlPullParser):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0039: UNKNOWN(0x40E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x003F: UNKNOWN(0x40E6), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.content.Context, org.xmlpull.v1.XmlPullParser):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x003F: UNKNOWN(0x40E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        Transition(android.support.constraint.motion.MotionScene r5, android.content.Context r6, org.xmlpull.v1.XmlPullParser r7) {
            /*
                r4 = this;
                r4.<init>()
                r0 = -1
                // decode failed: Unknown instruction: '0x0004: UNKNOWN(0x40E6)'
                if (r0 < r0) goto L117
                // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x41EB)'
                char r0 = r230[r64]
                // decode failed: null
                // decode failed: null
                r2 = 0
                // decode failed: Unknown instruction: '0x0010: UNKNOWN(0x42E8)'
                r0 = r16614
                switch(r0) {
                // error: 0x0013: SWITCH  (r0 I:??)no payload
                // decode failed: Unknown instruction: '0x0016: UNKNOWN(0x43E6)'
                int r0 = (r18 > r3 ? 1 : (r18 == r3 ? 0 : -1))
                // decode failed: Unknown instruction: '0x0019: UNKNOWN(0x43E6)'
                r0 = r34[r3]
                android.support.constraint.solver.widgets.ConstraintWidget.mListDimensionBehaviors = r2
                long r15 = r3 & r0
                // decode failed: Unknown instruction: '0x0020: UNKNOWN(0x43E8)'
                r0 = move-result
                // decode failed: Unknown instruction: '0x0022: UNKNOWN(0x42E8)'
                r0 = 1125917980105441826(0xfa0107002690222, double:2.0209367355387436E-233)
                r0 = r17128
                r0 = 1851878(0x1c41e6, float:2.595034E-39)
                // decode failed: Unknown instruction: '0x002D: UNKNOWN(0x41EB)'
                r0 = r230[r64]
                if (r0 > 0) goto L4216
                if (r0 == 0) goto L4218
                // decode failed: Unknown instruction: '0x0034: UNKNOWN(0x0040)'
                android.support.constraint.motion.MotionScene.access$900(r5)
                r0 = move-result
                // decode failed: Unknown instruction: '0x0039: UNKNOWN(0x40E6)'
                int r0 = (r113 > r16 ? 1 : (r113 == r16 ? 0 : -1))
                android.graphics.Rect.bottom = r4
                r0 = move-result
                // decode failed: Unknown instruction: '0x003F: UNKNOWN(0x40E6)'
                if (r0 == 0) goto L4628
                return r0
                android.util.Xml.asAttributeSet(r7)
                r7 = move-result
                r4.fillFromAttributeList(r5, r6, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.content.Context, org.xmlpull.v1.XmlPullParser):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0004: UNKNOWN(0x40E6), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0004: UNKNOWN(0x40E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x41EB), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x41EB)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x000A: INSTANCE_OF r0, r0, method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            java.lang.IllegalArgumentException
            	at java.nio.Buffer.position(Buffer.java:244)
            	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
            	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
            	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
            	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:347)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x000C: FILLED_NEW_ARRAY , method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            java.lang.IllegalArgumentException
            	at java.nio.Buffer.position(Buffer.java:244)
            	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
            	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
            	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
            	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
            	at jadx.core.dex.instructions.InsnDecoder.filledNewArray(InsnDecoder.java:540)
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:470)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0010: UNKNOWN(0x42E8), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0010: UNKNOWN(0x42E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0016: UNKNOWN(0x43E6), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0016: UNKNOWN(0x43E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0019: UNKNOWN(0x43E6), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0019: UNKNOWN(0x43E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0020: UNKNOWN(0x43E8), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0020: UNKNOWN(0x43E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0022: UNKNOWN(0x42E8), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0022: UNKNOWN(0x42E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x002D: UNKNOWN(0x41EB), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002D: UNKNOWN(0x41EB)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0034: UNKNOWN(0x0040), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0034: UNKNOWN(0x0040)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0035: UNKNOWN(0x45E8), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0035: UNKNOWN(0x45E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0039: UNKNOWN(0x65E3), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0039: UNKNOWN(0x65E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x003F: UNKNOWN(0x45E6), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x003F: UNKNOWN(0x45E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0041: UNKNOWN(0x65E5), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0041: UNKNOWN(0x65E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0049: UNKNOWN(0x65E3), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0049: UNKNOWN(0x65E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x004F: UNKNOWN(0x45E8), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x004F: UNKNOWN(0x45E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0051: UNKNOWN(0x65E3), method: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0051: UNKNOWN(0x65E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        Transition(android.support.constraint.motion.MotionScene r5, android.support.constraint.motion.MotionScene.Transition r6) {
            /*
                r4 = this;
                r4.<init>()
                r0 = -1
                // decode failed: Unknown instruction: '0x0004: UNKNOWN(0x40E6)'
                if (r0 < r0) goto L117
                // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x41EB)'
                char r0 = r230[r64]
                // decode failed: null
                // decode failed: null
                r2 = 0
                // decode failed: Unknown instruction: '0x0010: UNKNOWN(0x42E8)'
                r0 = r16614
                switch(r0) {
                // error: 0x0013: SWITCH  (r0 I:??)no payload
                // decode failed: Unknown instruction: '0x0016: UNKNOWN(0x43E6)'
                int r0 = (r18 > r3 ? 1 : (r18 == r3 ? 0 : -1))
                // decode failed: Unknown instruction: '0x0019: UNKNOWN(0x43E6)'
                r0 = r34[r3]
                android.support.constraint.solver.widgets.ConstraintWidget.mListDimensionBehaviors = r2
                long r15 = r3 & r0
                // decode failed: Unknown instruction: '0x0020: UNKNOWN(0x43E8)'
                r0 = move-result
                // decode failed: Unknown instruction: '0x0022: UNKNOWN(0x42E8)'
                r0 = 1125917980105441826(0xfa0107002690222, double:2.0209367355387436E-233)
                r0 = r17128
                r0 = 1851878(0x1c41e6, float:2.595034E-39)
                // decode failed: Unknown instruction: '0x002D: UNKNOWN(0x41EB)'
                r0 = r230[r64]
                if (r0 > 0) goto L4216
                if (r0 == 0) goto L4218
                // decode failed: Unknown instruction: '0x0034: UNKNOWN(0x0040)'
                // decode failed: Unknown instruction: '0x0035: UNKNOWN(0x45E8)'
                return r0
                if (r6 == 0) goto L59
                // decode failed: Unknown instruction: '0x0039: UNKNOWN(0x65E3)'
                if (r0 > 0) goto L4620
                if (r0 > 0) goto L661f
                goto L3e
                // decode failed: Unknown instruction: '0x003F: UNKNOWN(0x45E6)'
                goto L40
                // decode failed: Unknown instruction: '0x0041: UNKNOWN(0x65E5)'
                r0 = r17896
                r0 = r26083
                switch(r0) {
                // error: 0x0046: SWITCH  (r0 I:??)no payload
                // decode failed: Unknown instruction: '0x0049: UNKNOWN(0x65E3)'
                int r0 = (r230 > r69 ? 1 : (r230 == r69 ? 0 : -1))
                int r0 = (r229 > r101 ? 1 : (r229 == r101 ? 0 : -1))
                r0 = move-result
                // decode failed: Unknown instruction: '0x004F: UNKNOWN(0x45E8)'
                r0 = move-result
                // decode failed: Unknown instruction: '0x0051: UNKNOWN(0x65E3)'
                r0 = r230[r69]
                r0 = r227[r101]
                if (r0 == 0) goto L463c
                if (r0 == 0) goto L66
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.MotionScene$Transition):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x00E3), method: android.support.constraint.motion.MotionScene.Transition.access$000(android.support.constraint.motion.MotionScene$Transition):int
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ int access$000(android.support.constraint.motion.MotionScene.Transition r0) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
                boolean r0 = r0 instanceof android.content.res.TypedArray
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$000(android.support.constraint.motion.MotionScene$Transition):int");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x01E6), method: android.support.constraint.motion.MotionScene.Transition.access$002(android.support.constraint.motion.MotionScene$Transition, int):int
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ int access$002(android.support.constraint.motion.MotionScene.Transition r0, int r1) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
                boolean r0 = r0 instanceof android.support.constraint.solver.widgets.analyzer.HorizontalWidgetRun.AnonymousClass1
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$002(android.support.constraint.motion.MotionScene$Transition, int):int");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x00E3), method: android.support.constraint.motion.MotionScene.Transition.access$100(android.support.constraint.motion.MotionScene$Transition):int
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0001: FILLED_NEW_ARRAY , method: android.support.constraint.motion.MotionScene.Transition.access$100(android.support.constraint.motion.MotionScene$Transition):int
            java.lang.NullPointerException
            	at jadx.core.dex.instructions.InsnDecoder.filledNewArray(InsnDecoder.java:542)
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:470)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ int access$100(android.support.constraint.motion.MotionScene.Transition r0) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
                // decode failed: null
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$100(android.support.constraint.motion.MotionScene$Transition):int");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x01E6), method: android.support.constraint.motion.MotionScene.Transition.access$102(android.support.constraint.motion.MotionScene$Transition, int):int
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0001: FILLED_NEW_ARRAY , method: android.support.constraint.motion.MotionScene.Transition.access$102(android.support.constraint.motion.MotionScene$Transition, int):int
            java.lang.NullPointerException
            	at jadx.core.dex.instructions.InsnDecoder.filledNewArray(InsnDecoder.java:542)
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:470)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ int access$102(android.support.constraint.motion.MotionScene.Transition r0, int r1) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
                // decode failed: null
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$102(android.support.constraint.motion.MotionScene$Transition, int):int");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x00EF), method: android.support.constraint.motion.MotionScene.Transition.access$1200(android.support.constraint.motion.MotionScene$Transition):boolean
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x00EF)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ boolean access$1200(android.support.constraint.motion.MotionScene.Transition r0) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x00EF)'
                char r0 = r15[r0]
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$1200(android.support.constraint.motion.MotionScene$Transition):boolean");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x00E5), method: android.support.constraint.motion.MotionScene.Transition.access$1300(android.support.constraint.motion.MotionScene$Transition):java.util.ArrayList
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x00E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ java.util.ArrayList access$1300(android.support.constraint.motion.MotionScene.Transition r0) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x00E5)'
                r0 = move-result
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$1300(android.support.constraint.motion.MotionScene$Transition):java.util.ArrayList");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x00E3), method: android.support.constraint.motion.MotionScene.Transition.access$1400(android.support.constraint.motion.MotionScene$Transition):int
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ int access$1400(android.support.constraint.motion.MotionScene.Transition r0) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
                goto L1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$1400(android.support.constraint.motion.MotionScene$Transition):int");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x00E5), method: android.support.constraint.motion.MotionScene.Transition.access$1500(android.support.constraint.motion.MotionScene$Transition):java.lang.String
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x00E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ java.lang.String access$1500(android.support.constraint.motion.MotionScene.Transition r0) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x00E5)'
                r0 = r17
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$1500(android.support.constraint.motion.MotionScene$Transition):java.lang.String");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x00E3), method: android.support.constraint.motion.MotionScene.Transition.access$1600(android.support.constraint.motion.MotionScene$Transition):int
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ int access$1600(android.support.constraint.motion.MotionScene.Transition r0) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
                switch(r0) {
                // error: 0x0001: SWITCH  (r0 I:??)no payload
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$1600(android.support.constraint.motion.MotionScene$Transition):int");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x00E3), method: android.support.constraint.motion.MotionScene.Transition.access$1700(android.support.constraint.motion.MotionScene$Transition):int
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ int access$1700(android.support.constraint.motion.MotionScene.Transition r0) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
                int r0 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$1700(android.support.constraint.motion.MotionScene$Transition):int");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x00E3), method: android.support.constraint.motion.MotionScene.Transition.access$1800(android.support.constraint.motion.MotionScene$Transition):int
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ int access$1800(android.support.constraint.motion.MotionScene.Transition r0) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
                if (r0 > 0) goto L10
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$1800(android.support.constraint.motion.MotionScene$Transition):int");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x00E3), method: android.support.constraint.motion.MotionScene.Transition.access$1900(android.support.constraint.motion.MotionScene$Transition):float
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ float access$1900(android.support.constraint.motion.MotionScene.Transition r0) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
                r0 = r15[r0]
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$1900(android.support.constraint.motion.MotionScene$Transition):float");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x00E5), method: android.support.constraint.motion.MotionScene.Transition.access$200(android.support.constraint.motion.MotionScene$Transition):android.support.constraint.motion.TouchResponse
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x00E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ android.support.constraint.motion.TouchResponse access$200(android.support.constraint.motion.MotionScene.Transition r0) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x00E5)'
                r0 = 562958543355921(0x2000200000011, double:2.781384763049905E-309)
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$200(android.support.constraint.motion.MotionScene$Transition):android.support.constraint.motion.TouchResponse");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x01E8), method: android.support.constraint.motion.MotionScene.Transition.access$202(android.support.constraint.motion.MotionScene$Transition, android.support.constraint.motion.TouchResponse):android.support.constraint.motion.TouchResponse
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x01E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ android.support.constraint.motion.TouchResponse access$202(android.support.constraint.motion.MotionScene.Transition r0, android.support.constraint.motion.TouchResponse r1) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x01E8)'
                r0 = 281479271678225(0x1000100000111, double:1.39069238152626E-309)
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$202(android.support.constraint.motion.MotionScene$Transition, android.support.constraint.motion.TouchResponse):android.support.constraint.motion.TouchResponse");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x00E3), method: android.support.constraint.motion.MotionScene.Transition.access$300(android.support.constraint.motion.MotionScene$Transition):int
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ int access$300(android.support.constraint.motion.MotionScene.Transition r0) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
                if (r0 < r0) goto L10
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$300(android.support.constraint.motion.MotionScene$Transition):int");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x00E5), method: android.support.constraint.motion.MotionScene.Transition.access$400(android.support.constraint.motion.MotionScene$Transition):java.util.ArrayList
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x00E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ java.util.ArrayList access$400(android.support.constraint.motion.MotionScene.Transition r0) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x00E5)'
                r0 = 17
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$400(android.support.constraint.motion.MotionScene$Transition):java.util.ArrayList");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x00EF), method: android.support.constraint.motion.MotionScene.Transition.access$500(android.support.constraint.motion.MotionScene$Transition):boolean
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x00EF)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ boolean access$500(android.support.constraint.motion.MotionScene.Transition r0) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x00EF)'
                r0 = r15[r0]
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$500(android.support.constraint.motion.MotionScene$Transition):boolean");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x00E3), method: android.support.constraint.motion.MotionScene.Transition.access$600(android.support.constraint.motion.MotionScene$Transition):int
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ int access$600(android.support.constraint.motion.MotionScene.Transition r0) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x00E3)'
                java.lang.Class<android.content.res.TypedArray> r0 = android.content.res.TypedArray.class
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$600(android.support.constraint.motion.MotionScene$Transition):int");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x00E5), method: android.support.constraint.motion.MotionScene.Transition.access$700(android.support.constraint.motion.MotionScene$Transition):android.support.constraint.motion.MotionScene
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x00E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static /* synthetic */ android.support.constraint.motion.MotionScene access$700(android.support.constraint.motion.MotionScene.Transition r0) {
            /*
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x00E5)'
                return r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.access$700(android.support.constraint.motion.MotionScene$Transition):android.support.constraint.motion.MotionScene");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0002: UNKNOWN(0x30E9), method: android.support.constraint.motion.MotionScene.Transition.fillFromAttributeList(android.support.constraint.motion.MotionScene, android.content.Context, android.util.AttributeSet):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0002: UNKNOWN(0x30E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0009: UNKNOWN(0x10E9), method: android.support.constraint.motion.MotionScene.Transition.fillFromAttributeList(android.support.constraint.motion.MotionScene, android.content.Context, android.util.AttributeSet):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0009: UNKNOWN(0x10E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        private void fillFromAttributeList(android.support.constraint.motion.MotionScene r2, android.content.Context r3, android.util.AttributeSet r4) {
            /*
                r1 = this;
                int[] r0 = android.support.constraint.R.styleable.Transition
                // decode failed: Unknown instruction: '0x0002: UNKNOWN(0x30E9)'
                android.content.pm.ApplicationInfo.flags = r0
                r4 = move-result
                r1.fill(r2, r3, r4)
                // decode failed: Unknown instruction: '0x0009: UNKNOWN(0x10E9)'
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.fillFromAttributeList(android.support.constraint.motion.MotionScene, android.content.Context, android.util.AttributeSet):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x20E5), method: android.support.constraint.motion.MotionScene.Transition.addOnClick(android.content.Context, org.xmlpull.v1.XmlPullParser):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x20E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x20E9), method: android.support.constraint.motion.MotionScene.Transition.addOnClick(android.content.Context, org.xmlpull.v1.XmlPullParser):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x20E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public void addOnClick(android.content.Context r3, org.xmlpull.v1.XmlPullParser r4) {
            /*
                r2 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x20E5)'
                r0 = 9240866(0x8d0122, float:1.2949211E-38)
                r1.<init>(r3, r2, r4)
                // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x20E9)'
                r0 = move-result
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.addOnClick(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x30E3), method: android.support.constraint.motion.MotionScene.Transition.debugString(android.content.Context):java.lang.String
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x30E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0001: FILLED_NEW_ARRAY , method: android.support.constraint.motion.MotionScene.Transition.debugString(android.content.Context):java.lang.String
            java.lang.IllegalArgumentException
            	at java.nio.Buffer.position(Buffer.java:244)
            	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
            	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
            	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
            	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
            	at jadx.core.dex.instructions.InsnDecoder.filledNewArray(InsnDecoder.java:540)
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:470)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0009: UNKNOWN(0x10E9), method: android.support.constraint.motion.MotionScene.Transition.debugString(android.content.Context):java.lang.String
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0009: UNKNOWN(0x10E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x000D: UNKNOWN(0x32E3), method: android.support.constraint.motion.MotionScene.Transition.debugString(android.content.Context):java.lang.String
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000D: UNKNOWN(0x32E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x000E: FILLED_NEW_ARRAY , method: android.support.constraint.motion.MotionScene.Transition.debugString(android.content.Context):java.lang.String
            java.lang.NullPointerException
            	at jadx.core.dex.instructions.InsnDecoder.filledNewArray(InsnDecoder.java:541)
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:470)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0013: UNKNOWN(0x32E3), method: android.support.constraint.motion.MotionScene.Transition.debugString(android.content.Context):java.lang.String
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0013: UNKNOWN(0x32E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x001C: UNKNOWN(0x20E9), method: android.support.constraint.motion.MotionScene.Transition.debugString(android.content.Context):java.lang.String
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x001C: UNKNOWN(0x20E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0022: UNKNOWN(0x20E9), method: android.support.constraint.motion.MotionScene.Transition.debugString(android.content.Context):java.lang.String
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0022: UNKNOWN(0x20E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0025: UNKNOWN(0x10E9), method: android.support.constraint.motion.MotionScene.Transition.debugString(android.content.Context):java.lang.String
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0025: UNKNOWN(0x10E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x002F: UNKNOWN(0x20E9), method: android.support.constraint.motion.MotionScene.Transition.debugString(android.content.Context):java.lang.String
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002F: UNKNOWN(0x20E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0035: UNKNOWN(0x20E9), method: android.support.constraint.motion.MotionScene.Transition.debugString(android.content.Context):java.lang.String
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0035: UNKNOWN(0x20E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0038: UNKNOWN(0x10E9), method: android.support.constraint.motion.MotionScene.Transition.debugString(android.content.Context):java.lang.String
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0038: UNKNOWN(0x10E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x003C: UNKNOWN(0x30E3), method: android.support.constraint.motion.MotionScene.Transition.debugString(android.content.Context):java.lang.String
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x003C: UNKNOWN(0x30E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0042: UNKNOWN(0x20E9), method: android.support.constraint.motion.MotionScene.Transition.debugString(android.content.Context):java.lang.String
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0042: UNKNOWN(0x20E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0045: UNKNOWN(0x10E9), method: android.support.constraint.motion.MotionScene.Transition.debugString(android.content.Context):java.lang.String
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0045: UNKNOWN(0x10E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public java.lang.String debugString(android.content.Context r4) {
            /*
                r3 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x30E3)'
                // decode failed: null
                r27 = r7215
                goto L13
                // decode failed: Unknown instruction: '0x0009: UNKNOWN(0x10E9)'
                r4[r0] = r0
                r0 = move-result
                // decode failed: Unknown instruction: '0x000D: UNKNOWN(0x32E3)'
                // decode failed: null
                boolean r0 = r0 instanceof android.content.res.Configuration
                // decode failed: Unknown instruction: '0x0013: UNKNOWN(0x32E3)'
                boolean r0 = r0 instanceof 
                // error: 0x0014: INSTANCE_OF  (r0 I:boolean) = (r0 I:??[OBJECT, ARRAY]) 
                r0 = 69337088(0x4220000, float:1.9043008E-36)
                r0.mListDimensionBehaviors = r2
                float r15 = (float) r0
                r0 = r0
                // decode failed: Unknown instruction: '0x001C: UNKNOWN(0x20E9)'
                r4[r0] = r0
                java.lang.String r0 = " -> null"
                // decode failed: Unknown instruction: '0x0022: UNKNOWN(0x20E9)'
                r4[r0] = r0
                // decode failed: Unknown instruction: '0x0025: UNKNOWN(0x10E9)'
                r0 = r0
                r0 = r0
                r4 = move-result
                goto L49
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                // decode failed: Unknown instruction: '0x002F: UNKNOWN(0x20E9)'
                r1[r0] = r0
                java.lang.String r0 = " -> "
                // decode failed: Unknown instruction: '0x0035: UNKNOWN(0x20E9)'
                r1[r0] = r0
                // decode failed: Unknown instruction: '0x0038: UNKNOWN(0x10E9)'
                r4[r0] = r0
                r4 = move-result
                // decode failed: Unknown instruction: '0x003C: UNKNOWN(0x30E3)'
                boolean r0 = r0 instanceof 
                // error: 0x003d: INSTANCE_OF  (r0 I:boolean) = (r0 I:??[OBJECT, ARRAY]) 
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                r4 = move-result
                // decode failed: Unknown instruction: '0x0042: UNKNOWN(0x20E9)'
                r0[r0] = r0
                // decode failed: Unknown instruction: '0x0045: UNKNOWN(0x10E9)'
                r0 = r0
                r0 = r0
                r4 = move-result
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.debugString(android.content.Context):java.lang.String");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E3), method: android.support.constraint.motion.MotionScene.Transition.getDuration():int
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public int getDuration() {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
                int r0 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.getDuration():int");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E3), method: android.support.constraint.motion.MotionScene.Transition.getEndConstraintSetId():int
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public int getEndConstraintSetId() {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
                boolean r0 = r0 instanceof android.content.res.TypedArray
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.getEndConstraintSetId():int");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E3), method: android.support.constraint.motion.MotionScene.Transition.getId():int
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public int getId() {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
                if (r0 < r0) goto L10
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.getId():int");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: android.support.constraint.motion.MotionScene.Transition.getKeyFrameList():java.util.List<android.support.constraint.motion.KeyFrames>
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public java.util.List<android.support.constraint.motion.KeyFrames> getKeyFrameList() {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
                r0 = move-result
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.getKeyFrameList():java.util.List");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E3), method: android.support.constraint.motion.MotionScene.Transition.getLayoutDuringTransition():int
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public int getLayoutDuringTransition() {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
                if (r0 == 0) goto L10
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.getLayoutDuringTransition():int");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: android.support.constraint.motion.MotionScene.Transition.getOnClickList():java.util.List<android.support.constraint.motion.MotionScene$Transition$TransitionOnClick>
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public java.util.List<android.support.constraint.motion.MotionScene.Transition.TransitionOnClick> getOnClickList() {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
                r0 = 17
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.getOnClickList():java.util.List");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E3), method: android.support.constraint.motion.MotionScene.Transition.getPathMotionArc():int
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public int getPathMotionArc() {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
                if (r0 > 0) goto L10
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.getPathMotionArc():int");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E3), method: android.support.constraint.motion.MotionScene.Transition.getStagger():float
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public float getStagger() {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
                r0 = r15[r0]
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.getStagger():float");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E3), method: android.support.constraint.motion.MotionScene.Transition.getStartConstraintSetId():int
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0001: FILLED_NEW_ARRAY , method: android.support.constraint.motion.MotionScene.Transition.getStartConstraintSetId():int
            java.lang.NullPointerException
            	at jadx.core.dex.instructions.InsnDecoder.filledNewArray(InsnDecoder.java:542)
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:470)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public int getStartConstraintSetId() {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
                // decode failed: null
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.getStartConstraintSetId():int");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: android.support.constraint.motion.MotionScene.Transition.getTouchResponse():android.support.constraint.motion.TouchResponse
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public android.support.constraint.motion.TouchResponse getTouchResponse() {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
                r0 = 562962838323217(0x2000300000011, double:2.781405983007815E-309)
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.getTouchResponse():android.support.constraint.motion.TouchResponse");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E3), method: android.support.constraint.motion.MotionScene.Transition.isTransitionFlag(int):boolean
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0001: UNKNOWN(0x0040), method: android.support.constraint.motion.MotionScene.Transition.isTransitionFlag(int):boolean
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0001: UNKNOWN(0x0040)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public boolean isTransitionFlag(int r2) {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
                // decode failed: Unknown instruction: '0x0001: UNKNOWN(0x0040)'
                r2 = r2 & r0
                if (r2 == 0) goto L7
                r2 = 1
                goto L8
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.isTransitionFlag(int):boolean");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x01E6), method: android.support.constraint.motion.MotionScene.Transition.setDuration(int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public void setDuration(int r1) {
            /*
                r0 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
                int r0 = (r0 > r0 ? 1 : (r0 == r0 ? 0 : -1))
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.setDuration(int):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0002: UNKNOWN(0x01EB), method: android.support.constraint.motion.MotionScene.Transition.setEnable(boolean):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0002: UNKNOWN(0x01EB)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public void setEnable(boolean r1) {
            /*
                r0 = this;
                r1 = r1 ^ 1
                // decode failed: Unknown instruction: '0x0002: UNKNOWN(0x01EB)'
                r0 = r0[r0]
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.setEnable(boolean):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x01E6), method: android.support.constraint.motion.MotionScene.Transition.setPathMotionArc(int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public void setPathMotionArc(int r1) {
            /*
                r0 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
                if (r0 > 0) goto L1
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.setPathMotionArc(int):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x01E6), method: android.support.constraint.motion.MotionScene.Transition.setStagger(float):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public void setStagger(float r1) {
            /*
                r0 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
                r0 = r0[r0]
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.setStagger(float):void");
        }

        /* loaded from: classes5.dex */
        public static class TransitionOnClick implements View.OnClickListener {
            public static final int ANIM_TOGGLE = 17;
            public static final int ANIM_TO_END = 1;
            public static final int ANIM_TO_START = 16;
            public static final int JUMP_TO_END = 256;
            public static final int JUMP_TO_START = 4096;
            int mMode;
            int mTargetId;
            private final Transition mTransition;

            public TransitionOnClick(Context context, Transition transition, XmlPullParser xmlPullParser) {
                this.mTargetId = -1;
                this.mMode = 17;
                this.mTransition = transition;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.OnClick);
                int indexCount = obtainStyledAttributes.getIndexCount();
                for (int i = 0; i < indexCount; i++) {
                    int index = obtainStyledAttributes.getIndex(i);
                    if (index == R.styleable.OnClick_targetId) {
                        this.mTargetId = obtainStyledAttributes.getResourceId(index, this.mTargetId);
                    } else if (index == R.styleable.OnClick_clickAction) {
                        this.mMode = obtainStyledAttributes.getInt(index, this.mMode);
                    }
                }
                obtainStyledAttributes.recycle();
            }

            /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
                java.lang.NullPointerException
                */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v1 */
            /* JADX WARN: Type inference failed for: r6v2, types: [android.view.View] */
            /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r6v6 */
            /* JADX WARN: Type inference failed for: r6v7 */
            /* JADX WARN: Type inference failed for: r7v0, types: [int] */
            /* JADX WARN: Type inference failed for: r7v1 */
            /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.String] */
            public void addOnClickListeners(android.support.constraint.motion.MotionLayout r6, int r7, android.support.constraint.motion.MotionScene.Transition r8) {
                /*
                    r5 = this;
                    int r0 = r5.mTargetId
                    r1 = -1
                    if (r0 != r1) goto L6
                    goto La
                L6:
                    android.view.View r6 = r6.findViewById(r0)
                La:
                    if (r6 != 0) goto L27
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    r6.<init>()
                    java.lang.String r7 = "OnClick could not find id "
                    r6.append(r7)
                    int r7 = r5.mTargetId
                    r6.append(r7)
                    java.lang.String r6 = r6.toString()
                    java.lang.String r7 = "MotionScene"
                    android.util.Log.e(r7, r6)
                L27:
                    int r0 = android.support.constraint.motion.MotionScene.Transition.access$100(r8)
                    int r8 = android.support.constraint.motion.MotionScene.Transition.access$000(r8)
                    if (r0 != r1) goto L35
                    r6.setOnClickListener(r5)
                L35:
                    int r1 = r5.mMode
                    r2 = 1
                    r1 = r1 & r2
                    r3 = 0
                    if (r1 == 0) goto L40
                    if (r7 != r0) goto L40
                    r1 = 1
                    goto L41
                L40:
                    r1 = 0
                L41:
                    int r4 = r5.mMode
                    r4 = r4 & 256(0x100, float:3.59E-43)
                    if (r4 == 0) goto L4b
                    if (r7 != r0) goto L4b
                    r4 = 1
                    goto L4c
                L4b:
                    r4 = 0
                L4c:
                    r1 = r1 | r4
                    int r4 = r5.mMode
                    r4 = r4 & r2
                    if (r4 == 0) goto L56
                    if (r7 != r0) goto L56
                    r0 = 1
                    goto L57
                L56:
                    r0 = 0
                L57:
                    r0 = r0 | r1
                    int r1 = r5.mMode
                    r1 = r1 & 16
                    if (r1 == 0) goto L62
                    if (r7 != r8) goto L62
                    r1 = 1
                    goto L63
                L62:
                    r1 = 0
                L63:
                    r0 = r0 | r1
                    int r1 = r5.mMode
                    r1 = r1 & 4096(0x1000, float:5.74E-42)
                    if (r1 == 0) goto L6d
                    if (r7 != r8) goto L6d
                    goto L6e
                L6d:
                    r2 = 0
                L6e:
                    r7 = r0 | r2
                    if (r7 == 0) goto L75
                    r6.setOnClickListener(r5)
                L75:
                */
                throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.TransitionOnClick.addOnClickListeners(android.support.constraint.motion.MotionLayout, int, android.support.constraint.motion.MotionScene$Transition):void");
            }

            /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View, java.lang.String] */
            public void removeOnClickListeners(MotionLayout motionLayout) {
                int i = this.mTargetId;
                if (i == -1) {
                }
                View findViewById = motionLayout.findViewById(i);
                if (findViewById == null) {
                    ?? r3 = " (*)  could not find id " + this.mTargetId;
                    Log.e(MotionScene.TAG, r3);
                    r3.setOnClickListener(null);
                }
            }

            boolean isTransitionViable(Transition transition, MotionLayout motionLayout) {
                Transition transition2 = this.mTransition;
                if (transition2 == transition) {
                    return true;
                }
                int access$000 = Transition.access$000(transition2);
                int access$100 = Transition.access$100(this.mTransition);
                if (access$100 == -1) {
                    return motionLayout.mCurrentState != access$000;
                }
                int i = motionLayout.mCurrentState;
                return i == access$100 || i == access$000;
            }

            /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
                java.lang.NullPointerException
                */
            @Override // android.view.View.OnClickListener
            public void onClick(android.view.View r8) {
                /*
                    Method dump skipped, instructions count: 236
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.Transition.TransitionOnClick.onClick(android.view.View):void");
            }
        }
    }

    public MotionScene(MotionLayout motionLayout) {
        this.mStateSet = null;
        this.mCurrentTransition = null;
        this.mDisableAutoTransition = false;
        this.mTransitionList = new ArrayList<>();
        this.mDefaultTransition = null;
        this.mAbstractTransitionList = new ArrayList<>();
        this.mConstraintSetMap = new SparseArray<>();
        this.mConstraintSetIdMap = new HashMap<>();
        this.mDeriveMap = new SparseIntArray();
        this.DEBUG_DESKTOP = false;
        this.mDefaultDuration = 400;
        this.mLayoutDuringTransition = 0;
        this.mMotionOutsideRegion = false;
        this.mMotionLayout = motionLayout;
    }

    public MotionScene(Context context, MotionLayout motionLayout, int i) {
        this.mStateSet = null;
        this.mCurrentTransition = null;
        this.mDisableAutoTransition = false;
        this.mTransitionList = new ArrayList<>();
        this.mDefaultTransition = null;
        this.mAbstractTransitionList = new ArrayList<>();
        this.mConstraintSetMap = new SparseArray<>();
        this.mConstraintSetIdMap = new HashMap<>();
        this.mDeriveMap = new SparseIntArray();
        this.DEBUG_DESKTOP = false;
        this.mDefaultDuration = 400;
        this.mLayoutDuringTransition = 0;
        this.mMotionOutsideRegion = false;
        this.mMotionLayout = motionLayout;
        load(context, i);
        this.mConstraintSetMap.put(R.id.motion_base, new ConstraintSet());
        this.mConstraintSetIdMap.put("motion_base", Integer.valueOf(R.id.motion_base));
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    private void load(android.content.Context r10, int r11) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.load(android.content.Context, int):void");
    }

    private void parseMotionSceneTags(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.MotionScene);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == R.styleable.MotionScene_defaultDuration) {
                this.mDefaultDuration = obtainStyledAttributes.getInt(index, this.mDefaultDuration);
            } else if (index == R.styleable.MotionScene_layoutDuringTransition) {
                this.mLayoutDuringTransition = obtainStyledAttributes.getInteger(index, 0);
            }
        }
        obtainStyledAttributes.recycle();
    }

    private int getId(Context context, String str) {
        int i;
        if (str.contains("/")) {
            i = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), DatabaseFieldConfigLoader.FIELD_NAME_ID, context.getPackageName());
            if (this.DEBUG_DESKTOP) {
                PrintStream printStream = System.out;
                printStream.println("id getMap res = " + i);
            }
        } else {
            i = -1;
        }
        if (i != -1) {
            return i;
        }
        if (str != null && str.length() > 1) {
            return Integer.parseInt(str.substring(1));
        }
        Log.e(TAG, "error in parsing id");
        return i;
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    private void parseConstraintSet(android.content.Context r14, org.xmlpull.v1.XmlPullParser r15) {
        /*
            r13 = this;
            android.support.constraint.ConstraintSet r0 = new android.support.constraint.ConstraintSet
            r0.<init>()
            r1 = 0
            r0.setForceId(r1)
            int r2 = r15.getAttributeCount()
            r3 = -1
            r4 = 0
            r5 = -1
            r6 = -1
        L11:
            r7 = 1
            if (r4 >= r2) goto L7a
            java.lang.String r8 = r15.getAttributeName(r4)
            java.lang.String r9 = r15.getAttributeValue(r4)
            boolean r10 = r13.DEBUG_DESKTOP
            if (r10 == 0) goto L37
            java.io.PrintStream r10 = java.lang.System.out
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "id string = "
            r11.append(r12)
            r11.append(r9)
            java.lang.String r11 = r11.toString()
            r10.println(r11)
        L37:
            int r10 = r8.hashCode()
            r11 = -1496482599(0xffffffffa6cd7cd9, float:-1.4258573E-15)
            if (r10 == r11) goto L50
            r11 = 3355(0xd1b, float:4.701E-42)
            if (r10 == r11) goto L45
            goto L5b
        L45:
            java.lang.String r10 = "id"
            boolean r8 = r8.equals(r10)
            if (r8 == 0) goto L5b
            r8 = 0
            goto L5c
        L50:
            java.lang.String r10 = "deriveConstraintsFrom"
            boolean r8 = r8.equals(r10)
            if (r8 == 0) goto L5b
            r8 = 1
            goto L5c
        L5b:
            r8 = -1
        L5c:
            if (r8 == 0) goto L66
            if (r8 == r7) goto L61
            goto L77
        L61:
            int r6 = r13.getId(r14, r9)
            goto L77
        L66:
            int r5 = r13.getId(r14, r9)
            java.util.HashMap<java.lang.String, java.lang.Integer> r7 = r13.mConstraintSetIdMap
            java.lang.String r8 = stripID(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
            r7.put(r8, r9)
        L77:
            int r4 = r4 + 1
            goto L11
        L7a:
            if (r5 == r3) goto L94
            android.support.constraint.motion.MotionLayout r1 = r13.mMotionLayout
            int r1 = r1.mDebugPath
            if (r1 == 0) goto L85
            r0.setValidateOnParse(r7)
        L85:
            r0.load(r14, r15)
            if (r6 == r3) goto L8f
            android.util.SparseIntArray r14 = r13.mDeriveMap
            r14.put(r5, r6)
        L8f:
            android.util.SparseArray<android.support.constraint.ConstraintSet> r14 = r13.mConstraintSetMap
            r14.put(r5, r0)
        L94:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.parseConstraintSet(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public ConstraintSet getConstraintSet(Context context, String str) {
        if (this.DEBUG_DESKTOP) {
            PrintStream printStream = System.out;
            printStream.println("id " + str);
            PrintStream printStream2 = System.out;
            printStream2.println("size " + this.mConstraintSetMap.size());
        }
        for (int i = 0; i < this.mConstraintSetMap.size(); i++) {
            int keyAt = this.mConstraintSetMap.keyAt(i);
            String resourceName = context.getResources().getResourceName(keyAt);
            if (this.DEBUG_DESKTOP) {
                PrintStream printStream3 = System.out;
                printStream3.println("Id for <" + i + "> is <" + resourceName + "> looking for <" + str + SimpleComparison.GREATER_THAN_OPERATION);
            }
            if (str.equals(resourceName)) {
                return this.mConstraintSetMap.get(keyAt);
            }
        }
        return null;
    }

    public ConstraintSet getConstraintSet(int i) {
        return getConstraintSet(i, -1, -1);
    }

    ConstraintSet getConstraintSet(int i, int i2, int i3) {
        int stateGetConstraintID;
        if (this.DEBUG_DESKTOP) {
            PrintStream printStream = System.out;
            printStream.println("id " + i);
            PrintStream printStream2 = System.out;
            printStream2.println("size " + this.mConstraintSetMap.size());
        }
        StateSet stateSet = this.mStateSet;
        if (!(stateSet == null || (stateGetConstraintID = stateSet.stateGetConstraintID(i, i2, i3)) == -1)) {
            i = stateGetConstraintID;
        }
        if (this.mConstraintSetMap.get(i) != null) {
            return this.mConstraintSetMap.get(i);
        }
        Log.e(TAG, "Warning could not find ConstraintSet id/" + Debug.getName(this.mMotionLayout.getContext(), i) + " In MotionScene");
        SparseArray<ConstraintSet> sparseArray = this.mConstraintSetMap;
        return sparseArray.get(sparseArray.keyAt(0));
    }

    public void setConstraintSet(int i, ConstraintSet constraintSet) {
        this.mConstraintSetMap.put(i, constraintSet);
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.support.constraint.motion.MotionScene$Transition] */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.support.constraint.motion.MotionScene$Transition] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.Iterator] */
    public void getKeyFrames(android.support.constraint.motion.MotionController r3) {
        /*
            r2 = this;
            android.support.constraint.motion.MotionScene$Transition r0 = r2.mCurrentTransition
            if (r0 != 0) goto L21
            android.support.constraint.motion.MotionScene$Transition r0 = r2.mDefaultTransition
            if (r0 == 0) goto L20
            java.util.ArrayList r0 = android.support.constraint.motion.MotionScene.Transition.access$1300(r0)
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L20
            java.lang.Object r1 = r0.next()
            android.support.constraint.motion.KeyFrames r1 = (android.support.constraint.motion.KeyFrames) r1
            r1.addFrames(r3)
            goto L10
        L20:
        L21:
            java.util.ArrayList r0 = android.support.constraint.motion.MotionScene.Transition.access$1300(r0)
            java.util.Iterator r0 = r0.iterator()
        L29:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L39
            java.lang.Object r1 = r0.next()
            android.support.constraint.motion.KeyFrames r1 = (android.support.constraint.motion.KeyFrames) r1
            r1.addFrames(r3)
            goto L29
        L39:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.getKeyFrames(android.support.constraint.motion.MotionController):void");
    }

    public Key getKeyFrame(Context context, int i, int i2, int i3) {
        Transition transition = this.mCurrentTransition;
        if (transition == null) {
            return null;
        }
        Iterator it2 = Transition.access$1300(transition).iterator();
        while (it2.hasNext()) {
            KeyFrames keyFrames = (KeyFrames) it2.next();
            for (Integer num : keyFrames.getKeys()) {
                if (i2 == num.intValue()) {
                    Iterator<Key> it3 = keyFrames.getKeyFramesForView(num.intValue()).iterator();
                    while (it3.hasNext()) {
                        Key next = it3.next();
                        if (next.mFramePosition == i3 && next.mType == i) {
                            return next;
                        }
                    }
                    continue;
                }
            }
        }
        return null;
    }

    int getTransitionDirection(int i) {
        Iterator<Transition> it2 = this.mTransitionList.iterator();
        while (it2.hasNext()) {
            if (Transition.access$100(it2.next()) == i) {
                return 0;
            }
        }
        return 1;
    }

    public boolean hasKeyFramePosition(View view, int i) {
        Transition transition = this.mCurrentTransition;
        if (transition == null) {
            return false;
        }
        Iterator it2 = Transition.access$1300(transition).iterator();
        while (it2.hasNext()) {
            Iterator<Key> it3 = ((KeyFrames) it2.next()).getKeyFramesForView(view.getId()).iterator();
            while (it3.hasNext()) {
                if (it3.next().mFramePosition == i) {
                    return true;
                }
            }
        }
        return false;
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    public void setKeyframe(android.view.View r5, int r6, java.lang.String r7, java.lang.Object r8) {
        /*
            r4 = this;
            android.support.constraint.motion.MotionScene$Transition r0 = r4.mCurrentTransition
            if (r0 != 0) goto L5
        L5:
            java.util.ArrayList r0 = android.support.constraint.motion.MotionScene.Transition.access$1300(r0)
            java.util.Iterator r0 = r0.iterator()
        Ld:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4a
            java.lang.Object r1 = r0.next()
            android.support.constraint.motion.KeyFrames r1 = (android.support.constraint.motion.KeyFrames) r1
            int r2 = r5.getId()
            java.util.ArrayList r1 = r1.getKeyFramesForView(r2)
            java.util.Iterator r1 = r1.iterator()
        L25:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Ld
            java.lang.Object r2 = r1.next()
            android.support.constraint.motion.Key r2 = (android.support.constraint.motion.Key) r2
            int r2 = r2.mFramePosition
            if (r2 != r6) goto L25
            r2 = 0
            if (r8 == 0) goto L40
            r3 = r8
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            goto L41
        L40:
            r3 = 0
        L41:
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            java.lang.String r2 = "app:PerpendicularPath_percent"
            r7.equalsIgnoreCase(r2)
            goto L25
        L4a:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.setKeyframe(android.view.View, int, java.lang.String, java.lang.Object):void");
    }

    public boolean supportTouch() {
        Iterator<Transition> it2 = this.mTransitionList.iterator();
        while (it2.hasNext()) {
            if (Transition.access$200(it2.next()) != null) {
                return true;
            }
        }
        Transition transition = this.mCurrentTransition;
        return (transition == null || Transition.access$200(transition) == null) ? false : true;
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v14, types: [android.support.constraint.motion.TouchResponse] */
    /* JADX WARN: Type inference failed for: r13v6, types: [android.support.constraint.motion.TouchResponse] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r15v2, types: [float] */
    /* JADX WARN: Type inference failed for: r7v4, types: [double] */
    void processTouchEvent(android.view.MotionEvent r13, int r14, android.support.constraint.motion.MotionLayout r15) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.processTouchEvent(android.view.MotionEvent, int, android.support.constraint.motion.MotionLayout):void");
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    void processScrollMove(float r2, float r3) {
        /*
            r1 = this;
            android.support.constraint.motion.MotionScene$Transition r0 = r1.mCurrentTransition
            if (r0 == 0) goto L13
            android.support.constraint.motion.TouchResponse r0 = android.support.constraint.motion.MotionScene.Transition.access$200(r0)
            if (r0 == 0) goto L13
            android.support.constraint.motion.MotionScene$Transition r0 = r1.mCurrentTransition
            android.support.constraint.motion.TouchResponse r0 = android.support.constraint.motion.MotionScene.Transition.access$200(r0)
            r0.scrollMove(r2, r3)
        L13:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.processScrollMove(float, float):void");
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    void processScrollUp(float r2, float r3) {
        /*
            r1 = this;
            android.support.constraint.motion.MotionScene$Transition r0 = r1.mCurrentTransition
            if (r0 == 0) goto L13
            android.support.constraint.motion.TouchResponse r0 = android.support.constraint.motion.MotionScene.Transition.access$200(r0)
            if (r0 == 0) goto L13
            android.support.constraint.motion.MotionScene$Transition r0 = r1.mCurrentTransition
            android.support.constraint.motion.TouchResponse r0 = android.support.constraint.motion.MotionScene.Transition.access$200(r0)
            r0.scrollUp(r2, r3)
        L13:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.processScrollUp(float, float):void");
    }

    public float getProgressDirection(float f, float f2) {
        Transition transition = this.mCurrentTransition;
        if (transition == null || Transition.access$200(transition) == null) {
            return 0.0f;
        }
        return Transition.access$200(this.mCurrentTransition).getProgressDirection(f, f2);
    }

    public int getStartId() {
        Transition transition = this.mCurrentTransition;
        if (transition == null) {
            return -1;
        }
        return Transition.access$100(transition);
    }

    public int getEndId() {
        Transition transition = this.mCurrentTransition;
        if (transition == null) {
            return -1;
        }
        return Transition.access$000(transition);
    }

    public Interpolator getInterpolator() {
        switch (Transition.access$1400(this.mCurrentTransition)) {
            case -2:
                return AnimationUtils.loadInterpolator(this.mMotionLayout.getContext(), Transition.access$1600(this.mCurrentTransition));
            case -1:
                final Easing interpolator = Easing.getInterpolator(Transition.access$1500(this.mCurrentTransition));
                return new Interpolator
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0039: RETURN  
                      (wrap: android.view.animation.Interpolator : 0x0036: CONSTRUCTOR  (r1v3 android.view.animation.Interpolator A[REMOVE]) = 
                      (r2v0 'this' android.support.constraint.motion.MotionScene A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
                      (r0v7 'interpolator' android.support.constraint.motion.utils.Easing A[DONT_INLINE])
                     call: android.support.constraint.motion.MotionScene.1.<init>(android.support.constraint.motion.MotionScene, android.support.constraint.motion.utils.Easing):void type: CONSTRUCTOR)
                     in method: android.support.constraint.motion.MotionScene.getInterpolator():android.view.animation.Interpolator, file: classes5.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:280)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:243)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:90)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:79)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:266)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:79)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:286)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:265)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:369)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:304)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:270)
                    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                    	at java.util.ArrayList.forEach(ArrayList.java:1257)
                    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:390)
                    	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    Caused by: java.lang.NullPointerException
                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:769)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:690)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:388)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:142)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:118)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:105)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:338)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	... 21 more
                    */
                /*
                    this = this;
                    android.support.constraint.motion.MotionScene$Transition r0 = r2.mCurrentTransition
                    int r0 = android.support.constraint.motion.MotionScene.Transition.access$1400(r0)
                    r1 = 0
                    switch(r0) {
                        case -2: goto L3a;
                        case -1: goto L2a;
                        case 0: goto L24;
                        case 1: goto L1e;
                        case 2: goto L18;
                        case 3: goto L17;
                        case 4: goto L11;
                        case 5: goto Lb;
                        default: goto La;
                    }
                La:
                    return r1
                Lb:
                    android.view.animation.BounceInterpolator r0 = new android.view.animation.BounceInterpolator
                    r0.<init>()
                    return r0
                L11:
                    android.view.animation.AnticipateInterpolator r0 = new android.view.animation.AnticipateInterpolator
                    r0.<init>()
                    return r0
                L17:
                    return r1
                L18:
                    android.view.animation.DecelerateInterpolator r0 = new android.view.animation.DecelerateInterpolator
                    r0.<init>()
                    return r0
                L1e:
                    android.view.animation.AccelerateInterpolator r0 = new android.view.animation.AccelerateInterpolator
                    r0.<init>()
                    return r0
                L24:
                    android.view.animation.AccelerateDecelerateInterpolator r0 = new android.view.animation.AccelerateDecelerateInterpolator
                    r0.<init>()
                    return r0
                L2a:
                    android.support.constraint.motion.MotionScene$Transition r0 = r2.mCurrentTransition
                    java.lang.String r0 = android.support.constraint.motion.MotionScene.Transition.access$1500(r0)
                    android.support.constraint.motion.utils.Easing r0 = android.support.constraint.motion.utils.Easing.getInterpolator(r0)
                    android.support.constraint.motion.MotionScene$1 r1 = new android.support.constraint.motion.MotionScene$1
                    r1.<init>(r2, r0)
                    return r1
                L3a:
                    android.support.constraint.motion.MotionLayout r0 = r2.mMotionLayout
                    android.content.Context r0 = r0.getContext()
                    android.support.constraint.motion.MotionScene$Transition r1 = r2.mCurrentTransition
                    int r1 = android.support.constraint.motion.MotionScene.Transition.access$1600(r1)
                    android.view.animation.Interpolator r0 = android.view.animation.AnimationUtils.loadInterpolator(r0, r1)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.getInterpolator():android.view.animation.Interpolator");
            }

            public int getDuration() {
                Transition transition = this.mCurrentTransition;
                if (transition != null) {
                    return Transition.access$1700(transition);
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
                if (transition != null) {
                    return Transition.access$1800(transition);
                }
                return -1;
            }

            public float getStaggered() {
                Transition transition = this.mCurrentTransition;
                if (transition != null) {
                    return Transition.access$1900(transition);
                }
                return 0.0f;
            }

            public float getMaxAcceleration() {
                Transition transition = this.mCurrentTransition;
                if (transition == null || Transition.access$200(transition) == null) {
                    return 0.0f;
                }
                return Transition.access$200(this.mCurrentTransition).getMaxAcceleration();
            }

            public float getMaxVelocity() {
                Transition transition = this.mCurrentTransition;
                if (transition == null || Transition.access$200(transition) == null) {
                    return 0.0f;
                }
                return Transition.access$200(this.mCurrentTransition).getMaxVelocity();
            }

            /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
                java.lang.NullPointerException
                */
            void setupTouch() {
                /*
                    r1 = this;
                    android.support.constraint.motion.MotionScene$Transition r0 = r1.mCurrentTransition
                    if (r0 == 0) goto L13
                    android.support.constraint.motion.TouchResponse r0 = android.support.constraint.motion.MotionScene.Transition.access$200(r0)
                    if (r0 == 0) goto L13
                    android.support.constraint.motion.MotionScene$Transition r0 = r1.mCurrentTransition
                    android.support.constraint.motion.TouchResponse r0 = android.support.constraint.motion.MotionScene.Transition.access$200(r0)
                    r0.setupTouch()
                L13:
                */
                throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.setupTouch():void");
            }

            public boolean getMoveWhenScrollAtTop() {
                Transition transition = this.mCurrentTransition;
                if (transition == null || Transition.access$200(transition) == null) {
                    return false;
                }
                return Transition.access$200(this.mCurrentTransition).getMoveWhenScrollAtTop();
            }

            /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
                java.lang.NullPointerException
                */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v0 */
            /* JADX WARN: Type inference failed for: r0v1 */
            /* JADX WARN: Type inference failed for: r0v2, types: [int] */
            /* JADX WARN: Type inference failed for: r0v3, types: [int] */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r0v6 */
            /* JADX WARN: Type inference failed for: r1v6, types: [android.support.constraint.ConstraintSet] */
            /* JADX WARN: Type inference failed for: r5v1, types: [android.support.constraint.ConstraintLayout] */
            /* JADX WARN: Type inference failed for: r5v2 */
            /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r5v4 */
            /* JADX WARN: Type inference failed for: r5v5 */
            void readFallback(android.support.constraint.motion.MotionLayout r5) {
                /*
                    r4 = this;
                    r0 = 0
                    r1 = 0
                L2:
                    android.util.SparseArray<android.support.constraint.ConstraintSet> r2 = r4.mConstraintSetMap
                    int r2 = r2.size()
                    if (r1 >= r2) goto L26
                    android.util.SparseArray<android.support.constraint.ConstraintSet> r2 = r4.mConstraintSetMap
                    int r2 = r2.keyAt(r1)
                    boolean r3 = r4.hasCycleDependency(r2)
                    if (r3 == 0) goto L20
                    java.lang.String r5 = "MotionScene"
                    java.lang.String r0 = "Cannot be derived from yourself"
                    android.util.Log.e(r5, r0)
                L20:
                    r4.readConstraintChain(r2)
                    int r1 = r1 + 1
                    goto L2
                L26:
                    android.util.SparseArray<android.support.constraint.ConstraintSet> r1 = r4.mConstraintSetMap
                    int r1 = r1.size()
                    if (r0 >= r1) goto L3c
                    android.util.SparseArray<android.support.constraint.ConstraintSet> r1 = r4.mConstraintSetMap
                    java.lang.Object r1 = r1.valueAt(r0)
                    android.support.constraint.ConstraintSet r1 = (android.support.constraint.ConstraintSet) r1
                    r1.readFallback(r5)
                    int r0 = r0 + 1
                    goto L26
                L3c:
                */
                throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.readFallback(android.support.constraint.motion.MotionLayout):void");
            }

            private boolean hasCycleDependency(int i) {
                int i2 = this.mDeriveMap.get(i);
                int size = this.mDeriveMap.size();
                while (i2 > 0) {
                    if (i2 == i) {
                        return true;
                    }
                    size--;
                    if (size < 0) {
                        return true;
                    }
                    i2 = this.mDeriveMap.get(i2);
                }
                return false;
            }

            /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
                java.lang.NullPointerException
                */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v8, types: [android.content.Context, android.support.constraint.ConstraintSet] */
            /* JADX WARN: Type inference failed for: r4v2, types: [int, java.lang.String] */
            private void readConstraintChain(int r4) {
                /*
                    r3 = this;
                    android.util.SparseIntArray r0 = r3.mDeriveMap
                    int r0 = r0.get(r4)
                    if (r0 <= 0) goto L4f
                    android.util.SparseIntArray r1 = r3.mDeriveMap
                    int r1 = r1.get(r4)
                    r3.readConstraintChain(r1)
                    android.util.SparseArray<android.support.constraint.ConstraintSet> r1 = r3.mConstraintSetMap
                    java.lang.Object r1 = r1.get(r4)
                    android.support.constraint.ConstraintSet r1 = (android.support.constraint.ConstraintSet) r1
                    android.util.SparseArray<android.support.constraint.ConstraintSet> r2 = r3.mConstraintSetMap
                    java.lang.Object r2 = r2.get(r0)
                    android.support.constraint.ConstraintSet r2 = (android.support.constraint.ConstraintSet) r2
                    if (r2 != 0) goto L46
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder
                    r4.<init>()
                    java.lang.String r1 = "ERROR! invalid deriveConstraintsFrom: @id/"
                    r4.append(r1)
                    android.support.constraint.motion.MotionLayout r1 = r3.mMotionLayout
                    android.content.Context r1 = r1.getContext()
                    java.lang.String r0 = android.support.constraint.motion.Debug.getName(r1, r0)
                    r4.append(r0)
                    java.lang.String r4 = r4.toString()
                    java.lang.String r0 = "MotionScene"
                    android.util.Log.e(r0, r4)
                L46:
                    r1.readFallback(r2)
                    android.util.SparseIntArray r0 = r3.mDeriveMap
                    r1 = -1
                    r0.put(r4, r1)
                L4f:
                */
                throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionScene.readConstraintChain(int):void");
            }

            public static String stripID(String str) {
                if (str == null) {
                    return "";
                }
                int indexOf = str.indexOf(47);
                return indexOf < 0 ? str : str.substring(indexOf + 1);
            }

            public int lookUpConstraintId(String str) {
                return this.mConstraintSetIdMap.get(str).intValue();
            }

            public String lookUpConstraintName(int i) {
                for (Map.Entry<String, Integer> entry : this.mConstraintSetIdMap.entrySet()) {
                    if (entry.getValue().intValue() == i) {
                        return entry.getKey();
                    }
                }
                return null;
            }

            public void disableAutoTransition(boolean z) {
                this.mDisableAutoTransition = z;
            }
        }
