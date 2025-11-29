package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;
import androidx.collection.SimpleArrayMap;
import com.transitionseverywhere.utils.AnimatorUtils;
import com.transitionseverywhere.utils.ViewUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;

@TargetApi(14)
public abstract class Transition implements Cloneable {
    protected static final boolean DBG = false;
    private static final int[] DEFAULT_MATCH_ORDER = new int[]{2, 1, 3, 4};
    private static final String LOG_TAG = "Transition";
    private static final int MATCH_FIRST = 1;
    public static final int MATCH_ID = 3;
    private static final String MATCH_ID_STR = "id";
    public static final int MATCH_INSTANCE = 1;
    private static final String MATCH_INSTANCE_STR = "instance";
    public static final int MATCH_ITEM_ID = 4;
    private static final String MATCH_ITEM_ID_STR = "itemId";
    private static final int MATCH_LAST = 4;
    public static final int MATCH_NAME = 2;
    private static final String MATCH_NAME_STR = "name";
    private static final String MATCH_VIEW_NAME_STR = "viewName";
    private static final ThreadLocal<ArrayMap<Animator, AnimationInfo>> sRunningAnimators = new ThreadLocal();
    ArrayList<Animator> mAnimators = new ArrayList();
    boolean mCanRemoveViews = false;
    private ArrayList<Animator> mCurrentAnimators = new ArrayList();
    long mDuration = -1;
    private TransitionValuesMaps mEndValues = new TransitionValuesMaps();
    ArrayList<TransitionValues> mEndValuesList;
    private boolean mEnded = false;
    EpicenterCallback mEpicenterCallback;
    TimeInterpolator mInterpolator = null;
    ArrayList<TransitionListener> mListeners = null;
    int[] mMatchOrder = DEFAULT_MATCH_ORDER;
    private String mName = getClass().getName();
    ArrayMap<String, String> mNameOverrides;
    int mNumInstances = 0;
    TransitionSet mParent = null;
    PathMotion mPathMotion = PathMotion.STRAIGHT_PATH_MOTION;
    boolean mPaused = false;
    TransitionPropagation mPropagation;
    ViewGroup mSceneRoot = null;
    long mStartDelay = -1;
    private TransitionValuesMaps mStartValues = new TransitionValuesMaps();
    ArrayList<TransitionValues> mStartValuesList;
    ArrayList<View> mTargetChildExcludes = null;
    ArrayList<View> mTargetExcludes = null;
    ArrayList<Integer> mTargetIdChildExcludes = null;
    ArrayList<Integer> mTargetIdExcludes = null;
    ArrayList<Integer> mTargetIds = new ArrayList();
    ArrayList<String> mTargetNameExcludes = null;
    ArrayList<String> mTargetNames = null;
    ArrayList<Class> mTargetTypeChildExcludes = null;
    ArrayList<Class> mTargetTypeExcludes = null;
    ArrayList<Class> mTargetTypes = null;
    ArrayList<View> mTargets = new ArrayList();

    public interface TransitionListener {
        void onTransitionCancel(Transition transition);

        void onTransitionEnd(Transition transition);

        void onTransitionPause(Transition transition);

        void onTransitionResume(Transition transition);

        void onTransitionStart(Transition transition);
    }

    public static class TransitionListenerAdapter implements TransitionListener {
        public void onTransitionCancel(Transition transition) {
        }

        public void onTransitionEnd(Transition transition) {
        }

        public void onTransitionPause(Transition transition) {
        }

        public void onTransitionResume(Transition transition) {
        }

        public void onTransitionStart(Transition transition) {
        }
    }

    public static class AnimationInfo {
        String name;
        Transition transition;
        TransitionValues values;
        public View view;
        Object windowId;

        AnimationInfo(View view, String str, Transition transition, Object obj, TransitionValues transitionValues) {
            this.view = view;
            this.name = str;
            this.values = transitionValues;
            this.windowId = obj;
            this.transition = transition;
        }
    }

    private static class ArrayListManager {
        private ArrayListManager() {
        }

        static <T> ArrayList<T> add(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (!arrayList.contains(t)) {
                arrayList.add(t);
            }
            return arrayList;
        }

        static <T> ArrayList<T> remove(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                return arrayList;
            }
            arrayList.remove(t);
            return arrayList.isEmpty() != null ? null : arrayList;
        }
    }

    public static abstract class EpicenterCallback {
        public abstract Rect onGetEpicenter(Transition transition);
    }

    private static boolean isValidMatch(int i) {
        return i >= 1 && i <= 4;
    }

    public abstract void captureEndValues(TransitionValues transitionValues);

    public abstract void captureStartValues(TransitionValues transitionValues);

    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return null;
    }

    public void forceVisibility(int i, boolean z) {
    }

    public String[] getTransitionProperties() {
        return null;
    }

    public Transition(Context context, AttributeSet attributeSet) {
        attributeSet = context.obtainStyledAttributes(attributeSet, R.styleable.Transition);
        long j = (long) attributeSet.getInt(R.styleable.Transition_duration, -1);
        if (j >= 0) {
            setDuration(j);
        } else {
            j = (long) attributeSet.getInt(R.styleable.Transition_android_duration, -1);
            if (j >= 0) {
                setDuration(j);
            }
        }
        long j2 = (long) attributeSet.getInt(R.styleable.Transition_startDelay, -1);
        if (j2 > 0) {
            setStartDelay(j2);
        }
        int resourceId = attributeSet.getResourceId(R.styleable.Transition_interpolator, 0);
        if (resourceId > 0) {
            setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
        } else {
            resourceId = attributeSet.getResourceId(R.styleable.Transition_android_interpolator, 0);
            if (resourceId > 0) {
                setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
            }
        }
        context = attributeSet.getString(R.styleable.Transition_matchOrder);
        if (context != null) {
            setMatchOrder(parseMatchOrder(context));
        }
        attributeSet.recycle();
    }

    private static int[] parseMatchOrder(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        str = new int[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String trim = stringTokenizer.nextToken().trim();
            if ("id".equalsIgnoreCase(trim)) {
                str[i] = 3;
            } else if (MATCH_INSTANCE_STR.equalsIgnoreCase(trim)) {
                str[i] = 1;
            } else if ("name".equalsIgnoreCase(trim)) {
                str[i] = 2;
            } else if (MATCH_VIEW_NAME_STR.equalsIgnoreCase(trim)) {
                str[i] = 2;
            } else if (MATCH_ITEM_ID_STR.equalsIgnoreCase(trim)) {
                str[i] = 4;
            } else if (trim.isEmpty()) {
                trim = new int[(str.length - 1)];
                System.arraycopy(str, 0, trim, 0, i);
                i--;
                str = trim;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unknown match type in matchOrder: '");
                stringBuilder.append(trim);
                stringBuilder.append("'");
                throw new InflateException(stringBuilder.toString());
            }
            i++;
        }
        return str;
    }

    public Transition setDuration(long j) {
        this.mDuration = j;
        return this;
    }

    public long getDuration() {
        return this.mDuration;
    }

    public Transition setStartDelay(long j) {
        this.mStartDelay = j;
        return this;
    }

    public long getStartDelay() {
        return this.mStartDelay;
    }

    public Transition setInterpolator(TimeInterpolator timeInterpolator) {
        this.mInterpolator = timeInterpolator;
        return this;
    }

    public TimeInterpolator getInterpolator() {
        return this.mInterpolator;
    }

    public Transition setMatchOrder(int... iArr) {
        if (iArr != null) {
            if (iArr.length != 0) {
                int i = 0;
                while (i < iArr.length) {
                    if (!isValidMatch(iArr[i])) {
                        throw new IllegalArgumentException("matches contains invalid value");
                    } else if (alreadyContains(iArr, i)) {
                        throw new IllegalArgumentException("matches contains a duplicate value");
                    } else {
                        i++;
                    }
                }
                this.mMatchOrder = (int[]) iArr.clone();
                return this;
            }
        }
        this.mMatchOrder = DEFAULT_MATCH_ORDER;
        return this;
    }

    private static boolean alreadyContains(int[] iArr, int i) {
        int i2 = iArr[i];
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] == i2) {
                return 1;
            }
        }
        return false;
    }

    private void matchInstances(ArrayMap<View, TransitionValues> arrayMap, ArrayMap<View, TransitionValues> arrayMap2) {
        for (int size = arrayMap.size() - 1; size >= 0; size--) {
            View view = (View) arrayMap.keyAt(size);
            if (view != null && isValidTarget(view)) {
                TransitionValues transitionValues = (TransitionValues) arrayMap2.remove(view);
                if (transitionValues != null) {
                    View view2 = transitionValues.view;
                    if (view2 != null && isValidTarget(view2)) {
                        this.mStartValuesList.add((TransitionValues) arrayMap.removeAt(size));
                        this.mEndValuesList.add(transitionValues);
                    }
                }
            }
        }
    }

    private void matchItemIds(ArrayMap<View, TransitionValues> arrayMap, ArrayMap<View, TransitionValues> arrayMap2, LongSparseArray<View> longSparseArray, LongSparseArray<View> longSparseArray2) {
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            View view = (View) longSparseArray.valueAt(i);
            if (view != null && isValidTarget(view)) {
                View view2 = (View) longSparseArray2.get(longSparseArray.keyAt(i));
                if (view2 != null && isValidTarget(view2)) {
                    TransitionValues transitionValues = (TransitionValues) arrayMap.get(view);
                    TransitionValues transitionValues2 = (TransitionValues) arrayMap2.get(view2);
                    if (!(transitionValues == null || transitionValues2 == null)) {
                        this.mStartValuesList.add(transitionValues);
                        this.mEndValuesList.add(transitionValues2);
                        arrayMap.remove(view);
                        arrayMap2.remove(view2);
                    }
                }
            }
        }
    }

    private void matchIds(ArrayMap<View, TransitionValues> arrayMap, ArrayMap<View, TransitionValues> arrayMap2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View view = (View) sparseArray.valueAt(i);
            if (view != null && isValidTarget(view)) {
                View view2 = (View) sparseArray2.get(sparseArray.keyAt(i));
                if (view2 != null && isValidTarget(view2)) {
                    TransitionValues transitionValues = (TransitionValues) arrayMap.get(view);
                    TransitionValues transitionValues2 = (TransitionValues) arrayMap2.get(view2);
                    if (!(transitionValues == null || transitionValues2 == null)) {
                        this.mStartValuesList.add(transitionValues);
                        this.mEndValuesList.add(transitionValues2);
                        arrayMap.remove(view);
                        arrayMap2.remove(view2);
                    }
                }
            }
        }
    }

    private void matchNames(ArrayMap<View, TransitionValues> arrayMap, ArrayMap<View, TransitionValues> arrayMap2, ArrayMap<String, View> arrayMap3, ArrayMap<String, View> arrayMap4) {
        int size = arrayMap3.size();
        for (int i = 0; i < size; i++) {
            View view = (View) arrayMap3.valueAt(i);
            if (view != null && isValidTarget(view)) {
                View view2 = (View) arrayMap4.get(arrayMap3.keyAt(i));
                if (view2 != null && isValidTarget(view2)) {
                    TransitionValues transitionValues = (TransitionValues) arrayMap.get(view);
                    TransitionValues transitionValues2 = (TransitionValues) arrayMap2.get(view2);
                    if (!(transitionValues == null || transitionValues2 == null)) {
                        this.mStartValuesList.add(transitionValues);
                        this.mEndValuesList.add(transitionValues2);
                        arrayMap.remove(view);
                        arrayMap2.remove(view2);
                    }
                }
            }
        }
    }

    private void addUnmatched(ArrayMap<View, TransitionValues> arrayMap, ArrayMap<View, TransitionValues> arrayMap2) {
        for (int i = 0; i < arrayMap.size(); i++) {
            this.mStartValuesList.add(arrayMap.valueAt(i));
            this.mEndValuesList.add(null);
        }
        for (int i2 = 0; i2 < arrayMap2.size(); i2++) {
            this.mEndValuesList.add(arrayMap2.valueAt(i2));
            this.mStartValuesList.add(null);
        }
    }

    private void matchStartAndEnd(TransitionValuesMaps transitionValuesMaps, TransitionValuesMaps transitionValuesMaps2) {
        ArrayMap arrayMap = new ArrayMap(transitionValuesMaps.viewValues);
        ArrayMap arrayMap2 = new ArrayMap(transitionValuesMaps2.viewValues);
        int i = 0;
        while (true) {
            int[] iArr = this.mMatchOrder;
            if (i < iArr.length) {
                int i2 = iArr[i];
                if (i2 == 1) {
                    matchInstances(arrayMap, arrayMap2);
                } else if (i2 == 2) {
                    matchNames(arrayMap, arrayMap2, transitionValuesMaps.nameValues, transitionValuesMaps2.nameValues);
                } else if (i2 == 3) {
                    matchIds(arrayMap, arrayMap2, transitionValuesMaps.idValues, transitionValuesMaps2.idValues);
                } else if (i2 == 4) {
                    matchItemIds(arrayMap, arrayMap2, transitionValuesMaps.itemIdValues, transitionValuesMaps2.itemIdValues);
                }
                i++;
            } else {
                addUnmatched(arrayMap, arrayMap2);
                return;
            }
        }
    }

    protected void createAnimators(ViewGroup viewGroup, TransitionValuesMaps transitionValuesMaps, TransitionValuesMaps transitionValuesMaps2, ArrayList<TransitionValues> arrayList, ArrayList<TransitionValues> arrayList2) {
        ViewGroup viewGroup2 = viewGroup;
        SimpleArrayMap runningAnimators = getRunningAnimators();
        this.mAnimators.size();
        SparseArray sparseArray = new SparseArray();
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        int i = 0;
        while (i < size) {
            int i2;
            int i3;
            TransitionValues transitionValues = (TransitionValues) arrayList.get(i);
            TransitionValues transitionValues2 = (TransitionValues) arrayList2.get(i);
            if (!(transitionValues == null || transitionValues.targetedTransitions.contains(r7))) {
                transitionValues = null;
            }
            if (!(transitionValues2 == null || transitionValues2.targetedTransitions.contains(r7))) {
                transitionValues2 = null;
            }
            if (!(transitionValues == null && transitionValues2 == null)) {
                Object obj;
                Animator createAnimator;
                View view;
                String[] transitionProperties;
                TransitionValues transitionValues3;
                Animator animator;
                TransitionValues transitionValues4;
                Object obj2;
                TransitionPropagation transitionPropagation;
                long startDelay;
                long j2;
                if (!(transitionValues == null || transitionValues2 == null)) {
                    if (!isTransitionRequired(transitionValues, transitionValues2)) {
                        obj = null;
                        if (obj != null) {
                            createAnimator = createAnimator(viewGroup2, transitionValues, transitionValues2);
                            if (createAnimator != null) {
                                if (transitionValues2 == null) {
                                    view = transitionValues2.view;
                                    transitionProperties = getTransitionProperties();
                                    if (view != null || transitionProperties == null || transitionProperties.length <= 0) {
                                        i2 = size;
                                        i3 = i;
                                        createAnimator = createAnimator;
                                        transitionValues3 = null;
                                    } else {
                                        transitionValues3 = new TransitionValues();
                                        transitionValues3.view = view;
                                        animator = createAnimator;
                                        i2 = size;
                                        transitionValues4 = (TransitionValues) transitionValuesMaps2.viewValues.get(view);
                                        if (transitionValues4 != null) {
                                            size = 0;
                                            while (size < transitionProperties.length) {
                                                i3 = i;
                                                TransitionValues transitionValues5 = transitionValues4;
                                                transitionValues3.values.put(transitionProperties[size], transitionValues4.values.get(transitionProperties[size]));
                                                size++;
                                                ArrayList<TransitionValues> arrayList3 = arrayList2;
                                                i = i3;
                                                transitionValues4 = transitionValues5;
                                            }
                                        }
                                        i3 = i;
                                        synchronized (sRunningAnimators) {
                                            int size2 = runningAnimators.size();
                                            for (size = 0; size < size2; size++) {
                                                AnimationInfo animationInfo = (AnimationInfo) runningAnimators.get((Animator) runningAnimators.keyAt(size));
                                                if (animationInfo.values != null && animationInfo.view == view && (((animationInfo.name == null && getName() == null) || (animationInfo.name != null && animationInfo.name.equals(getName()))) && animationInfo.values.equals(transitionValues3))) {
                                                    animator = null;
                                                    break;
                                                }
                                            }
                                        }
                                        createAnimator = animator;
                                    }
                                    obj2 = createAnimator;
                                    transitionValues4 = transitionValues3;
                                } else {
                                    animator = createAnimator;
                                    i2 = size;
                                    i3 = i;
                                    view = transitionValues.view;
                                    obj2 = animator;
                                    transitionValues4 = null;
                                }
                                if (obj2 != null) {
                                    transitionPropagation = r7.mPropagation;
                                    if (transitionPropagation != null) {
                                        startDelay = transitionPropagation.getStartDelay(viewGroup2, r7, transitionValues, transitionValues2);
                                        sparseArray.put(r7.mAnimators.size(), Long.valueOf(startDelay));
                                        j = Math.min(startDelay, j);
                                    }
                                    j2 = j;
                                    runningAnimators.put(obj2, new AnimationInfo(view, getName(), this, ViewUtils.getWindowId(viewGroup), transitionValues4));
                                    r7.mAnimators.add(obj2);
                                    j = j2;
                                }
                                i = i3 + 1;
                                size = i2;
                            }
                        }
                    }
                }
                obj = 1;
                if (obj != null) {
                    createAnimator = createAnimator(viewGroup2, transitionValues, transitionValues2);
                    if (createAnimator != null) {
                        if (transitionValues2 == null) {
                            animator = createAnimator;
                            i2 = size;
                            i3 = i;
                            view = transitionValues.view;
                            obj2 = animator;
                            transitionValues4 = null;
                        } else {
                            view = transitionValues2.view;
                            transitionProperties = getTransitionProperties();
                            if (view != null) {
                            }
                            i2 = size;
                            i3 = i;
                            createAnimator = createAnimator;
                            transitionValues3 = null;
                            obj2 = createAnimator;
                            transitionValues4 = transitionValues3;
                        }
                        if (obj2 != null) {
                            transitionPropagation = r7.mPropagation;
                            if (transitionPropagation != null) {
                                startDelay = transitionPropagation.getStartDelay(viewGroup2, r7, transitionValues, transitionValues2);
                                sparseArray.put(r7.mAnimators.size(), Long.valueOf(startDelay));
                                j = Math.min(startDelay, j);
                            }
                            j2 = j;
                            runningAnimators.put(obj2, new AnimationInfo(view, getName(), this, ViewUtils.getWindowId(viewGroup), transitionValues4));
                            r7.mAnimators.add(obj2);
                            j = j2;
                        }
                        i = i3 + 1;
                        size = i2;
                    }
                }
            }
            i2 = size;
            i3 = i;
            i = i3 + 1;
            size = i2;
        }
        if (sparseArray.size() != 0) {
            for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                Animator animator2 = (Animator) r7.mAnimators.get(sparseArray.keyAt(i4));
                animator2.setStartDelay((((Long) sparseArray.valueAt(i4)).longValue() - j) + animator2.getStartDelay());
            }
        }
    }

    boolean isValidTarget(View view) {
        if (view == null) {
            return false;
        }
        int id = view.getId();
        ArrayList arrayList = this.mTargetIdExcludes;
        if (arrayList != null && arrayList.contains(Integer.valueOf(id))) {
            return false;
        }
        arrayList = this.mTargetExcludes;
        if (arrayList != null && arrayList.contains(view)) {
            return false;
        }
        arrayList = this.mTargetTypeExcludes;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((Class) this.mTargetTypeExcludes.get(i)).isInstance(view)) {
                    return false;
                }
            }
        }
        String transitionName = ViewUtils.getTransitionName(view);
        ArrayList arrayList2 = this.mTargetNameExcludes;
        if (arrayList2 != null && transitionName != null && arrayList2.contains(transitionName)) {
            return false;
        }
        if (this.mTargetIds.size() == 0 && this.mTargets.size() == 0) {
            arrayList2 = this.mTargetTypes;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                arrayList2 = this.mTargetNames;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    return true;
                }
            }
        }
        if (!this.mTargetIds.contains(Integer.valueOf(id))) {
            if (!this.mTargets.contains(view)) {
                ArrayList arrayList3 = this.mTargetNames;
                if (arrayList3 != null && arrayList3.contains(transitionName)) {
                    return true;
                }
                if (this.mTargetTypes != null) {
                    for (id = 0; id < this.mTargetTypes.size(); id++) {
                        if (((Class) this.mTargetTypes.get(id)).isInstance(view)) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    private static ArrayMap<Animator, AnimationInfo> getRunningAnimators() {
        ArrayMap<Animator, AnimationInfo> arrayMap = (ArrayMap) sRunningAnimators.get();
        if (arrayMap != null) {
            return arrayMap;
        }
        arrayMap = new ArrayMap();
        sRunningAnimators.set(arrayMap);
        return arrayMap;
    }

    protected void runAnimators() {
        start();
        SimpleArrayMap runningAnimators = getRunningAnimators();
        Iterator it = this.mAnimators.iterator();
        while (it.hasNext()) {
            Animator animator = (Animator) it.next();
            if (runningAnimators.containsKey(animator)) {
                start();
                runAnimator(animator, runningAnimators);
            }
        }
        this.mAnimators.clear();
        end();
    }

    private void runAnimator(Animator animator, final ArrayMap<Animator, AnimationInfo> arrayMap) {
        if (animator != null) {
            animator.addListener(new AnimatorListenerAdapter() {
                public void onAnimationStart(Animator animator) {
                    Transition.this.mCurrentAnimators.add(animator);
                }

                public void onAnimationEnd(Animator animator) {
                    arrayMap.remove(animator);
                    Transition.this.mCurrentAnimators.remove(animator);
                }
            });
            animate(animator);
        }
    }

    public Transition addTarget(int i) {
        if (i > 0) {
            this.mTargetIds.add(Integer.valueOf(i));
        }
        return this;
    }

    public Transition addTarget(String str) {
        if (str != null) {
            if (this.mTargetNames == null) {
                this.mTargetNames = new ArrayList();
            }
            this.mTargetNames.add(str);
        }
        return this;
    }

    public Transition addTarget(Class cls) {
        if (cls != null) {
            if (this.mTargetTypes == null) {
                this.mTargetTypes = new ArrayList();
            }
            this.mTargetTypes.add(cls);
        }
        return this;
    }

    public Transition removeTarget(String str) {
        if (str != null) {
            ArrayList arrayList = this.mTargetNames;
            if (arrayList != null) {
                arrayList.remove(str);
            }
        }
        return this;
    }

    public Transition removeTarget(int i) {
        if (i > 0) {
            this.mTargetIds.remove(Integer.valueOf(i));
        }
        return this;
    }

    public Transition excludeTarget(int i, boolean z) {
        if (i >= 0) {
            this.mTargetIdExcludes = excludeObject(this.mTargetIdExcludes, Integer.valueOf(i), z);
        }
        return this;
    }

    public Transition excludeTarget(String str, boolean z) {
        this.mTargetNameExcludes = excludeObject(this.mTargetNameExcludes, str, z);
        return this;
    }

    public Transition excludeChildren(int i, boolean z) {
        if (i >= 0) {
            this.mTargetIdChildExcludes = excludeObject(this.mTargetIdChildExcludes, Integer.valueOf(i), z);
        }
        return this;
    }

    public Transition excludeTarget(View view, boolean z) {
        this.mTargetExcludes = excludeObject(this.mTargetExcludes, view, z);
        return this;
    }

    public Transition excludeChildren(View view, boolean z) {
        this.mTargetChildExcludes = excludeObject(this.mTargetChildExcludes, view, z);
        return this;
    }

    private static <T> ArrayList<T> excludeObject(ArrayList<T> arrayList, T t, boolean z) {
        if (t == null) {
            return arrayList;
        }
        if (z) {
            return ArrayListManager.add(arrayList, t);
        }
        return ArrayListManager.remove(arrayList, t);
    }

    public Transition excludeTarget(Class cls, boolean z) {
        this.mTargetTypeExcludes = excludeObject(this.mTargetTypeExcludes, cls, z);
        return this;
    }

    public Transition excludeChildren(Class cls, boolean z) {
        this.mTargetTypeChildExcludes = excludeObject(this.mTargetTypeChildExcludes, cls, z);
        return this;
    }

    public Transition addTarget(View view) {
        this.mTargets.add(view);
        return this;
    }

    public Transition removeTarget(View view) {
        if (view != null) {
            this.mTargets.remove(view);
        }
        return this;
    }

    public Transition removeTarget(Class cls) {
        if (cls != null) {
            this.mTargetTypes.remove(cls);
        }
        return this;
    }

    public List<Integer> getTargetIds() {
        return this.mTargetIds;
    }

    public List<View> getTargets() {
        return this.mTargets;
    }

    public List<String> getTargetNames() {
        return this.mTargetNames;
    }

    public List<String> getTargetViewNames() {
        return this.mTargetNames;
    }

    public List<Class> getTargetTypes() {
        return this.mTargetTypes;
    }

    void captureValues(ViewGroup viewGroup, boolean z) {
        int i;
        View view;
        int i2;
        clearValues(z);
        if (this.mTargetIds.size() > 0 || this.mTargets.size() > 0) {
            ArrayList arrayList = this.mTargetNames;
            if (arrayList == null || arrayList.isEmpty()) {
                arrayList = this.mTargetTypes;
                if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                    }
                }
                for (i = 0; i < this.mTargetIds.size(); i++) {
                    View findViewById = viewGroup.findViewById(((Integer) this.mTargetIds.get(i)).intValue());
                    if (findViewById != null) {
                        TransitionValues transitionValues = new TransitionValues();
                        transitionValues.view = findViewById;
                        if (z) {
                            captureStartValues(transitionValues);
                        } else {
                            captureEndValues(transitionValues);
                        }
                        transitionValues.targetedTransitions.add(this);
                        capturePropagationValues(transitionValues);
                        if (z) {
                            addViewValues(this.mStartValues, findViewById, transitionValues);
                        } else {
                            addViewValues(this.mEndValues, findViewById, transitionValues);
                        }
                    }
                }
                for (viewGroup = null; viewGroup < this.mTargets.size(); viewGroup++) {
                    view = (View) this.mTargets.get(viewGroup);
                    TransitionValues transitionValues2 = new TransitionValues();
                    transitionValues2.view = view;
                    if (z) {
                        captureStartValues(transitionValues2);
                    } else {
                        captureEndValues(transitionValues2);
                    }
                    transitionValues2.targetedTransitions.add(this);
                    capturePropagationValues(transitionValues2);
                    if (z) {
                        addViewValues(this.mStartValues, view, transitionValues2);
                    } else {
                        addViewValues(this.mEndValues, view, transitionValues2);
                    }
                }
                if (!z) {
                    viewGroup = this.mNameOverrides;
                    if (viewGroup != null) {
                        viewGroup = viewGroup.size();
                        z = new ArrayList(viewGroup);
                        for (i = 0; i < viewGroup; i++) {
                            z.add(this.mStartValues.nameValues.remove((String) this.mNameOverrides.keyAt(i)));
                        }
                        for (i2 = 0; i2 < viewGroup; i2++) {
                            view = (View) z.get(i2);
                            if (view != null) {
                                this.mStartValues.nameValues.put((String) this.mNameOverrides.valueAt(i2), view);
                            }
                        }
                    }
                }
            }
        }
        captureHierarchy(viewGroup, z);
        if (!z) {
            viewGroup = this.mNameOverrides;
            if (viewGroup != null) {
                viewGroup = viewGroup.size();
                z = new ArrayList(viewGroup);
                for (i = 0; i < viewGroup; i++) {
                    z.add(this.mStartValues.nameValues.remove((String) this.mNameOverrides.keyAt(i)));
                }
                for (i2 = 0; i2 < viewGroup; i2++) {
                    view = (View) z.get(i2);
                    if (view != null) {
                        this.mStartValues.nameValues.put((String) this.mNameOverrides.valueAt(i2), view);
                    }
                }
            }
        }
    }

    static void addViewValues(TransitionValuesMaps transitionValuesMaps, View view, TransitionValues transitionValues) {
        transitionValuesMaps.viewValues.put(view, transitionValues);
        transitionValues = view.getId();
        if (transitionValues >= null) {
            if (transitionValuesMaps.idValues.indexOfKey(transitionValues) >= 0) {
                transitionValuesMaps.idValues.put(transitionValues, null);
            } else {
                transitionValuesMaps.idValues.put(transitionValues, view);
            }
        }
        transitionValues = ViewUtils.getTransitionName(view);
        if (transitionValues != null) {
            if (transitionValuesMaps.nameValues.containsKey(transitionValues)) {
                transitionValuesMaps.nameValues.put(transitionValues, null);
            } else {
                transitionValuesMaps.nameValues.put(transitionValues, view);
            }
        }
        if ((view.getParent() instanceof ListView) != null) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (transitionValuesMaps.itemIdValues.indexOfKey(itemIdAtPosition) >= null) {
                    view = (View) transitionValuesMaps.itemIdValues.get(itemIdAtPosition);
                    if (view != null) {
                        ViewUtils.setHasTransientState(view, null);
                        transitionValuesMaps.itemIdValues.put(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                ViewUtils.setHasTransientState(view, true);
                transitionValuesMaps.itemIdValues.put(itemIdAtPosition, view);
            }
        }
    }

    void clearValues(boolean z) {
        if (z) {
            this.mStartValues.viewValues.clear();
            this.mStartValues.idValues.clear();
            this.mStartValues.itemIdValues.clear();
            this.mStartValues.nameValues.clear();
            this.mStartValuesList = null;
            return;
        }
        this.mEndValues.viewValues.clear();
        this.mEndValues.idValues.clear();
        this.mEndValues.itemIdValues.clear();
        this.mEndValues.nameValues.clear();
        this.mEndValuesList = null;
    }

    private void captureHierarchy(View view, boolean z) {
        if (view != null) {
            int id = view.getId();
            ArrayList arrayList = this.mTargetIdExcludes;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                arrayList = this.mTargetExcludes;
                if (arrayList == null || !arrayList.contains(view)) {
                    int size;
                    arrayList = this.mTargetTypeExcludes;
                    if (arrayList != null) {
                        size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            if (!((Class) this.mTargetTypeExcludes.get(i)).isInstance(view)) {
                                i++;
                            } else {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        TransitionValues transitionValues = new TransitionValues();
                        transitionValues.view = view;
                        if (z) {
                            captureStartValues(transitionValues);
                        } else {
                            captureEndValues(transitionValues);
                        }
                        transitionValues.targetedTransitions.add(this);
                        capturePropagationValues(transitionValues);
                        if (z) {
                            addViewValues(this.mStartValues, view, transitionValues);
                        } else {
                            addViewValues(this.mEndValues, view, transitionValues);
                        }
                    }
                    if (view instanceof ViewGroup) {
                        arrayList = this.mTargetIdChildExcludes;
                        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                            ArrayList arrayList2 = this.mTargetChildExcludes;
                            if (arrayList2 == null || !arrayList2.contains(view)) {
                                arrayList2 = this.mTargetTypeChildExcludes;
                                if (arrayList2 != null) {
                                    id = arrayList2.size();
                                    size = 0;
                                    while (size < id) {
                                        if (!((Class) this.mTargetTypeChildExcludes.get(size)).isInstance(view)) {
                                            size++;
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                                    captureHierarchy(viewGroup.getChildAt(i2), z);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public TransitionValues getTransitionValues(View view, boolean z) {
        Transition transition = this.mParent;
        if (transition != null) {
            return transition.getTransitionValues(view, z);
        }
        return (TransitionValues) (z ? this.mStartValues : this.mEndValues).viewValues.get(view);
    }

    TransitionValues getMatchedTransitionValues(View view, boolean z) {
        Transition transition = this.mParent;
        if (transition != null) {
            return transition.getMatchedTransitionValues(view, z);
        }
        ArrayList arrayList = z ? this.mStartValuesList : this.mEndValuesList;
        TransitionValues transitionValues = null;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            TransitionValues transitionValues2 = (TransitionValues) arrayList.get(i2);
            if (transitionValues2 == null) {
                return null;
            }
            if (transitionValues2.view == view) {
                i = i2;
                break;
            }
        }
        if (i >= 0) {
            transitionValues = (TransitionValues) (z ? this.mEndValuesList : this.mStartValuesList).get(i);
        }
        return transitionValues;
    }

    public void pause(View view) {
        if (!this.mEnded) {
            synchronized (sRunningAnimators) {
                SimpleArrayMap runningAnimators = getRunningAnimators();
                int size = runningAnimators.size();
                if (view != null) {
                    view = ViewUtils.getWindowId(view);
                    for (size--; size >= 0; size--) {
                        AnimationInfo animationInfo = (AnimationInfo) runningAnimators.valueAt(size);
                        if (!(animationInfo.view == null || view == null || !view.equals(animationInfo.windowId))) {
                            AnimatorUtils.pause((Animator) runningAnimators.keyAt(size));
                        }
                    }
                }
            }
            view = this.mListeners;
            if (view != null && view.size() > null) {
                ArrayList arrayList = (ArrayList) this.mListeners.clone();
                int size2 = arrayList.size();
                for (int i = 0; i < size2; i++) {
                    ((TransitionListener) arrayList.get(i)).onTransitionPause(this);
                }
            }
            this.mPaused = true;
        }
    }

    public void resume(View view) {
        if (this.mPaused) {
            if (!this.mEnded) {
                SimpleArrayMap runningAnimators = getRunningAnimators();
                int size = runningAnimators.size();
                view = ViewUtils.getWindowId(view);
                for (size--; size >= 0; size--) {
                    AnimationInfo animationInfo = (AnimationInfo) runningAnimators.valueAt(size);
                    if (!(animationInfo.view == null || view == null || !view.equals(animationInfo.windowId))) {
                        AnimatorUtils.resume((Animator) runningAnimators.keyAt(size));
                    }
                }
                view = this.mListeners;
                if (view != null && view.size() > null) {
                    ArrayList arrayList = (ArrayList) this.mListeners.clone();
                    int size2 = arrayList.size();
                    for (size = 0; size < size2; size++) {
                        ((TransitionListener) arrayList.get(size)).onTransitionResume(this);
                    }
                }
            }
            this.mPaused = false;
        }
    }

    void playTransition(ViewGroup viewGroup) {
        this.mStartValuesList = new ArrayList();
        this.mEndValuesList = new ArrayList();
        matchStartAndEnd(this.mStartValues, this.mEndValues);
        SimpleArrayMap runningAnimators = getRunningAnimators();
        synchronized (sRunningAnimators) {
            int size = runningAnimators.size();
            Object windowId = ViewUtils.getWindowId(viewGroup);
            for (size--; size >= 0; size--) {
                Animator animator = (Animator) runningAnimators.keyAt(size);
                if (animator != null) {
                    AnimationInfo animationInfo = (AnimationInfo) runningAnimators.get(animator);
                    if (!(animationInfo == null || animationInfo.view == null || animationInfo.windowId != windowId)) {
                        TransitionValues transitionValues = animationInfo.values;
                        View view = animationInfo.view;
                        TransitionValues transitionValues2 = getTransitionValues(view, true);
                        TransitionValues matchedTransitionValues = getMatchedTransitionValues(view, true);
                        if (transitionValues2 == null && matchedTransitionValues == null) {
                            matchedTransitionValues = (TransitionValues) this.mEndValues.viewValues.get(view);
                        }
                        Object obj = (!(transitionValues2 == null && matchedTransitionValues == null) && animationInfo.transition.isTransitionRequired(transitionValues, matchedTransitionValues)) ? 1 : null;
                        if (obj != null) {
                            if (!animator.isRunning()) {
                                if (!AnimatorUtils.isAnimatorStarted(animator)) {
                                    runningAnimators.remove(animator);
                                }
                            }
                            animator.cancel();
                        }
                    }
                }
            }
        }
        createAnimators(viewGroup, this.mStartValues, this.mEndValues, this.mStartValuesList, this.mEndValuesList);
        runAnimators();
    }

    public boolean isTransitionRequired(TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null || transitionValues2 == null) {
            return false;
        }
        String[] transitionProperties = getTransitionProperties();
        if (transitionProperties != null) {
            int length = transitionProperties.length;
            int i = 0;
            while (i < length) {
                if (!isValueChanged(transitionValues, transitionValues2, transitionProperties[i])) {
                    i++;
                }
            }
            return false;
        }
        for (String isValueChanged : transitionValues.values.keySet()) {
            if (isValueChanged(transitionValues, transitionValues2, isValueChanged)) {
            }
        }
        return false;
        return true;
    }

    private static boolean isValueChanged(TransitionValues transitionValues, TransitionValues transitionValues2, String str) {
        boolean z = false;
        if (transitionValues.values.containsKey(str) != transitionValues2.values.containsKey(str)) {
            return false;
        }
        transitionValues = transitionValues.values.get(str);
        transitionValues2 = transitionValues2.values.get(str);
        if (transitionValues != null || transitionValues2 != null) {
            if (transitionValues != null) {
                if (transitionValues2 != null) {
                    z = transitionValues.equals(transitionValues2) ^ 1;
                }
            }
            z = true;
        }
        return z;
    }

    protected void animate(Animator animator) {
        if (animator == null) {
            end();
            return;
        }
        if (getDuration() >= 0) {
            animator.setDuration(getDuration());
        }
        if (getStartDelay() >= 0) {
            animator.setStartDelay(getStartDelay() + animator.getStartDelay());
        }
        if (getInterpolator() != null) {
            animator.setInterpolator(getInterpolator());
        }
        animator.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                Transition.this.end();
                animator.removeListener(this);
            }
        });
        animator.start();
    }

    protected void start() {
        if (this.mNumInstances == 0) {
            ArrayList arrayList = this.mListeners;
            if (arrayList != null && arrayList.size() > 0) {
                arrayList = (ArrayList) this.mListeners.clone();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((TransitionListener) arrayList.get(i)).onTransitionStart(this);
                }
            }
            this.mEnded = false;
        }
        this.mNumInstances++;
    }

    protected void end() {
        this.mNumInstances--;
        if (this.mNumInstances == 0) {
            int i;
            View view;
            ArrayList arrayList = this.mListeners;
            if (arrayList != null && arrayList.size() > 0) {
                arrayList = (ArrayList) this.mListeners.clone();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((TransitionListener) arrayList.get(i2)).onTransitionEnd(this);
                }
            }
            for (i = 0; i < this.mStartValues.itemIdValues.size(); i++) {
                view = (View) this.mStartValues.itemIdValues.valueAt(i);
                if (ViewUtils.hasTransientState(view)) {
                    ViewUtils.setHasTransientState(view, false);
                }
            }
            for (i = 0; i < this.mEndValues.itemIdValues.size(); i++) {
                view = (View) this.mEndValues.itemIdValues.valueAt(i);
                if (ViewUtils.hasTransientState(view)) {
                    ViewUtils.setHasTransientState(view, false);
                }
            }
            this.mEnded = true;
        }
    }

    protected void cancel() {
        for (int size = this.mCurrentAnimators.size() - 1; size >= 0; size--) {
            ((Animator) this.mCurrentAnimators.get(size)).cancel();
        }
        ArrayList arrayList = this.mListeners;
        if (arrayList != null && arrayList.size() > 0) {
            arrayList = (ArrayList) this.mListeners.clone();
            int size2 = arrayList.size();
            for (int i = 0; i < size2; i++) {
                ((TransitionListener) arrayList.get(i)).onTransitionCancel(this);
            }
        }
    }

    public Transition addListener(TransitionListener transitionListener) {
        if (this.mListeners == null) {
            this.mListeners = new ArrayList();
        }
        this.mListeners.add(transitionListener);
        return this;
    }

    public Transition removeListener(TransitionListener transitionListener) {
        ArrayList arrayList = this.mListeners;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(transitionListener);
        if (this.mListeners.size() == null) {
            this.mListeners = null;
        }
        return this;
    }

    public Transition setEpicenterCallback(EpicenterCallback epicenterCallback) {
        this.mEpicenterCallback = epicenterCallback;
        return this;
    }

    public EpicenterCallback getEpicenterCallback() {
        return this.mEpicenterCallback;
    }

    public Rect getEpicenter() {
        EpicenterCallback epicenterCallback = this.mEpicenterCallback;
        if (epicenterCallback == null) {
            return null;
        }
        return epicenterCallback.onGetEpicenter(this);
    }

    public Transition setPathMotion(PathMotion pathMotion) {
        if (pathMotion == null) {
            this.mPathMotion = PathMotion.STRAIGHT_PATH_MOTION;
        } else {
            this.mPathMotion = pathMotion;
        }
        return this;
    }

    public PathMotion getPathMotion() {
        return this.mPathMotion;
    }

    public Transition setPropagation(TransitionPropagation transitionPropagation) {
        this.mPropagation = transitionPropagation;
        return this;
    }

    public TransitionPropagation getPropagation() {
        return this.mPropagation;
    }

    void capturePropagationValues(TransitionValues transitionValues) {
        if (!(this.mPropagation == null || transitionValues.values.isEmpty())) {
            String[] propagationProperties = this.mPropagation.getPropagationProperties();
            if (propagationProperties != null) {
                Object obj = null;
                for (Object containsKey : propagationProperties) {
                    if (!transitionValues.values.containsKey(containsKey)) {
                        break;
                    }
                }
                obj = 1;
                if (obj == null) {
                    this.mPropagation.captureValues(transitionValues);
                }
            }
        }
    }

    Transition setSceneRoot(ViewGroup viewGroup) {
        this.mSceneRoot = viewGroup;
        return this;
    }

    void setCanRemoveViews(boolean z) {
        this.mCanRemoveViews = z;
    }

    public boolean canRemoveViews() {
        return this.mCanRemoveViews;
    }

    public void setNameOverrides(ArrayMap<String, String> arrayMap) {
        this.mNameOverrides = arrayMap;
    }

    public ArrayMap<String, String> getNameOverrides() {
        return this.mNameOverrides;
    }

    public String toString() {
        return toString("");
    }

    public com.transitionseverywhere.Transition clone() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = 0;
        r1 = super.clone();	 Catch:{ CloneNotSupportedException -> 0x0021 }
        r1 = (com.transitionseverywhere.Transition) r1;	 Catch:{ CloneNotSupportedException -> 0x0021 }
        r2 = new java.util.ArrayList;	 Catch:{ CloneNotSupportedException -> 0x0022 }
        r2.<init>();	 Catch:{ CloneNotSupportedException -> 0x0022 }
        r1.mAnimators = r2;	 Catch:{ CloneNotSupportedException -> 0x0022 }
        r2 = new com.transitionseverywhere.TransitionValuesMaps;	 Catch:{ CloneNotSupportedException -> 0x0022 }
        r2.<init>();	 Catch:{ CloneNotSupportedException -> 0x0022 }
        r1.mStartValues = r2;	 Catch:{ CloneNotSupportedException -> 0x0022 }
        r2 = new com.transitionseverywhere.TransitionValuesMaps;	 Catch:{ CloneNotSupportedException -> 0x0022 }
        r2.<init>();	 Catch:{ CloneNotSupportedException -> 0x0022 }
        r1.mEndValues = r2;	 Catch:{ CloneNotSupportedException -> 0x0022 }
        r1.mStartValuesList = r0;	 Catch:{ CloneNotSupportedException -> 0x0022 }
        r1.mEndValuesList = r0;	 Catch:{ CloneNotSupportedException -> 0x0022 }
        goto L_0x0022;
    L_0x0021:
        r1 = r0;
    L_0x0022:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.Transition.clone():com.transitionseverywhere.Transition");
    }

    public String getName() {
        return this.mName;
    }

    String toString(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(getClass().getSimpleName());
        stringBuilder.append("@");
        stringBuilder.append(Integer.toHexString(hashCode()));
        stringBuilder.append(": ");
        str = stringBuilder.toString();
        String str2 = ") ";
        if (this.mDuration != -1) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("dur(");
            stringBuilder.append(this.mDuration);
            stringBuilder.append(str2);
            str = stringBuilder.toString();
        }
        if (this.mStartDelay != -1) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("dly(");
            stringBuilder.append(this.mStartDelay);
            stringBuilder.append(str2);
            str = stringBuilder.toString();
        }
        if (this.mInterpolator != null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("interp(");
            stringBuilder.append(this.mInterpolator);
            stringBuilder.append(str2);
            str = stringBuilder.toString();
        }
        if (this.mTargetIds.size() <= 0 && this.mTargets.size() <= 0) {
            return str;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("tgts(");
        str = stringBuilder.toString();
        String str3 = ", ";
        if (this.mTargetIds.size() > 0) {
            String str4 = str;
            for (str = null; str < this.mTargetIds.size(); str++) {
                StringBuilder stringBuilder2;
                if (str > null) {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str4);
                    stringBuilder2.append(str3);
                    str4 = stringBuilder2.toString();
                }
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str4);
                stringBuilder2.append(this.mTargetIds.get(str));
                str4 = stringBuilder2.toString();
            }
            str = str4;
        }
        if (this.mTargets.size() > 0) {
            for (int i = 0; i < this.mTargets.size(); i++) {
                if (i > 0) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(str3);
                    str = stringBuilder.toString();
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(this.mTargets.get(i));
                str = stringBuilder.toString();
            }
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
