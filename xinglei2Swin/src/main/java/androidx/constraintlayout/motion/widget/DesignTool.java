package androidx.constraintlayout.motion.widget;

import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R;
import java.io.PrintStream;
import java.util.HashMap;

public class DesignTool implements ProxyInterface {
    private static final boolean DEBUG = false;
    private static final String TAG = "DesignTool";
    static final HashMap<Pair<Integer, Integer>, String> allAttributes = new HashMap();
    static final HashMap<String, String> allMargins = new HashMap();
    private String mLastEndState = null;
    private int mLastEndStateId = -1;
    private String mLastStartState = null;
    private int mLastStartStateId = -1;
    private final MotionLayout mMotionLayout;
    private MotionScene mSceneCache;

    public DesignTool(MotionLayout motionLayout) {
        this.mMotionLayout = motionLayout;
    }

    static {
        HashMap hashMap = allAttributes;
        Integer valueOf = Integer.valueOf(4);
        String str = "layout_constraintBottom_toBottomOf";
        hashMap.put(Pair.create(valueOf, valueOf), str);
        hashMap = allAttributes;
        Integer valueOf2 = Integer.valueOf(3);
        String str2 = "layout_constraintBottom_toTopOf";
        hashMap.put(Pair.create(valueOf, valueOf2), str2);
        String str3 = "layout_constraintTop_toBottomOf";
        allAttributes.put(Pair.create(valueOf2, valueOf), str3);
        hashMap = allAttributes;
        Pair create = Pair.create(valueOf2, valueOf2);
        String str4 = "layout_constraintTop_toTopOf";
        hashMap.put(create, str4);
        hashMap = allAttributes;
        valueOf = Integer.valueOf(6);
        String str5 = "layout_constraintStart_toStartOf";
        hashMap.put(Pair.create(valueOf, valueOf), str5);
        hashMap = allAttributes;
        Integer valueOf3 = Integer.valueOf(7);
        String str6 = "layout_constraintStart_toEndOf";
        hashMap.put(Pair.create(valueOf, valueOf3), str6);
        String str7 = "layout_constraintEnd_toStartOf";
        allAttributes.put(Pair.create(valueOf3, valueOf), str7);
        hashMap = allAttributes;
        create = Pair.create(valueOf3, valueOf3);
        String str8 = "layout_constraintEnd_toEndOf";
        hashMap.put(create, str8);
        hashMap = allAttributes;
        valueOf = Integer.valueOf(1);
        String str9 = "layout_constraintLeft_toLeftOf";
        hashMap.put(Pair.create(valueOf, valueOf), str9);
        hashMap = allAttributes;
        Integer valueOf4 = Integer.valueOf(2);
        hashMap.put(Pair.create(valueOf, valueOf4), "layout_constraintLeft_toRightOf");
        allAttributes.put(Pair.create(valueOf4, valueOf4), "layout_constraintRight_toRightOf");
        allAttributes.put(Pair.create(valueOf4, valueOf), "layout_constraintRight_toLeftOf");
        allAttributes.put(Pair.create(Integer.valueOf(5), Integer.valueOf(5)), "layout_constraintBaseline_toBaselineOf");
        allMargins.put(str, "layout_marginBottom");
        allMargins.put(str2, "layout_marginBottom");
        allMargins.put(str3, "layout_marginTop");
        allMargins.put(str4, "layout_marginTop");
        allMargins.put(str5, "layout_marginStart");
        allMargins.put(str6, "layout_marginStart");
        allMargins.put(str7, "layout_marginEnd");
        allMargins.put(str8, "layout_marginEnd");
        allMargins.put(str9, "layout_marginLeft");
        allMargins.put("layout_constraintLeft_toRightOf", "layout_marginLeft");
        allMargins.put("layout_constraintRight_toRightOf", "layout_marginRight");
        allMargins.put("layout_constraintRight_toLeftOf", "layout_marginRight");
    }

    private static int GetPxFromDp(int i, String str) {
        if (str == null) {
            return 0;
        }
        int indexOf = str.indexOf(100);
        if (indexOf == -1) {
            return 0;
        }
        return (int) (((float) (Integer.valueOf(str.substring(0, indexOf)).intValue() * i)) / 1126170624);
    }

    private static void Connect(int i, ConstraintSet constraintSet, View view, HashMap<String, String> hashMap, int i2, int i3) {
        String str = (String) allAttributes.get(Pair.create(Integer.valueOf(i2), Integer.valueOf(i3)));
        String str2 = (String) hashMap.get(str);
        if (str2 != null) {
            str = (String) allMargins.get(str);
            constraintSet.connect(view.getId(), i2, Integer.parseInt(str2), i3, str != null ? GetPxFromDp(i, (String) hashMap.get(str)) : 0);
        }
    }

    private static void SetBias(ConstraintSet constraintSet, View view, HashMap<String, String> hashMap, int i) {
        String str = (String) hashMap.get(i == 1 ? "layout_constraintVertical_bias" : "layout_constraintHorizontal_bias");
        if (str == null) {
            return;
        }
        if (i == 0) {
            constraintSet.setHorizontalBias(view.getId(), Float.parseFloat(str));
        } else if (i == 1) {
            constraintSet.setVerticalBias(view.getId(), Float.parseFloat(str));
        }
    }

    private static void SetDimensions(int i, ConstraintSet constraintSet, View view, HashMap<String, String> hashMap, int i2) {
        String str = (String) hashMap.get(i2 == 1 ? "layout_height" : "layout_width");
        if (str != null) {
            int i3 = -2;
            if (!str.equalsIgnoreCase("wrap_content")) {
                i3 = GetPxFromDp(i, str);
            }
            if (i2 == 0) {
                constraintSet.constrainWidth(view.getId(), i3);
            } else {
                constraintSet.constrainHeight(view.getId(), i3);
            }
        }
    }

    private static void SetAbsolutePositions(int i, ConstraintSet constraintSet, View view, HashMap<String, String> hashMap) {
        String str = (String) hashMap.get("layout_editor_absoluteX");
        if (str != null) {
            constraintSet.setEditorAbsoluteX(view.getId(), GetPxFromDp(i, str));
        }
        String str2 = (String) hashMap.get("layout_editor_absoluteY");
        if (str2 != null) {
            constraintSet.setEditorAbsoluteY(view.getId(), GetPxFromDp(i, str2));
        }
    }

    public int getAnimationPath(Object obj, float[] fArr, int i) {
        MotionLayout motionLayout = this.mMotionLayout;
        if (motionLayout.mScene == null) {
            return -1;
        }
        MotionController motionController = (MotionController) motionLayout.mFrameArrayList.get(obj);
        if (motionController == null) {
            return null;
        }
        motionController.buildPath(fArr, i);
        return i;
    }

    public void getAnimationRectangles(Object obj, float[] fArr) {
        MotionScene motionScene = this.mMotionLayout.mScene;
        if (motionScene != null) {
            int duration = motionScene.getDuration() / 16;
            MotionController motionController = (MotionController) this.mMotionLayout.mFrameArrayList.get(obj);
            if (motionController != null) {
                motionController.buildRectangles(fArr, duration);
            }
        }
    }

    public int getAnimationKeyFrames(Object obj, float[] fArr) {
        MotionScene motionScene = this.mMotionLayout.mScene;
        if (motionScene == null) {
            return -1;
        }
        int duration = motionScene.getDuration() / 16;
        MotionController motionController = (MotionController) this.mMotionLayout.mFrameArrayList.get(obj);
        if (motionController == null) {
            return null;
        }
        motionController.buildKeyFrames(fArr, null);
        return duration;
    }

    public void setToolPosition(float f) {
        MotionLayout motionLayout = this.mMotionLayout;
        if (motionLayout.mScene == null) {
            motionLayout.mScene = this.mSceneCache;
        }
        this.mMotionLayout.setProgress(f);
        this.mMotionLayout.evaluate(true);
        this.mMotionLayout.requestLayout();
        this.mMotionLayout.invalidate();
    }

    public void setState(String str) {
        if (str == null) {
            str = "motion_base";
        }
        if (this.mLastStartState != str) {
            this.mLastStartState = str;
            this.mLastEndState = null;
            MotionLayout motionLayout = this.mMotionLayout;
            if (motionLayout.mScene == null) {
                motionLayout.mScene = this.mSceneCache;
            }
            str = str != null ? this.mMotionLayout.lookUpConstraintId(str) : R.id.motion_base;
            this.mLastStartStateId = str;
            if (str != null) {
                if (str == this.mMotionLayout.getStartState()) {
                    this.mMotionLayout.setProgress(0.0f);
                } else if (str == this.mMotionLayout.getEndState()) {
                    this.mMotionLayout.setProgress(1.0f);
                } else {
                    this.mMotionLayout.transitionToState(str);
                    this.mMotionLayout.setProgress(1.0f);
                }
            }
            this.mMotionLayout.requestLayout();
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
        }
        int lookUpConstraintId = this.mMotionLayout.lookUpConstraintId(str);
        int lookUpConstraintId2 = this.mMotionLayout.lookUpConstraintId(str2);
        this.mMotionLayout.setTransition(lookUpConstraintId, lookUpConstraintId2);
        this.mLastStartStateId = lookUpConstraintId;
        this.mLastEndStateId = lookUpConstraintId2;
        this.mLastStartState = str;
        this.mLastEndState = str2;
    }

    public void disableAutoTransition(boolean z) {
        this.mMotionLayout.disableAutoTransition(z);
    }

    public long getTransitionTimeMs() {
        return this.mMotionLayout.getTransitionTimeMs();
    }

    public int getKeyFramePositions(Object obj, int[] iArr, float[] fArr) {
        MotionController motionController = (MotionController) this.mMotionLayout.mFrameArrayList.get((View) obj);
        if (motionController == null) {
            return null;
        }
        return motionController.getkeyFramePositions(iArr, fArr);
    }

    public int getKeyFrameInfo(Object obj, int i, int[] iArr) {
        MotionController motionController = (MotionController) this.mMotionLayout.mFrameArrayList.get((View) obj);
        if (motionController == null) {
            return null;
        }
        return motionController.getKeyFrameInfo(i, iArr);
    }

    public float getKeyFramePosition(Object obj, int i, float f, float f2) {
        return ((MotionController) this.mMotionLayout.mFrameArrayList.get((View) obj)).getKeyFrameParameter(i, f, f2);
    }

    public void setKeyFrame(Object obj, int i, String str, Object obj2) {
        MotionScene motionScene = this.mMotionLayout.mScene;
        if (motionScene != null) {
            motionScene.setKeyframe((View) obj, i, str, obj2);
            obj = this.mMotionLayout;
            obj.mTransitionGoalPosition = ((float) i) / 1120403456;
            obj.mTransitionLastPosition = 0;
            obj.rebuildScene();
            this.mMotionLayout.evaluate(1);
        }
    }

    public boolean setKeyFramePosition(Object obj, int i, int i2, float f, float f2) {
        i = this.mMotionLayout;
        if (i.mScene != 0) {
            MotionController motionController = (MotionController) i.mFrameArrayList.get(obj);
            i2 = this.mMotionLayout;
            int i3 = (int) (i2.mTransitionPosition * 100.0f);
            if (motionController != null) {
                View view = (View) obj;
                if (i2.mScene.hasKeyFramePosition(view, i3) != 0) {
                    i2 = motionController.getKeyFrameParameter(2, f, f2);
                    i = motionController.getKeyFrameParameter(5, f, f2);
                    this.mMotionLayout.mScene.setKeyframe(view, i3, "motion:percentX", Float.valueOf(i2));
                    this.mMotionLayout.mScene.setKeyframe(view, i3, "motion:percentY", Float.valueOf(i));
                    this.mMotionLayout.rebuildScene();
                    this.mMotionLayout.evaluate(true);
                    this.mMotionLayout.invalidate();
                    return true;
                }
            }
        }
        return null;
    }

    public void setViewDebug(Object obj, int i) {
        MotionController motionController = (MotionController) this.mMotionLayout.mFrameArrayList.get(obj);
        if (motionController != null) {
            motionController.setDrawPath(i);
            this.mMotionLayout.invalidate();
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int designAccess(int r3, java.lang.String r4, java.lang.Object r5, float[] r6, int r7, float[] r8, int r9) {
        /*
        r2 = this;
        r5 = (android.view.View) r5;
        r6 = 0;
        r7 = -1;
        if (r3 == 0) goto L_0x001a;
    L_0x0006:
        r0 = r2.mMotionLayout;
        r1 = r0.mScene;
        if (r1 != 0) goto L_0x000d;
    L_0x000c:
        return r7;
    L_0x000d:
        if (r5 == 0) goto L_0x0019;
    L_0x000f:
        r0 = r0.mFrameArrayList;
        r5 = r0.get(r5);
        r5 = (androidx.constraintlayout.motion.widget.MotionController) r5;
        if (r5 != 0) goto L_0x001b;
    L_0x0019:
        return r7;
    L_0x001a:
        r5 = r6;
    L_0x001b:
        r0 = 1;
        if (r3 == 0) goto L_0x0052;
    L_0x001e:
        if (r3 == r0) goto L_0x0044;
    L_0x0020:
        r0 = 2;
        if (r3 == r0) goto L_0x0036;
    L_0x0023:
        r6 = 3;
        if (r3 == r6) goto L_0x0027;
    L_0x0026:
        return r7;
    L_0x0027:
        r3 = r2.mMotionLayout;
        r3 = r3.mScene;
        r3 = r3.getDuration();
        r3 = r3 / 16;
        r3 = r5.getAttributeValues(r4, r8, r9);
        return r3;
    L_0x0036:
        r3 = r2.mMotionLayout;
        r3 = r3.mScene;
        r3 = r3.getDuration();
        r3 = r3 / 16;
        r5.buildKeyFrames(r8, r6);
        return r3;
    L_0x0044:
        r3 = r2.mMotionLayout;
        r3 = r3.mScene;
        r3 = r3.getDuration();
        r3 = r3 / 16;
        r5.buildPath(r8, r3);
        return r3;
    L_0x0052:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.DesignTool.designAccess(int, java.lang.String, java.lang.Object, float[], int, float[], int):int");
    }

    public Object getKeyframe(int i, int i2, int i3) {
        ViewGroup viewGroup = this.mMotionLayout;
        MotionScene motionScene = viewGroup.mScene;
        if (motionScene == null) {
            return 0;
        }
        return motionScene.getKeyFrame(viewGroup.getContext(), i, i2, i3);
    }

    public Object getKeyframeAtLocation(Object obj, float f, float f2) {
        View view = (View) obj;
        MotionLayout motionLayout = this.mMotionLayout;
        if (motionLayout.mScene == null) {
            return Integer.valueOf(-1);
        }
        if (view == null) {
            return null;
        }
        MotionController motionController = (MotionController) motionLayout.mFrameArrayList.get(view);
        if (motionController == null) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        return motionController.getPositionKeyframe(viewGroup.getWidth(), viewGroup.getHeight(), f, f2);
    }

    public Boolean getPositionKeyframe(Object obj, Object obj2, float f, float f2, String[] strArr, float[] fArr) {
        if (!(obj instanceof KeyPositionBase)) {
            return Boolean.valueOf(null);
        }
        View view = (View) obj2;
        ((MotionController) this.mMotionLayout.mFrameArrayList.get(view)).positionKeyframe(view, (KeyPositionBase) obj, f, f2, strArr, fArr);
        this.mMotionLayout.rebuildScene();
        this.mMotionLayout.mInTransition = true;
        return Boolean.valueOf(true);
    }

    public Object getKeyframe(Object obj, int i, int i2) {
        if (this.mMotionLayout.mScene == null) {
            return null;
        }
        obj = ((View) obj).getId();
        ViewGroup viewGroup = this.mMotionLayout;
        return viewGroup.mScene.getKeyFrame(viewGroup.getContext(), i, obj, i2);
    }

    public void setKeyframe(Object obj, String str, Object obj2) {
        if (obj instanceof Key) {
            ((Key) obj).setValue(str, obj2);
            this.mMotionLayout.rebuildScene();
            this.mMotionLayout.mInTransition = true;
        }
    }

    public void setAttributes(int i, String str, Object obj, Object obj2) {
        View view = (View) obj;
        HashMap hashMap = (HashMap) obj2;
        str = this.mMotionLayout.lookUpConstraintId(str);
        ConstraintSet constraintSet = this.mMotionLayout.mScene.getConstraintSet(str);
        if (constraintSet != null) {
            constraintSet.clear(view.getId());
            SetDimensions(i, constraintSet, view, hashMap, 0);
            SetDimensions(i, constraintSet, view, hashMap, 1);
            int i2 = i;
            ConstraintSet constraintSet2 = constraintSet;
            View view2 = view;
            HashMap hashMap2 = hashMap;
            Connect(i2, constraintSet2, view2, hashMap2, 6, 6);
            Connect(i2, constraintSet2, view2, hashMap2, 6, 7);
            Connect(i2, constraintSet2, view2, hashMap2, 7, 7);
            Connect(i2, constraintSet2, view2, hashMap2, 7, 6);
            Connect(i2, constraintSet2, view2, hashMap2, 1, 1);
            Connect(i2, constraintSet2, view2, hashMap2, 1, 2);
            Connect(i2, constraintSet2, view2, hashMap2, 2, 2);
            Connect(i2, constraintSet2, view2, hashMap2, 2, 1);
            Connect(i2, constraintSet2, view2, hashMap2, 3, 3);
            Connect(i2, constraintSet2, view2, hashMap2, 3, 4);
            Connect(i2, constraintSet2, view2, hashMap2, 4, 3);
            Connect(i2, constraintSet2, view2, hashMap2, 4, 4);
            Connect(i2, constraintSet2, view2, hashMap2, 5, 5);
            SetBias(constraintSet, view, hashMap, 0);
            SetBias(constraintSet, view, hashMap, 1);
            SetAbsolutePositions(i, constraintSet, view, hashMap);
            this.mMotionLayout.updateState(str, constraintSet);
            this.mMotionLayout.requestLayout();
        }
    }

    public void dumpConstraintSet(String str) {
        MotionLayout motionLayout = this.mMotionLayout;
        if (motionLayout.mScene == null) {
            motionLayout.mScene = this.mSceneCache;
        }
        int lookUpConstraintId = this.mMotionLayout.lookUpConstraintId(str);
        PrintStream printStream = System.out;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" dumping  ");
        stringBuilder.append(str);
        stringBuilder.append(" (");
        stringBuilder.append(lookUpConstraintId);
        stringBuilder.append(")");
        printStream.println(stringBuilder.toString());
        try {
            this.mMotionLayout.mScene.getConstraintSet(lookUpConstraintId).dump(this.mMotionLayout.mScene, new int[0]);
        } catch (String str2) {
            str2.printStackTrace();
        }
    }
}
