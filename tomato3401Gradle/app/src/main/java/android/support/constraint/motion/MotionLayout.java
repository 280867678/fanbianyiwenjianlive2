package android.support.constraint.motion;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.constraint.ConstraintLayout;
import android.support.constraint.ConstraintLayoutStates;
import android.support.constraint.ConstraintSet;
import android.support.constraint.R;
import android.support.constraint.StateSet;
import android.support.constraint.motion.MotionScene;
import android.support.constraint.motion.utils.StopLogic;
import android.support.constraint.solver.widgets.ConstraintAnchor;
import android.support.constraint.solver.widgets.ConstraintWidget;
import android.support.constraint.solver.widgets.ConstraintWidgetContainer;
import android.support.media.ExifInterface;
import android.support.v4.internal.view.SupportMenu;
import android.support.v4.view.NestedScrollingParent2;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.TextView;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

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
public class MotionLayout extends ConstraintLayout implements NestedScrollingParent2 {
    private static final boolean DEBUG = false;
    public static final int DEBUG_SHOW_NONE = 0;
    public static final int DEBUG_SHOW_PATH = 2;
    public static final int DEBUG_SHOW_PROGRESS = 1;
    private static final float EPSILON = 1.0E-5f;
    public static boolean IS_IN_EDIT_MODE = false;
    static final int MAX_KEY_FRAMES = 50;
    static final String TAG = "MotionLayout";
    public static final int TOUCH_UP_COMPLETE = 0;
    public static final int TOUCH_UP_COMPLETE_TO_END = 2;
    public static final int TOUCH_UP_COMPLETE_TO_START = 1;
    public static final int TOUCH_UP_DECELERATE = 4;
    public static final int TOUCH_UP_DECELERATE_AND_COMPLETE = 5;
    public static final int TOUCH_UP_STOP = 3;
    public static final int VELOCITY_LAYOUT = 1;
    public static final int VELOCITY_POST_LAYOUT = 0;
    public static final int VELOCITY_STATIC_LAYOUT = 3;
    public static final int VELOCITY_STATIC_POST_LAYOUT = 2;
    boolean firstDown;
    private float lastPos;
    private float lastY;
    private long mAnimationStartTime;
    private int mBeginState;
    private RectF mBoundsCheck;
    int mCurrentState;
    int mDebugPath;
    private DecelerateInterpolator mDecelerateLogic;
    private DesignTool mDesignTool;
    DevModeDraw mDevModeDraw;
    private int mEndState;
    int mEndWrapHeight;
    int mEndWrapWidth;
    HashMap<View, MotionController> mFrameArrayList;
    private int mFrames;
    int mHeightMeasureMode;
    private boolean mInLayout;
    boolean mInTransition;
    boolean mIndirectTransition;
    private boolean mInteractionEnabled;
    Interpolator mInterpolator;
    boolean mIsAnimating;
    private boolean mKeepAnimating;
    private KeyCache mKeyCache;
    private long mLastDrawTime;
    private float mLastFps;
    private int mLastHeightMeasureSpec;
    int mLastLayoutHeight;
    int mLastLayoutWidth;
    float mLastVelocity;
    private int mLastWidthMeasureSpec;
    private float mListenerPosition;
    private int mListenerState;
    protected boolean mMeasureDuringTransition;
    Model mModel;
    private boolean mNeedsFireTransitionCompleted;
    int mOldHeight;
    int mOldWidth;
    private ArrayList<MotionHelper> mOnHideHelpers;
    private ArrayList<MotionHelper> mOnShowHelpers;
    float mPostInterpolationPosition;
    private View mRegionView;
    MotionScene mScene;
    float mScrollTargetDT;
    float mScrollTargetDX;
    float mScrollTargetDY;
    long mScrollTargetTime;
    int mStartWrapHeight;
    int mStartWrapWidth;
    private StateCache mStateCache;
    private StopLogic mStopLogic;
    private boolean mTemporalInterpolator;
    ArrayList<Integer> mTransitionCompleted;
    private float mTransitionDuration;
    float mTransitionGoalPosition;
    private boolean mTransitionInstantly;
    float mTransitionLastPosition;
    private long mTransitionLastTime;
    private TransitionListener mTransitionListener;
    private ArrayList<TransitionListener> mTransitionListeners;
    float mTransitionPosition;
    TransitionState mTransitionState;
    boolean mUndergoingMotion;
    int mWidthMeasureMode;

    /*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
        java.lang.NullPointerException
        */
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.constraint.motion.MotionLayout$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$android$support$constraint$motion$MotionLayout$TransitionState = null;

        /*  JADX ERROR: Failed to decode insn: 0x000D: UNKNOWN(0x10E9), method: android.support.constraint.motion.MotionLayout.2.<clinit>():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000D: UNKNOWN(0x10E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0018: UNKNOWN(0x10E9), method: android.support.constraint.motion.MotionLayout.2.<clinit>():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0018: UNKNOWN(0x10E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0023: UNKNOWN(0x10E9), method: android.support.constraint.motion.MotionLayout.2.<clinit>():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0023: UNKNOWN(0x10E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x002E: UNKNOWN(0x10E9), method: android.support.constraint.motion.MotionLayout.2.<clinit>():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002E: UNKNOWN(0x10E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        static {
            /*
                android.support.constraint.motion.MotionLayout.TransitionState.values()
                r0 = move-result
                int r0 = r0.length
                int[] r0 = new int[r0]
                android.support.constraint.motion.MotionLayout.AnonymousClass2.$SwitchMap$android$support$constraint$motion$MotionLayout$TransitionState = r0
                int[] r0 = android.support.constraint.motion.MotionLayout.AnonymousClass2.$SwitchMap$android$support$constraint$motion$MotionLayout$TransitionState
                android.support.constraint.motion.MotionLayout$TransitionState r1 = android.support.constraint.motion.MotionLayout.TransitionState.UNDEFINED
                // decode failed: Unknown instruction: '0x000D: UNKNOWN(0x10E9)'
                return r0
                r0 = r0
                r1 = move-result
                r2 = 1
                r0[r1] = r2
                int[] r0 = android.support.constraint.motion.MotionLayout.AnonymousClass2.$SwitchMap$android$support$constraint$motion$MotionLayout$TransitionState
                android.support.constraint.motion.MotionLayout$TransitionState r1 = android.support.constraint.motion.MotionLayout.TransitionState.SETUP
                // decode failed: Unknown instruction: '0x0018: UNKNOWN(0x10E9)'
                return r0
                r0 = r0
                r1 = move-result
                r2 = 2
                r0[r1] = r2
                int[] r0 = android.support.constraint.motion.MotionLayout.AnonymousClass2.$SwitchMap$android$support$constraint$motion$MotionLayout$TransitionState
                android.support.constraint.motion.MotionLayout$TransitionState r1 = android.support.constraint.motion.MotionLayout.TransitionState.MOVING
                // decode failed: Unknown instruction: '0x0023: UNKNOWN(0x10E9)'
                return r0
                r0 = r0
                r1 = move-result
                r2 = 3
                r0[r1] = r2
                int[] r0 = android.support.constraint.motion.MotionLayout.AnonymousClass2.$SwitchMap$android$support$constraint$motion$MotionLayout$TransitionState
                android.support.constraint.motion.MotionLayout$TransitionState r1 = android.support.constraint.motion.MotionLayout.TransitionState.FINISHED
                // decode failed: Unknown instruction: '0x002E: UNKNOWN(0x10E9)'
                return r0
                r0 = r0
                r1 = move-result
                r2 = 4
                r0[r1] = r2
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.AnonymousClass2.<clinit>():void");
        }
    }

    /*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
        java.lang.NullPointerException
        */
    /* loaded from: classes5.dex */
    class DecelerateInterpolator extends MotionInterpolator {
        float currentP;
        float initalV;
        float maxA;
        final /* synthetic */ MotionLayout this$0;

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x01E8), method: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.<init>(android.support.constraint.motion.MotionLayout):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x01E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0006: UNKNOWN(0x01E6), method: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.<init>(android.support.constraint.motion.MotionLayout):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0006: UNKNOWN(0x01E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0008: UNKNOWN(0x01E6), method: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.<init>(android.support.constraint.motion.MotionLayout):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0008: UNKNOWN(0x01E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        DecelerateInterpolator(android.support.constraint.motion.MotionLayout r1) {
            /*
                r0 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x01E8)'
                r0 = r4208
                int r3 = android.content.pm.ApplicationInfo.flags
                r1 = 0
                // decode failed: Unknown instruction: '0x0006: UNKNOWN(0x01E6)'
                return r0
                // decode failed: Unknown instruction: '0x0008: UNKNOWN(0x01E6)'
                r0 = move-result
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.<init>(android.support.constraint.motion.MotionLayout):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x01E6), method: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.config(float, float, float):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0002: UNKNOWN(0x02E6), method: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.config(float, float, float):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0002: UNKNOWN(0x02E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0004: UNKNOWN(0x03E6), method: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.config(float, float, float):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0004: UNKNOWN(0x03E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public void config(float r1, float r2, float r3) {
            /*
                r0 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
                return r0
                // decode failed: Unknown instruction: '0x0002: UNKNOWN(0x02E6)'
                r0 = move-result
                // decode failed: Unknown instruction: '0x0004: UNKNOWN(0x03E6)'
                r0 = 0
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.config(float, float, float):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x50E3), method: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.getInterpolation(float):float
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x50E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0009: UNKNOWN(0x52E3), method: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.getInterpolation(float):float
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0009: UNKNOWN(0x52E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0013: UNKNOWN(0x50E5), method: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.getInterpolation(float):float
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0013: UNKNOWN(0x50E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0017: UNKNOWN(0x53E3), method: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.getInterpolation(float):float
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0017: UNKNOWN(0x53E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0027: UNKNOWN(0x56E3), method: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.getInterpolation(float):float
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0027: UNKNOWN(0x56E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x002C: UNKNOWN(0x53E3), method: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.getInterpolation(float):float
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002C: UNKNOWN(0x53E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0035: UNKNOWN(0x50E5), method: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.getInterpolation(float):float
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0035: UNKNOWN(0x50E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0039: UNKNOWN(0x53E3), method: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.getInterpolation(float):float
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0039: UNKNOWN(0x53E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0048: UNKNOWN(0x56E3), method: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.getInterpolation(float):float
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0048: UNKNOWN(0x56E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        @Override // android.support.constraint.motion.MotionInterpolator, android.animation.TimeInterpolator
        public float getInterpolation(float r6) {
            /*
                r5 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x50E3)'
                return r0
                r1 = 1073741824(0x40000000, float:2.0)
                r2 = 0
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 <= 0) goto L2b
                // decode failed: Unknown instruction: '0x0009: UNKNOWN(0x52E3)'
                r0 = 33555369(0x20003a9, float:9.405005E-38)
                int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                if (r3 >= 0) goto L13
                float r6 = r0 / r2
                // decode failed: Unknown instruction: '0x0013: UNKNOWN(0x50E5)'
                r0 = r21219
                return r0
                // decode failed: Unknown instruction: '0x0017: UNKNOWN(0x53E3)'
                r0 = 100861096(0x60304a8, float:2.4641782E-35)
                float r4 = r2 - r4
                r0.mLastVelocity = r4
                float r2 = r2 * r6
                float r3 = r3 * r6
                float r3 = r3 * r6
                float r3 = r3 / r1
                float r2 = r2 - r3
                // decode failed: Unknown instruction: '0x0027: UNKNOWN(0x56E3)'
                r0 = move-result
                float r2 = r2 + r6
                return r2
                float r2 = -r0
                // decode failed: Unknown instruction: '0x002C: UNKNOWN(0x53E3)'
                r0 = 36582089(0x22e32c9, float:1.2798076E-37)
                r6 = r571
                r0 = r0
                float r6 = -r0
                float r6 = r6 / r3
                // decode failed: Unknown instruction: '0x0035: UNKNOWN(0x50E5)'
                r0 = r21219
                return r0
                // decode failed: Unknown instruction: '0x0039: UNKNOWN(0x53E3)'
                r0 = 100861096(0x60304a8, float:2.4641782E-35)
                float r4 = r4 + r2
                r0.mLastVelocity = r4
                float r2 = r2 * r6
                float r3 = r3 * r6
                float r3 = r3 * r6
                float r3 = r3 / r1
                float r2 = r2 + r3
                // decode failed: Unknown instruction: '0x0048: UNKNOWN(0x56E3)'
                r0 = move-result
                goto L29
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.getInterpolation(float):float");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.getVelocity():float
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        @Override // android.support.constraint.motion.MotionInterpolator
        public float getVelocity() {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
                r0 = r82
                byte r13 = (byte) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.DecelerateInterpolator.getVelocity():float");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes5.dex */
    public interface MotionTracker {
        void addMovement(MotionEvent motionEvent);

        void clear();

        void computeCurrentVelocity(int i);

        void computeCurrentVelocity(int i, float f);

        float getXVelocity();

        float getXVelocity(int i);

        float getYVelocity();

        float getYVelocity(int i);

        void recycle();
    }

    /*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
        java.lang.NullPointerException
        */
    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class StateCache {
        final String KeyEndState;
        final String KeyProgress;
        final String KeyStartState;
        final String KeyVelocity;
        int endState;
        float mProgress;
        float mVelocity;
        int startState;
        final /* synthetic */ MotionLayout this$0;

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x01E8), method: android.support.constraint.motion.MotionLayout.StateCache.<init>(android.support.constraint.motion.MotionLayout):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x01E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x01E6), method: android.support.constraint.motion.MotionLayout.StateCache.<init>(android.support.constraint.motion.MotionLayout):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x01E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0008: FILLED_NEW_ARRAY , method: android.support.constraint.motion.MotionLayout.StateCache.<init>(android.support.constraint.motion.MotionLayout):void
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
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x000C: UNKNOWN(0x01E6), method: android.support.constraint.motion.MotionLayout.StateCache.<init>(android.support.constraint.motion.MotionLayout):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000C: UNKNOWN(0x01E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0013: UNKNOWN(0x01E8), method: android.support.constraint.motion.MotionLayout.StateCache.<init>(android.support.constraint.motion.MotionLayout):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0013: UNKNOWN(0x01E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0018: UNKNOWN(0x01E8), method: android.support.constraint.motion.MotionLayout.StateCache.<init>(android.support.constraint.motion.MotionLayout):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0018: UNKNOWN(0x01E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x001D: UNKNOWN(0x01E8), method: android.support.constraint.motion.MotionLayout.StateCache.<init>(android.support.constraint.motion.MotionLayout):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x001D: UNKNOWN(0x01E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0022: UNKNOWN(0x01E8), method: android.support.constraint.motion.MotionLayout.StateCache.<init>(android.support.constraint.motion.MotionLayout):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0022: UNKNOWN(0x01E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        StateCache(android.support.constraint.motion.MotionLayout r1) {
            /*
                r0 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x01E8)'
                r0 = 77968568807264368(0x11500000f671070, double:1.913919613805211E-303)
                long r15 = r15 & r7
                // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x01E6)'
                // decode failed: null
                r1 = -1
                // decode failed: Unknown instruction: '0x000C: UNKNOWN(0x01E6)'
                boolean r0 = r0 instanceof com.google.zxing.pdf417.PDF417Common
                java.lang.Class<android.support.constraint.utils.ImageFilterView$2> r0 = android.support.constraint.utils.ImageFilterView.AnonymousClass2.class
                int r11 = r1 / 0
                // decode failed: Unknown instruction: '0x0013: UNKNOWN(0x01E8)'
                r0 = move-result
                java.lang.String r1 = "motion.velocity"
                // decode failed: Unknown instruction: '0x0018: UNKNOWN(0x01E8)'
                r0 = 466747675(0x1bd2011b, float:3.47423E-22)
                // decode failed: Unknown instruction: '0x001D: UNKNOWN(0x01E8)'
                return r0
                java.lang.String r1 = "motion.EndState"
                // decode failed: Unknown instruction: '0x0022: UNKNOWN(0x01E8)'
                r0 = r14
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.StateCache.<init>(android.support.constraint.motion.MotionLayout):void");
        }

        /*  JADX ERROR: Dependency scan failed at insn: 0x0001: INSTANCE_OF r0, r0
            java.lang.IllegalArgumentException
            	at java.nio.Buffer.position(Buffer.java:244)
            	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
            	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
            	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
            	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInsn(UsageInfoVisitor.java:98)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.lambda$processInstructions$0(UsageInfoVisitor.java:84)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInstructions(UsageInfoVisitor.java:82)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processMethod(UsageInfoVisitor.java:67)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processClass(UsageInfoVisitor.java:56)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.init(UsageInfoVisitor.java:41)
            	at jadx.core.dex.nodes.RootNode.runPreDecompileStage(RootNode.java:270)
            */
        /*  JADX ERROR: Dependency scan failed at insn: 0x0013: INSTANCE_OF r0, r0
            java.lang.IllegalArgumentException
            	at java.nio.Buffer.position(Buffer.java:244)
            	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
            	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
            	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
            	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInsn(UsageInfoVisitor.java:98)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.lambda$processInstructions$0(UsageInfoVisitor.java:84)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInstructions(UsageInfoVisitor.java:82)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processMethod(UsageInfoVisitor.java:67)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processClass(UsageInfoVisitor.java:56)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.init(UsageInfoVisitor.java:41)
            	at jadx.core.dex.nodes.RootNode.runPreDecompileStage(RootNode.java:270)
            */
        /*  JADX ERROR: Dependency scan failed at insn: 0x0050: FILLED_NEW_ARRAY 
            java.lang.IllegalArgumentException
            	at java.nio.Buffer.position(Buffer.java:244)
            	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
            	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
            	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
            	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInsn(UsageInfoVisitor.java:98)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.lambda$processInstructions$0(UsageInfoVisitor.java:84)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInstructions(UsageInfoVisitor.java:82)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processMethod(UsageInfoVisitor.java:67)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processClass(UsageInfoVisitor.java:56)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.init(UsageInfoVisitor.java:41)
            	at jadx.core.dex.nodes.RootNode.runPreDecompileStage(RootNode.java:270)
            */
        /*  JADX ERROR: Dependency scan failed at insn: 0x0054: INSTANCE_OF r0, r0
            java.lang.IllegalArgumentException
            	at java.nio.Buffer.position(Buffer.java:244)
            	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
            	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
            	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
            	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInsn(UsageInfoVisitor.java:98)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.lambda$processInstructions$0(UsageInfoVisitor.java:84)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInstructions(UsageInfoVisitor.java:82)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processMethod(UsageInfoVisitor.java:67)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processClass(UsageInfoVisitor.java:56)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.init(UsageInfoVisitor.java:41)
            	at jadx.core.dex.nodes.RootNode.runPreDecompileStage(RootNode.java:270)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x40E3), method: android.support.constraint.motion.MotionLayout.StateCache.apply():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x40E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0001: INSTANCE_OF r0, r0, method: android.support.constraint.motion.MotionLayout.StateCache.apply():void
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
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0005: UNKNOWN(0x40E3), method: android.support.constraint.motion.MotionLayout.StateCache.apply():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0005: UNKNOWN(0x40E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0008: FILLED_NEW_ARRAY , method: android.support.constraint.motion.MotionLayout.StateCache.apply():void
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
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x000D: UNKNOWN(0x40E5), method: android.support.constraint.motion.MotionLayout.StateCache.apply():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000D: UNKNOWN(0x40E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0013: INSTANCE_OF r0, r0, method: android.support.constraint.motion.MotionLayout.StateCache.apply():void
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
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0015: UNKNOWN(0x42E3), method: android.support.constraint.motion.MotionLayout.StateCache.apply():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0015: UNKNOWN(0x42E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x001F: UNKNOWN(0x43E5), method: android.support.constraint.motion.MotionLayout.StateCache.apply():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x001F: UNKNOWN(0x43E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0033: UNKNOWN(0x40E3), method: android.support.constraint.motion.MotionLayout.StateCache.apply():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0033: UNKNOWN(0x40E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0034: FILLED_NEW_ARRAY , method: android.support.constraint.motion.MotionLayout.StateCache.apply():void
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
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x003C: UNKNOWN(0x40E5), method: android.support.constraint.motion.MotionLayout.StateCache.apply():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x003C: UNKNOWN(0x40E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0044: UNKNOWN(0x40E5), method: android.support.constraint.motion.MotionLayout.StateCache.apply():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0044: UNKNOWN(0x40E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x004F: UNKNOWN(0x40E6), method: android.support.constraint.motion.MotionLayout.StateCache.apply():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x004F: UNKNOWN(0x40E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0050: FILLED_NEW_ARRAY , method: android.support.constraint.motion.MotionLayout.StateCache.apply():void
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
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0053: UNKNOWN(0x41E6), method: android.support.constraint.motion.MotionLayout.StateCache.apply():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0053: UNKNOWN(0x41E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0054: INSTANCE_OF r0, r0, method: android.support.constraint.motion.MotionLayout.StateCache.apply():void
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
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        void apply() {
            /*
                r4 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x40E3)'
                // decode failed: null
                if (r0 != r1) goto L9
                // decode failed: Unknown instruction: '0x0005: UNKNOWN(0x40E3)'
                java.lang.Class<LLL> r0 = LLL.class
                // decode failed: null
                if (r0 != r1) goto L15
                // decode failed: Unknown instruction: '0x000D: UNKNOWN(0x40E5)'
                r0 = 295302907389821667(0x419206e001c42e3, double:6.445836030522966E-289)
                // decode failed: null
                // decode failed: Unknown instruction: '0x0015: UNKNOWN(0x42E3)'
                java.lang.Class<null> r0 = 
                // error: 0x0016: CONST_CLASS  (r0 I:java.lang.Class<null>) =  null.class
                r0 = r17125
                r0 = 443623263651512430(0x6281102040c406e, double:5.3032954999365106E-279)
                // decode failed: Unknown instruction: '0x001F: UNKNOWN(0x43E5)'
                r0 = 4676146000070389870(0x40e50203040f306e, double:43024.094245524015)
                r0 = 291925207891509858(0x40d206e0d5b0262, double:3.735985216686557E-289)
                boolean r0 = r0 instanceof 
                // error: 0x002a: INSTANCE_OF  (r0 I:boolean) = (r0 I:??[OBJECT, ARRAY]) 
                goto L2c
                java.lang.Float.isNaN(r0)
                r0 = move-result
                if (r0 == 0) goto L44
                // decode failed: Unknown instruction: '0x0033: UNKNOWN(0x40E3)'
                // decode failed: null
                r0 = move-result
                if (r0 == 0) goto L3c
                // decode failed: Unknown instruction: '0x003C: UNKNOWN(0x40E5)'
                r0 = 290799307762975203(0x409206e002441e3, double:3.222918015500282E-289)
                return r0
                // decode failed: Unknown instruction: '0x0044: UNKNOWN(0x40E5)'
                r0 = 11333641307439843(0x2843e3002442e3, double:6.748977907572189E-308)
                r0.setProgress(r2, r3)
                r0 = 2143289344(0x7fc00000, float:NaN)
                // decode failed: Unknown instruction: '0x004F: UNKNOWN(0x40E6)'
                // decode failed: null
                // decode failed: Unknown instruction: '0x0053: UNKNOWN(0x41E6)'
                // decode failed: null
                java.lang.Class<byte> r0 = byte.class
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.StateCache.apply():void");
        }

        /*  JADX ERROR: Dependency scan failed at insn: 0x0007: CONST_CLASS r0
            jadx.core.utils.exceptions.JadxRuntimeException: Failed to parse type string: 
            	at jadx.core.dex.instructions.args.ArgType.parse(ArgType.java:734)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInsn(UsageInfoVisitor.java:98)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.lambda$processInstructions$0(UsageInfoVisitor.java:84)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInstructions(UsageInfoVisitor.java:82)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processMethod(UsageInfoVisitor.java:67)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processClass(UsageInfoVisitor.java:56)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.init(UsageInfoVisitor.java:41)
            	at jadx.core.dex.nodes.RootNode.runPreDecompileStage(RootNode.java:270)
            */
        /*  JADX ERROR: Dependency scan failed at insn: 0x000F: INSTANCE_OF r0, r0
            jadx.core.utils.exceptions.JadxRuntimeException: Failed to parse type string: 
            	at jadx.core.dex.instructions.args.ArgType.parse(ArgType.java:734)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInsn(UsageInfoVisitor.java:98)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.lambda$processInstructions$0(UsageInfoVisitor.java:84)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInstructions(UsageInfoVisitor.java:82)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processMethod(UsageInfoVisitor.java:67)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processClass(UsageInfoVisitor.java:56)
            	at jadx.core.dex.visitors.usage.UsageInfoVisitor.init(UsageInfoVisitor.java:41)
            	at jadx.core.dex.nodes.RootNode.runPreDecompileStage(RootNode.java:270)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: android.support.constraint.motion.MotionLayout.StateCache.recordState():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0006: UNKNOWN(0x10E6), method: android.support.constraint.motion.MotionLayout.StateCache.recordState():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0006: UNKNOWN(0x10E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0007: CONST_CLASS r0, method: android.support.constraint.motion.MotionLayout.StateCache.recordState():void
            jadx.core.utils.exceptions.JadxRuntimeException: Failed to parse type string: 
            	at jadx.core.dex.instructions.args.ArgType.parse(ArgType.java:734)
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:86)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x000E: UNKNOWN(0x10E6), method: android.support.constraint.motion.MotionLayout.StateCache.recordState():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000E: UNKNOWN(0x10E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x000F: INSTANCE_OF r0, r0, method: android.support.constraint.motion.MotionLayout.StateCache.recordState():void
            jadx.core.utils.exceptions.JadxRuntimeException: Failed to parse type string: 
            	at jadx.core.dex.instructions.args.ArgType.parse(ArgType.java:734)
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:347)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0016: UNKNOWN(0x10E6), method: android.support.constraint.motion.MotionLayout.StateCache.recordState():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0016: UNKNOWN(0x10E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0018: UNKNOWN(0x10E5), method: android.support.constraint.motion.MotionLayout.StateCache.recordState():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0018: UNKNOWN(0x10E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x001E: UNKNOWN(0x10E6), method: android.support.constraint.motion.MotionLayout.StateCache.recordState():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x001E: UNKNOWN(0x10E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x001F: FILLED_NEW_ARRAY , method: android.support.constraint.motion.MotionLayout.StateCache.recordState():void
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
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public void recordState() {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
                r0 = 2814749828976753(0xa000003b01071, double:1.3906711921349377E-308)
                // decode failed: Unknown instruction: '0x0006: UNKNOWN(0x10E6)'
                // decode failed: Failed to parse type string: 
                r0 = 2814749829042289(0xa000003b11071, double:1.390671192167317E-308)
                // decode failed: Unknown instruction: '0x000E: UNKNOWN(0x10E6)'
                // decode failed: Failed to parse type string: 
                r0 = 2814749832450158(0xa000003e5106e, double:1.390671193851028E-308)
                // decode failed: Unknown instruction: '0x0016: UNKNOWN(0x10E6)'
                goto L17
                // decode failed: Unknown instruction: '0x0018: UNKNOWN(0x10E5)'
                r0 = 2814749832056942(0xa000003df106e, double:1.3906711936567533E-308)
                // decode failed: Unknown instruction: '0x001E: UNKNOWN(0x10E6)'
                // decode failed: null
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.StateCache.recordState():void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x01E6), method: android.support.constraint.motion.MotionLayout.StateCache.setEndState(int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public void setEndState(int r1) {
            /*
                r0 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
                java.lang.Class<byte> r0 = byte.class
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.StateCache.setEndState(int):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x01E6), method: android.support.constraint.motion.MotionLayout.StateCache.setProgress(float):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0001: FILLED_NEW_ARRAY , method: android.support.constraint.motion.MotionLayout.StateCache.setProgress(float):void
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
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public void setProgress(float r1) {
            /*
                r0 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
                // decode failed: null
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.StateCache.setProgress(float):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x01E6), method: android.support.constraint.motion.MotionLayout.StateCache.setStartState(int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public void setStartState(int r1) {
            /*
                r0 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
                boolean r0 = r0 instanceof byte
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.StateCache.setStartState(int):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0003: UNKNOWN(0x20E9), method: android.support.constraint.motion.MotionLayout.StateCache.setTransitionState(android.os.Bundle):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0003: UNKNOWN(0x20E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x10E6), method: android.support.constraint.motion.MotionLayout.StateCache.setTransitionState(android.os.Bundle):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x10E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0008: FILLED_NEW_ARRAY , method: android.support.constraint.motion.MotionLayout.StateCache.setTransitionState(android.os.Bundle):void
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
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x000C: UNKNOWN(0x20E9), method: android.support.constraint.motion.MotionLayout.StateCache.setTransitionState(android.os.Bundle):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000C: UNKNOWN(0x20E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0010: UNKNOWN(0x10E6), method: android.support.constraint.motion.MotionLayout.StateCache.setTransitionState(android.os.Bundle):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0010: UNKNOWN(0x10E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0015: UNKNOWN(0x20E9), method: android.support.constraint.motion.MotionLayout.StateCache.setTransitionState(android.os.Bundle):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0015: UNKNOWN(0x20E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0019: UNKNOWN(0x10E6), method: android.support.constraint.motion.MotionLayout.StateCache.setTransitionState(android.os.Bundle):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0019: UNKNOWN(0x10E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x001E: UNKNOWN(0x20E9), method: android.support.constraint.motion.MotionLayout.StateCache.setTransitionState(android.os.Bundle):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x001E: UNKNOWN(0x20E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0022: UNKNOWN(0x12E6), method: android.support.constraint.motion.MotionLayout.StateCache.setTransitionState(android.os.Bundle):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0022: UNKNOWN(0x12E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public void setTransitionState(android.os.Bundle r2) {
            /*
                r1 = this;
                java.lang.String r0 = "motion.progress"
                // decode failed: Unknown instruction: '0x0003: UNKNOWN(0x20E9)'
                double r0 = (double) r0
                r0 = move-result
                // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x10E6)'
                // decode failed: null
                // decode failed: Unknown instruction: '0x000C: UNKNOWN(0x20E9)'
                double r0 = (double) r0
                r0 = move-result
                // decode failed: Unknown instruction: '0x0010: UNKNOWN(0x10E6)'
                goto L11
                java.lang.String r0 = "motion.StartState"
                // decode failed: Unknown instruction: '0x0015: UNKNOWN(0x20E9)'
                double r0 = new double
                r0 = move-result
                // decode failed: Unknown instruction: '0x0019: UNKNOWN(0x10E6)'
                boolean r0 = r0 instanceof android.graphics.Path.Direction
                int r11 = 0 - r1
                // decode failed: Unknown instruction: '0x001E: UNKNOWN(0x20E9)'
                double r0 = new double
                r2 = move-result
                // decode failed: Unknown instruction: '0x0022: UNKNOWN(0x12E6)'
                java.lang.Class<byte> r0 = byte.class
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.StateCache.setTransitionState(android.os.Bundle):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x01E6), method: android.support.constraint.motion.MotionLayout.StateCache.setVelocity(float):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public void setVelocity(float r1) {
            /*
                r0 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x01E6)'
                goto L1
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.StateCache.setVelocity(float):void");
        }
    }

    /* loaded from: classes5.dex */
    public interface TransitionListener {
        void onTransitionChange(MotionLayout motionLayout, int i, int i2, float f);

        void onTransitionCompleted(MotionLayout motionLayout, int i);

        void onTransitionStarted(MotionLayout motionLayout, int i, int i2);

        void onTransitionTrigger(MotionLayout motionLayout, int i, boolean z, float f);
    }

    /*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
        java.lang.NullPointerException
        */
    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public enum TransitionState {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    private static boolean willJump(float f, float f2, float f3) {
        if (f > 0.0f) {
            float f4 = f / f3;
            return f2 + ((f * f4) - (((f3 * f4) * f4) / 2.0f)) > 1.0f;
        }
        float f5 = (-f) / f3;
        return f2 + ((f * f5) + (((f3 * f5) * f5) / 2.0f)) < 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.support.v4.view.NestedScrollingParent2
    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
    }

    @Override // android.support.v4.view.NestedScrollingParent2
    public void onNestedScrollAccepted(View view, View view2, int i, int i2) {
    }

    public MotionLayout(@NonNull Context context) {
        super(context);
        this.mLastVelocity = 0.0f;
        this.mBeginState = -1;
        this.mCurrentState = -1;
        this.mEndState = -1;
        this.mLastWidthMeasureSpec = 0;
        this.mLastHeightMeasureSpec = 0;
        this.mInteractionEnabled = true;
        this.mFrameArrayList = new HashMap<>();
        this.mAnimationStartTime = 0L;
        this.mTransitionDuration = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mIndirectTransition = false;
        this.mDebugPath = 0;
        this.mTemporalInterpolator = false;
        this.mStopLogic = new StopLogic();
        this.mDecelerateLogic = new DecelerateInterpolator(this);
        this.firstDown = true;
        this.mUndergoingMotion = false;
        this.mKeepAnimating = false;
        this.mOnShowHelpers = null;
        this.mOnHideHelpers = null;
        this.mTransitionListeners = null;
        this.mFrames = 0;
        this.mLastDrawTime = -1L;
        this.mLastFps = 0.0f;
        this.mListenerState = 0;
        this.mListenerPosition = 0.0f;
        this.mIsAnimating = false;
        this.mMeasureDuringTransition = false;
        this.mKeyCache = new KeyCache();
        this.mInLayout = false;
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new Model(this);
        this.mNeedsFireTransitionCompleted = false;
        this.mBoundsCheck = new RectF();
        this.mRegionView = null;
        this.mTransitionCompleted = new ArrayList<>();
        init(null);
    }

    public MotionLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLastVelocity = 0.0f;
        this.mBeginState = -1;
        this.mCurrentState = -1;
        this.mEndState = -1;
        this.mLastWidthMeasureSpec = 0;
        this.mLastHeightMeasureSpec = 0;
        this.mInteractionEnabled = true;
        this.mFrameArrayList = new HashMap<>();
        this.mAnimationStartTime = 0L;
        this.mTransitionDuration = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mIndirectTransition = false;
        this.mDebugPath = 0;
        this.mTemporalInterpolator = false;
        this.mStopLogic = new StopLogic();
        this.mDecelerateLogic = new DecelerateInterpolator(this);
        this.firstDown = true;
        this.mUndergoingMotion = false;
        this.mKeepAnimating = false;
        this.mOnShowHelpers = null;
        this.mOnHideHelpers = null;
        this.mTransitionListeners = null;
        this.mFrames = 0;
        this.mLastDrawTime = -1L;
        this.mLastFps = 0.0f;
        this.mListenerState = 0;
        this.mListenerPosition = 0.0f;
        this.mIsAnimating = false;
        this.mMeasureDuringTransition = false;
        this.mKeyCache = new KeyCache();
        this.mInLayout = false;
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new Model(this);
        this.mNeedsFireTransitionCompleted = false;
        this.mBoundsCheck = new RectF();
        this.mRegionView = null;
        this.mTransitionCompleted = new ArrayList<>();
        init(attributeSet);
    }

    public MotionLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mLastVelocity = 0.0f;
        this.mBeginState = -1;
        this.mCurrentState = -1;
        this.mEndState = -1;
        this.mLastWidthMeasureSpec = 0;
        this.mLastHeightMeasureSpec = 0;
        this.mInteractionEnabled = true;
        this.mFrameArrayList = new HashMap<>();
        this.mAnimationStartTime = 0L;
        this.mTransitionDuration = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mIndirectTransition = false;
        this.mDebugPath = 0;
        this.mTemporalInterpolator = false;
        this.mStopLogic = new StopLogic();
        this.mDecelerateLogic = new DecelerateInterpolator(this);
        this.firstDown = true;
        this.mUndergoingMotion = false;
        this.mKeepAnimating = false;
        this.mOnShowHelpers = null;
        this.mOnHideHelpers = null;
        this.mTransitionListeners = null;
        this.mFrames = 0;
        this.mLastDrawTime = -1L;
        this.mLastFps = 0.0f;
        this.mListenerState = 0;
        this.mListenerPosition = 0.0f;
        this.mIsAnimating = false;
        this.mMeasureDuringTransition = false;
        this.mKeyCache = new KeyCache();
        this.mInLayout = false;
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new Model(this);
        this.mNeedsFireTransitionCompleted = false;
        this.mBoundsCheck = new RectF();
        this.mRegionView = null;
        this.mTransitionCompleted = new ArrayList<>();
        init(attributeSet);
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MotionTracker obtainVelocityTracker() {
        return MyTracker.obtain();
    }

    public void enableTransition(int i, boolean z) {
        MotionScene.Transition transition = getTransition(i);
        if (z) {
            transition.setEnable(true);
            return;
        }
        MotionScene motionScene = this.mScene;
        if (transition == motionScene.mCurrentTransition) {
            Iterator<MotionScene.Transition> it2 = motionScene.getTransitionsWithState(this.mCurrentState).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                MotionScene.Transition next = it2.next();
                if (next.isEnabled()) {
                    this.mScene.mCurrentTransition = next;
                    break;
                }
            }
        }
        transition.setEnable(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setState(TransitionState transitionState) {
        if (transitionState != TransitionState.FINISHED || this.mCurrentState != -1) {
            TransitionState transitionState2 = this.mTransitionState;
            this.mTransitionState = transitionState;
            TransitionState transitionState3 = TransitionState.MOVING;
            if (transitionState2 == transitionState3 && transitionState == transitionState3) {
                fireTransitionChange();
            }
            int i = AnonymousClass2.$SwitchMap$android$support$constraint$motion$MotionLayout$TransitionState[transitionState2.ordinal()];
            if (i == 1 || i == 2) {
                if (transitionState == TransitionState.MOVING) {
                    fireTransitionChange();
                }
                if (transitionState == TransitionState.FINISHED) {
                    fireTransitionCompleted();
                }
            } else if (i == 3 && transitionState == TransitionState.FINISHED) {
                fireTransitionCompleted();
            }
        }
    }

    /*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
        java.lang.NullPointerException
        */
    /* loaded from: classes5.dex */
    private static class MyTracker implements MotionTracker {
        private static MyTracker me;
        VelocityTracker tracker;

        /*  JADX ERROR: Failed to decode insn: 0x0006: UNKNOWN(0x01E8), method: android.support.constraint.motion.MotionLayout.MyTracker.obtain():android.support.constraint.motion.MotionLayout$MyTracker
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0006: UNKNOWN(0x01E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        public static android.support.constraint.motion.MotionLayout.MyTracker obtain() {
            /*
                android.support.constraint.motion.MotionLayout$MyTracker r0 = android.support.constraint.motion.MotionLayout.MyTracker.me
                android.view.VelocityTracker.obtain()
                r1 = move-result
                // decode failed: Unknown instruction: '0x0006: UNKNOWN(0x01E8)'
                r0 = r98
                r17[r0] = r13
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.MyTracker.obtain():android.support.constraint.motion.MotionLayout$MyTracker");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: android.support.constraint.motion.MotionLayout.MyTracker.addMovement(android.view.MotionEvent):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        @Override // android.support.constraint.motion.MotionLayout.MotionTracker
        public void addMovement(android.view.MotionEvent r2) {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
                r0 = r56
                r0 = r8425
                r0 = move-result
                boolean r0 = r0 instanceof android.support.constraint.motion.KeyCycleOscillator.WavePoint
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.MyTracker.addMovement(android.view.MotionEvent):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: android.support.constraint.motion.MotionLayout.MyTracker.clear():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        @Override // android.support.constraint.motion.MotionLayout.MotionTracker
        public void clear() {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
                r0 = r4329
                r0 = move-result
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.MyTracker.clear():void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: android.support.constraint.motion.MotionLayout.MyTracker.computeCurrentVelocity(int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        @Override // android.support.constraint.motion.MotionLayout.MotionTracker
        public void computeCurrentVelocity(int r2) {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
                r0 = r8425
                r0 = move-exception
                boolean r0 = r0 instanceof android.support.constraint.motion.KeyCycleOscillator.WavePoint
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.MyTracker.computeCurrentVelocity(int):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: android.support.constraint.motion.MotionLayout.MyTracker.computeCurrentVelocity(int, float):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        @Override // android.support.constraint.motion.MotionLayout.MotionTracker
        public void computeCurrentVelocity(int r2, float r3) {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
                r0 = r12521
                return
                boolean r3 = r0 instanceof android.support.constraint.motion.KeyCycleOscillator.WavePoint
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.MyTracker.computeCurrentVelocity(int, float):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: android.support.constraint.motion.MotionLayout.MyTracker.getXVelocity():float
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        @Override // android.support.constraint.motion.MotionLayout.MotionTracker
        public float getXVelocity() {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
                r0 = r4329
                return r0
                r0 = move-result
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.MyTracker.getXVelocity():float");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: android.support.constraint.motion.MotionLayout.MyTracker.getXVelocity(int):float
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        @Override // android.support.constraint.motion.MotionLayout.MotionTracker
        public float getXVelocity(int r2) {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
                r0 = r8425
                return r0
                boolean r0 = r0 instanceof com.google.zxing.qrcode.decoder.DataMask.AnonymousClass2
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.MyTracker.getXVelocity(int):float");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: android.support.constraint.motion.MotionLayout.MyTracker.getYVelocity():float
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        @Override // android.support.constraint.motion.MotionLayout.MotionTracker
        public float getYVelocity() {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
                r0 = r4329
                r0 = 0
                r0 = move-result
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.MyTracker.getYVelocity():float");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x20E9), method: android.support.constraint.motion.MotionLayout.MyTracker.getYVelocity(int):float
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x20E9)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        @Override // android.support.constraint.motion.MotionLayout.MotionTracker
        public float getYVelocity(int r1) {
            /*
                r0 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x20E9)'
                r0 = 0
                return r0
                r1 = move-result
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.MyTracker.getYVelocity(int):float");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: android.support.constraint.motion.MotionLayout.MyTracker.recycle():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0006: UNKNOWN(0x10E8), method: android.support.constraint.motion.MotionLayout.MyTracker.recycle():void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0006: UNKNOWN(0x10E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        @Override // android.support.constraint.motion.MotionLayout.MotionTracker
        public void recycle() {
            /*
                r1 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
                r0 = r4329
                r0 = 1179648(0x120000, float:1.653039E-39)
                // decode failed: Unknown instruction: '0x0006: UNKNOWN(0x10E8)'
                r0 = r0
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.MyTracker.recycle():void");
        }

        private MyTracker() {
        }

        static {
            me = new MyTracker();
        }
    }

    public void setTransition(int i, int i2) {
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new StateCache(this);
            }
            this.mStateCache.setStartState(i);
            this.mStateCache.setEndState(i2);
            return;
        }
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            this.mBeginState = i;
            this.mEndState = i2;
            motionScene.setTransition(i, i2);
            this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(i), this.mScene.getConstraintSet(i2));
            rebuildScene();
            this.mTransitionLastPosition = 0.0f;
            transitionToStart();
        }
    }

    public void setTransition(int i) {
        if (this.mScene != null) {
            MotionScene.Transition transition = getTransition(i);
            this.mBeginState = transition.getStartConstraintSetId();
            this.mEndState = transition.getEndConstraintSetId();
            if (!isAttachedToWindow()) {
                if (this.mStateCache == null) {
                    this.mStateCache = new StateCache(this);
                }
                this.mStateCache.setStartState(this.mBeginState);
                this.mStateCache.setEndState(this.mEndState);
                return;
            }
            float f = Float.NaN;
            int i2 = this.mCurrentState;
            float f2 = 0.0f;
            if (i2 == this.mBeginState) {
                f = 0.0f;
            } else if (i2 == this.mEndState) {
                f = 1.0f;
            }
            this.mScene.setTransition(transition);
            this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
            rebuildScene();
            if (!Float.isNaN(f)) {
                f2 = f;
            }
            this.mTransitionLastPosition = f2;
            if (Float.isNaN(f)) {
                Log.v(TAG, Debug.getLocation() + " transitionToStart ");
                transitionToStart();
                return;
            }
            setProgress(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setTransition(MotionScene.Transition transition) {
        this.mScene.setTransition(transition);
        setState(TransitionState.SETUP);
        if (this.mCurrentState == this.mScene.getEndId()) {
            this.mTransitionLastPosition = 1.0f;
            this.mTransitionPosition = 1.0f;
            this.mTransitionGoalPosition = 1.0f;
        } else {
            this.mTransitionLastPosition = 0.0f;
            this.mTransitionPosition = 0.0f;
            this.mTransitionGoalPosition = 0.0f;
        }
        this.mTransitionLastTime = transition.isTransitionFlag(1) ? -1L : getNanoTime();
        int startId = this.mScene.getStartId();
        int endId = this.mScene.getEndId();
        if (startId != this.mBeginState || endId != this.mEndState) {
            this.mBeginState = startId;
            this.mEndState = endId;
            this.mScene.setTransition(this.mBeginState, this.mEndState);
            this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
            this.mModel.setMeasuredId(this.mBeginState, this.mEndState);
            this.mModel.reEvaluateState();
            rebuildScene();
        }
    }

    @Override // android.support.constraint.ConstraintLayout
    public void loadLayoutDescription(int i) {
        if (i != 0) {
            try {
                this.mScene = new MotionScene(getContext(), this, i);
                if (Build.VERSION.SDK_INT < 19 || isAttachedToWindow()) {
                    this.mScene.readFallback(this);
                    this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
                    rebuildScene();
                    this.mScene.setRtl(isRtl());
                }
            } catch (Exception e) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e);
            }
        } else {
            this.mScene = null;
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        if (Build.VERSION.SDK_INT >= 19) {
            return super.isAttachedToWindow();
        }
        return getWindowToken() != null;
    }

    @Override // android.support.constraint.ConstraintLayout
    public void setState(int i, int i2, int i3) {
        setState(TransitionState.SETUP);
        this.mCurrentState = i;
        this.mBeginState = -1;
        this.mEndState = -1;
        ConstraintLayoutStates constraintLayoutStates = this.mConstraintLayoutSpec;
        if (constraintLayoutStates != null) {
            constraintLayoutStates.updateConstraints(i, i2, i3);
            return;
        }
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            motionScene.getConstraintSet(i).applyTo(this);
        }
    }

    public void setInterpolatedProgress(float f) {
        if (this.mScene != null) {
            setState(TransitionState.MOVING);
            Interpolator interpolator = this.mScene.getInterpolator();
            if (interpolator != null) {
                setProgress(interpolator.getInterpolation(f));
                return;
            }
        }
        setProgress(f);
    }

    public void setProgress(float f, float f2) {
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new StateCache(this);
            }
            this.mStateCache.setProgress(f);
            this.mStateCache.setVelocity(f2);
            return;
        }
        setProgress(f);
        setState(TransitionState.MOVING);
        this.mLastVelocity = f2;
        animateTo(1.0f);
    }

    public void setTransitionState(Bundle bundle) {
        if (this.mStateCache == null) {
            this.mStateCache = new StateCache(this);
        }
        this.mStateCache.setTransitionState(bundle);
        if (isAttachedToWindow()) {
            this.mStateCache.apply();
        }
    }

    public Bundle getTransitionState() {
        if (this.mStateCache == null) {
            this.mStateCache = new StateCache(this);
        }
        this.mStateCache.recordState();
        return this.mStateCache.getTransitionState();
    }

    public void setProgress(float f) {
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new StateCache(this);
            }
            this.mStateCache.setProgress(f);
            return;
        }
        if (f <= 0.0f) {
            this.mCurrentState = this.mBeginState;
            if (this.mTransitionLastPosition == 0.0f) {
                setState(TransitionState.FINISHED);
            }
        } else if (f >= 1.0f) {
            this.mCurrentState = this.mEndState;
            if (this.mTransitionLastPosition == 1.0f) {
                setState(TransitionState.FINISHED);
            }
        } else {
            this.mCurrentState = -1;
            setState(TransitionState.MOVING);
        }
        if (this.mScene != null) {
            this.mTransitionInstantly = true;
            this.mTransitionGoalPosition = f;
            this.mTransitionPosition = f;
            this.mTransitionLastTime = -1L;
            this.mAnimationStartTime = -1L;
            this.mInterpolator = null;
            this.mInTransition = true;
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupMotionViews() {
        int childCount = getChildCount();
        this.mModel.build();
        boolean z = true;
        this.mInTransition = true;
        int width = getWidth();
        int height = getHeight();
        int gatPathMotionArc = this.mScene.gatPathMotionArc();
        int i = 0;
        if (gatPathMotionArc != -1) {
            for (int i2 = 0; i2 < childCount; i2++) {
                MotionController motionController = this.mFrameArrayList.get(getChildAt(i2));
                if (motionController != null) {
                    motionController.setPathMotionArc(gatPathMotionArc);
                }
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            MotionController motionController2 = this.mFrameArrayList.get(getChildAt(i3));
            if (motionController2 != null) {
                this.mScene.getKeyFrames(motionController2);
                motionController2.setup(width, height, this.mTransitionDuration, getNanoTime());
            }
        }
        float staggered = this.mScene.getStaggered();
        if (staggered != 0.0f) {
            boolean z2 = ((double) staggered) < 0.0d;
            float abs = Math.abs(staggered);
            float f = -3.4028235E38f;
            float f2 = Float.MAX_VALUE;
            int i4 = 0;
            float f3 = Float.MAX_VALUE;
            float f4 = -3.4028235E38f;
            while (true) {
                if (i4 >= childCount) {
                    z = false;
                    break;
                }
                MotionController motionController3 = this.mFrameArrayList.get(getChildAt(i4));
                if (!Float.isNaN(motionController3.mMotionStagger)) {
                    break;
                }
                float finalX = motionController3.getFinalX();
                float finalY = motionController3.getFinalY();
                float f5 = z2 ? finalY - finalX : finalY + finalX;
                f3 = Math.min(f3, f5);
                f4 = Math.max(f4, f5);
                i4++;
            }
            if (z) {
                for (int i5 = 0; i5 < childCount; i5++) {
                    MotionController motionController4 = this.mFrameArrayList.get(getChildAt(i5));
                    if (!Float.isNaN(motionController4.mMotionStagger)) {
                        f2 = Math.min(f2, motionController4.mMotionStagger);
                        f = Math.max(f, motionController4.mMotionStagger);
                    }
                }
                while (i < childCount) {
                    MotionController motionController5 = this.mFrameArrayList.get(getChildAt(i));
                    if (!Float.isNaN(motionController5.mMotionStagger)) {
                        motionController5.mStaggerScale = 1.0f / (1.0f - abs);
                        if (z2) {
                            motionController5.mStaggerOffset = abs - (((f - motionController5.mMotionStagger) / (f - f2)) * abs);
                        } else {
                            motionController5.mStaggerOffset = abs - (((motionController5.mMotionStagger - f2) * abs) / (f - f2));
                        }
                    }
                    i++;
                }
                return;
            }
            while (i < childCount) {
                MotionController motionController6 = this.mFrameArrayList.get(getChildAt(i));
                float finalX2 = motionController6.getFinalX();
                float finalY2 = motionController6.getFinalY();
                float f6 = z2 ? finalY2 - finalX2 : finalY2 + finalX2;
                motionController6.mStaggerScale = 1.0f / (1.0f - abs);
                motionController6.mStaggerOffset = abs - (((f6 - f3) * abs) / (f4 - f3));
                i++;
            }
        }
    }

    public void touchAnimateTo(int i, float f, float f2) {
        if (this.mScene != null && this.mTransitionLastPosition != f) {
            this.mTemporalInterpolator = true;
            this.mAnimationStartTime = getNanoTime();
            this.mTransitionDuration = this.mScene.getDuration() / 1000.0f;
            this.mTransitionGoalPosition = f;
            this.mInTransition = true;
            if (i == 0 || i == 1 || i == 2) {
                if (i == 1) {
                    f = 0.0f;
                } else if (i == 2) {
                    f = 1.0f;
                }
                this.mStopLogic.config(this.mTransitionLastPosition, f, f2, this.mTransitionDuration, this.mScene.getMaxAcceleration(), this.mScene.getMaxVelocity());
                int i2 = this.mCurrentState;
                this.mTransitionGoalPosition = f;
                this.mCurrentState = i2;
                this.mInterpolator = this.mStopLogic;
            } else if (i != 3) {
                if (i == 4) {
                    this.mDecelerateLogic.config(f2, this.mTransitionLastPosition, this.mScene.getMaxAcceleration());
                    this.mInterpolator = this.mDecelerateLogic;
                } else if (i == 5) {
                    if (willJump(f2, this.mTransitionLastPosition, this.mScene.getMaxAcceleration())) {
                        this.mDecelerateLogic.config(f2, this.mTransitionLastPosition, this.mScene.getMaxAcceleration());
                        this.mInterpolator = this.mDecelerateLogic;
                    } else {
                        this.mStopLogic.config(this.mTransitionLastPosition, f, f2, this.mTransitionDuration, this.mScene.getMaxAcceleration(), this.mScene.getMaxVelocity());
                        this.mLastVelocity = 0.0f;
                        int i3 = this.mCurrentState;
                        this.mTransitionGoalPosition = f;
                        this.mCurrentState = i3;
                        this.mInterpolator = this.mStopLogic;
                    }
                }
            }
            this.mTransitionInstantly = false;
            this.mAnimationStartTime = getNanoTime();
            invalidate();
        }
    }

    void animateTo(float f) {
        if (this.mScene != null) {
            float f2 = this.mTransitionLastPosition;
            float f3 = this.mTransitionPosition;
            if (f2 != f3 && this.mTransitionInstantly) {
                this.mTransitionLastPosition = f3;
            }
            float f4 = this.mTransitionLastPosition;
            if (f4 != f) {
                this.mTemporalInterpolator = false;
                this.mTransitionGoalPosition = f;
                this.mTransitionDuration = this.mScene.getDuration() / 1000.0f;
                setProgress(this.mTransitionGoalPosition);
                this.mInterpolator = this.mScene.getInterpolator();
                this.mTransitionInstantly = false;
                this.mAnimationStartTime = getNanoTime();
                this.mInTransition = true;
                this.mTransitionPosition = f4;
                this.mTransitionLastPosition = f4;
                invalidate();
            }
        }
    }

    private void computeCurrentPositions() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            MotionController motionController = this.mFrameArrayList.get(childAt);
            if (motionController != null) {
                motionController.setStartCurrentState(childAt);
            }
        }
    }

    public void transitionToStart() {
        animateTo(0.0f);
    }

    public void transitionToEnd() {
        animateTo(1.0f);
    }

    public void transitionToState(int i) {
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new StateCache(this);
            }
            this.mStateCache.setEndState(i);
            return;
        }
        transitionToState(i, -1, -1);
    }

    public void transitionToState(int i, int i2, int i3) {
        StateSet stateSet;
        int convertToConstraintSet;
        MotionScene motionScene = this.mScene;
        if (!(motionScene == null || (stateSet = motionScene.mStateSet) == null || (convertToConstraintSet = stateSet.convertToConstraintSet(this.mCurrentState, i, i2, i3)) == -1)) {
            i = convertToConstraintSet;
        }
        int i4 = this.mCurrentState;
        if (i4 != i) {
            if (this.mBeginState == i) {
                animateTo(0.0f);
            } else if (this.mEndState == i) {
                animateTo(1.0f);
            } else {
                this.mEndState = i;
                if (i4 != -1) {
                    setTransition(i4, i);
                    animateTo(1.0f);
                    this.mTransitionLastPosition = 0.0f;
                    transitionToEnd();
                    return;
                }
                this.mTemporalInterpolator = false;
                this.mTransitionGoalPosition = 1.0f;
                this.mTransitionPosition = 0.0f;
                this.mTransitionLastPosition = 0.0f;
                this.mTransitionLastTime = getNanoTime();
                this.mAnimationStartTime = getNanoTime();
                this.mTransitionInstantly = false;
                this.mInterpolator = null;
                this.mTransitionDuration = this.mScene.getDuration() / 1000.0f;
                this.mBeginState = -1;
                this.mScene.setTransition(this.mBeginState, this.mEndState);
                this.mScene.getStartId();
                int childCount = getChildCount();
                this.mFrameArrayList.clear();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = getChildAt(i5);
                    this.mFrameArrayList.put(childAt, new MotionController(childAt));
                }
                this.mInTransition = true;
                this.mModel.initFrom(this.mLayoutWidget, null, this.mScene.getConstraintSet(i));
                rebuildScene();
                this.mModel.build();
                computeCurrentPositions();
                int width = getWidth();
                int height = getHeight();
                for (int i6 = 0; i6 < childCount; i6++) {
                    MotionController motionController = this.mFrameArrayList.get(getChildAt(i6));
                    this.mScene.getKeyFrames(motionController);
                    motionController.setup(width, height, this.mTransitionDuration, getNanoTime());
                }
                float staggered = this.mScene.getStaggered();
                if (staggered != 0.0f) {
                    float f = Float.MAX_VALUE;
                    float f2 = -3.4028235E38f;
                    for (int i7 = 0; i7 < childCount; i7++) {
                        MotionController motionController2 = this.mFrameArrayList.get(getChildAt(i7));
                        float finalY = motionController2.getFinalY() + motionController2.getFinalX();
                        f = Math.min(f, finalY);
                        f2 = Math.max(f2, finalY);
                    }
                    for (int i8 = 0; i8 < childCount; i8++) {
                        MotionController motionController3 = this.mFrameArrayList.get(getChildAt(i8));
                        float finalX = motionController3.getFinalX();
                        float finalY2 = motionController3.getFinalY();
                        motionController3.mStaggerScale = 1.0f / (1.0f - staggered);
                        motionController3.mStaggerOffset = staggered - ((((finalX + finalY2) - f) * staggered) / (f2 - f));
                    }
                }
                this.mTransitionPosition = 0.0f;
                this.mTransitionLastPosition = 0.0f;
                this.mInTransition = true;
                invalidate();
            }
        }
    }

    public float getVelocity() {
        return this.mLastVelocity;
    }

    public void getViewVelocity(View view, float f, float f2, float[] fArr, int i) {
        float f3 = this.mLastVelocity;
        float f4 = this.mTransitionLastPosition;
        if (this.mInterpolator != null) {
            float signum = Math.signum(this.mTransitionGoalPosition - f4);
            float interpolation = this.mInterpolator.getInterpolation(this.mTransitionLastPosition + EPSILON);
            float interpolation2 = this.mInterpolator.getInterpolation(this.mTransitionLastPosition);
            f3 = (signum * ((interpolation - interpolation2) / EPSILON)) / this.mTransitionDuration;
            f4 = interpolation2;
        }
        Interpolator interpolator = this.mInterpolator;
        if (interpolator instanceof MotionInterpolator) {
            f3 = ((MotionInterpolator) interpolator).getVelocity();
        }
        float f5 = f3;
        MotionController motionController = this.mFrameArrayList.get(view);
        if ((i & 1) == 0) {
            motionController.getPostLayoutDvDp(f4, view.getWidth(), view.getHeight(), f, f2, fArr);
        } else {
            motionController.getDpDt(f4, f, f2, fArr);
        }
        if (i < 2) {
            fArr[0] = fArr[0] * f5;
            fArr[1] = fArr[1] * f5;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class Model {
        ConstraintSet mEnd;
        int mEndId;
        ConstraintWidgetContainer mLayoutEnd;
        ConstraintWidgetContainer mLayoutStart;
        ConstraintSet mStart;
        int mStartId;
        final /* synthetic */ MotionLayout this$0;

        Model(MotionLayout motionLayout) {
            this.this$0 = motionLayout;
            this.mLayoutStart = new ConstraintWidgetContainer();
            this.mLayoutEnd = new ConstraintWidgetContainer();
            this.mStart = null;
            this.mEnd = null;
        }

        /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
            java.lang.NullPointerException
            	at java.util.BitSet.and(BitSet.java:916)
            	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:714)
            	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:790)
            	at jadx.core.dex.visitors.regions.IfMakerHelper.restructureIf(IfMakerHelper.java:88)
            	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:706)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeEndlessLoop(RegionMaker.java:406)
            	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:204)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:138)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
            */
        void copy(android.support.constraint.solver.widgets.ConstraintWidgetContainer r5, android.support.constraint.solver.widgets.ConstraintWidgetContainer r6) {
            /*
                r4 = this;
                java.util.ArrayList r0 = r5.getChildren()
                java.util.HashMap r1 = new java.util.HashMap
                r1.<init>()
                r1.put(r5, r6)
                java.util.ArrayList r2 = r6.getChildren()
                r2.clear()
                r6.copy(r5, r1)
                java.util.Iterator r5 = r0.iterator()
            L1a:
                boolean r2 = r5.hasNext()
                if (r2 == 0) goto L5a
                java.lang.Object r2 = r5.next()
                android.support.constraint.solver.widgets.ConstraintWidget r2 = (android.support.constraint.solver.widgets.ConstraintWidget) r2
                boolean r3 = r2 instanceof android.support.constraint.solver.widgets.Barrier
                if (r3 == 0) goto L30
                android.support.constraint.solver.widgets.Barrier r3 = new android.support.constraint.solver.widgets.Barrier
                r3.<init>()
                goto L53
            L30:
                boolean r3 = r2 instanceof android.support.constraint.solver.widgets.Guideline
                if (r3 == 0) goto L3a
                android.support.constraint.solver.widgets.Guideline r3 = new android.support.constraint.solver.widgets.Guideline
                r3.<init>()
                goto L53
            L3a:
                boolean r3 = r2 instanceof android.support.constraint.solver.widgets.Flow
                if (r3 == 0) goto L44
                android.support.constraint.solver.widgets.Flow r3 = new android.support.constraint.solver.widgets.Flow
                r3.<init>()
                goto L53
            L44:
                boolean r3 = r2 instanceof android.support.constraint.solver.widgets.Helper
                if (r3 == 0) goto L4e
                android.support.constraint.solver.widgets.HelperWidget r3 = new android.support.constraint.solver.widgets.HelperWidget
                r3.<init>()
                goto L53
            L4e:
                android.support.constraint.solver.widgets.ConstraintWidget r3 = new android.support.constraint.solver.widgets.ConstraintWidget
                r3.<init>()
            L53:
                r6.add(r3)
                r1.put(r2, r3)
                goto L1a
            L5a:
                java.util.Iterator r5 = r0.iterator()
            L5e:
                boolean r6 = r5.hasNext()
                if (r6 == 0) goto L74
                java.lang.Object r6 = r5.next()
                android.support.constraint.solver.widgets.ConstraintWidget r6 = (android.support.constraint.solver.widgets.ConstraintWidget) r6
                java.lang.Object r0 = r1.get(r6)
                android.support.constraint.solver.widgets.ConstraintWidget r0 = (android.support.constraint.solver.widgets.ConstraintWidget) r0
                r0.copy(r6, r1)
                goto L5e
            L74:
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.Model.copy(android.support.constraint.solver.widgets.ConstraintWidgetContainer, android.support.constraint.solver.widgets.ConstraintWidgetContainer):void");
        }

        /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
            java.lang.NullPointerException
            */
        void initFrom(android.support.constraint.solver.widgets.ConstraintWidgetContainer r5, android.support.constraint.ConstraintSet r6, android.support.constraint.ConstraintSet r7) {
            /*
                r4 = this;
                r4.mStart = r6
                r4.mEnd = r7
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = new android.support.constraint.solver.widgets.ConstraintWidgetContainer
                r5.<init>()
                r4.mLayoutStart = r5
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = new android.support.constraint.solver.widgets.ConstraintWidgetContainer
                r5.<init>()
                r4.mLayoutEnd = r5
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = r4.mLayoutStart
                android.support.constraint.motion.MotionLayout r0 = r4.this$0
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r0 = android.support.constraint.motion.MotionLayout.access$200(r0)
                android.support.constraint.solver.widgets.analyzer.BasicMeasure$Measurer r0 = r0.getMeasurer()
                r5.setMeasurer(r0)
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = r4.mLayoutEnd
                android.support.constraint.motion.MotionLayout r0 = r4.this$0
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r0 = android.support.constraint.motion.MotionLayout.access$300(r0)
                android.support.constraint.solver.widgets.analyzer.BasicMeasure$Measurer r0 = r0.getMeasurer()
                r5.setMeasurer(r0)
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = r4.mLayoutStart
                r5.removeAllChildren()
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = r4.mLayoutEnd
                r5.removeAllChildren()
                android.support.constraint.motion.MotionLayout r5 = r4.this$0
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = android.support.constraint.motion.MotionLayout.access$400(r5)
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r0 = r4.mLayoutStart
                r4.copy(r5, r0)
                android.support.constraint.motion.MotionLayout r5 = r4.this$0
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = android.support.constraint.motion.MotionLayout.access$500(r5)
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r0 = r4.mLayoutEnd
                r4.copy(r5, r0)
                android.support.constraint.motion.MotionLayout r5 = r4.this$0
                float r5 = r5.mTransitionLastPosition
                double r0 = (double) r5
                r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
                int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r5 <= 0) goto L68
                if (r6 == 0) goto L62
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = r4.mLayoutStart
                r4.setupConstraintWidget(r5, r6)
            L62:
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = r4.mLayoutEnd
                r4.setupConstraintWidget(r5, r7)
                goto L74
            L68:
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = r4.mLayoutEnd
                r4.setupConstraintWidget(r5, r7)
                if (r6 == 0) goto L74
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = r4.mLayoutStart
                r4.setupConstraintWidget(r5, r6)
            L74:
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = r4.mLayoutStart
                android.support.constraint.motion.MotionLayout r6 = r4.this$0
                boolean r6 = android.support.constraint.motion.MotionLayout.access$600(r6)
                r5.setRtl(r6)
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = r4.mLayoutStart
                r5.updateHierarchy()
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = r4.mLayoutEnd
                android.support.constraint.motion.MotionLayout r6 = r4.this$0
                boolean r6 = android.support.constraint.motion.MotionLayout.access$700(r6)
                r5.setRtl(r6)
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = r4.mLayoutEnd
                r5.updateHierarchy()
                android.support.constraint.motion.MotionLayout r5 = r4.this$0
                android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
                if (r5 == 0) goto Lc1
                int r6 = r5.width
                r7 = -2
                if (r6 != r7) goto Laf
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r6 = r4.mLayoutStart
                android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour r0 = android.support.constraint.solver.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
                r6.setHorizontalDimensionBehaviour(r0)
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r6 = r4.mLayoutEnd
                android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour r0 = android.support.constraint.solver.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
                r6.setHorizontalDimensionBehaviour(r0)
            Laf:
                int r5 = r5.height
                if (r5 != r7) goto Lc1
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = r4.mLayoutStart
                android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour r6 = android.support.constraint.solver.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
                r5.setVerticalDimensionBehaviour(r6)
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r5 = r4.mLayoutEnd
                android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour r6 = android.support.constraint.solver.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
                r5.setVerticalDimensionBehaviour(r6)
            Lc1:
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.Model.initFrom(android.support.constraint.solver.widgets.ConstraintWidgetContainer, android.support.constraint.ConstraintSet, android.support.constraint.ConstraintSet):void");
        }

        /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
            java.lang.NullPointerException
            */
        private void setupConstraintWidget(android.support.constraint.solver.widgets.ConstraintWidgetContainer r13, android.support.constraint.ConstraintSet r14) {
            /*
                r12 = this;
                android.util.SparseArray r6 = new android.util.SparseArray
                r6.<init>()
                android.support.constraint.Constraints$LayoutParams r7 = new android.support.constraint.Constraints$LayoutParams
                r0 = -2
                r7.<init>(r0, r0)
                r6.clear()
                r8 = 0
                r6.put(r8, r13)
                android.support.constraint.motion.MotionLayout r0 = r12.this$0
                int r0 = r0.getId()
                r6.put(r0, r13)
                java.util.ArrayList r0 = r13.getChildren()
                java.util.Iterator r0 = r0.iterator()
            L23:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L3d
                java.lang.Object r1 = r0.next()
                android.support.constraint.solver.widgets.ConstraintWidget r1 = (android.support.constraint.solver.widgets.ConstraintWidget) r1
                java.lang.Object r2 = r1.getCompanionWidget()
                android.view.View r2 = (android.view.View) r2
                int r2 = r2.getId()
                r6.put(r2, r1)
                goto L23
            L3d:
                java.util.ArrayList r0 = r13.getChildren()
                java.util.Iterator r9 = r0.iterator()
            L45:
                boolean r0 = r9.hasNext()
                if (r0 == 0) goto Lc7
                java.lang.Object r0 = r9.next()
                r10 = r0
                android.support.constraint.solver.widgets.ConstraintWidget r10 = (android.support.constraint.solver.widgets.ConstraintWidget) r10
                java.lang.Object r0 = r10.getCompanionWidget()
                r11 = r0
                android.view.View r11 = (android.view.View) r11
                int r0 = r11.getId()
                r14.applyToLayoutParams(r0, r7)
                int r0 = r11.getId()
                int r0 = r14.getWidth(r0)
                r10.setWidth(r0)
                int r0 = r11.getId()
                int r0 = r14.getHeight(r0)
                r10.setHeight(r0)
                boolean r0 = r11 instanceof android.support.constraint.ConstraintHelper
                if (r0 == 0) goto L8a
                r0 = r11
                android.support.constraint.ConstraintHelper r0 = (android.support.constraint.ConstraintHelper) r0
                r14.applyToHelper(r0, r10, r7, r6)
                boolean r0 = r11 instanceof android.support.constraint.Barrier
                if (r0 == 0) goto L8a
                r0 = r11
                android.support.constraint.Barrier r0 = (android.support.constraint.Barrier) r0
                r0.validateParams()
            L8a:
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 17
                if (r0 < r1) goto L9a
                android.support.constraint.motion.MotionLayout r0 = r12.this$0
                int r0 = r0.getLayoutDirection()
                r7.resolveLayoutDirection(r0)
                goto L9d
            L9a:
                r7.resolveLayoutDirection(r8)
            L9d:
                android.support.constraint.motion.MotionLayout r0 = r12.this$0
                r1 = 0
                r2 = r11
                r3 = r10
                r4 = r7
                r5 = r6
                android.support.constraint.motion.MotionLayout.access$800(r0, r1, r2, r3, r4, r5)
                int r0 = r11.getId()
                int r0 = r14.getVisibilityMode(r0)
                r1 = 1
                if (r0 != r1) goto Lba
                int r0 = r11.getVisibility()
                r10.setVisibility(r0)
                goto L45
            Lba:
                int r0 = r11.getId()
                int r0 = r14.getVisibility(r0)
                r10.setVisibility(r0)
                goto L45
            Lc7:
                java.util.ArrayList r14 = r13.getChildren()
                java.util.Iterator r14 = r14.iterator()
            Lcf:
                boolean r0 = r14.hasNext()
                if (r0 == 0) goto Lf0
                java.lang.Object r0 = r14.next()
                android.support.constraint.solver.widgets.ConstraintWidget r0 = (android.support.constraint.solver.widgets.ConstraintWidget) r0
                boolean r1 = r0 instanceof android.support.constraint.solver.widgets.VirtualLayout
                if (r1 == 0) goto Lcf
                java.lang.Object r1 = r0.getCompanionWidget()
                android.support.constraint.ConstraintHelper r1 = (android.support.constraint.ConstraintHelper) r1
                android.support.constraint.solver.widgets.Helper r0 = (android.support.constraint.solver.widgets.Helper) r0
                r1.updatePreLayout(r13, r0, r6)
                android.support.constraint.solver.widgets.VirtualLayout r0 = (android.support.constraint.solver.widgets.VirtualLayout) r0
                r0.captureWidgets()
                goto Lcf
            Lf0:
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.Model.setupConstraintWidget(android.support.constraint.solver.widgets.ConstraintWidgetContainer, android.support.constraint.ConstraintSet):void");
        }

        ConstraintWidget getWidget(ConstraintWidgetContainer constraintWidgetContainer, View view) {
            if (constraintWidgetContainer.getCompanionWidget() == view) {
                return constraintWidgetContainer;
            }
            ArrayList<ConstraintWidget> children = constraintWidgetContainer.getChildren();
            int size = children.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = children.get(i);
                if (constraintWidget.getCompanionWidget() == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        private void debugLayoutParam(String str, ConstraintLayout.LayoutParams layoutParams) {
            StringBuilder sb = new StringBuilder();
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(layoutParams.startToStart != -1 ? "SS" : "__");
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(sb2);
            sb3.append(layoutParams.startToEnd != -1 ? "|SE" : "|__");
            String sb4 = sb3.toString();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(sb4);
            sb5.append(layoutParams.endToStart != -1 ? "|ES" : "|__");
            String sb6 = sb5.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(sb6);
            sb7.append(layoutParams.endToEnd != -1 ? "|EE" : "|__");
            String sb8 = sb7.toString();
            StringBuilder sb9 = new StringBuilder();
            sb9.append(sb8);
            sb9.append(layoutParams.leftToLeft != -1 ? "|LL" : "|__");
            String sb10 = sb9.toString();
            StringBuilder sb11 = new StringBuilder();
            sb11.append(sb10);
            sb11.append(layoutParams.leftToRight != -1 ? "|LR" : "|__");
            String sb12 = sb11.toString();
            StringBuilder sb13 = new StringBuilder();
            sb13.append(sb12);
            sb13.append(layoutParams.rightToLeft != -1 ? "|RL" : "|__");
            String sb14 = sb13.toString();
            StringBuilder sb15 = new StringBuilder();
            sb15.append(sb14);
            sb15.append(layoutParams.rightToRight != -1 ? "|RR" : "|__");
            String sb16 = sb15.toString();
            StringBuilder sb17 = new StringBuilder();
            sb17.append(sb16);
            sb17.append(layoutParams.topToTop != -1 ? "|TT" : "|__");
            String sb18 = sb17.toString();
            StringBuilder sb19 = new StringBuilder();
            sb19.append(sb18);
            sb19.append(layoutParams.topToBottom != -1 ? "|TB" : "|__");
            String sb20 = sb19.toString();
            StringBuilder sb21 = new StringBuilder();
            sb21.append(sb20);
            sb21.append(layoutParams.bottomToTop != -1 ? "|BT" : "|__");
            String sb22 = sb21.toString();
            StringBuilder sb23 = new StringBuilder();
            sb23.append(sb22);
            if (layoutParams.bottomToBottom != -1) {
                sb23.append("|BB");
                String sb24 = sb23.toString();
                Log.v(MotionLayout.TAG, str + sb24);
            } else {
                sb23.append("|__");
                String sb25 = sb23.toString();
                Log.v(MotionLayout.TAG, str + sb25);
            }
        }

        private void debugWidget(String str, ConstraintWidget constraintWidget) {
            String str2;
            String str3;
            String str4;
            StringBuilder sb = new StringBuilder();
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            String str5 = "B";
            if (constraintWidget.mTop.mTarget != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(ExifInterface.GPS_DIRECTION_TRUE);
                sb2.append(constraintWidget.mTop.mTarget.mType == ConstraintAnchor.Type.TOP ? ExifInterface.GPS_DIRECTION_TRUE : str5);
                str2 = sb2.toString();
            } else {
                str2 = "__";
            }
            sb.append(str2);
            String sb3 = sb.toString();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(sb3);
            if (constraintWidget.mBottom.mTarget != null) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(str5);
                if (constraintWidget.mBottom.mTarget.mType == ConstraintAnchor.Type.TOP) {
                    str5 = ExifInterface.GPS_DIRECTION_TRUE;
                }
                sb5.append(str5);
                str3 = sb5.toString();
            } else {
                str3 = "__";
            }
            sb4.append(str3);
            String sb6 = sb4.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(sb6);
            String str6 = "R";
            if (constraintWidget.mLeft.mTarget != null) {
                StringBuilder sb8 = new StringBuilder();
                sb8.append("L");
                sb8.append(constraintWidget.mLeft.mTarget.mType == ConstraintAnchor.Type.LEFT ? "L" : str6);
                str4 = sb8.toString();
            } else {
                str4 = "__";
            }
            sb7.append(str4);
            String sb9 = sb7.toString();
            StringBuilder sb10 = new StringBuilder();
            sb10.append(sb9);
            if (constraintWidget.mRight.mTarget != null) {
                StringBuilder sb11 = new StringBuilder();
                sb11.append(str6);
                if (constraintWidget.mRight.mTarget.mType == ConstraintAnchor.Type.LEFT) {
                    str6 = "L";
                }
                sb11.append(str6);
                sb10.append(sb11.toString());
                String sb12 = sb10.toString();
                Log.v(MotionLayout.TAG, str + sb12 + " ---  " + constraintWidget);
            } else {
                sb10.append("__");
                String sb13 = sb10.toString();
                Log.v(MotionLayout.TAG, str + sb13 + " ---  " + constraintWidget);
            }
        }

        private void debugLayout(String str, ConstraintWidgetContainer constraintWidgetContainer) {
            String str2 = str + ConstantUtils.PLACEHOLDER_STR_ONE + Debug.getName((View) constraintWidgetContainer.getCompanionWidget());
            Log.v(MotionLayout.TAG, str2 + "  ========= " + constraintWidgetContainer);
            int size = constraintWidgetContainer.getChildren().size();
            for (int i = 0; i < size; i++) {
                String str3 = str2 + "[" + i + "] ";
                ConstraintWidget constraintWidget = constraintWidgetContainer.getChildren().get(i);
                StringBuilder sb = new StringBuilder();
                sb.append("");
                String str4 = "_";
                sb.append(constraintWidget.mTop.mTarget != null ? ExifInterface.GPS_DIRECTION_TRUE : str4);
                String sb2 = sb.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(sb2);
                sb3.append(constraintWidget.mBottom.mTarget != null ? "B" : str4);
                String sb4 = sb3.toString();
                StringBuilder sb5 = new StringBuilder();
                sb5.append(sb4);
                sb5.append(constraintWidget.mLeft.mTarget != null ? "L" : str4);
                String sb6 = sb5.toString();
                StringBuilder sb7 = new StringBuilder();
                sb7.append(sb6);
                if (constraintWidget.mRight.mTarget != null) {
                    str4 = "R";
                }
                sb7.append(str4);
                String sb8 = sb7.toString();
                View view = (View) constraintWidget.getCompanionWidget();
                String name = Debug.getName(view);
                if (view instanceof TextView) {
                    name = name + "(" + ((Object) ((TextView) view).getText()) + ")";
                }
                Log.v(MotionLayout.TAG, str3 + ConstantUtils.PLACEHOLDER_STR_TWO + name + ConstantUtils.PLACEHOLDER_STR_ONE + constraintWidget + ConstantUtils.PLACEHOLDER_STR_ONE + sb8);
            }
            Log.v(MotionLayout.TAG, str2 + " done. ");
        }

        public void reEvaluateState() {
            measure(this.this$0.mLastWidthMeasureSpec, this.this$0.mLastHeightMeasureSpec);
            this.this$0.setupMotionViews();
        }

        public void measure(int i, int i2) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            MotionLayout motionLayout = this.this$0;
            motionLayout.mWidthMeasureMode = mode;
            motionLayout.mHeightMeasureMode = mode2;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            MotionLayout motionLayout2 = this.this$0;
            if (motionLayout2.mCurrentState == motionLayout2.getStartState()) {
                this.this$0.resolveSystem(this.mLayoutEnd, optimizationLevel, i, i2);
                if (this.mStart != null) {
                    this.this$0.resolveSystem(this.mLayoutStart, optimizationLevel, i, i2);
                }
            } else {
                if (this.mStart != null) {
                    this.this$0.resolveSystem(this.mLayoutStart, optimizationLevel, i, i2);
                }
                this.this$0.resolveSystem(this.mLayoutEnd, optimizationLevel, i, i2);
            }
            if (((this.this$0.getParent() instanceof MotionLayout) && mode == 1073741824 && mode2 == 1073741824) ? false : true) {
                MotionLayout motionLayout3 = this.this$0;
                motionLayout3.mWidthMeasureMode = mode;
                motionLayout3.mHeightMeasureMode = mode2;
                if (motionLayout3.mCurrentState == motionLayout3.getStartState()) {
                    this.this$0.resolveSystem(this.mLayoutEnd, optimizationLevel, i, i2);
                    if (this.mStart != null) {
                        this.this$0.resolveSystem(this.mLayoutStart, optimizationLevel, i, i2);
                    }
                } else {
                    if (this.mStart != null) {
                        this.this$0.resolveSystem(this.mLayoutStart, optimizationLevel, i, i2);
                    }
                    this.this$0.resolveSystem(this.mLayoutEnd, optimizationLevel, i, i2);
                }
                this.this$0.mStartWrapWidth = this.mLayoutStart.getWidth();
                this.this$0.mStartWrapHeight = this.mLayoutStart.getHeight();
                this.this$0.mEndWrapWidth = this.mLayoutEnd.getWidth();
                this.this$0.mEndWrapHeight = this.mLayoutEnd.getHeight();
                MotionLayout motionLayout4 = this.this$0;
                motionLayout4.mMeasureDuringTransition = (motionLayout4.mStartWrapWidth == motionLayout4.mEndWrapWidth && motionLayout4.mStartWrapHeight == motionLayout4.mEndWrapHeight) ? false : true;
            }
            MotionLayout motionLayout5 = this.this$0;
            int i3 = motionLayout5.mStartWrapWidth;
            int i4 = motionLayout5.mStartWrapHeight;
            int i5 = motionLayout5.mWidthMeasureMode;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                MotionLayout motionLayout6 = this.this$0;
                int i6 = motionLayout6.mStartWrapWidth;
                i3 = (int) (i6 + (motionLayout6.mPostInterpolationPosition * (motionLayout6.mEndWrapWidth - i6)));
            }
            int i7 = i3;
            int i8 = this.this$0.mHeightMeasureMode;
            if (i8 == Integer.MIN_VALUE || i8 == 0) {
                MotionLayout motionLayout7 = this.this$0;
                int i9 = motionLayout7.mStartWrapHeight;
                i4 = (int) (i9 + (motionLayout7.mPostInterpolationPosition * (motionLayout7.mEndWrapHeight - i9)));
            }
            int i10 = i4;
            boolean z = this.mLayoutStart.isWidthMeasuredTooSmall() || this.mLayoutEnd.isWidthMeasuredTooSmall();
            if (this.mLayoutStart.isHeightMeasuredTooSmall() || this.mLayoutEnd.isHeightMeasuredTooSmall()) {
                this.this$0.resolveMeasuredDimension(i, i2, i7, i10, z, true);
            }
        }

        /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
            java.lang.NullPointerException
            	at java.util.BitSet.or(BitSet.java:940)
            	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:711)
            	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:790)
            	at jadx.core.dex.visitors.regions.IfMakerHelper.restructureIf(IfMakerHelper.java:88)
            	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:706)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeEndlessLoop(RegionMaker.java:406)
            	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:204)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:138)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
            */
        public void build() {
            /*
                r10 = this;
                android.support.constraint.motion.MotionLayout r0 = r10.this$0
                int r0 = r0.getChildCount()
                android.support.constraint.motion.MotionLayout r1 = r10.this$0
                java.util.HashMap<android.view.View, android.support.constraint.motion.MotionController> r1 = r1.mFrameArrayList
                r1.clear()
                r1 = 0
                r2 = 0
            Lf:
                if (r2 >= r0) goto L26
                android.support.constraint.motion.MotionLayout r3 = r10.this$0
                android.view.View r3 = r3.getChildAt(r2)
                android.support.constraint.motion.MotionController r4 = new android.support.constraint.motion.MotionController
                r4.<init>(r3)
                android.support.constraint.motion.MotionLayout r5 = r10.this$0
                java.util.HashMap<android.view.View, android.support.constraint.motion.MotionController> r5 = r5.mFrameArrayList
                r5.put(r3, r4)
                int r2 = r2 + 1
                goto Lf
            L26:
                if (r1 >= r0) goto Ld8
                android.support.constraint.motion.MotionLayout r2 = r10.this$0
                android.view.View r2 = r2.getChildAt(r1)
                android.support.constraint.motion.MotionLayout r3 = r10.this$0
                java.util.HashMap<android.view.View, android.support.constraint.motion.MotionController> r3 = r3.mFrameArrayList
                java.lang.Object r3 = r3.get(r2)
                android.support.constraint.motion.MotionController r3 = (android.support.constraint.motion.MotionController) r3
                if (r3 != 0) goto L3c
                goto Ld4
            L3c:
                android.support.constraint.ConstraintSet r4 = r10.mStart
                java.lang.String r5 = ")"
                java.lang.String r6 = " ("
                java.lang.String r7 = "no widget for  "
                java.lang.String r8 = "MotionLayout"
                if (r4 == 0) goto L8e
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r4 = r10.mLayoutStart
                android.support.constraint.solver.widgets.ConstraintWidget r4 = r10.getWidget(r4, r2)
                if (r4 == 0) goto L5a
                android.support.constraint.ConstraintSet r9 = r10.mStart
                r3.setStartState(r4, r9)
                goto L8e
            L5a:
                android.support.constraint.motion.MotionLayout r4 = r10.this$0
                int r4 = r4.mDebugPath
                if (r4 == 0) goto L8e
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r9 = android.support.constraint.motion.Debug.getLocation()
                r4.append(r9)
                r4.append(r7)
                java.lang.String r9 = android.support.constraint.motion.Debug.getName(r2)
                r4.append(r9)
                r4.append(r6)
                java.lang.Class r9 = r2.getClass()
                java.lang.String r9 = r9.getName()
                r4.append(r9)
                r4.append(r5)
                java.lang.String r4 = r4.toString()
                android.util.Log.e(r8, r4)
            L8e:
                android.support.constraint.ConstraintSet r4 = r10.mEnd
                if (r4 == 0) goto Ld4
                android.support.constraint.solver.widgets.ConstraintWidgetContainer r4 = r10.mLayoutEnd
                android.support.constraint.solver.widgets.ConstraintWidget r4 = r10.getWidget(r4, r2)
                if (r4 == 0) goto La0
                android.support.constraint.ConstraintSet r2 = r10.mEnd
                r3.setEndState(r4, r2)
                goto Ld4
            La0:
                android.support.constraint.motion.MotionLayout r3 = r10.this$0
                int r3 = r3.mDebugPath
                if (r3 == 0) goto Ld4
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = android.support.constraint.motion.Debug.getLocation()
                r3.append(r4)
                r3.append(r7)
                java.lang.String r4 = android.support.constraint.motion.Debug.getName(r2)
                r3.append(r4)
                r3.append(r6)
                java.lang.Class r2 = r2.getClass()
                java.lang.String r2 = r2.getName()
                r3.append(r2)
                r3.append(r5)
                java.lang.String r2 = r3.toString()
                android.util.Log.e(r8, r2)
            Ld4:
                int r1 = r1 + 1
                goto L26
            Ld8:
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.Model.build():void");
        }

        public void setMeasuredId(int i, int i2) {
            this.mStartId = i;
            this.mEndId = i2;
        }

        public boolean isNotConfiguredWith(int i, int i2) {
            return (i == this.mStartId && i2 == this.mEndId) ? false : true;
        }
    }

    @Override // android.support.constraint.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        MotionScene motionScene;
        MotionScene.Transition transition;
        if (this.mMeasureDuringTransition || this.mCurrentState != -1 || (motionScene = this.mScene) == null || (transition = motionScene.mCurrentTransition) == null || transition.getLayoutDuringTransition() != 0) {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return Debug.getName(context, this.mBeginState) + "->" + Debug.getName(context, this.mEndState) + " (pos:" + this.mTransitionLastPosition + " Dpos/Dt:" + this.mLastVelocity;
    }

    @Override // android.support.constraint.ConstraintLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.mScene == null) {
            super.onMeasure(i, i2);
            return;
        }
        boolean z = false;
        boolean z2 = (this.mLastWidthMeasureSpec == i && this.mLastHeightMeasureSpec == i2) ? false : true;
        if (this.mNeedsFireTransitionCompleted) {
            this.mNeedsFireTransitionCompleted = false;
            onNewStateAttachHandlers();
            processTransitionCompleted();
            z2 = true;
        }
        if (this.mDirtyHierarchy) {
            z2 = true;
        }
        this.mLastWidthMeasureSpec = i;
        this.mLastHeightMeasureSpec = i2;
        int startId = this.mScene.getStartId();
        int endId = this.mScene.getEndId();
        if ((z2 || this.mModel.isNotConfiguredWith(startId, endId)) && this.mBeginState != -1) {
            super.onMeasure(i, i2);
            this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(startId), this.mScene.getConstraintSet(endId));
            this.mModel.reEvaluateState();
            this.mModel.setMeasuredId(startId, endId);
        } else {
            z = true;
        }
        if (this.mMeasureDuringTransition || z) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int width = this.mLayoutWidget.getWidth() + getPaddingLeft() + getPaddingRight();
            int height = this.mLayoutWidget.getHeight() + paddingTop;
            int i3 = this.mWidthMeasureMode;
            if (i3 == Integer.MIN_VALUE || i3 == 0) {
                int i4 = this.mStartWrapWidth;
                width = (int) (i4 + (this.mPostInterpolationPosition * (this.mEndWrapWidth - i4)));
                requestLayout();
            }
            int i5 = this.mHeightMeasureMode;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                int i6 = this.mStartWrapHeight;
                height = (int) (i6 + (this.mPostInterpolationPosition * (this.mEndWrapHeight - i6)));
                requestLayout();
            }
            setMeasuredDimension(width, height);
        }
        evaluateLayout();
    }

    @Override // android.support.v4.view.NestedScrollingParent2
    public boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        MotionScene.Transition transition;
        MotionScene motionScene = this.mScene;
        return (motionScene == null || (transition = motionScene.mCurrentTransition) == null || transition.getTouchResponse() == null || (this.mScene.mCurrentTransition.getTouchResponse().getFlags() & 2) != 0) ? false : true;
    }

    @Override // android.support.v4.view.NestedScrollingParent2
    public void onStopNestedScroll(View view, int i) {
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            float f = this.mScrollTargetDX;
            float f2 = this.mScrollTargetDT;
            motionScene.processScrollUp(f / f2, this.mScrollTargetDY / f2);
        }
    }

    @Override // android.support.v4.view.NestedScrollingParent2
    public void onNestedPreScroll(final View view, int i, int i2, int[] iArr, int i3) {
        MotionScene.Transition transition;
        TouchResponse touchResponse;
        int touchRegionId;
        MotionScene motionScene = this.mScene;
        if (motionScene != null && (transition = motionScene.mCurrentTransition) != null && transition.isEnabled()) {
            MotionScene.Transition transition2 = this.mScene.mCurrentTransition;
            if (transition2 == null || !transition2.isEnabled() || (touchResponse = transition2.getTouchResponse()) == null || (touchRegionId = touchResponse.getTouchRegionId()) == -1 || view.getId() == touchRegionId) {
                MotionScene motionScene2 = this.mScene;
                if (motionScene2 != null && motionScene2.getMoveWhenScrollAtTop()) {
                    float f = this.mTransitionPosition;
                    if ((f == 1.0f || f == 0.0f) && view.canScrollVertically(-1)) {
                        return;
                    }
                }
                if (!(transition2.getTouchResponse() == null || (this.mScene.mCurrentTransition.getTouchResponse().getFlags() & 1) == 0)) {
                    float progressDirection = this.mScene.getProgressDirection(i, i2);
                    if ((this.mTransitionLastPosition <= 0.0f && progressDirection < 0.0f) || (this.mTransitionLastPosition >= 1.0f && progressDirection > 0.0f)) {
                        if (Build.VERSION.SDK_INT >= 21) {
                            view.setNestedScrollingEnabled(false);
                            view.post(new Runnable
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0090: INVOKE  
                                  (r10v0 'view' android.view.View)
                                  (wrap: java.lang.Runnable : 0x008d: CONSTRUCTOR  (r11v2 java.lang.Runnable A[REMOVE]) = 
                                  (r9v0 'this' android.support.constraint.motion.MotionLayout A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
                                  (r10v0 'view' android.view.View A[DONT_INLINE])
                                 call: android.support.constraint.motion.MotionLayout.1.<init>(android.support.constraint.motion.MotionLayout, android.view.View):void type: CONSTRUCTOR)
                                 type: VIRTUAL call: android.view.View.post(java.lang.Runnable):boolean in method: android.support.constraint.motion.MotionLayout.onNestedPreScroll(android.view.View, int, int, int[], int):void, file: classes5.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:280)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:243)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:90)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:79)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:122)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:79)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:122)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:79)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:122)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:79)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:122)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:79)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:122)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1017)
                                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:828)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:392)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	... 51 more
                                */
                            /*
                                this = this;
                                android.support.constraint.motion.MotionScene r14 = r9.mScene
                                if (r14 == 0) goto Lcd
                                android.support.constraint.motion.MotionScene$Transition r14 = r14.mCurrentTransition
                                if (r14 != 0) goto La
                                goto Lcd
                            La:
                                boolean r14 = r14.isEnabled()
                                if (r14 != 0) goto L11
                                return
                            L11:
                                android.support.constraint.motion.MotionScene r14 = r9.mScene
                                android.support.constraint.motion.MotionScene$Transition r14 = r14.mCurrentTransition
                                r0 = -1
                                if (r14 == 0) goto L31
                                boolean r1 = r14.isEnabled()
                                if (r1 == 0) goto L31
                                android.support.constraint.motion.TouchResponse r1 = r14.getTouchResponse()
                                if (r1 == 0) goto L31
                                int r1 = r1.getTouchRegionId()
                                if (r1 == r0) goto L31
                                int r2 = r10.getId()
                                if (r2 == r1) goto L31
                                return
                            L31:
                                android.support.constraint.motion.MotionScene r1 = r9.mScene
                                r2 = 1065353216(0x3f800000, float:1.0)
                                r3 = 0
                                if (r1 == 0) goto L4f
                                boolean r1 = r1.getMoveWhenScrollAtTop()
                                if (r1 == 0) goto L4f
                                float r1 = r9.mTransitionPosition
                                int r4 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                                if (r4 == 0) goto L48
                                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                                if (r1 != 0) goto L4f
                            L48:
                                boolean r0 = r10.canScrollVertically(r0)
                                if (r0 == 0) goto L4f
                                return
                            L4f:
                                android.support.constraint.motion.TouchResponse r14 = r14.getTouchResponse()
                                r0 = 0
                                r1 = 1
                                if (r14 == 0) goto L94
                                android.support.constraint.motion.MotionScene r14 = r9.mScene
                                android.support.constraint.motion.MotionScene$Transition r14 = r14.mCurrentTransition
                                android.support.constraint.motion.TouchResponse r14 = r14.getTouchResponse()
                                int r14 = r14.getFlags()
                                r14 = r14 & r1
                                if (r14 == 0) goto L94
                                android.support.constraint.motion.MotionScene r14 = r9.mScene
                                float r4 = (float) r11
                                float r5 = (float) r12
                                float r14 = r14.getProgressDirection(r4, r5)
                                float r4 = r9.mTransitionLastPosition
                                int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
                                if (r4 > 0) goto L78
                                int r4 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
                                if (r4 < 0) goto L82
                            L78:
                                float r4 = r9.mTransitionLastPosition
                                int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                                if (r2 < 0) goto L94
                                int r14 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
                                if (r14 <= 0) goto L94
                            L82:
                                int r11 = android.os.Build.VERSION.SDK_INT
                                r12 = 21
                                if (r11 < r12) goto L93
                                r10.setNestedScrollingEnabled(r0)
                                android.support.constraint.motion.MotionLayout$1 r11 = new android.support.constraint.motion.MotionLayout$1
                                r11.<init>(r9, r10)
                                r10.post(r11)
                            L93:
                                return
                            L94:
                                float r10 = r9.mTransitionPosition
                                long r2 = r9.getNanoTime()
                                float r14 = (float) r11
                                r9.mScrollTargetDX = r14
                                float r4 = (float) r12
                                r9.mScrollTargetDY = r4
                                long r5 = r9.mScrollTargetTime
                                long r5 = r2 - r5
                                double r5 = (double) r5
                                r7 = 4472406533629990549(0x3e112e0be826d695, double:1.0E-9)
                                double r5 = r5 * r7
                                float r5 = (float) r5
                                r9.mScrollTargetDT = r5
                                r9.mScrollTargetTime = r2
                                android.support.constraint.motion.MotionScene r2 = r9.mScene
                                r2.processScrollMove(r14, r4)
                                float r14 = r9.mTransitionPosition
                                int r10 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
                                if (r10 == 0) goto Lc0
                                r13[r0] = r11
                                r13[r1] = r12
                            Lc0:
                                r9.evaluate(r0)
                                r10 = r13[r0]
                                if (r10 != 0) goto Lcb
                                r10 = r13[r1]
                                if (r10 == 0) goto Lcd
                            Lcb:
                                r9.mUndergoingMotion = r1
                            Lcd:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.onNestedPreScroll(android.view.View, int, int, int[], int):void");
                        }

                        /* loaded from: classes5.dex */
                        private class DevModeDraw {
                            private static final int DEBUG_PATH_TICKS_PER_MS = 16;
                            final int DIAMOND_SIZE;
                            final int GRAPH_COLOR;
                            final int KEYFRAME_COLOR;
                            final int RED_COLOR;
                            final int SHADOW_COLOR;
                            Rect mBounds;
                            DashPathEffect mDashPathEffect;
                            Paint mFillPaint;
                            int mKeyFrameCount;
                            float[] mKeyFramePoints;
                            Paint mPaint;
                            Paint mPaintGraph;
                            Paint mPaintKeyframes;
                            Path mPath;
                            int[] mPathMode;
                            float[] mPoints;
                            boolean mPresentationMode;
                            private float[] mRectangle;
                            int mShadowTranslate;
                            Paint mTextPaint;
                            final /* synthetic */ MotionLayout this$0;

                            public DevModeDraw(MotionLayout motionLayout) {
                                this.this$0 = motionLayout;
                                this.RED_COLOR = -21965;
                                this.KEYFRAME_COLOR = -2067046;
                                this.GRAPH_COLOR = -13391360;
                                this.SHADOW_COLOR = 1996488704;
                                this.DIAMOND_SIZE = 10;
                                this.mBounds = new Rect();
                                this.mPresentationMode = false;
                                this.mShadowTranslate = 1;
                                this.mPaint = new Paint();
                                this.mPaint.setAntiAlias(true);
                                this.mPaint.setColor(-21965);
                                this.mPaint.setStrokeWidth(2.0f);
                                this.mPaint.setStyle(Paint.Style.STROKE);
                                this.mPaintKeyframes = new Paint();
                                this.mPaintKeyframes.setAntiAlias(true);
                                this.mPaintKeyframes.setColor(-2067046);
                                this.mPaintKeyframes.setStrokeWidth(2.0f);
                                this.mPaintKeyframes.setStyle(Paint.Style.STROKE);
                                this.mPaintGraph = new Paint();
                                this.mPaintGraph.setAntiAlias(true);
                                this.mPaintGraph.setColor(-13391360);
                                this.mPaintGraph.setStrokeWidth(2.0f);
                                this.mPaintGraph.setStyle(Paint.Style.STROKE);
                                this.mTextPaint = new Paint();
                                this.mTextPaint.setAntiAlias(true);
                                this.mTextPaint.setColor(-13391360);
                                this.mTextPaint.setTextSize(motionLayout.getContext().getResources().getDisplayMetrics().density * 12.0f);
                                this.mRectangle = new float[8];
                                this.mFillPaint = new Paint();
                                this.mFillPaint.setAntiAlias(true);
                                this.mDashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
                                this.mPaintGraph.setPathEffect(this.mDashPathEffect);
                                this.mKeyFramePoints = new float[100];
                                this.mPathMode = new int[50];
                                if (this.mPresentationMode) {
                                    this.mPaint.setStrokeWidth(8.0f);
                                    this.mFillPaint.setStrokeWidth(8.0f);
                                    this.mPaintKeyframes.setStrokeWidth(8.0f);
                                    this.mShadowTranslate = 4;
                                }
                            }

                            /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
                                java.lang.NullPointerException
                                	at java.util.BitSet.or(BitSet.java:940)
                                	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:711)
                                	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:790)
                                	at jadx.core.dex.visitors.regions.IfMakerHelper.restructureIf(IfMakerHelper.java:88)
                                	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:706)
                                	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
                                	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
                                	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
                                */
                            public void draw(android.graphics.Canvas r6, java.util.HashMap<android.view.View, android.support.constraint.motion.MotionController> r7, int r8, int r9) {
                                /*
                                    Method dump skipped, instructions count: 267
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.DevModeDraw.draw(android.graphics.Canvas, java.util.HashMap, int, int):void");
                            }

                            public void drawAll(Canvas canvas, int i, int i2, MotionController motionController) {
                                if (i == 4) {
                                    drawPathAsConfigured(canvas);
                                }
                                if (i == 2) {
                                    drawPathRelative(canvas);
                                }
                                if (i == 3) {
                                    drawPathCartesian(canvas);
                                    drawBasicPath(canvas);
                                    drawTicks(canvas, i, i2, motionController);
                                } else {
                                    drawBasicPath(canvas);
                                    drawTicks(canvas, i, i2, motionController);
                                }
                            }

                            private void drawBasicPath(Canvas canvas) {
                                canvas.drawLines(this.mPoints, this.mPaint);
                            }

                            /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
                                java.lang.NullPointerException
                                */
                            private void drawTicks(android.graphics.Canvas r20, int r21, int r22, android.support.constraint.motion.MotionController r23) {
                                /*
                                    Method dump skipped, instructions count: 252
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.DevModeDraw.drawTicks(android.graphics.Canvas, int, int, android.support.constraint.motion.MotionController):void");
                            }

                            private void drawTranslation(Canvas canvas, float f, float f2, float f3, float f4) {
                                canvas.drawRect(f, f2, f3, f4, this.mPaintGraph);
                                canvas.drawLine(f, f2, f3, f4, this.mPaintGraph);
                            }

                            private void drawPathRelative(Canvas canvas) {
                                float[] fArr = this.mPoints;
                                canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.mPaintGraph);
                            }

                            /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
                                java.lang.NullPointerException
                                */
                            private void drawPathAsConfigured(android.graphics.Canvas r7) {
                                /*
                                    r6 = this;
                                    r0 = 0
                                    r1 = 0
                                    r2 = 0
                                L3:
                                    int r3 = r6.mKeyFrameCount
                                    if (r0 >= r3) goto L1a
                                    int[] r3 = r6.mPathMode
                                    r3 = r3[r0]
                                    r4 = 1
                                    if (r3 != r4) goto Lf
                                    r1 = 1
                                Lf:
                                    int[] r3 = r6.mPathMode
                                    r3 = r3[r0]
                                    r5 = 2
                                    if (r3 != r5) goto L17
                                    r2 = 1
                                L17:
                                    int r0 = r0 + 1
                                    goto L3
                                L1a:
                                    if (r1 == 0) goto L1f
                                    r6.drawPathRelative(r7)
                                L1f:
                                    if (r2 == 0) goto L24
                                    r6.drawPathCartesian(r7)
                                L24:
                                */
                                throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.MotionLayout.DevModeDraw.drawPathAsConfigured(android.graphics.Canvas):void");
                            }

                            private void drawPathRelativeTicks(Canvas canvas, float f, float f2) {
                                float[] fArr = this.mPoints;
                                float f3 = fArr[0];
                                float f4 = fArr[1];
                                float f5 = fArr[fArr.length - 2];
                                float f6 = fArr[fArr.length - 1];
                                float hypot = (float) Math.hypot(f3 - f5, f4 - f6);
                                float f7 = f5 - f3;
                                float f8 = f6 - f4;
                                float f9 = (((f - f3) * f7) + ((f2 - f4) * f8)) / (hypot * hypot);
                                float f10 = f3 + (f7 * f9);
                                float f11 = f4 + (f9 * f8);
                                Path path = new Path();
                                path.moveTo(f, f2);
                                path.lineTo(f10, f11);
                                float hypot2 = (float) Math.hypot(f10 - f, f11 - f2);
                                String str = "" + (((int) ((hypot2 * 100.0f) / hypot)) / 100.0f);
                                getTextBounds(str, this.mTextPaint);
                                canvas.drawTextOnPath(str, path, (hypot2 / 2.0f) - (this.mBounds.width() / 2), -20.0f, this.mTextPaint);
                                canvas.drawLine(f, f2, f10, f11, this.mPaintGraph);
                            }

                            void getTextBounds(String str, Paint paint) {
                                paint.getTextBounds(str, 0, str.length(), this.mBounds);
                            }

                            private void drawPathCartesian(Canvas canvas) {
                                float[] fArr = this.mPoints;
                                float f = fArr[0];
                                float f2 = fArr[1];
                                float f3 = fArr[fArr.length - 2];
                                float f4 = fArr[fArr.length - 1];
                                canvas.drawLine(Math.min(f, f3), Math.max(f2, f4), Math.max(f, f3), Math.max(f2, f4), this.mPaintGraph);
                                canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), this.mPaintGraph);
                            }

                            private void drawPathCartesianTicks(Canvas canvas, float f, float f2) {
                                float[] fArr = this.mPoints;
                                float f3 = fArr[0];
                                float f4 = fArr[1];
                                float f5 = fArr[fArr.length - 2];
                                float f6 = fArr[fArr.length - 1];
                                float min = Math.min(f3, f5);
                                float max = Math.max(f4, f6);
                                float min2 = f - Math.min(f3, f5);
                                float max2 = Math.max(f4, f6) - f2;
                                String str = "" + (((int) (((min2 * 100.0f) / Math.abs(f5 - f3)) + 0.5d)) / 100.0f);
                                getTextBounds(str, this.mTextPaint);
                                canvas.drawText(str, ((min2 / 2.0f) - (this.mBounds.width() / 2)) + min, f2 - 20.0f, this.mTextPaint);
                                canvas.drawLine(f, f2, Math.min(f3, f5), f2, this.mPaintGraph);
                                String str2 = "" + (((int) (((max2 * 100.0f) / Math.abs(f6 - f4)) + 0.5d)) / 100.0f);
                                getTextBounds(str2, this.mTextPaint);
                                canvas.drawText(str2, f + 5.0f, max - ((max2 / 2.0f) - (this.mBounds.height() / 2)), this.mTextPaint);
                                canvas.drawLine(f, f2, f, Math.max(f4, f6), this.mPaintGraph);
                            }

                            private void drawPathScreenTicks(Canvas canvas, float f, float f2, int i, int i2) {
                                String str = "" + (((int) ((((f - (i / 2)) * 100.0f) / (this.this$0.getWidth() - i)) + 0.5d)) / 100.0f);
                                getTextBounds(str, this.mTextPaint);
                                canvas.drawText(str, ((f / 2.0f) - (this.mBounds.width() / 2)) + 0.0f, f2 - 20.0f, this.mTextPaint);
                                canvas.drawLine(f, f2, Math.min(0.0f, 1.0f), f2, this.mPaintGraph);
                                String str2 = "" + (((int) ((((f2 - (i2 / 2)) * 100.0f) / (this.this$0.getHeight() - i2)) + 0.5d)) / 100.0f);
                                getTextBounds(str2, this.mTextPaint);
                                canvas.drawText(str2, f + 5.0f, 0.0f - ((f2 / 2.0f) - (this.mBounds.height() / 2)), this.mTextPaint);
                                canvas.drawLine(f, f2, f, Math.max(0.0f, 1.0f), this.mPaintGraph);
                            }

                            private void drawRectangle(Canvas canvas, MotionController motionController) {
                                this.mPath.reset();
                                for (int i = 0; i <= 50; i++) {
                                    motionController.buildRect(i / 50, this.mRectangle, 0);
                                    Path path = this.mPath;
                                    float[] fArr = this.mRectangle;
                                    path.moveTo(fArr[0], fArr[1]);
                                    Path path2 = this.mPath;
                                    float[] fArr2 = this.mRectangle;
                                    path2.lineTo(fArr2[2], fArr2[3]);
                                    Path path3 = this.mPath;
                                    float[] fArr3 = this.mRectangle;
                                    path3.lineTo(fArr3[4], fArr3[5]);
                                    Path path4 = this.mPath;
                                    float[] fArr4 = this.mRectangle;
                                    path4.lineTo(fArr4[6], fArr4[7]);
                                    this.mPath.close();
                                }
                                this.mPaint.setColor(1140850688);
                                canvas.translate(2.0f, 2.0f);
                                canvas.drawPath(this.mPath, this.mPaint);
                                canvas.translate(-2.0f, -2.0f);
                                this.mPaint.setColor(SupportMenu.CATEGORY_MASK);
                                canvas.drawPath(this.mPath, this.mPaint);
                            }
                        }

                        private void debugPos() {
                            for (int i = 0; i < getChildCount(); i++) {
                                View childAt = getChildAt(i);
                                Log.v(TAG, ConstantUtils.PLACEHOLDER_STR_ONE + Debug.getLocation() + ConstantUtils.PLACEHOLDER_STR_ONE + Debug.getName(this) + ConstantUtils.PLACEHOLDER_STR_ONE + Debug.getName(getContext(), this.mCurrentState) + ConstantUtils.PLACEHOLDER_STR_ONE + Debug.getName(childAt) + childAt.getLeft() + ConstantUtils.PLACEHOLDER_STR_ONE + childAt.getTop());
                            }
                        }

                        @Override // android.support.constraint.ConstraintLayout, android.view.ViewGroup, android.view.View
                        protected void dispatchDraw(Canvas canvas) {
                            long j;
                            evaluate(false);
                            super.dispatchDraw(canvas);
                            if (this.mScene != null) {
                                if ((this.mDebugPath & 1) == 1 && !isInEditMode()) {
                                    this.mFrames++;
                                    long nanoTime = getNanoTime();
                                    long j2 = this.mLastDrawTime;
                                    if (j2 != -1) {
                                        if (nanoTime - j2 > 200000000) {
                                            this.mLastFps = ((int) ((this.mFrames / (((float) j) * 1.0E-9f)) * 100.0f)) / 100.0f;
                                            this.mFrames = 0;
                                            this.mLastDrawTime = nanoTime;
                                        }
                                    } else {
                                        this.mLastDrawTime = nanoTime;
                                    }
                                    Paint paint = new Paint();
                                    paint.setTextSize(42.0f);
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(this.mLastFps + " fps " + Debug.getState(this, this.mBeginState) + " -> ");
                                    sb.append(Debug.getState(this, this.mEndState));
                                    sb.append(" (progress: ");
                                    sb.append(((int) (getProgress() * 1000.0f)) / 10.0f);
                                    sb.append(" ) state=");
                                    int i = this.mCurrentState;
                                    sb.append(i == -1 ? "undefined" : Debug.getState(this, i));
                                    String sb2 = sb.toString();
                                    paint.setColor(-16777216);
                                    canvas.drawText(sb2, 11.0f, getHeight() - 29, paint);
                                    paint.setColor(-7864184);
                                    canvas.drawText(sb2, 10.0f, getHeight() - 30, paint);
                                }
                                if (this.mDebugPath > 1) {
                                    if (this.mDevModeDraw == null) {
                                        this.mDevModeDraw = new DevModeDraw(this);
                                    }
                                    this.mDevModeDraw.draw(canvas, this.mFrameArrayList, this.mScene.getDuration(), this.mDebugPath);
                                }
                            }
                        }

                        private void evaluateLayout() {
                            boolean z;
                            float signum = Math.signum(this.mTransitionGoalPosition - this.mTransitionLastPosition);
                            long nanoTime = getNanoTime();
                            float f = this.mTransitionLastPosition + (!(this.mInterpolator instanceof StopLogic) ? ((((float) (nanoTime - this.mTransitionLastTime)) * signum) * 1.0E-9f) / this.mTransitionDuration : 0.0f);
                            if (this.mTransitionInstantly) {
                                f = this.mTransitionGoalPosition;
                            }
                            int i = (signum > 0.0f ? 1 : (signum == 0.0f ? 0 : -1));
                            if ((i <= 0 || f < this.mTransitionGoalPosition) && (signum > 0.0f || f > this.mTransitionGoalPosition)) {
                                z = false;
                            } else {
                                f = this.mTransitionGoalPosition;
                                z = true;
                            }
                            Interpolator interpolator = this.mInterpolator;
                            if (interpolator != null && !z) {
                                if (this.mTemporalInterpolator) {
                                    f = interpolator.getInterpolation(((float) (nanoTime - this.mAnimationStartTime)) * 1.0E-9f);
                                } else {
                                    f = interpolator.getInterpolation(f);
                                }
                            }
                            if ((i > 0 && f >= this.mTransitionGoalPosition) || (signum <= 0.0f && f <= this.mTransitionGoalPosition)) {
                                f = this.mTransitionGoalPosition;
                            }
                            this.mPostInterpolationPosition = f;
                            int childCount = getChildCount();
                            long nanoTime2 = getNanoTime();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = getChildAt(i2);
                                MotionController motionController = this.mFrameArrayList.get(childAt);
                                if (motionController != null) {
                                    motionController.interpolate(childAt, f, nanoTime2, this.mKeyCache);
                                }
                            }
                            if (this.mMeasureDuringTransition) {
                                requestLayout();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        public void evaluate(boolean z) {
                            float f;
                            boolean z2;
                            int i;
                            if (this.mTransitionLastTime == -1) {
                                this.mTransitionLastTime = getNanoTime();
                            }
                            float f2 = this.mTransitionLastPosition;
                            if (f2 > 0.0f && f2 < 1.0f) {
                                this.mCurrentState = -1;
                            }
                            boolean z3 = false;
                            if (this.mKeepAnimating || (this.mInTransition && (z || this.mTransitionGoalPosition != this.mTransitionLastPosition))) {
                                float signum = Math.signum(this.mTransitionGoalPosition - this.mTransitionLastPosition);
                                long nanoTime = getNanoTime();
                                if (!(this.mInterpolator instanceof MotionInterpolator)) {
                                    f = ((((float) (nanoTime - this.mTransitionLastTime)) * signum) * 1.0E-9f) / this.mTransitionDuration;
                                    this.mLastVelocity = f;
                                } else {
                                    f = 0.0f;
                                }
                                float f3 = this.mTransitionLastPosition + f;
                                if (this.mTransitionInstantly) {
                                    f3 = this.mTransitionGoalPosition;
                                }
                                int i2 = (signum > 0.0f ? 1 : (signum == 0.0f ? 0 : -1));
                                if ((i2 <= 0 || f3 < this.mTransitionGoalPosition) && (signum > 0.0f || f3 > this.mTransitionGoalPosition)) {
                                    z2 = false;
                                } else {
                                    f3 = this.mTransitionGoalPosition;
                                    this.mInTransition = false;
                                    z2 = true;
                                }
                                this.mTransitionLastPosition = f3;
                                this.mTransitionPosition = f3;
                                this.mTransitionLastTime = nanoTime;
                                Interpolator interpolator = this.mInterpolator;
                                if (interpolator != null && !z2) {
                                    if (this.mTemporalInterpolator) {
                                        float interpolation = interpolator.getInterpolation(((float) (nanoTime - this.mAnimationStartTime)) * 1.0E-9f);
                                        this.mTransitionLastPosition = interpolation;
                                        this.mTransitionLastTime = nanoTime;
                                        Interpolator interpolator2 = this.mInterpolator;
                                        if (interpolator2 instanceof MotionInterpolator) {
                                            float velocity = ((MotionInterpolator) interpolator2).getVelocity();
                                            this.mLastVelocity = velocity;
                                            if (Math.abs(velocity) * this.mTransitionDuration <= EPSILON) {
                                                this.mInTransition = false;
                                            }
                                            if (velocity > 0.0f && interpolation >= 1.0f) {
                                                this.mTransitionLastPosition = 1.0f;
                                                this.mInTransition = false;
                                                interpolation = 1.0f;
                                            }
                                            if (velocity < 0.0f && interpolation <= 0.0f) {
                                                this.mTransitionLastPosition = 0.0f;
                                                this.mInTransition = false;
                                                f3 = 0.0f;
                                            }
                                        }
                                        f3 = interpolation;
                                    } else {
                                        float interpolation2 = interpolator.getInterpolation(f3);
                                        Interpolator interpolator3 = this.mInterpolator;
                                        if (interpolator3 instanceof MotionInterpolator) {
                                            this.mLastVelocity = ((MotionInterpolator) interpolator3).getVelocity();
                                        } else {
                                            this.mLastVelocity = ((interpolator3.getInterpolation(f3 + f) - interpolation2) * signum) / f;
                                        }
                                        f3 = interpolation2;
                                    }
                                }
                                if (Math.abs(this.mLastVelocity) > EPSILON) {
                                    setState(TransitionState.MOVING);
                                }
                                if ((i2 > 0 && f3 >= this.mTransitionGoalPosition) || (signum <= 0.0f && f3 <= this.mTransitionGoalPosition)) {
                                    f3 = this.mTransitionGoalPosition;
                                    this.mInTransition = false;
                                }
                                int i3 = (f3 > 1.0f ? 1 : (f3 == 1.0f ? 0 : -1));
                                if (i3 >= 0 || f3 <= 0.0f) {
                                    this.mInTransition = false;
                                    setState(TransitionState.FINISHED);
                                }
                                int childCount = getChildCount();
                                this.mKeepAnimating = false;
                                long nanoTime2 = getNanoTime();
                                this.mPostInterpolationPosition = f3;
                                for (int i4 = 0; i4 < childCount; i4++) {
                                    View childAt = getChildAt(i4);
                                    MotionController motionController = this.mFrameArrayList.get(childAt);
                                    if (motionController != null) {
                                        this.mKeepAnimating = motionController.interpolate(childAt, f3, nanoTime2, this.mKeyCache) | this.mKeepAnimating;
                                    }
                                }
                                boolean z4 = (i2 > 0 && f3 >= this.mTransitionGoalPosition) || (signum <= 0.0f && f3 <= this.mTransitionGoalPosition);
                                if (!this.mKeepAnimating && !this.mInTransition && z4) {
                                    setState(TransitionState.FINISHED);
                                }
                                if (this.mMeasureDuringTransition) {
                                    requestLayout();
                                }
                                this.mKeepAnimating = (!z4) | this.mKeepAnimating;
                                if (!(f3 > 0.0f || (i = this.mBeginState) == -1 || this.mCurrentState == i)) {
                                    this.mCurrentState = i;
                                    this.mScene.getConstraintSet(i).applyCustomAttributes(this);
                                    setState(TransitionState.FINISHED);
                                    z3 = true;
                                }
                                if (f3 >= 1.0d) {
                                    int i5 = this.mCurrentState;
                                    int i6 = this.mEndState;
                                    if (i5 != i6) {
                                        this.mCurrentState = i6;
                                        this.mScene.getConstraintSet(i6).applyCustomAttributes(this);
                                        setState(TransitionState.FINISHED);
                                        z3 = true;
                                    }
                                }
                                if (this.mKeepAnimating || this.mInTransition) {
                                    invalidate();
                                } else if ((i2 > 0 && i3 == 0) || (signum < 0.0f && f3 == 0.0f)) {
                                    setState(TransitionState.FINISHED);
                                }
                                if ((!this.mKeepAnimating && this.mInTransition && i2 > 0 && i3 == 0) || (signum < 0.0f && f3 == 0.0f)) {
                                    onNewStateAttachHandlers();
                                }
                            }
                            float f4 = this.mTransitionLastPosition;
                            if (f4 >= 1.0f) {
                                if (this.mCurrentState != this.mEndState) {
                                    z3 = true;
                                }
                                this.mCurrentState = this.mEndState;
                            } else if (f4 <= 0.0f) {
                                if (this.mCurrentState != this.mBeginState) {
                                    z3 = true;
                                }
                                this.mCurrentState = this.mBeginState;
                            }
                            this.mNeedsFireTransitionCompleted |= z3;
                            if (z3 && !this.mInLayout) {
                                requestLayout();
                            }
                            this.mTransitionPosition = this.mTransitionLastPosition;
                        }

                        @Override // android.support.constraint.ConstraintLayout, android.view.ViewGroup, android.view.View
                        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
                            this.mInLayout = true;
                            try {
                                if (this.mScene == null) {
                                    super.onLayout(z, i, i2, i3, i4);
                                    return;
                                }
                                int i5 = i3 - i;
                                int i6 = i4 - i2;
                                if (!(this.mLastLayoutWidth == i5 && this.mLastLayoutHeight == i6)) {
                                    rebuildScene();
                                    evaluate(true);
                                }
                                this.mLastLayoutWidth = i5;
                                this.mLastLayoutHeight = i6;
                                this.mOldWidth = i5;
                                this.mOldHeight = i6;
                            } finally {
                                this.mInLayout = false;
                            }
                        }

                        @Override // android.support.constraint.ConstraintLayout
                        protected void parseLayoutDescription(int i) {
                            this.mConstraintLayoutSpec = null;
                        }

                        private void init(AttributeSet attributeSet) {
                            MotionScene motionScene;
                            IS_IN_EDIT_MODE = isInEditMode();
                            if (attributeSet != null) {
                                TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.MotionLayout);
                                int indexCount = obtainStyledAttributes.getIndexCount();
                                boolean z = true;
                                for (int i = 0; i < indexCount; i++) {
                                    int index = obtainStyledAttributes.getIndex(i);
                                    if (index == R.styleable.MotionLayout_layoutDescription) {
                                        this.mScene = new MotionScene(getContext(), this, obtainStyledAttributes.getResourceId(index, -1));
                                    } else if (index == R.styleable.MotionLayout_currentState) {
                                        this.mCurrentState = obtainStyledAttributes.getResourceId(index, -1);
                                    } else if (index == R.styleable.MotionLayout_motionProgress) {
                                        this.mTransitionGoalPosition = obtainStyledAttributes.getFloat(index, 0.0f);
                                        this.mInTransition = true;
                                    } else if (index == R.styleable.MotionLayout_applyMotionScene) {
                                        z = obtainStyledAttributes.getBoolean(index, z);
                                    } else if (index == R.styleable.MotionLayout_showPaths) {
                                        if (this.mDebugPath == 0) {
                                            this.mDebugPath = obtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                                        }
                                    } else if (index == R.styleable.MotionLayout_motionDebug) {
                                        this.mDebugPath = obtainStyledAttributes.getInt(index, 0);
                                    }
                                }
                                obtainStyledAttributes.recycle();
                                if (this.mScene == null) {
                                    Log.e(TAG, "WARNING NO app:layoutDescription tag");
                                }
                                if (!z) {
                                    this.mScene = null;
                                }
                            }
                            if (this.mDebugPath != 0) {
                                checkStructure();
                            }
                            if (this.mCurrentState == -1 && (motionScene = this.mScene) != null) {
                                this.mCurrentState = motionScene.getStartId();
                                this.mBeginState = this.mScene.getStartId();
                                this.mEndState = this.mScene.getEndId();
                            }
                        }

                        public void setScene(MotionScene motionScene) {
                            this.mScene = motionScene;
                            this.mScene.setRtl(isRtl());
                            rebuildScene();
                        }

                        private void checkStructure() {
                            MotionScene motionScene = this.mScene;
                            if (motionScene == null) {
                                Log.e(TAG, "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
                                return;
                            }
                            int startId = motionScene.getStartId();
                            MotionScene motionScene2 = this.mScene;
                            checkStructure(startId, motionScene2.getConstraintSet(motionScene2.getStartId()));
                            SparseIntArray sparseIntArray = new SparseIntArray();
                            SparseIntArray sparseIntArray2 = new SparseIntArray();
                            Iterator<MotionScene.Transition> it2 = this.mScene.getDefinedTransitions().iterator();
                            while (it2.hasNext()) {
                                MotionScene.Transition next = it2.next();
                                if (next == this.mScene.mCurrentTransition) {
                                    Log.v(TAG, "CHECK: CURRENT");
                                }
                                checkStructure(next);
                                int startConstraintSetId = next.getStartConstraintSetId();
                                int endConstraintSetId = next.getEndConstraintSetId();
                                String name = Debug.getName(getContext(), startConstraintSetId);
                                String name2 = Debug.getName(getContext(), endConstraintSetId);
                                if (sparseIntArray.get(startConstraintSetId) == endConstraintSetId) {
                                    Log.e(TAG, "CHECK: two transitions with the same start and end " + name + "->" + name2);
                                }
                                if (sparseIntArray2.get(endConstraintSetId) == startConstraintSetId) {
                                    Log.e(TAG, "CHECK: you can't have reverse transitions" + name + "->" + name2);
                                }
                                sparseIntArray.put(startConstraintSetId, endConstraintSetId);
                                sparseIntArray2.put(endConstraintSetId, startConstraintSetId);
                                if (this.mScene.getConstraintSet(startConstraintSetId) == null) {
                                    Log.e(TAG, " no such constraintSetStart " + name);
                                }
                                if (this.mScene.getConstraintSet(endConstraintSetId) == null) {
                                    Log.e(TAG, " no such constraintSetEnd " + name);
                                }
                            }
                        }

                        private void checkStructure(int i, ConstraintSet constraintSet) {
                            String name = Debug.getName(getContext(), i);
                            int childCount = getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = getChildAt(i2);
                                int id = childAt.getId();
                                if (id == -1) {
                                    Log.w(TAG, "CHECK: " + name + " ALL VIEWS SHOULD HAVE ID's " + childAt.getClass().getName() + " does not!");
                                }
                                if (constraintSet.getConstraint(id) == null) {
                                    Log.w(TAG, "CHECK: " + name + " NO CONSTRAINTS for " + Debug.getName(childAt));
                                }
                            }
                            int[] knownIds = constraintSet.getKnownIds();
                            for (int i3 = 0; i3 < knownIds.length; i3++) {
                                int i4 = knownIds[i3];
                                String name2 = Debug.getName(getContext(), i4);
                                if (findViewById(knownIds[i3]) == null) {
                                    Log.w(TAG, "CHECK: " + name + " NO View matches id " + name2);
                                }
                                if (constraintSet.getHeight(i4) == -1) {
                                    Log.w(TAG, "CHECK: " + name + "(" + name2 + ") no LAYOUT_HEIGHT");
                                }
                                if (constraintSet.getWidth(i4) == -1) {
                                    Log.w(TAG, "CHECK: " + name + "(" + name2 + ") no LAYOUT_HEIGHT");
                                }
                            }
                        }

                        private void checkStructure(MotionScene.Transition transition) {
                            Log.v(TAG, "CHECK: transition = " + transition.debugString(getContext()));
                            Log.v(TAG, "CHECK: transition.setDuration = " + transition.getDuration());
                            if (transition.getStartConstraintSetId() == transition.getEndConstraintSetId()) {
                                Log.e(TAG, "CHECK: start and end constraint set should not be the same!");
                            }
                        }

                        public void setDebugMode(int i) {
                            this.mDebugPath = i;
                            invalidate();
                        }

                        public void getDebugMode(boolean z) {
                            this.mDebugPath = z ? 2 : 1;
                            invalidate();
                        }

                        private boolean handlesTouchEvent(float f, float f2, View view, MotionEvent motionEvent) {
                            if (view instanceof ViewGroup) {
                                ViewGroup viewGroup = (ViewGroup) view;
                                int childCount = viewGroup.getChildCount();
                                for (int i = 0; i < childCount; i++) {
                                    if (handlesTouchEvent(view.getLeft() + f, view.getTop() + f2, viewGroup.getChildAt(i), motionEvent)) {
                                        return true;
                                    }
                                }
                            }
                            this.mBoundsCheck.set(view.getLeft() + f, view.getTop() + f2, f + view.getRight(), f2 + view.getBottom());
                            if (motionEvent.getAction() == 0) {
                                if (this.mBoundsCheck.contains(motionEvent.getX(), motionEvent.getY()) && view.onTouchEvent(motionEvent)) {
                                    return true;
                                }
                            } else if (view.onTouchEvent(motionEvent)) {
                                return true;
                            }
                            return false;
                        }

                        @Override // android.view.ViewGroup
                        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                            MotionScene.Transition transition;
                            TouchResponse touchResponse;
                            int touchRegionId;
                            RectF touchRegion;
                            MotionScene motionScene = this.mScene;
                            if (motionScene != null && this.mInteractionEnabled && (transition = motionScene.mCurrentTransition) != null && transition.isEnabled() && (touchResponse = transition.getTouchResponse()) != null && ((motionEvent.getAction() != 0 || (touchRegion = touchResponse.getTouchRegion(this, new RectF())) == null || touchRegion.contains(motionEvent.getX(), motionEvent.getY())) && (touchRegionId = touchResponse.getTouchRegionId()) != -1)) {
                                View view = this.mRegionView;
                                if (view == null || view.getId() != touchRegionId) {
                                    this.mRegionView = findViewById(touchRegionId);
                                }
                                View view2 = this.mRegionView;
                                if (view2 != null) {
                                    this.mBoundsCheck.set(view2.getLeft(), this.mRegionView.getTop(), this.mRegionView.getRight(), this.mRegionView.getBottom());
                                    if (this.mBoundsCheck.contains(motionEvent.getX(), motionEvent.getY()) && !handlesTouchEvent(0.0f, 0.0f, this.mRegionView, motionEvent)) {
                                        return onTouchEvent(motionEvent);
                                    }
                                }
                            }
                            return false;
                        }

                        @Override // android.view.View
                        public boolean onTouchEvent(MotionEvent motionEvent) {
                            MotionScene motionScene = this.mScene;
                            if (motionScene == null || !this.mInteractionEnabled || !motionScene.supportTouch()) {
                                return super.onTouchEvent(motionEvent);
                            }
                            MotionScene.Transition transition = this.mScene.mCurrentTransition;
                            if (transition != null && !transition.isEnabled()) {
                                return super.onTouchEvent(motionEvent);
                            }
                            this.mScene.processTouchEvent(motionEvent, getCurrentState(), this);
                            return true;
                        }

                        @Override // android.view.ViewGroup, android.view.View
                        protected void onAttachedToWindow() {
                            int i;
                            super.onAttachedToWindow();
                            MotionScene motionScene = this.mScene;
                            if (!(motionScene == null || (i = this.mCurrentState) == -1)) {
                                ConstraintSet constraintSet = motionScene.getConstraintSet(i);
                                this.mScene.readFallback(this);
                                if (constraintSet != null) {
                                    constraintSet.applyTo(this);
                                }
                                this.mBeginState = this.mCurrentState;
                            }
                            onNewStateAttachHandlers();
                            StateCache stateCache = this.mStateCache;
                            if (stateCache != null) {
                                stateCache.apply();
                            }
                        }

                        @Override // android.view.View
                        public void onRtlPropertiesChanged(int i) {
                            MotionScene motionScene = this.mScene;
                            if (motionScene != null) {
                                motionScene.setRtl(isRtl());
                            }
                        }

                        private void onNewStateAttachHandlers() {
                            MotionScene motionScene = this.mScene;
                            if (motionScene != null) {
                                if (motionScene.autoTransition(this, this.mCurrentState)) {
                                    requestLayout();
                                    return;
                                }
                                int i = this.mCurrentState;
                                if (i != -1) {
                                    this.mScene.addOnClickListeners(this, i);
                                }
                                if (this.mScene.supportTouch()) {
                                    this.mScene.setupTouch();
                                }
                            }
                        }

                        public int getCurrentState() {
                            return this.mCurrentState;
                        }

                        public float getProgress() {
                            return this.mTransitionLastPosition;
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        public void getAnchorDpDt(int i, float f, float f2, float f3, float[] fArr) {
                            String str;
                            HashMap<View, MotionController> hashMap = this.mFrameArrayList;
                            View viewById = getViewById(i);
                            MotionController motionController = hashMap.get(viewById);
                            if (motionController != null) {
                                motionController.getDpDt(f, f2, f3, fArr);
                                float y = viewById.getY();
                                int i2 = ((f - this.lastPos) > 0.0f ? 1 : ((f - this.lastPos) == 0.0f ? 0 : -1));
                                this.lastPos = f;
                                this.lastY = y;
                                return;
                            }
                            if (viewById == null) {
                                str = "" + i;
                            } else {
                                str = viewById.getContext().getResources().getResourceName(i);
                            }
                            Log.w(TAG, "WARNING could not find view id " + str);
                        }

                        public long getTransitionTimeMs() {
                            MotionScene motionScene = this.mScene;
                            if (motionScene != null) {
                                this.mTransitionDuration = motionScene.getDuration() / 1000.0f;
                            }
                            return this.mTransitionDuration * 1000.0f;
                        }

                        public void setTransitionListener(TransitionListener transitionListener) {
                            this.mTransitionListener = transitionListener;
                        }

                        public void addTransitionListener(TransitionListener transitionListener) {
                            if (this.mTransitionListeners == null) {
                                this.mTransitionListeners = new ArrayList<>();
                            }
                            this.mTransitionListeners.add(transitionListener);
                        }

                        public boolean removeTransitionListener(TransitionListener transitionListener) {
                            ArrayList<TransitionListener> arrayList = this.mTransitionListeners;
                            if (arrayList == null) {
                                return false;
                            }
                            return arrayList.remove(transitionListener);
                        }

                        public void fireTrigger(int i, boolean z, float f) {
                            TransitionListener transitionListener = this.mTransitionListener;
                            if (transitionListener != null) {
                                transitionListener.onTransitionTrigger(this, i, z, f);
                            }
                            ArrayList<TransitionListener> arrayList = this.mTransitionListeners;
                            if (arrayList != null) {
                                Iterator<TransitionListener> it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    it2.next().onTransitionTrigger(this, i, z, f);
                                }
                            }
                        }

                        private void fireTransitionChange() {
                            ArrayList<TransitionListener> arrayList;
                            if ((this.mTransitionListener != null || ((arrayList = this.mTransitionListeners) != null && !arrayList.isEmpty())) && this.mListenerPosition != this.mTransitionPosition) {
                                if (this.mListenerState != -1) {
                                    TransitionListener transitionListener = this.mTransitionListener;
                                    if (transitionListener != null) {
                                        transitionListener.onTransitionStarted(this, this.mBeginState, this.mEndState);
                                    }
                                    ArrayList<TransitionListener> arrayList2 = this.mTransitionListeners;
                                    if (arrayList2 != null) {
                                        Iterator<TransitionListener> it2 = arrayList2.iterator();
                                        while (it2.hasNext()) {
                                            it2.next().onTransitionStarted(this, this.mBeginState, this.mEndState);
                                        }
                                    }
                                    this.mIsAnimating = true;
                                }
                                this.mListenerState = -1;
                                float f = this.mTransitionPosition;
                                this.mListenerPosition = f;
                                TransitionListener transitionListener2 = this.mTransitionListener;
                                if (transitionListener2 != null) {
                                    transitionListener2.onTransitionChange(this, this.mBeginState, this.mEndState, f);
                                }
                                ArrayList<TransitionListener> arrayList3 = this.mTransitionListeners;
                                if (arrayList3 != null) {
                                    Iterator<TransitionListener> it3 = arrayList3.iterator();
                                    while (it3.hasNext()) {
                                        it3.next().onTransitionChange(this, this.mBeginState, this.mEndState, this.mTransitionPosition);
                                    }
                                }
                                this.mIsAnimating = true;
                            }
                        }

                        protected void fireTransitionCompleted() {
                            int i;
                            ArrayList<TransitionListener> arrayList;
                            if ((this.mTransitionListener != null || ((arrayList = this.mTransitionListeners) != null && !arrayList.isEmpty())) && this.mListenerState == -1) {
                                this.mListenerState = this.mCurrentState;
                                if (!this.mTransitionCompleted.isEmpty()) {
                                    ArrayList<Integer> arrayList2 = this.mTransitionCompleted;
                                    i = arrayList2.get(arrayList2.size() - 1).intValue();
                                } else {
                                    i = -1;
                                }
                                int i2 = this.mCurrentState;
                                if (!(i == i2 || i2 == -1)) {
                                    this.mTransitionCompleted.add(Integer.valueOf(i2));
                                }
                            }
                            processTransitionCompleted();
                        }

                        private void processTransitionCompleted() {
                            ArrayList<TransitionListener> arrayList;
                            if (this.mTransitionListener != null || ((arrayList = this.mTransitionListeners) != null && !arrayList.isEmpty())) {
                                this.mIsAnimating = false;
                                Iterator<Integer> it2 = this.mTransitionCompleted.iterator();
                                while (it2.hasNext()) {
                                    Integer next = it2.next();
                                    TransitionListener transitionListener = this.mTransitionListener;
                                    if (transitionListener != null) {
                                        transitionListener.onTransitionCompleted(this, next.intValue());
                                    }
                                    ArrayList<TransitionListener> arrayList2 = this.mTransitionListeners;
                                    if (arrayList2 != null) {
                                        Iterator<TransitionListener> it3 = arrayList2.iterator();
                                        while (it3.hasNext()) {
                                            it3.next().onTransitionCompleted(this, next.intValue());
                                        }
                                    }
                                }
                                this.mTransitionCompleted.clear();
                            }
                        }

                        public DesignTool getDesignTool() {
                            if (this.mDesignTool == null) {
                                this.mDesignTool = new DesignTool(this);
                            }
                            return this.mDesignTool;
                        }

                        @Override // android.support.constraint.ConstraintLayout, android.view.ViewGroup
                        public void onViewAdded(View view) {
                            super.onViewAdded(view);
                            if (view instanceof MotionHelper) {
                                MotionHelper motionHelper = (MotionHelper) view;
                                if (this.mTransitionListeners == null) {
                                    this.mTransitionListeners = new ArrayList<>();
                                }
                                this.mTransitionListeners.add(motionHelper);
                                if (motionHelper.isUsedOnShow()) {
                                    if (this.mOnShowHelpers == null) {
                                        this.mOnShowHelpers = new ArrayList<>();
                                    }
                                    this.mOnShowHelpers.add(motionHelper);
                                }
                                if (motionHelper.isUseOnHide()) {
                                    if (this.mOnHideHelpers == null) {
                                        this.mOnHideHelpers = new ArrayList<>();
                                    }
                                    this.mOnHideHelpers.add(motionHelper);
                                }
                            }
                        }

                        @Override // android.support.constraint.ConstraintLayout, android.view.ViewGroup
                        public void onViewRemoved(View view) {
                            super.onViewRemoved(view);
                            ArrayList<MotionHelper> arrayList = this.mOnShowHelpers;
                            if (arrayList != null) {
                                arrayList.remove(view);
                            }
                            ArrayList<MotionHelper> arrayList2 = this.mOnHideHelpers;
                            if (arrayList2 != null) {
                                arrayList2.remove(view);
                            }
                        }

                        public void setOnShow(float f) {
                            ArrayList<MotionHelper> arrayList = this.mOnShowHelpers;
                            if (arrayList != null) {
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    this.mOnShowHelpers.get(i).setProgress(f);
                                }
                            }
                        }

                        public void setOnHide(float f) {
                            ArrayList<MotionHelper> arrayList = this.mOnHideHelpers;
                            if (arrayList != null) {
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    this.mOnHideHelpers.get(i).setProgress(f);
                                }
                            }
                        }

                        public int[] getConstraintSetIds() {
                            MotionScene motionScene = this.mScene;
                            if (motionScene == null) {
                                return null;
                            }
                            return motionScene.getConstraintSetIds();
                        }

                        public ConstraintSet getConstraintSet(int i) {
                            MotionScene motionScene = this.mScene;
                            if (motionScene == null) {
                                return null;
                            }
                            return motionScene.getConstraintSet(i);
                        }

                        @Deprecated
                        public void rebuildMotion() {
                            Log.e(TAG, "This method is deprecated. Please call rebuildScene() instead.");
                            rebuildScene();
                        }

                        public void rebuildScene() {
                            this.mModel.reEvaluateState();
                            invalidate();
                        }

                        public void updateState(int i, ConstraintSet constraintSet) {
                            MotionScene motionScene = this.mScene;
                            if (motionScene != null) {
                                motionScene.setConstraintSet(i, constraintSet);
                            }
                            updateState();
                            if (this.mCurrentState == i) {
                                constraintSet.applyTo(this);
                            }
                        }

                        public void updateState() {
                            this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
                            rebuildScene();
                        }

                        public ArrayList<MotionScene.Transition> getDefinedTransitions() {
                            MotionScene motionScene = this.mScene;
                            if (motionScene == null) {
                                return null;
                            }
                            return motionScene.getDefinedTransitions();
                        }

                        public int getStartState() {
                            return this.mBeginState;
                        }

                        public int getEndState() {
                            return this.mEndState;
                        }

                        public float getTargetPosition() {
                            return this.mTransitionGoalPosition;
                        }

                        public void setTransitionDuration(int i) {
                            MotionScene motionScene = this.mScene;
                            if (motionScene == null) {
                                Log.e(TAG, "MotionScene not defined");
                            } else {
                                motionScene.setDuration(i);
                            }
                        }

                        public MotionScene.Transition getTransition(int i) {
                            return this.mScene.getTransitionById(i);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        public int lookUpConstraintId(String str) {
                            MotionScene motionScene = this.mScene;
                            if (motionScene == null) {
                                return 0;
                            }
                            return motionScene.lookUpConstraintId(str);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        public String getConstraintSetNames(int i) {
                            MotionScene motionScene = this.mScene;
                            if (motionScene == null) {
                                return null;
                            }
                            return motionScene.lookUpConstraintName(i);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        public void disableAutoTransition(boolean z) {
                            MotionScene motionScene = this.mScene;
                            if (motionScene != null) {
                                motionScene.disableAutoTransition(z);
                            }
                        }

                        public void setInteractionEnabled(boolean z) {
                            this.mInteractionEnabled = z;
                        }

                        public boolean isInteractionEnabled() {
                            return this.mInteractionEnabled;
                        }

                        private void fireTransitionStarted(MotionLayout motionLayout, int i, int i2) {
                            TransitionListener transitionListener = this.mTransitionListener;
                            if (transitionListener != null) {
                                transitionListener.onTransitionStarted(this, i, i2);
                            }
                            ArrayList<TransitionListener> arrayList = this.mTransitionListeners;
                            if (arrayList != null) {
                                Iterator<TransitionListener> it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    it2.next().onTransitionStarted(motionLayout, i, i2);
                                }
                            }
                        }
                    }
