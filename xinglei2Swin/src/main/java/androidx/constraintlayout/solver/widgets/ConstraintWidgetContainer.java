package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure.Measurer;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyGraph;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;

public class ConstraintWidgetContainer extends WidgetContainer {
    private static final boolean DEBUG = false;
    static final boolean DEBUG_GRAPH = false;
    private static final boolean DEBUG_LAYOUT = false;
    private static final int MAX_ITERATIONS = 8;
    BasicMeasure mBasicMeasureSolver;
    int mDebugSolverPassCount;
    public DependencyGraph mDependencyGraph;
    public boolean mGroupsWrapOptimized;
    private boolean mHeightMeasuredTooSmall;
    ChainHead[] mHorizontalChainsArray;
    int mHorizontalChainsSize;
    public boolean mHorizontalWrapOptimized;
    private boolean mIsRtl;
    protected Measurer mMeasurer;
    private int mOptimizationLevel;
    int mPaddingBottom;
    int mPaddingLeft;
    int mPaddingRight;
    int mPaddingTop;
    public boolean mSkipSolver;
    protected LinearSystem mSystem;
    ChainHead[] mVerticalChainsArray;
    int mVerticalChainsSize;
    public boolean mVerticalWrapOptimized;
    private boolean mWidthMeasuredTooSmall;
    public int mWrapFixedHeight;
    public int mWrapFixedWidth;

    public String getType() {
        return "ConstraintLayout";
    }

    public boolean handlesInternalConstraints() {
        return false;
    }

    public void invalidateGraph() {
        this.mDependencyGraph.invalidateGraph();
    }

    public void invalidateMeasures() {
        this.mDependencyGraph.invalidateMeasures();
    }

    public boolean directMeasure(boolean z) {
        return this.mDependencyGraph.directMeasure(z);
    }

    public boolean directMeasureSetup(boolean z) {
        return this.mDependencyGraph.directMeasureSetup(z);
    }

    public boolean directMeasureWithOrientation(boolean z, int i) {
        return this.mDependencyGraph.directMeasureWithOrientation(z, i);
    }

    public void defineTerminalWidgets() {
        this.mDependencyGraph.defineTerminalWidgets(getHorizontalDimensionBehaviour(), getVerticalDimensionBehaviour());
    }

    public void measure(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = i8;
        this.mPaddingLeft = i10;
        int i11 = i9;
        this.mPaddingTop = i11;
        this.mBasicMeasureSolver.solverMeasure(this, i, i10, i11, i2, i3, i4, i5, i6, i7);
    }

    public void updateHierarchy() {
        this.mBasicMeasureSolver.updateHierarchy(this);
    }

    public void setMeasurer(Measurer measurer) {
        this.mMeasurer = measurer;
        this.mDependencyGraph.setMeasurer(measurer);
    }

    public Measurer getMeasurer() {
        return this.mMeasurer;
    }

    public void fillMetrics(Metrics metrics) {
        this.mSystem.fillMetrics(metrics);
    }

    public ConstraintWidgetContainer() {
        this.mBasicMeasureSolver = new BasicMeasure(this);
        this.mDependencyGraph = new DependencyGraph(this);
        this.mMeasurer = null;
        this.mIsRtl = false;
        this.mSystem = new LinearSystem();
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        this.mVerticalChainsArray = new ChainHead[4];
        this.mHorizontalChainsArray = new ChainHead[4];
        this.mGroupsWrapOptimized = false;
        this.mHorizontalWrapOptimized = false;
        this.mVerticalWrapOptimized = false;
        this.mWrapFixedWidth = 0;
        this.mWrapFixedHeight = 0;
        this.mOptimizationLevel = 7;
        this.mSkipSolver = false;
        this.mWidthMeasuredTooSmall = false;
        this.mHeightMeasuredTooSmall = false;
        this.mDebugSolverPassCount = 0;
    }

    public ConstraintWidgetContainer(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
        this.mBasicMeasureSolver = new BasicMeasure(this);
        this.mDependencyGraph = new DependencyGraph(this);
        this.mMeasurer = 0;
        this.mIsRtl = false;
        this.mSystem = new LinearSystem();
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        this.mVerticalChainsArray = new ChainHead[4];
        this.mHorizontalChainsArray = new ChainHead[4];
        this.mGroupsWrapOptimized = false;
        this.mHorizontalWrapOptimized = false;
        this.mVerticalWrapOptimized = false;
        this.mWrapFixedWidth = 0;
        this.mWrapFixedHeight = 0;
        this.mOptimizationLevel = 7;
        this.mSkipSolver = false;
        this.mWidthMeasuredTooSmall = false;
        this.mHeightMeasuredTooSmall = false;
        this.mDebugSolverPassCount = 0;
    }

    public ConstraintWidgetContainer(int i, int i2) {
        super(i, i2);
        this.mBasicMeasureSolver = new BasicMeasure(this);
        this.mDependencyGraph = new DependencyGraph(this);
        this.mMeasurer = 0;
        this.mIsRtl = false;
        this.mSystem = new LinearSystem();
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        this.mVerticalChainsArray = new ChainHead[4];
        this.mHorizontalChainsArray = new ChainHead[4];
        this.mGroupsWrapOptimized = false;
        this.mHorizontalWrapOptimized = false;
        this.mVerticalWrapOptimized = false;
        this.mWrapFixedWidth = 0;
        this.mWrapFixedHeight = 0;
        this.mOptimizationLevel = 7;
        this.mSkipSolver = false;
        this.mWidthMeasuredTooSmall = false;
        this.mHeightMeasuredTooSmall = false;
        this.mDebugSolverPassCount = 0;
    }

    public void setOptimizationLevel(int i) {
        this.mOptimizationLevel = i;
    }

    public int getOptimizationLevel() {
        return this.mOptimizationLevel;
    }

    public boolean optimizeFor(int i) {
        return (this.mOptimizationLevel & i) == i;
    }

    public void reset() {
        this.mSystem.reset();
        this.mPaddingLeft = 0;
        this.mPaddingRight = 0;
        this.mPaddingTop = 0;
        this.mPaddingBottom = 0;
        this.mSkipSolver = false;
        super.reset();
    }

    public boolean isWidthMeasuredTooSmall() {
        return this.mWidthMeasuredTooSmall;
    }

    public boolean isHeightMeasuredTooSmall() {
        return this.mHeightMeasuredTooSmall;
    }

    public boolean addChildrenToSolver(LinearSystem linearSystem) {
        int i;
        addToSolver(linearSystem);
        int size = this.mChildren.size();
        for (i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) this.mChildren.get(i);
            if ((constraintWidget instanceof VirtualLayout) || (constraintWidget instanceof Guideline)) {
                constraintWidget.addToSolver(linearSystem);
            }
        }
        for (i = 0; i < size; i++) {
            ConstraintWidget constraintWidget2 = (ConstraintWidget) this.mChildren.get(i);
            if (constraintWidget2 instanceof ConstraintWidgetContainer) {
                DimensionBehaviour[] dimensionBehaviourArr = constraintWidget2.mListDimensionBehaviors;
                DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                if (dimensionBehaviour == DimensionBehaviour.WRAP_CONTENT) {
                    constraintWidget2.setHorizontalDimensionBehaviour(DimensionBehaviour.FIXED);
                }
                if (dimensionBehaviour2 == DimensionBehaviour.WRAP_CONTENT) {
                    constraintWidget2.setVerticalDimensionBehaviour(DimensionBehaviour.FIXED);
                }
                constraintWidget2.addToSolver(linearSystem);
                if (dimensionBehaviour == DimensionBehaviour.WRAP_CONTENT) {
                    constraintWidget2.setHorizontalDimensionBehaviour(dimensionBehaviour);
                }
                if (dimensionBehaviour2 == DimensionBehaviour.WRAP_CONTENT) {
                    constraintWidget2.setVerticalDimensionBehaviour(dimensionBehaviour2);
                }
            } else {
                Optimizer.checkMatchParent(this, linearSystem, constraintWidget2);
                if (!((constraintWidget2 instanceof VirtualLayout) || (constraintWidget2 instanceof Guideline))) {
                    constraintWidget2.addToSolver(linearSystem);
                }
            }
        }
        if (this.mHorizontalChainsSize > 0) {
            Chain.applyChainConstraints(this, linearSystem, 0);
        }
        if (this.mVerticalChainsSize > 0) {
            Chain.applyChainConstraints(this, linearSystem, 1);
        }
        return true;
    }

    public void updateChildrenFromSolver(LinearSystem linearSystem, boolean[] zArr) {
        int i = 0;
        zArr[2] = false;
        updateFromSolver(linearSystem);
        zArr = this.mChildren.size();
        while (i < zArr) {
            ((ConstraintWidget) this.mChildren.get(i)).updateFromSolver(linearSystem);
            i++;
        }
    }

    public void updateFromRuns(boolean z, boolean z2) {
        super.updateFromRuns(z, z2);
        int size = this.mChildren.size();
        for (int i = 0; i < size; i++) {
            ((ConstraintWidget) this.mChildren.get(i)).updateFromRuns(z, z2);
        }
    }

    public void setPadding(int i, int i2, int i3, int i4) {
        this.mPaddingLeft = i;
        this.mPaddingTop = i2;
        this.mPaddingRight = i3;
        this.mPaddingBottom = i4;
    }

    public void setRtl(boolean z) {
        this.mIsRtl = z;
    }

    public boolean isRtl() {
        return this.mIsRtl;
    }

    public void layout() {
        Object obj;
        LinearSystem linearSystem;
        DimensionBehaviour[] dimensionBehaviourArr;
        DimensionBehaviour dimensionBehaviour;
        DimensionBehaviour dimensionBehaviour2;
        ArrayList arrayList;
        Object obj2;
        int size;
        int i;
        ConstraintWidget constraintWidget;
        boolean z;
        Object obj3;
        int i2;
        int i3;
        boolean z2;
        Object obj4;
        this.mX = 0;
        this.mY = 0;
        int max = Math.max(0, getWidth());
        int max2 = Math.max(0, getHeight());
        this.mWidthMeasuredTooSmall = false;
        this.mHeightMeasuredTooSmall = false;
        if (!optimizeFor(64)) {
            if (!optimizeFor(128)) {
                obj = null;
                linearSystem = r1.mSystem;
                linearSystem.graphOptimizer = false;
                linearSystem.newgraphOptimizer = false;
                if (!(r1.mOptimizationLevel == 0 || r0 == null)) {
                    linearSystem.newgraphOptimizer = true;
                }
                dimensionBehaviourArr = r1.mListDimensionBehaviors;
                dimensionBehaviour = dimensionBehaviourArr[1];
                dimensionBehaviour2 = dimensionBehaviourArr[0];
                arrayList = r1.mChildren;
                if (getHorizontalDimensionBehaviour() != DimensionBehaviour.WRAP_CONTENT) {
                    if (getVerticalDimensionBehaviour() == DimensionBehaviour.WRAP_CONTENT) {
                        obj2 = null;
                        resetChains();
                        size = r1.mChildren.size();
                        for (i = 0; i < size; i++) {
                            constraintWidget = (ConstraintWidget) r1.mChildren.get(i);
                            if (!(constraintWidget instanceof WidgetContainer)) {
                                ((WidgetContainer) constraintWidget).layout();
                            }
                        }
                        i = 0;
                        z = true;
                        obj3 = null;
                        while (z) {
                            i2 = i + 1;
                            try {
                                r1.mSystem.reset();
                                resetChains();
                                createObjectVariables(r1.mSystem);
                                for (i = 0; i < size; i++) {
                                    ((ConstraintWidget) r1.mChildren.get(i)).createObjectVariables(r1.mSystem);
                                }
                                z = addChildrenToSolver(r1.mSystem);
                                if (z) {
                                    r1.mSystem.minimize();
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                                PrintStream printStream = System.out;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("EXCEPTION : ");
                                stringBuilder.append(e);
                                printStream.println(stringBuilder.toString());
                            }
                            if (z) {
                                updateFromSolver(r1.mSystem);
                                for (i = 0; i < size; i++) {
                                    ((ConstraintWidget) r1.mChildren.get(i)).updateFromSolver(r1.mSystem);
                                }
                            } else {
                                updateChildrenFromSolver(r1.mSystem, Optimizer.flags);
                            }
                            if (obj2 == null && i2 < 8 && Optimizer.flags[2]) {
                                int i4 = 0;
                                i3 = 0;
                                for (i = 0; i < size; i++) {
                                    ConstraintWidget constraintWidget2 = (ConstraintWidget) r1.mChildren.get(i);
                                    i4 = Math.max(i4, constraintWidget2.mX + constraintWidget2.getWidth());
                                    i3 = Math.max(i3, constraintWidget2.mY + constraintWidget2.getHeight());
                                }
                                i = Math.max(r1.mMinWidth, i4);
                                i4 = Math.max(r1.mMinHeight, i3);
                                if (dimensionBehaviour2 != DimensionBehaviour.WRAP_CONTENT || getWidth() >= i) {
                                    z2 = false;
                                } else {
                                    setWidth(i);
                                    r1.mListDimensionBehaviors[0] = DimensionBehaviour.WRAP_CONTENT;
                                    z2 = true;
                                    obj3 = 1;
                                }
                                if (dimensionBehaviour != DimensionBehaviour.WRAP_CONTENT || getHeight() >= i4) {
                                    obj4 = obj3;
                                } else {
                                    setHeight(i4);
                                    r1.mListDimensionBehaviors[1] = DimensionBehaviour.WRAP_CONTENT;
                                    z2 = true;
                                    obj4 = 1;
                                }
                            } else {
                                obj4 = obj3;
                                z2 = false;
                            }
                            i3 = Math.max(r1.mMinWidth, getWidth());
                            if (i3 > getWidth()) {
                                setWidth(i3);
                                r1.mListDimensionBehaviors[0] = DimensionBehaviour.FIXED;
                                z2 = true;
                                obj4 = 1;
                            }
                            i3 = Math.max(r1.mMinHeight, getHeight());
                            if (i3 <= getHeight()) {
                                setHeight(i3);
                                z = true;
                                r1.mListDimensionBehaviors[1] = DimensionBehaviour.FIXED;
                                z2 = true;
                                obj4 = 1;
                            } else {
                                z = true;
                            }
                            if (obj4 == null) {
                                if (r1.mListDimensionBehaviors[0] == DimensionBehaviour.WRAP_CONTENT && max > 0 && getWidth() > max) {
                                    r1.mWidthMeasuredTooSmall = z;
                                    r1.mListDimensionBehaviors[0] = DimensionBehaviour.FIXED;
                                    setWidth(max);
                                    z2 = true;
                                    obj4 = 1;
                                }
                                if (r1.mListDimensionBehaviors[z] == DimensionBehaviour.WRAP_CONTENT && max2 > 0 && getHeight() > max2) {
                                    r1.mHeightMeasuredTooSmall = z;
                                    r1.mListDimensionBehaviors[z] = DimensionBehaviour.FIXED;
                                    setHeight(max2);
                                    z = true;
                                    obj3 = 1;
                                    i = i2;
                                }
                            }
                            z = z2;
                            obj3 = obj4;
                            i = i2;
                        }
                        r1.mChildren = arrayList;
                        if (obj3 != null) {
                            dimensionBehaviourArr = r1.mListDimensionBehaviors;
                            dimensionBehaviourArr[0] = dimensionBehaviour2;
                            dimensionBehaviourArr[1] = dimensionBehaviour;
                        }
                        resetSolverVariables(r1.mSystem.getCache());
                    }
                }
                obj2 = 1;
                resetChains();
                size = r1.mChildren.size();
                for (i = 0; i < size; i++) {
                    constraintWidget = (ConstraintWidget) r1.mChildren.get(i);
                    if (!(constraintWidget instanceof WidgetContainer)) {
                        ((WidgetContainer) constraintWidget).layout();
                    }
                }
                i = 0;
                z = true;
                obj3 = null;
                while (z) {
                    i2 = i + 1;
                    r1.mSystem.reset();
                    resetChains();
                    createObjectVariables(r1.mSystem);
                    for (i = 0; i < size; i++) {
                        ((ConstraintWidget) r1.mChildren.get(i)).createObjectVariables(r1.mSystem);
                    }
                    z = addChildrenToSolver(r1.mSystem);
                    if (z) {
                        r1.mSystem.minimize();
                    }
                    if (z) {
                        updateFromSolver(r1.mSystem);
                        for (i = 0; i < size; i++) {
                            ((ConstraintWidget) r1.mChildren.get(i)).updateFromSolver(r1.mSystem);
                        }
                    } else {
                        updateChildrenFromSolver(r1.mSystem, Optimizer.flags);
                    }
                    if (obj2 == null) {
                    }
                    obj4 = obj3;
                    z2 = false;
                    i3 = Math.max(r1.mMinWidth, getWidth());
                    if (i3 > getWidth()) {
                        setWidth(i3);
                        r1.mListDimensionBehaviors[0] = DimensionBehaviour.FIXED;
                        z2 = true;
                        obj4 = 1;
                    }
                    i3 = Math.max(r1.mMinHeight, getHeight());
                    if (i3 <= getHeight()) {
                        z = true;
                    } else {
                        setHeight(i3);
                        z = true;
                        r1.mListDimensionBehaviors[1] = DimensionBehaviour.FIXED;
                        z2 = true;
                        obj4 = 1;
                    }
                    if (obj4 == null) {
                        r1.mWidthMeasuredTooSmall = z;
                        r1.mListDimensionBehaviors[0] = DimensionBehaviour.FIXED;
                        setWidth(max);
                        z2 = true;
                        obj4 = 1;
                        r1.mHeightMeasuredTooSmall = z;
                        r1.mListDimensionBehaviors[z] = DimensionBehaviour.FIXED;
                        setHeight(max2);
                        z = true;
                        obj3 = 1;
                        i = i2;
                    }
                    z = z2;
                    obj3 = obj4;
                    i = i2;
                }
                r1.mChildren = arrayList;
                if (obj3 != null) {
                    dimensionBehaviourArr = r1.mListDimensionBehaviors;
                    dimensionBehaviourArr[0] = dimensionBehaviour2;
                    dimensionBehaviourArr[1] = dimensionBehaviour;
                }
                resetSolverVariables(r1.mSystem.getCache());
            }
        }
        obj = 1;
        linearSystem = r1.mSystem;
        linearSystem.graphOptimizer = false;
        linearSystem.newgraphOptimizer = false;
        linearSystem.newgraphOptimizer = true;
        dimensionBehaviourArr = r1.mListDimensionBehaviors;
        dimensionBehaviour = dimensionBehaviourArr[1];
        dimensionBehaviour2 = dimensionBehaviourArr[0];
        arrayList = r1.mChildren;
        if (getHorizontalDimensionBehaviour() != DimensionBehaviour.WRAP_CONTENT) {
            if (getVerticalDimensionBehaviour() == DimensionBehaviour.WRAP_CONTENT) {
                obj2 = null;
                resetChains();
                size = r1.mChildren.size();
                for (i = 0; i < size; i++) {
                    constraintWidget = (ConstraintWidget) r1.mChildren.get(i);
                    if (!(constraintWidget instanceof WidgetContainer)) {
                        ((WidgetContainer) constraintWidget).layout();
                    }
                }
                i = 0;
                z = true;
                obj3 = null;
                while (z) {
                    i2 = i + 1;
                    r1.mSystem.reset();
                    resetChains();
                    createObjectVariables(r1.mSystem);
                    for (i = 0; i < size; i++) {
                        ((ConstraintWidget) r1.mChildren.get(i)).createObjectVariables(r1.mSystem);
                    }
                    z = addChildrenToSolver(r1.mSystem);
                    if (z) {
                        r1.mSystem.minimize();
                    }
                    if (z) {
                        updateChildrenFromSolver(r1.mSystem, Optimizer.flags);
                    } else {
                        updateFromSolver(r1.mSystem);
                        for (i = 0; i < size; i++) {
                            ((ConstraintWidget) r1.mChildren.get(i)).updateFromSolver(r1.mSystem);
                        }
                    }
                    if (obj2 == null) {
                    }
                    obj4 = obj3;
                    z2 = false;
                    i3 = Math.max(r1.mMinWidth, getWidth());
                    if (i3 > getWidth()) {
                        setWidth(i3);
                        r1.mListDimensionBehaviors[0] = DimensionBehaviour.FIXED;
                        z2 = true;
                        obj4 = 1;
                    }
                    i3 = Math.max(r1.mMinHeight, getHeight());
                    if (i3 <= getHeight()) {
                        setHeight(i3);
                        z = true;
                        r1.mListDimensionBehaviors[1] = DimensionBehaviour.FIXED;
                        z2 = true;
                        obj4 = 1;
                    } else {
                        z = true;
                    }
                    if (obj4 == null) {
                        r1.mWidthMeasuredTooSmall = z;
                        r1.mListDimensionBehaviors[0] = DimensionBehaviour.FIXED;
                        setWidth(max);
                        z2 = true;
                        obj4 = 1;
                        r1.mHeightMeasuredTooSmall = z;
                        r1.mListDimensionBehaviors[z] = DimensionBehaviour.FIXED;
                        setHeight(max2);
                        z = true;
                        obj3 = 1;
                        i = i2;
                    }
                    z = z2;
                    obj3 = obj4;
                    i = i2;
                }
                r1.mChildren = arrayList;
                if (obj3 != null) {
                    dimensionBehaviourArr = r1.mListDimensionBehaviors;
                    dimensionBehaviourArr[0] = dimensionBehaviour2;
                    dimensionBehaviourArr[1] = dimensionBehaviour;
                }
                resetSolverVariables(r1.mSystem.getCache());
            }
        }
        obj2 = 1;
        resetChains();
        size = r1.mChildren.size();
        for (i = 0; i < size; i++) {
            constraintWidget = (ConstraintWidget) r1.mChildren.get(i);
            if (!(constraintWidget instanceof WidgetContainer)) {
                ((WidgetContainer) constraintWidget).layout();
            }
        }
        i = 0;
        z = true;
        obj3 = null;
        while (z) {
            i2 = i + 1;
            r1.mSystem.reset();
            resetChains();
            createObjectVariables(r1.mSystem);
            for (i = 0; i < size; i++) {
                ((ConstraintWidget) r1.mChildren.get(i)).createObjectVariables(r1.mSystem);
            }
            z = addChildrenToSolver(r1.mSystem);
            if (z) {
                r1.mSystem.minimize();
            }
            if (z) {
                updateFromSolver(r1.mSystem);
                for (i = 0; i < size; i++) {
                    ((ConstraintWidget) r1.mChildren.get(i)).updateFromSolver(r1.mSystem);
                }
            } else {
                updateChildrenFromSolver(r1.mSystem, Optimizer.flags);
            }
            if (obj2 == null) {
            }
            obj4 = obj3;
            z2 = false;
            i3 = Math.max(r1.mMinWidth, getWidth());
            if (i3 > getWidth()) {
                setWidth(i3);
                r1.mListDimensionBehaviors[0] = DimensionBehaviour.FIXED;
                z2 = true;
                obj4 = 1;
            }
            i3 = Math.max(r1.mMinHeight, getHeight());
            if (i3 <= getHeight()) {
                z = true;
            } else {
                setHeight(i3);
                z = true;
                r1.mListDimensionBehaviors[1] = DimensionBehaviour.FIXED;
                z2 = true;
                obj4 = 1;
            }
            if (obj4 == null) {
                r1.mWidthMeasuredTooSmall = z;
                r1.mListDimensionBehaviors[0] = DimensionBehaviour.FIXED;
                setWidth(max);
                z2 = true;
                obj4 = 1;
                r1.mHeightMeasuredTooSmall = z;
                r1.mListDimensionBehaviors[z] = DimensionBehaviour.FIXED;
                setHeight(max2);
                z = true;
                obj3 = 1;
                i = i2;
            }
            z = z2;
            obj3 = obj4;
            i = i2;
        }
        r1.mChildren = arrayList;
        if (obj3 != null) {
            dimensionBehaviourArr = r1.mListDimensionBehaviors;
            dimensionBehaviourArr[0] = dimensionBehaviour2;
            dimensionBehaviourArr[1] = dimensionBehaviour;
        }
        resetSolverVariables(r1.mSystem.getCache());
    }

    public ArrayList<Guideline> getVerticalGuidelines() {
        ArrayList<Guideline> arrayList = new ArrayList();
        int size = this.mChildren.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) this.mChildren.get(i);
            if (constraintWidget instanceof Guideline) {
                Guideline guideline = (Guideline) constraintWidget;
                if (guideline.getOrientation() == 1) {
                    arrayList.add(guideline);
                }
            }
        }
        return arrayList;
    }

    public ArrayList<Guideline> getHorizontalGuidelines() {
        ArrayList<Guideline> arrayList = new ArrayList();
        int size = this.mChildren.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) this.mChildren.get(i);
            if (constraintWidget instanceof Guideline) {
                Guideline guideline = (Guideline) constraintWidget;
                if (guideline.getOrientation() == 0) {
                    arrayList.add(guideline);
                }
            }
        }
        return arrayList;
    }

    public LinearSystem getSystem() {
        return this.mSystem;
    }

    private void resetChains() {
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
    }

    void addChain(ConstraintWidget constraintWidget, int i) {
        if (i == 0) {
            addHorizontalChain(constraintWidget);
        } else if (i == 1) {
            addVerticalChain(constraintWidget);
        }
    }

    private void addHorizontalChain(ConstraintWidget constraintWidget) {
        int i = this.mHorizontalChainsSize + 1;
        ChainHead[] chainHeadArr = this.mHorizontalChainsArray;
        if (i >= chainHeadArr.length) {
            this.mHorizontalChainsArray = (ChainHead[]) Arrays.copyOf(chainHeadArr, chainHeadArr.length * 2);
        }
        this.mHorizontalChainsArray[this.mHorizontalChainsSize] = new ChainHead(constraintWidget, 0, isRtl());
        this.mHorizontalChainsSize++;
    }

    private void addVerticalChain(ConstraintWidget constraintWidget) {
        int i = this.mVerticalChainsSize + 1;
        ChainHead[] chainHeadArr = this.mVerticalChainsArray;
        if (i >= chainHeadArr.length) {
            this.mVerticalChainsArray = (ChainHead[]) Arrays.copyOf(chainHeadArr, chainHeadArr.length * 2);
        }
        this.mVerticalChainsArray[this.mVerticalChainsSize] = new ChainHead(constraintWidget, 1, isRtl());
        this.mVerticalChainsSize += 1;
    }
}
