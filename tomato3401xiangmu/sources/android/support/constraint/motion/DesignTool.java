package android.support.constraint.motion;

import android.support.constraint.ConstraintSet;
import android.support.constraint.R;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import java.io.PrintStream;
import java.util.HashMap;

/* loaded from: classes5.dex */
public class DesignTool implements ProxyInterface {
    private static final boolean DEBUG = false;
    private static final String TAG = "DesignTool";
    static final HashMap<Pair<Integer, Integer>, String> allAttributes = new HashMap<>();
    static final HashMap<String, String> allMargins = new HashMap<>();
    private final MotionLayout mMotionLayout;
    private MotionScene mSceneCache;
    private String mLastStartState = null;
    private String mLastEndState = null;
    private int mLastStartStateId = -1;
    private int mLastEndStateId = -1;

    public DesignTool(MotionLayout motionLayout) {
        this.mMotionLayout = motionLayout;
    }

    static {
        allAttributes.put(Pair.create(4, 4), "layout_constraintBottom_toBottomOf");
        allAttributes.put(Pair.create(4, 3), "layout_constraintBottom_toTopOf");
        allAttributes.put(Pair.create(3, 4), "layout_constraintTop_toBottomOf");
        allAttributes.put(Pair.create(3, 3), "layout_constraintTop_toTopOf");
        allAttributes.put(Pair.create(6, 6), "layout_constraintStart_toStartOf");
        allAttributes.put(Pair.create(6, 7), "layout_constraintStart_toEndOf");
        allAttributes.put(Pair.create(7, 6), "layout_constraintEnd_toStartOf");
        allAttributes.put(Pair.create(7, 7), "layout_constraintEnd_toEndOf");
        allAttributes.put(Pair.create(1, 1), "layout_constraintLeft_toLeftOf");
        allAttributes.put(Pair.create(1, 2), "layout_constraintLeft_toRightOf");
        allAttributes.put(Pair.create(2, 2), "layout_constraintRight_toRightOf");
        allAttributes.put(Pair.create(2, 1), "layout_constraintRight_toLeftOf");
        allAttributes.put(Pair.create(5, 5), "layout_constraintBaseline_toBaselineOf");
        allMargins.put("layout_constraintBottom_toBottomOf", "layout_marginBottom");
        allMargins.put("layout_constraintBottom_toTopOf", "layout_marginBottom");
        allMargins.put("layout_constraintTop_toBottomOf", "layout_marginTop");
        allMargins.put("layout_constraintTop_toTopOf", "layout_marginTop");
        allMargins.put("layout_constraintStart_toStartOf", "layout_marginStart");
        allMargins.put("layout_constraintStart_toEndOf", "layout_marginStart");
        allMargins.put("layout_constraintEnd_toStartOf", "layout_marginEnd");
        allMargins.put("layout_constraintEnd_toEndOf", "layout_marginEnd");
        allMargins.put("layout_constraintLeft_toLeftOf", "layout_marginLeft");
        allMargins.put("layout_constraintLeft_toRightOf", "layout_marginLeft");
        allMargins.put("layout_constraintRight_toRightOf", "layout_marginRight");
        allMargins.put("layout_constraintRight_toLeftOf", "layout_marginRight");
    }

    private static int GetPxFromDp(int i, String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(100)) == -1) {
            return 0;
        }
        return (int) ((Integer.valueOf(str.substring(0, indexOf)).intValue() * i) / 160.0f);
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    private static void Connect(int r9, android.support.constraint.ConstraintSet r10, android.view.View r11, java.util.HashMap<java.lang.String, java.lang.String> r12, int r13, int r14) {
        /*
            java.util.HashMap<android.util.Pair<java.lang.Integer, java.lang.Integer>, java.lang.String> r0 = android.support.constraint.motion.DesignTool.allAttributes
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r14)
            android.util.Pair r1 = android.util.Pair.create(r1, r2)
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r12.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L42
            r2 = 0
            java.util.HashMap<java.lang.String, java.lang.String> r3 = android.support.constraint.motion.DesignTool.allMargins
            java.lang.Object r0 = r3.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L33
            java.lang.Object r12 = r12.get(r0)
            java.lang.String r12 = (java.lang.String) r12
            int r2 = GetPxFromDp(r9, r12)
            r8 = r2
            goto L34
        L33:
            r8 = 0
        L34:
            int r6 = java.lang.Integer.parseInt(r1)
            int r4 = r11.getId()
            r3 = r10
            r5 = r13
            r7 = r14
            r3.connect(r4, r5, r6, r7, r8)
        L42:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.DesignTool.Connect(int, android.support.constraint.ConstraintSet, android.view.View, java.util.HashMap, int, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    private static void SetBias(android.support.constraint.ConstraintSet r2, android.view.View r3, java.util.HashMap<java.lang.String, java.lang.String> r4, int r5) {
        /*
            r0 = 1
            if (r5 != r0) goto L7
            java.lang.String r1 = "layout_constraintVertical_bias"
            goto La
        L7:
            java.lang.String r1 = "layout_constraintHorizontal_bias"
        La:
            java.lang.Object r4 = r4.get(r1)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L2d
            if (r5 != 0) goto L20
            int r3 = r3.getId()
            float r4 = java.lang.Float.parseFloat(r4)
            r2.setHorizontalBias(r3, r4)
            goto L2d
        L20:
            if (r5 != r0) goto L2d
            int r3 = r3.getId()
            float r4 = java.lang.Float.parseFloat(r4)
            r2.setVerticalBias(r3, r4)
        L2d:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.DesignTool.SetBias(android.support.constraint.ConstraintSet, android.view.View, java.util.HashMap, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    private static void SetDimensions(int r2, android.support.constraint.ConstraintSet r3, android.view.View r4, java.util.HashMap<java.lang.String, java.lang.String> r5, int r6) {
        /*
            r0 = 1
            if (r6 != r0) goto L7
            java.lang.String r0 = "layout_height"
            goto La
        L7:
            java.lang.String r0 = "layout_width"
        La:
            java.lang.Object r5 = r5.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L31
            r0 = -2
            java.lang.String r1 = "wrap_content"
            boolean r1 = r5.equalsIgnoreCase(r1)
            if (r1 != 0) goto L20
            int r0 = GetPxFromDp(r2, r5)
        L20:
            if (r6 != 0) goto L2a
            int r2 = r4.getId()
            r3.constrainWidth(r2, r0)
            goto L31
        L2a:
            int r2 = r4.getId()
            r3.constrainHeight(r2, r0)
        L31:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.DesignTool.SetDimensions(int, android.support.constraint.ConstraintSet, android.view.View, java.util.HashMap, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    private static void SetAbsolutePositions(int r2, android.support.constraint.ConstraintSet r3, android.view.View r4, java.util.HashMap<java.lang.String, java.lang.String> r5) {
        /*
            java.lang.String r0 = "layout_editor_absoluteX"
            java.lang.Object r0 = r5.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L16
            int r1 = r4.getId()
            int r0 = GetPxFromDp(r2, r0)
            r3.setEditorAbsoluteX(r1, r0)
        L16:
            java.lang.String r0 = "layout_editor_absoluteY"
            java.lang.Object r5 = r5.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L2c
            int r4 = r4.getId()
            int r2 = GetPxFromDp(r2, r5)
            r3.setEditorAbsoluteY(r4, r2)
        L2c:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.DesignTool.SetAbsolutePositions(int, android.support.constraint.ConstraintSet, android.view.View, java.util.HashMap):void");
    }

    public int getAnimationPath(Object obj, float[] fArr, int i) {
        MotionLayout motionLayout = this.mMotionLayout;
        if (motionLayout.mScene == null) {
            return -1;
        }
        MotionController motionController = motionLayout.mFrameArrayList.get(obj);
        if (motionController == null) {
            return 0;
        }
        motionController.buildPath(fArr, i);
        return i;
    }

    public void getAnimationRectangles(Object obj, float[] fArr) {
        MotionScene motionScene = this.mMotionLayout.mScene;
        if (motionScene == null) {
        }
        int duration = motionScene.getDuration() / 16;
        MotionController motionController = this.mMotionLayout.mFrameArrayList.get(obj);
        if (motionController == null) {
        }
        motionController.buildRectangles(fArr, duration);
    }

    public int getAnimationKeyFrames(Object obj, float[] fArr) {
        MotionScene motionScene = this.mMotionLayout.mScene;
        if (motionScene == null) {
            return -1;
        }
        int duration = motionScene.getDuration() / 16;
        MotionController motionController = this.mMotionLayout.mFrameArrayList.get(obj);
        if (motionController == null) {
            return 0;
        }
        motionController.buildKeyFrames(fArr, null);
        return duration;
    }

    @Override // android.support.constraint.motion.ProxyInterface
    public void setToolPosition(float f) {
        MotionLayout motionLayout = this.mMotionLayout;
        if (motionLayout.mScene == null) {
            motionLayout.mScene = this.mSceneCache;
            this.mMotionLayout.setProgress(f);
            this.mMotionLayout.evaluate(true);
            this.mMotionLayout.requestLayout();
            this.mMotionLayout.invalidate();
        } else {
            this.mMotionLayout.setProgress(f);
            this.mMotionLayout.evaluate(true);
            this.mMotionLayout.requestLayout();
            this.mMotionLayout.invalidate();
        }
    }

    public void setState(String str) {
        if (str == null) {
            str = "motion_base";
        }
        if (this.mLastStartState == str) {
        }
        this.mLastStartState = str;
        this.mLastEndState = null;
        MotionLayout motionLayout = this.mMotionLayout;
        if (motionLayout.mScene == null) {
            motionLayout.mScene = this.mSceneCache;
        }
        int lookUpConstraintId = str != null ? this.mMotionLayout.lookUpConstraintId(str) : R.id.motion_base;
        this.mLastStartStateId = lookUpConstraintId;
        if (lookUpConstraintId == 0) {
        } else {
            if (lookUpConstraintId == this.mMotionLayout.getStartState()) {
                this.mMotionLayout.setProgress(0.0f);
            } else if (lookUpConstraintId == this.mMotionLayout.getEndState()) {
                this.mMotionLayout.setProgress(1.0f);
            } else {
                this.mMotionLayout.transitionToState(lookUpConstraintId);
                this.mMotionLayout.setProgress(1.0f);
                this.mMotionLayout.requestLayout();
            }
        }
    }

    public String getStartState() {
        int startState = this.mMotionLayout.getStartState();
        if (this.mLastStartStateId == startState) {
            return this.mLastStartState;
        }
        String constraintSetNames = this.mMotionLayout.getConstraintSetNames(startState);
        if (constraintSetNames != null) {
            this.mLastStartState = constraintSetNames;
            this.mLastStartStateId = startState;
        }
        return this.mMotionLayout.getConstraintSetNames(startState);
    }

    public String getEndState() {
        int endState = this.mMotionLayout.getEndState();
        if (this.mLastEndStateId == endState) {
            return this.mLastEndState;
        }
        String constraintSetNames = this.mMotionLayout.getConstraintSetNames(endState);
        if (constraintSetNames != null) {
            this.mLastEndState = constraintSetNames;
            this.mLastEndStateId = endState;
        }
        return constraintSetNames;
    }

    public float getProgress() {
        return this.mMotionLayout.getProgress();
    }

    public String getState() {
        if (!(this.mLastStartState == null || this.mLastEndState == null)) {
            float progress = getProgress();
            if (progress <= 0.01f) {
                return this.mLastStartState;
            }
            if (progress >= 0.99f) {
                return this.mLastEndState;
            }
        }
        return this.mLastStartState;
    }

    public boolean isInTransition() {
        return (this.mLastStartState == null || this.mLastEndState == null) ? false : true;
    }

    public void setTransition(String str, String str2) {
        MotionLayout motionLayout = this.mMotionLayout;
        if (motionLayout.mScene == null) {
            motionLayout.mScene = this.mSceneCache;
            int lookUpConstraintId = this.mMotionLayout.lookUpConstraintId(str);
            int lookUpConstraintId2 = this.mMotionLayout.lookUpConstraintId(str2);
            this.mMotionLayout.setTransition(lookUpConstraintId, lookUpConstraintId2);
            this.mLastStartStateId = lookUpConstraintId;
            this.mLastEndStateId = lookUpConstraintId2;
            this.mLastStartState = str;
            this.mLastEndState = str2;
        } else {
            int lookUpConstraintId3 = this.mMotionLayout.lookUpConstraintId(str);
            int lookUpConstraintId4 = this.mMotionLayout.lookUpConstraintId(str2);
            this.mMotionLayout.setTransition(lookUpConstraintId3, lookUpConstraintId4);
            this.mLastStartStateId = lookUpConstraintId3;
            this.mLastEndStateId = lookUpConstraintId4;
            this.mLastStartState = str;
            this.mLastEndState = str2;
        }
    }

    public void disableAutoTransition(boolean z) {
        this.mMotionLayout.disableAutoTransition(z);
    }

    @Override // android.support.constraint.motion.ProxyInterface
    public long getTransitionTimeMs() {
        return this.mMotionLayout.getTransitionTimeMs();
    }

    public int getKeyFramePositions(Object obj, int[] iArr, float[] fArr) {
        MotionController motionController = this.mMotionLayout.mFrameArrayList.get((View) obj);
        if (motionController == null) {
            return 0;
        }
        return motionController.getkeyFramePositions(iArr, fArr);
    }

    public int getKeyFrameInfo(Object obj, int i, int[] iArr) {
        MotionController motionController = this.mMotionLayout.mFrameArrayList.get((View) obj);
        if (motionController == null) {
            return 0;
        }
        return motionController.getKeyFrameInfo(i, iArr);
    }

    @Override // android.support.constraint.motion.ProxyInterface
    public float getKeyFramePosition(Object obj, int i, float f, float f2) {
        return this.mMotionLayout.mFrameArrayList.get((View) obj).getKeyFrameParameter(i, f, f2);
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    @Override // android.support.constraint.motion.ProxyInterface
    public void setKeyFrame(java.lang.Object r2, int r3, java.lang.String r4, java.lang.Object r5) {
        /*
            r1 = this;
            android.support.constraint.motion.MotionLayout r0 = r1.mMotionLayout
            android.support.constraint.motion.MotionScene r0 = r0.mScene
            if (r0 == 0) goto L1f
            android.view.View r2 = (android.view.View) r2
            r0.setKeyframe(r2, r3, r4, r5)
            android.support.constraint.motion.MotionLayout r2 = r1.mMotionLayout
            float r3 = (float) r3
            r4 = 1120403456(0x42c80000, float:100.0)
            float r3 = r3 / r4
            r2.mTransitionGoalPosition = r3
            r3 = 0
            r2.mTransitionLastPosition = r3
            r2.rebuildScene()
            android.support.constraint.motion.MotionLayout r2 = r1.mMotionLayout
            r3 = 1
            r2.evaluate(r3)
        L1f:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.DesignTool.setKeyFrame(java.lang.Object, int, java.lang.String, java.lang.Object):void");
    }

    @Override // android.support.constraint.motion.ProxyInterface
    public boolean setKeyFramePosition(Object obj, int i, int i2, float f, float f2) {
        MotionLayout motionLayout = this.mMotionLayout;
        if (motionLayout.mScene == null) {
            return false;
        }
        MotionController motionController = motionLayout.mFrameArrayList.get(obj);
        MotionLayout motionLayout2 = this.mMotionLayout;
        int i3 = (int) (motionLayout2.mTransitionPosition * 100.0f);
        if (motionController == null) {
            return false;
        }
        View view = (View) obj;
        if (!motionLayout2.mScene.hasKeyFramePosition(view, i3)) {
            return false;
        }
        float keyFrameParameter = motionController.getKeyFrameParameter(2, f, f2);
        float keyFrameParameter2 = motionController.getKeyFrameParameter(5, f, f2);
        this.mMotionLayout.mScene.setKeyframe(view, i3, "motion:percentX", Float.valueOf(keyFrameParameter));
        this.mMotionLayout.mScene.setKeyframe(view, i3, "motion:percentY", Float.valueOf(keyFrameParameter2));
        this.mMotionLayout.rebuildScene();
        this.mMotionLayout.evaluate(true);
        this.mMotionLayout.invalidate();
        return true;
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    public void setViewDebug(java.lang.Object r2, int r3) {
        /*
            r1 = this;
            android.support.constraint.motion.MotionLayout r0 = r1.mMotionLayout
            java.util.HashMap<android.view.View, android.support.constraint.motion.MotionController> r0 = r0.mFrameArrayList
            java.lang.Object r2 = r0.get(r2)
            android.support.constraint.motion.MotionController r2 = (android.support.constraint.motion.MotionController) r2
            if (r2 == 0) goto L14
            r2.setDrawPath(r3)
            android.support.constraint.motion.MotionLayout r2 = r1.mMotionLayout
            r2.invalidate()
        L14:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.DesignTool.setViewDebug(java.lang.Object, int):void");
    }

    @Override // android.support.constraint.motion.ProxyInterface
    public int designAccess(int i, String str, Object obj, float[] fArr, int i2, float[] fArr2, int i3) {
        MotionController motionController;
        View view = (View) obj;
        if (i != 0) {
            MotionLayout motionLayout = this.mMotionLayout;
            if (motionLayout.mScene == null || view == null || (motionController = motionLayout.mFrameArrayList.get(view)) == null) {
                return -1;
            }
        } else {
            motionController = null;
        }
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            int duration = this.mMotionLayout.mScene.getDuration() / 16;
            motionController.buildPath(fArr2, duration);
            return duration;
        } else if (i == 2) {
            int duration2 = this.mMotionLayout.mScene.getDuration() / 16;
            motionController.buildKeyFrames(fArr2, null);
            return duration2;
        } else if (i != 3) {
            return -1;
        } else {
            int duration3 = this.mMotionLayout.mScene.getDuration() / 16;
            return motionController.getAttributeValues(str, fArr2, i3);
        }
    }

    public Object getKeyframe(int i, int i2, int i3) {
        MotionLayout motionLayout = this.mMotionLayout;
        MotionScene motionScene = motionLayout.mScene;
        if (motionScene == null) {
            return null;
        }
        return motionScene.getKeyFrame(motionLayout.getContext(), i, i2, i3);
    }

    @Override // android.support.constraint.motion.ProxyInterface
    public Object getKeyframeAtLocation(Object obj, float f, float f2) {
        MotionController motionController;
        View view = (View) obj;
        MotionLayout motionLayout = this.mMotionLayout;
        if (motionLayout.mScene == null) {
            return -1;
        }
        if (view == null || (motionController = motionLayout.mFrameArrayList.get(view)) == null) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        return motionController.getPositionKeyframe(viewGroup.getWidth(), viewGroup.getHeight(), f, f2);
    }

    @Override // android.support.constraint.motion.ProxyInterface
    public Boolean getPositionKeyframe(Object obj, Object obj2, float f, float f2, String[] strArr, float[] fArr) {
        if (!(obj instanceof KeyPositionBase)) {
            return false;
        }
        View view = (View) obj2;
        this.mMotionLayout.mFrameArrayList.get(view).positionKeyframe(view, (KeyPositionBase) obj, f, f2, strArr, fArr);
        this.mMotionLayout.rebuildScene();
        this.mMotionLayout.mInTransition = true;
        return true;
    }

    public Object getKeyframe(Object obj, int i, int i2) {
        if (this.mMotionLayout.mScene == null) {
            return null;
        }
        int id = ((View) obj).getId();
        MotionLayout motionLayout = this.mMotionLayout;
        return motionLayout.mScene.getKeyFrame(motionLayout.getContext(), i, id, i2);
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    public void setKeyframe(java.lang.Object r2, java.lang.String r3, java.lang.Object r4) {
        /*
            r1 = this;
            boolean r0 = r2 instanceof android.support.constraint.motion.Key
            if (r0 == 0) goto L13
            android.support.constraint.motion.Key r2 = (android.support.constraint.motion.Key) r2
            r2.setValue(r3, r4)
            android.support.constraint.motion.MotionLayout r2 = r1.mMotionLayout
            r2.rebuildScene()
            android.support.constraint.motion.MotionLayout r2 = r1.mMotionLayout
            r3 = 1
            r2.mInTransition = r3
        L13:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.DesignTool.setKeyframe(java.lang.Object, java.lang.String, java.lang.Object):void");
    }

    @Override // android.support.constraint.motion.ProxyInterface
    public void setAttributes(int i, String str, Object obj, Object obj2) {
        View view = (View) obj;
        HashMap hashMap = (HashMap) obj2;
        int lookUpConstraintId = this.mMotionLayout.lookUpConstraintId(str);
        ConstraintSet constraintSet = this.mMotionLayout.mScene.getConstraintSet(lookUpConstraintId);
        if (constraintSet == null) {
        }
        constraintSet.clear(view.getId());
        SetDimensions(i, constraintSet, view, hashMap, 0);
        SetDimensions(i, constraintSet, view, hashMap, 1);
        Connect(i, constraintSet, view, hashMap, 6, 6);
        Connect(i, constraintSet, view, hashMap, 6, 7);
        Connect(i, constraintSet, view, hashMap, 7, 7);
        Connect(i, constraintSet, view, hashMap, 7, 6);
        Connect(i, constraintSet, view, hashMap, 1, 1);
        Connect(i, constraintSet, view, hashMap, 1, 2);
        Connect(i, constraintSet, view, hashMap, 2, 2);
        Connect(i, constraintSet, view, hashMap, 2, 1);
        Connect(i, constraintSet, view, hashMap, 3, 3);
        Connect(i, constraintSet, view, hashMap, 3, 4);
        Connect(i, constraintSet, view, hashMap, 4, 3);
        Connect(i, constraintSet, view, hashMap, 4, 4);
        Connect(i, constraintSet, view, hashMap, 5, 5);
        SetBias(constraintSet, view, hashMap, 0);
        SetBias(constraintSet, view, hashMap, 1);
        SetAbsolutePositions(i, constraintSet, view, hashMap);
        this.mMotionLayout.updateState(lookUpConstraintId, constraintSet);
        this.mMotionLayout.requestLayout();
    }

    public void dumpConstraintSet(String str) {
        MotionLayout motionLayout = this.mMotionLayout;
        if (motionLayout.mScene == null) {
            motionLayout.mScene = this.mSceneCache;
        }
        int lookUpConstraintId = this.mMotionLayout.lookUpConstraintId(str);
        PrintStream printStream = System.out;
        printStream.println(" dumping  " + str + " (" + lookUpConstraintId + ")");
        try {
            this.mMotionLayout.mScene.getConstraintSet(lookUpConstraintId).dump(this.mMotionLayout.mScene, new int[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
