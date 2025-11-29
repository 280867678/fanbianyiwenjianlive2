package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.solver.widgets.Optimizer;
import androidx.constraintlayout.solver.widgets.VirtualLayout;
import java.util.ArrayList;
import java.util.Iterator;

public class BasicMeasure {
    public static final int AT_MOST = Integer.MIN_VALUE;
    private static final boolean DEBUG = false;
    public static final int EXACTLY = 1073741824;
    public static final int FIXED = -3;
    public static final int MATCH_PARENT = -1;
    private static final int MODE_SHIFT = 30;
    public static final int UNSPECIFIED = 0;
    public static final int WRAP_CONTENT = -2;
    private ConstraintWidgetContainer constraintWidgetContainer;
    private Measure mMeasure = new Measure();
    private final ArrayList<ConstraintWidget> mVariableDimensionsWidgets = new ArrayList();

    public static class Measure {
        public DimensionBehaviour horizontalBehavior;
        public int horizontalDimension;
        public int measuredBaseline;
        public boolean measuredHasBaseline;
        public int measuredHeight;
        public boolean measuredNeedsSolverPass;
        public int measuredWidth;
        public boolean useDeprecated;
        public DimensionBehaviour verticalBehavior;
        public int verticalDimension;
    }

    public enum MeasureType {
    }

    public interface Measurer {
        void didMeasures();

        void measure(ConstraintWidget constraintWidget, Measure measure);
    }

    public void updateHierarchy(ConstraintWidgetContainer constraintWidgetContainer) {
        this.mVariableDimensionsWidgets.clear();
        int size = constraintWidgetContainer.mChildren.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) constraintWidgetContainer.mChildren.get(i);
            if (constraintWidget.getHorizontalDimensionBehaviour() == DimensionBehaviour.MATCH_CONSTRAINT || constraintWidget.getHorizontalDimensionBehaviour() == DimensionBehaviour.MATCH_PARENT || constraintWidget.getVerticalDimensionBehaviour() == DimensionBehaviour.MATCH_CONSTRAINT || constraintWidget.getVerticalDimensionBehaviour() == DimensionBehaviour.MATCH_PARENT) {
                this.mVariableDimensionsWidgets.add(constraintWidget);
            }
        }
        constraintWidgetContainer.invalidateGraph();
    }

    public BasicMeasure(ConstraintWidgetContainer constraintWidgetContainer) {
        this.constraintWidgetContainer = constraintWidgetContainer;
    }

    private void measureChildren(ConstraintWidgetContainer constraintWidgetContainer) {
        int size = constraintWidgetContainer.mChildren.size();
        Measurer measurer = constraintWidgetContainer.getMeasurer();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) constraintWidgetContainer.mChildren.get(i);
            if (!(constraintWidget instanceof Guideline)) {
                if (!constraintWidget.horizontalRun.dimension.resolved || !constraintWidget.verticalRun.dimension.resolved) {
                    DimensionBehaviour dimensionBehaviour = constraintWidget.getDimensionBehaviour(0);
                    int i2 = 1;
                    DimensionBehaviour dimensionBehaviour2 = constraintWidget.getDimensionBehaviour(1);
                    DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour != dimensionBehaviour3 || constraintWidget.mMatchConstraintDefaultWidth == 1 || dimensionBehaviour2 != dimensionBehaviour3 || constraintWidget.mMatchConstraintDefaultHeight == 1) {
                        i2 = 0;
                    }
                    if (i2 == 0) {
                        measure(measurer, constraintWidget, false);
                    }
                }
            }
        }
        measurer.didMeasures();
    }

    private void solveLinearSystem(ConstraintWidgetContainer constraintWidgetContainer, String str, int i, int i2) {
        str = constraintWidgetContainer.getMinWidth();
        int minHeight = constraintWidgetContainer.getMinHeight();
        constraintWidgetContainer.setMinWidth(0);
        constraintWidgetContainer.setMinHeight(0);
        constraintWidgetContainer.setWidth(i);
        constraintWidgetContainer.setHeight(i2);
        constraintWidgetContainer.setMinWidth(str);
        constraintWidgetContainer.setMinHeight(minHeight);
        this.constraintWidgetContainer.layout();
    }

    public void solverMeasure(ConstraintWidgetContainer constraintWidgetContainer, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10;
        ConstraintWidget constraintWidget;
        Object obj;
        Metrics metrics;
        int min;
        boolean directMeasureSetup;
        Iterator it;
        int max;
        int i11;
        int i12;
        ConstraintWidget constraintWidget2;
        int width;
        ConstraintWidget constraintWidget3;
        int height;
        int i13;
        int height2;
        BasicMeasure basicMeasure = this;
        ConstraintWidget constraintWidget4 = constraintWidgetContainer;
        int i14 = i;
        int i15 = i4;
        int i16 = i6;
        Measurer measurer = constraintWidgetContainer.getMeasurer();
        int size = constraintWidget4.mChildren.size();
        int width2 = constraintWidgetContainer.getWidth();
        int height3 = constraintWidgetContainer.getHeight();
        boolean enabled = Optimizer.enabled(i14, 128);
        if (!enabled) {
            if (!Optimizer.enabled(i14, 64)) {
                i14 = 0;
                if (i14 != 0) {
                    i10 = 0;
                    while (i10 < size) {
                        constraintWidget = (ConstraintWidget) constraintWidget4.mChildren.get(i10);
                        obj = ((constraintWidget.getHorizontalDimensionBehaviour() != DimensionBehaviour.MATCH_CONSTRAINT ? 1 : null) != null || (constraintWidget.getVerticalDimensionBehaviour() != DimensionBehaviour.MATCH_CONSTRAINT ? 1 : null) == null || constraintWidget.getDimensionRatio() <= 0.0f) ? null : 1;
                        if (constraintWidget.isInHorizontalChain() || obj == null) {
                            if (constraintWidget.isInVerticalChain() || obj == null) {
                                if (constraintWidget instanceof VirtualLayout) {
                                    if (constraintWidget.isInHorizontalChain()) {
                                        if (constraintWidget.isInVerticalChain()) {
                                            i10++;
                                        }
                                    }
                                }
                            }
                        }
                        i14 = 0;
                        break;
                    }
                }
                if (i14 != 0) {
                    metrics = LinearSystem.sMetrics;
                    if (metrics != null) {
                        metrics.measures++;
                    }
                }
                i10 = ((i15 == 1073741824 || i16 != 1073741824) && !enabled) ? 0 : 1;
                if ((i14 & i10) == 0) {
                    i14 = Math.min(constraintWidgetContainer.getMaxWidth(), i5);
                    min = Math.min(constraintWidgetContainer.getMaxHeight(), i7);
                    if (i15 == 1073741824 && constraintWidgetContainer.getWidth() != i14) {
                        constraintWidget4.setWidth(i14);
                        constraintWidgetContainer.invalidateGraph();
                    }
                    if (i16 == 1073741824 && constraintWidgetContainer.getHeight() != min) {
                        constraintWidget4.setHeight(min);
                        constraintWidgetContainer.invalidateGraph();
                    }
                    if (i15 == 1073741824 || i16 != 1073741824) {
                        directMeasureSetup = constraintWidget4.directMeasureSetup(enabled);
                        if (i15 != 1073741824) {
                            directMeasureSetup &= constraintWidget4.directMeasureWithOrientation(enabled, 0);
                            min = 1;
                        } else {
                            min = 0;
                        }
                        if (i16 == 1073741824) {
                            directMeasureSetup &= constraintWidget4.directMeasureWithOrientation(enabled, 1);
                            min++;
                        }
                    } else {
                        directMeasureSetup = constraintWidget4.directMeasure(enabled);
                        min = 2;
                    }
                    if (directMeasureSetup) {
                        constraintWidget4.updateFromRuns(i15 != 1073741824, i16 != 1073741824);
                    }
                } else {
                    constraintWidget4.horizontalRun.clear();
                    constraintWidget4.verticalRun.clear();
                    it = constraintWidgetContainer.getChildren().iterator();
                    while (it.hasNext()) {
                        ConstraintWidget constraintWidget5 = (ConstraintWidget) it.next();
                        constraintWidget5.horizontalRun.clear();
                        constraintWidget5.verticalRun.clear();
                    }
                    directMeasureSetup = false;
                    min = 0;
                }
                if (directMeasureSetup || r13 != 2) {
                    if (size > 0) {
                        measureChildren(constraintWidgetContainer);
                    }
                    i14 = constraintWidgetContainer.getOptimizationLevel();
                    i15 = basicMeasure.mVariableDimensionsWidgets.size();
                    if (size > 0) {
                        solveLinearSystem(constraintWidget4, "First pass", width2, height3);
                    }
                    if (i15 > 0) {
                        Object obj2 = constraintWidgetContainer.getHorizontalDimensionBehaviour() != DimensionBehaviour.WRAP_CONTENT ? 1 : null;
                        Object obj3 = constraintWidgetContainer.getVerticalDimensionBehaviour() != DimensionBehaviour.WRAP_CONTENT ? 1 : null;
                        min = Math.max(constraintWidgetContainer.getWidth(), basicMeasure.constraintWidgetContainer.getMinWidth());
                        max = Math.max(constraintWidgetContainer.getHeight(), basicMeasure.constraintWidgetContainer.getMinHeight());
                        i11 = 0;
                        i12 = 0;
                        while (i11 < i15) {
                            constraintWidget2 = (ConstraintWidget) basicMeasure.mVariableDimensionsWidgets.get(i11);
                            if (constraintWidget2 instanceof VirtualLayout) {
                                i4 = i14;
                            } else {
                                width = constraintWidget2.getWidth();
                                i10 = constraintWidget2.getHeight();
                                i4 = i14;
                                i12 |= measure(measurer, constraintWidget2, true);
                                i14 = constraintWidget2.getWidth();
                                i5 = i12;
                                i12 = constraintWidget2.getHeight();
                                if (i14 == width) {
                                    constraintWidget2.setWidth(i14);
                                    if (obj2 != null && constraintWidget2.getRight() > min) {
                                        min = Math.max(min, constraintWidget2.getRight() + constraintWidget2.getAnchor(Type.RIGHT).getMargin());
                                    }
                                    i14 = 1;
                                } else {
                                    i14 = i5;
                                }
                                if (i12 != i10) {
                                    constraintWidget2.setHeight(i12);
                                    if (obj3 != null && constraintWidget2.getBottom() > max) {
                                        max = Math.max(max, constraintWidget2.getBottom() + constraintWidget2.getAnchor(Type.BOTTOM).getMargin());
                                    }
                                    i14 = 1;
                                }
                                i12 = i14 | ((VirtualLayout) constraintWidget2).needSolverPass();
                            }
                            i11++;
                            i14 = i4;
                        }
                        i4 = i14;
                        i14 = 0;
                        while (i14 < 2) {
                            width = 0;
                            while (width < i15) {
                                constraintWidget3 = (ConstraintWidget) basicMeasure.mVariableDimensionsWidgets.get(width);
                                if (!(constraintWidget3 instanceof Helper) || (constraintWidget3 instanceof VirtualLayout)) {
                                    if (constraintWidget3 instanceof Guideline) {
                                        if (constraintWidget3.getVisibility() == 8) {
                                            if (constraintWidget3.horizontalRun.dimension.resolved || !constraintWidget3.verticalRun.dimension.resolved) {
                                                if (!(constraintWidget3 instanceof VirtualLayout)) {
                                                    i11 = constraintWidget3.getWidth();
                                                    height = constraintWidget3.getHeight();
                                                    i5 = i15;
                                                    i15 = constraintWidget3.getBaselineDistance();
                                                    i13 = i14;
                                                    i12 |= measure(measurer, constraintWidget3, true);
                                                    i14 = constraintWidget3.getWidth();
                                                    i8 = measurer;
                                                    height2 = constraintWidget3.getHeight();
                                                    if (i14 != i11) {
                                                        constraintWidget3.setWidth(i14);
                                                        if (obj2 != null && constraintWidget3.getRight() > min) {
                                                            min = Math.max(min, constraintWidget3.getRight() + constraintWidget3.getAnchor(Type.RIGHT).getMargin());
                                                        }
                                                        i12 = 1;
                                                    }
                                                    if (height2 != height) {
                                                        constraintWidget3.setHeight(height2);
                                                        if (obj3 != null && constraintWidget3.getBottom() > max) {
                                                            max = Math.max(max, constraintWidget3.getBottom() + constraintWidget3.getAnchor(Type.BOTTOM).getMargin());
                                                        }
                                                        i12 = 1;
                                                    }
                                                    if (constraintWidget3.hasBaseline() && i15 != constraintWidget3.getBaselineDistance()) {
                                                        i12 = 1;
                                                    }
                                                    width++;
                                                    i15 = i5;
                                                    measurer = i8;
                                                    i14 = i13;
                                                }
                                            }
                                        }
                                    }
                                }
                                i13 = i14;
                                i5 = i15;
                                i8 = measurer;
                                width++;
                                i15 = i5;
                                measurer = i8;
                                i14 = i13;
                            }
                            i13 = i14;
                            i5 = i15;
                            i8 = measurer;
                            if (i12 != 0) {
                                solveLinearSystem(constraintWidget4, "intermediate pass", width2, height3);
                                i12 = 0;
                            }
                            i14 = i13 + 1;
                            i15 = i5;
                            measurer = i8;
                        }
                        if (i12 != 0) {
                            solveLinearSystem(constraintWidget4, "2nd pass", width2, height3);
                            if (constraintWidgetContainer.getWidth() >= min) {
                                constraintWidget4.setWidth(min);
                                obj = 1;
                            } else {
                                obj = null;
                            }
                            if (constraintWidgetContainer.getHeight() < max) {
                                constraintWidget4.setHeight(max);
                                obj = 1;
                            }
                            if (obj != null) {
                                solveLinearSystem(constraintWidget4, "3rd pass", width2, height3);
                            }
                        }
                        i14 = i4;
                    }
                    constraintWidget4.setOptimizationLevel(i14);
                }
                return;
            }
        }
        i14 = 1;
        if (i14 != 0) {
            i10 = 0;
            while (i10 < size) {
                constraintWidget = (ConstraintWidget) constraintWidget4.mChildren.get(i10);
                if (constraintWidget.getHorizontalDimensionBehaviour() != DimensionBehaviour.MATCH_CONSTRAINT) {
                }
                if (constraintWidget.getVerticalDimensionBehaviour() != DimensionBehaviour.MATCH_CONSTRAINT) {
                }
                if ((constraintWidget.getHorizontalDimensionBehaviour() != DimensionBehaviour.MATCH_CONSTRAINT ? 1 : null) != null) {
                }
                if (constraintWidget.isInHorizontalChain()) {
                }
                if (constraintWidget.isInVerticalChain()) {
                }
                if (constraintWidget instanceof VirtualLayout) {
                    if (constraintWidget.isInHorizontalChain()) {
                        if (constraintWidget.isInVerticalChain()) {
                            i10++;
                        }
                    }
                }
                i14 = 0;
                break;
            }
        }
        if (i14 != 0) {
            metrics = LinearSystem.sMetrics;
            if (metrics != null) {
                metrics.measures++;
            }
        }
        if (i15 == 1073741824) {
        }
        if ((i14 & i10) == 0) {
            constraintWidget4.horizontalRun.clear();
            constraintWidget4.verticalRun.clear();
            it = constraintWidgetContainer.getChildren().iterator();
            while (it.hasNext()) {
                ConstraintWidget constraintWidget52 = (ConstraintWidget) it.next();
                constraintWidget52.horizontalRun.clear();
                constraintWidget52.verticalRun.clear();
            }
            directMeasureSetup = false;
            min = 0;
        } else {
            i14 = Math.min(constraintWidgetContainer.getMaxWidth(), i5);
            min = Math.min(constraintWidgetContainer.getMaxHeight(), i7);
            constraintWidget4.setWidth(i14);
            constraintWidgetContainer.invalidateGraph();
            constraintWidget4.setHeight(min);
            constraintWidgetContainer.invalidateGraph();
            if (i15 == 1073741824) {
            }
            directMeasureSetup = constraintWidget4.directMeasureSetup(enabled);
            if (i15 != 1073741824) {
                min = 0;
            } else {
                directMeasureSetup &= constraintWidget4.directMeasureWithOrientation(enabled, 0);
                min = 1;
            }
            if (i16 == 1073741824) {
                directMeasureSetup &= constraintWidget4.directMeasureWithOrientation(enabled, 1);
                min++;
            }
            if (directMeasureSetup) {
                if (i15 != 1073741824) {
                }
                if (i16 != 1073741824) {
                }
                constraintWidget4.updateFromRuns(i15 != 1073741824, i16 != 1073741824);
            }
        }
        if (directMeasureSetup) {
        }
        if (size > 0) {
            measureChildren(constraintWidgetContainer);
        }
        i14 = constraintWidgetContainer.getOptimizationLevel();
        i15 = basicMeasure.mVariableDimensionsWidgets.size();
        if (size > 0) {
            solveLinearSystem(constraintWidget4, "First pass", width2, height3);
        }
        if (i15 > 0) {
            if (constraintWidgetContainer.getHorizontalDimensionBehaviour() != DimensionBehaviour.WRAP_CONTENT) {
            }
            if (constraintWidgetContainer.getVerticalDimensionBehaviour() != DimensionBehaviour.WRAP_CONTENT) {
            }
            min = Math.max(constraintWidgetContainer.getWidth(), basicMeasure.constraintWidgetContainer.getMinWidth());
            max = Math.max(constraintWidgetContainer.getHeight(), basicMeasure.constraintWidgetContainer.getMinHeight());
            i11 = 0;
            i12 = 0;
            while (i11 < i15) {
                constraintWidget2 = (ConstraintWidget) basicMeasure.mVariableDimensionsWidgets.get(i11);
                if (constraintWidget2 instanceof VirtualLayout) {
                    width = constraintWidget2.getWidth();
                    i10 = constraintWidget2.getHeight();
                    i4 = i14;
                    i12 |= measure(measurer, constraintWidget2, true);
                    i14 = constraintWidget2.getWidth();
                    i5 = i12;
                    i12 = constraintWidget2.getHeight();
                    if (i14 == width) {
                        i14 = i5;
                    } else {
                        constraintWidget2.setWidth(i14);
                        min = Math.max(min, constraintWidget2.getRight() + constraintWidget2.getAnchor(Type.RIGHT).getMargin());
                        i14 = 1;
                    }
                    if (i12 != i10) {
                        constraintWidget2.setHeight(i12);
                        max = Math.max(max, constraintWidget2.getBottom() + constraintWidget2.getAnchor(Type.BOTTOM).getMargin());
                        i14 = 1;
                    }
                    i12 = i14 | ((VirtualLayout) constraintWidget2).needSolverPass();
                } else {
                    i4 = i14;
                }
                i11++;
                i14 = i4;
            }
            i4 = i14;
            i14 = 0;
            while (i14 < 2) {
                width = 0;
                while (width < i15) {
                    constraintWidget3 = (ConstraintWidget) basicMeasure.mVariableDimensionsWidgets.get(width);
                    if (constraintWidget3 instanceof Guideline) {
                        if (constraintWidget3.getVisibility() == 8) {
                            if (constraintWidget3.horizontalRun.dimension.resolved) {
                            }
                            if (constraintWidget3 instanceof VirtualLayout) {
                                i11 = constraintWidget3.getWidth();
                                height = constraintWidget3.getHeight();
                                i5 = i15;
                                i15 = constraintWidget3.getBaselineDistance();
                                i13 = i14;
                                i12 |= measure(measurer, constraintWidget3, true);
                                i14 = constraintWidget3.getWidth();
                                i8 = measurer;
                                height2 = constraintWidget3.getHeight();
                                if (i14 != i11) {
                                    constraintWidget3.setWidth(i14);
                                    min = Math.max(min, constraintWidget3.getRight() + constraintWidget3.getAnchor(Type.RIGHT).getMargin());
                                    i12 = 1;
                                }
                                if (height2 != height) {
                                    constraintWidget3.setHeight(height2);
                                    max = Math.max(max, constraintWidget3.getBottom() + constraintWidget3.getAnchor(Type.BOTTOM).getMargin());
                                    i12 = 1;
                                }
                                i12 = 1;
                                width++;
                                i15 = i5;
                                measurer = i8;
                                i14 = i13;
                            }
                        }
                    }
                    i13 = i14;
                    i5 = i15;
                    i8 = measurer;
                    width++;
                    i15 = i5;
                    measurer = i8;
                    i14 = i13;
                }
                i13 = i14;
                i5 = i15;
                i8 = measurer;
                if (i12 != 0) {
                    solveLinearSystem(constraintWidget4, "intermediate pass", width2, height3);
                    i12 = 0;
                }
                i14 = i13 + 1;
                i15 = i5;
                measurer = i8;
            }
            if (i12 != 0) {
                solveLinearSystem(constraintWidget4, "2nd pass", width2, height3);
                if (constraintWidgetContainer.getWidth() >= min) {
                    obj = null;
                } else {
                    constraintWidget4.setWidth(min);
                    obj = 1;
                }
                if (constraintWidgetContainer.getHeight() < max) {
                    constraintWidget4.setHeight(max);
                    obj = 1;
                }
                if (obj != null) {
                    solveLinearSystem(constraintWidget4, "3rd pass", width2, height3);
                }
            }
            i14 = i4;
        }
        constraintWidget4.setOptimizationLevel(i14);
    }

    private boolean measure(Measurer measurer, ConstraintWidget constraintWidget, boolean z) {
        this.mMeasure.horizontalBehavior = constraintWidget.getHorizontalDimensionBehaviour();
        this.mMeasure.verticalBehavior = constraintWidget.getVerticalDimensionBehaviour();
        this.mMeasure.horizontalDimension = constraintWidget.getWidth();
        this.mMeasure.verticalDimension = constraintWidget.getHeight();
        Measure measure = this.mMeasure;
        measure.measuredNeedsSolverPass = false;
        measure.useDeprecated = z;
        z = measure.horizontalBehavior == DimensionBehaviour.MATCH_CONSTRAINT;
        Object obj = this.mMeasure.verticalBehavior == DimensionBehaviour.MATCH_CONSTRAINT ? 1 : null;
        z = z && constraintWidget.mDimensionRatio <= false;
        obj = (obj == null || constraintWidget.mDimensionRatio <= 0.0f) ? null : 1;
        if (z && constraintWidget.mResolvedMatchConstraintDefault[0]) {
            this.mMeasure.horizontalBehavior = DimensionBehaviour.FIXED;
        }
        if (obj != null && constraintWidget.mResolvedMatchConstraintDefault[1]) {
            this.mMeasure.verticalBehavior = DimensionBehaviour.FIXED;
        }
        measurer.measure(constraintWidget, this.mMeasure);
        constraintWidget.setWidth(this.mMeasure.measuredWidth);
        constraintWidget.setHeight(this.mMeasure.measuredHeight);
        constraintWidget.setHasBaseline(this.mMeasure.measuredHasBaseline);
        constraintWidget.setBaselineDistance(this.mMeasure.measuredBaseline);
        measurer = this.mMeasure;
        measurer.useDeprecated = false;
        return measurer.measuredNeedsSolverPass;
    }
}
