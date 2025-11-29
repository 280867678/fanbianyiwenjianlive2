package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.Barrier;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure.Measure;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure.Measurer;
import com.seven.movie.common.utils.IOUtils;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;

public class DependencyGraph {
    private static final boolean USE_GROUPS = true;
    private ConstraintWidgetContainer container;
    private ConstraintWidgetContainer mContainer;
    ArrayList<RunGroup> mGroups = new ArrayList();
    private Measure mMeasure = new Measure();
    private Measurer mMeasurer = null;
    private boolean mNeedBuildGraph = true;
    private boolean mNeedRedoMeasures = true;
    private ArrayList<WidgetRun> mRuns = new ArrayList();
    private ArrayList<RunGroup> runGroups = new ArrayList();

    public DependencyGraph(ConstraintWidgetContainer constraintWidgetContainer) {
        this.container = constraintWidgetContainer;
        this.mContainer = constraintWidgetContainer;
    }

    public void setMeasurer(Measurer measurer) {
        this.mMeasurer = measurer;
    }

    private int computeWrap(ConstraintWidgetContainer constraintWidgetContainer, int i) {
        int size = this.mGroups.size();
        long j = 0;
        for (int i2 = 0; i2 < size; i2++) {
            j = Math.max(j, ((RunGroup) this.mGroups.get(i2)).computeWrapSize(constraintWidgetContainer, i));
        }
        return (int) j;
    }

    public void defineTerminalWidgets(DimensionBehaviour dimensionBehaviour, DimensionBehaviour dimensionBehaviour2) {
        if (this.mNeedBuildGraph) {
            buildGraph();
            Iterator it = this.container.mChildren.iterator();
            Object obj = null;
            while (it.hasNext()) {
                ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
                boolean[] zArr = constraintWidget.isTerminalWidget;
                zArr[0] = true;
                zArr[1] = true;
                if (constraintWidget instanceof Barrier) {
                    obj = 1;
                }
            }
            if (obj == null) {
                it = this.mGroups.iterator();
                while (it.hasNext()) {
                    ((RunGroup) it.next()).defineTerminalWidgets(dimensionBehaviour == DimensionBehaviour.WRAP_CONTENT, dimensionBehaviour2 == DimensionBehaviour.WRAP_CONTENT);
                }
            }
        }
    }

    public boolean directMeasure(boolean z) {
        z &= true;
        boolean z2 = false;
        if (this.mNeedBuildGraph || this.mNeedRedoMeasures) {
            Iterator it = this.container.mChildren.iterator();
            while (it.hasNext()) {
                ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
                constraintWidget.measured = false;
                constraintWidget.horizontalRun.reset();
                constraintWidget.verticalRun.reset();
            }
            ConstraintWidget constraintWidget2 = this.container;
            constraintWidget2.measured = false;
            constraintWidget2.horizontalRun.reset();
            this.container.verticalRun.reset();
            this.mNeedRedoMeasures = false;
        }
        if (basicMeasureWidgets(this.mContainer)) {
            return false;
        }
        Iterator it2;
        WidgetRun widgetRun;
        this.container.setX(0);
        this.container.setY(0);
        DimensionBehaviour dimensionBehaviour = this.container.getDimensionBehaviour(0);
        DimensionBehaviour dimensionBehaviour2 = this.container.getDimensionBehaviour(1);
        if (this.mNeedBuildGraph) {
            buildGraph();
        }
        int x = this.container.getX();
        int y = this.container.getY();
        this.container.horizontalRun.start.resolve(x);
        this.container.verticalRun.start.resolve(y);
        measureWidgets();
        DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour == dimensionBehaviour3 || dimensionBehaviour2 == dimensionBehaviour3) {
            if (z) {
                Iterator it3 = this.mRuns.iterator();
                while (it3.hasNext()) {
                    if (!((WidgetRun) it3.next()).supportsWrapComputation()) {
                        z = false;
                        break;
                    }
                }
            }
            if (z && dimensionBehaviour == DimensionBehaviour.WRAP_CONTENT) {
                this.container.setHorizontalDimensionBehaviour(DimensionBehaviour.FIXED);
                ConstraintWidget constraintWidget3 = this.container;
                constraintWidget3.setWidth(computeWrap(constraintWidget3, 0));
                constraintWidget3 = this.container;
                constraintWidget3.horizontalRun.dimension.resolve(constraintWidget3.getWidth());
            }
            if (z && dimensionBehaviour2 == DimensionBehaviour.WRAP_CONTENT) {
                this.container.setVerticalDimensionBehaviour(DimensionBehaviour.FIXED);
                z = this.container;
                z.setHeight(computeWrap(z, 1));
                z = this.container;
                z.verticalRun.dimension.resolve(z.getHeight());
            }
        }
        z = this.container.mListDimensionBehaviors;
        if (z[0] != DimensionBehaviour.FIXED) {
            if (z[0] != DimensionBehaviour.MATCH_PARENT) {
                z = false;
                it2 = this.mRuns.iterator();
                while (it2.hasNext()) {
                    widgetRun = (WidgetRun) it2.next();
                    if (widgetRun.widget == this.container || widgetRun.resolved) {
                        widgetRun.applyToWidget();
                    }
                }
                it2 = this.mRuns.iterator();
                while (it2.hasNext()) {
                    widgetRun = (WidgetRun) it2.next();
                    if (z || widgetRun.widget != this.container) {
                        if (widgetRun.start.resolved) {
                            if (widgetRun.end.resolved || (widgetRun instanceof GuidelineReference)) {
                                if (!(widgetRun.dimension.resolved || (widgetRun instanceof ChainRun) || (widgetRun instanceof GuidelineReference))) {
                                    break;
                                }
                            }
                            break;
                        }
                        break;
                    }
                }
                z2 = true;
                this.container.setHorizontalDimensionBehaviour(dimensionBehaviour);
                this.container.setVerticalDimensionBehaviour(dimensionBehaviour2);
                return z2;
            }
        }
        z = this.container.getWidth() + x;
        this.container.horizontalRun.end.resolve(z);
        this.container.horizontalRun.dimension.resolve(z - x);
        measureWidgets();
        z = this.container.mListDimensionBehaviors;
        if (z[1] == DimensionBehaviour.FIXED || z[1] == DimensionBehaviour.MATCH_PARENT) {
            z = this.container.getHeight() + y;
            this.container.verticalRun.end.resolve(z);
            this.container.verticalRun.dimension.resolve(z - y);
        }
        measureWidgets();
        z = true;
        it2 = this.mRuns.iterator();
        while (it2.hasNext()) {
            widgetRun = (WidgetRun) it2.next();
            if (widgetRun.widget == this.container) {
            }
            widgetRun.applyToWidget();
        }
        it2 = this.mRuns.iterator();
        while (it2.hasNext()) {
            widgetRun = (WidgetRun) it2.next();
            if (!z) {
            }
            if (widgetRun.start.resolved) {
                break;
            }
            if (!widgetRun.end.resolved) {
            }
            break;
        }
        z2 = true;
        this.container.setHorizontalDimensionBehaviour(dimensionBehaviour);
        this.container.setVerticalDimensionBehaviour(dimensionBehaviour2);
        return z2;
    }

    public boolean directMeasureSetup(boolean z) {
        if (this.mNeedBuildGraph) {
            z = this.container.mChildren.iterator();
            while (z.hasNext()) {
                ConstraintWidget constraintWidget = (ConstraintWidget) z.next();
                constraintWidget.measured = false;
                WidgetRun widgetRun = constraintWidget.horizontalRun;
                widgetRun.dimension.resolved = false;
                widgetRun.resolved = false;
                widgetRun.reset();
                WidgetRun widgetRun2 = constraintWidget.verticalRun;
                widgetRun2.dimension.resolved = false;
                widgetRun2.resolved = false;
                widgetRun2.reset();
            }
            z = this.container;
            z.measured = false;
            z = z.horizontalRun;
            z.dimension.resolved = false;
            z.resolved = false;
            z.reset();
            z = this.container.verticalRun;
            z.dimension.resolved = false;
            z.resolved = false;
            z.reset();
            buildGraph();
        }
        if (basicMeasureWidgets(this.mContainer)) {
            return false;
        }
        this.container.setX(0);
        this.container.setY(0);
        this.container.horizontalRun.start.resolve(0);
        this.container.verticalRun.start.resolve(0);
        return true;
    }

    public boolean directMeasureWithOrientation(boolean z, int i) {
        Iterator it;
        z &= true;
        boolean z2 = false;
        DimensionBehaviour dimensionBehaviour = this.container.getDimensionBehaviour(0);
        DimensionBehaviour dimensionBehaviour2 = this.container.getDimensionBehaviour(1);
        int x = this.container.getX();
        int y = this.container.getY();
        if (z) {
            DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour3 || dimensionBehaviour2 == dimensionBehaviour3) {
                Iterator it2 = this.mRuns.iterator();
                while (it2.hasNext()) {
                    WidgetRun widgetRun = (WidgetRun) it2.next();
                    if (widgetRun.orientation == i && !widgetRun.supportsWrapComputation()) {
                        z = false;
                        break;
                    }
                }
                if (i == 0) {
                    if (z && dimensionBehaviour == DimensionBehaviour.WRAP_CONTENT) {
                        this.container.setHorizontalDimensionBehaviour(DimensionBehaviour.FIXED);
                        z = this.container;
                        z.setWidth(computeWrap(z, 0));
                        z = this.container;
                        z.horizontalRun.dimension.resolve(z.getWidth());
                    }
                } else if (z && dimensionBehaviour2 == DimensionBehaviour.WRAP_CONTENT) {
                    this.container.setVerticalDimensionBehaviour(DimensionBehaviour.FIXED);
                    z = this.container;
                    z.setHeight(computeWrap(z, 1));
                    z = this.container;
                    z.verticalRun.dimension.resolve(z.getHeight());
                }
            }
        }
        WidgetRun widgetRun2;
        if (i == 0) {
            z = this.container.mListDimensionBehaviors;
            if (z[0] == DimensionBehaviour.FIXED || z[0] == DimensionBehaviour.MATCH_PARENT) {
                z = this.container.getWidth() + x;
                this.container.horizontalRun.end.resolve(z);
                this.container.horizontalRun.dimension.resolve(z - x);
                z = true;
                measureWidgets();
                it = this.mRuns.iterator();
                while (it.hasNext()) {
                    widgetRun2 = (WidgetRun) it.next();
                    if (widgetRun2.orientation != i) {
                        if (widgetRun2.widget == this.container || widgetRun2.resolved) {
                            widgetRun2.applyToWidget();
                        }
                    }
                }
                it = this.mRuns.iterator();
                while (it.hasNext()) {
                    widgetRun2 = (WidgetRun) it.next();
                    if (widgetRun2.orientation != i) {
                        if (z || widgetRun2.widget != this.container) {
                            if (!widgetRun2.start.resolved) {
                                if (widgetRun2.end.resolved) {
                                    if (!((widgetRun2 instanceof ChainRun) || widgetRun2.dimension.resolved)) {
                                        break;
                                    }
                                }
                                break;
                            }
                            break;
                        }
                    }
                }
                z2 = true;
                this.container.setHorizontalDimensionBehaviour(dimensionBehaviour);
                this.container.setVerticalDimensionBehaviour(dimensionBehaviour2);
                return z2;
            }
        }
        z = this.container.mListDimensionBehaviors;
        if (z[1] != DimensionBehaviour.FIXED) {
            if (z[1] == DimensionBehaviour.MATCH_PARENT) {
            }
        }
        z = this.container.getHeight() + y;
        this.container.verticalRun.end.resolve(z);
        this.container.verticalRun.dimension.resolve(z - y);
        z = true;
        measureWidgets();
        it = this.mRuns.iterator();
        while (it.hasNext()) {
            widgetRun2 = (WidgetRun) it.next();
            if (widgetRun2.orientation != i) {
                if (widgetRun2.widget == this.container) {
                }
                widgetRun2.applyToWidget();
            }
        }
        it = this.mRuns.iterator();
        while (it.hasNext()) {
            widgetRun2 = (WidgetRun) it.next();
            if (widgetRun2.orientation != i) {
                if (!z) {
                }
                if (!widgetRun2.start.resolved) {
                    if (widgetRun2.end.resolved) {
                        break;
                    }
                    break;
                }
                break;
            }
        }
        z2 = true;
        this.container.setHorizontalDimensionBehaviour(dimensionBehaviour);
        this.container.setVerticalDimensionBehaviour(dimensionBehaviour2);
        return z2;
        z = false;
        measureWidgets();
        it = this.mRuns.iterator();
        while (it.hasNext()) {
            widgetRun2 = (WidgetRun) it.next();
            if (widgetRun2.orientation != i) {
                if (widgetRun2.widget == this.container) {
                }
                widgetRun2.applyToWidget();
            }
        }
        it = this.mRuns.iterator();
        while (it.hasNext()) {
            widgetRun2 = (WidgetRun) it.next();
            if (widgetRun2.orientation != i) {
                if (z) {
                }
                if (!widgetRun2.start.resolved) {
                    if (widgetRun2.end.resolved) {
                        break;
                    }
                    break;
                }
                break;
            }
        }
        z2 = true;
        this.container.setHorizontalDimensionBehaviour(dimensionBehaviour);
        this.container.setVerticalDimensionBehaviour(dimensionBehaviour2);
        return z2;
    }

    private void measure(ConstraintWidget constraintWidget, DimensionBehaviour dimensionBehaviour, int i, DimensionBehaviour dimensionBehaviour2, int i2) {
        Measure measure = this.mMeasure;
        measure.horizontalBehavior = dimensionBehaviour;
        measure.verticalBehavior = dimensionBehaviour2;
        measure.horizontalDimension = i;
        measure.verticalDimension = i2;
        this.mMeasurer.measure(constraintWidget, measure);
        constraintWidget.setWidth(this.mMeasure.measuredWidth);
        constraintWidget.setHeight(this.mMeasure.measuredHeight);
        constraintWidget.setHasBaseline(this.mMeasure.measuredHasBaseline);
        constraintWidget.setBaselineDistance(this.mMeasure.measuredBaseline);
    }

    private boolean basicMeasureWidgets(ConstraintWidgetContainer constraintWidgetContainer) {
        Iterator it = constraintWidgetContainer.mChildren.iterator();
        while (it.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
            DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.mListDimensionBehaviors;
            DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
            DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
            if (constraintWidget.getVisibility() == 8) {
                constraintWidget.measured = true;
            } else {
                DimensionBehaviour dimensionBehaviour3;
                int width;
                int height;
                int i;
                ConstraintWidget constraintWidget2;
                ConstraintAnchor[] constraintAnchorArr;
                float f;
                if (constraintWidget.mMatchConstraintPercentWidth < 1.0f && dimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT) {
                    constraintWidget.mMatchConstraintDefaultWidth = 2;
                }
                if (constraintWidget.mMatchConstraintPercentHeight < 1.0f && dimensionBehaviour2 == DimensionBehaviour.MATCH_CONSTRAINT) {
                    constraintWidget.mMatchConstraintDefaultHeight = 2;
                }
                if (constraintWidget.getDimensionRatio() > 0.0f) {
                    if (dimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour2 == DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour2 == DimensionBehaviour.FIXED)) {
                        constraintWidget.mMatchConstraintDefaultWidth = 3;
                    } else if (dimensionBehaviour2 == DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour == DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour == DimensionBehaviour.FIXED)) {
                        constraintWidget.mMatchConstraintDefaultHeight = 3;
                    } else {
                        dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
                        if (dimensionBehaviour == dimensionBehaviour3 && dimensionBehaviour2 == dimensionBehaviour3) {
                            if (constraintWidget.mMatchConstraintDefaultWidth == 0) {
                                constraintWidget.mMatchConstraintDefaultWidth = 3;
                            }
                            if (constraintWidget.mMatchConstraintDefaultHeight == 0) {
                                constraintWidget.mMatchConstraintDefaultHeight = 3;
                            }
                        }
                    }
                }
                if (dimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.mMatchConstraintDefaultWidth == 1 && (constraintWidget.mLeft.mTarget == null || constraintWidget.mRight.mTarget == null)) {
                    dimensionBehaviour = DimensionBehaviour.WRAP_CONTENT;
                }
                dimensionBehaviour3 = dimensionBehaviour;
                if (dimensionBehaviour2 == DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.mMatchConstraintDefaultHeight == 1 && (constraintWidget.mTop.mTarget == null || constraintWidget.mBottom.mTarget == null)) {
                    dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                }
                DimensionBehaviour dimensionBehaviour4 = dimensionBehaviour2;
                WidgetRun widgetRun = constraintWidget.horizontalRun;
                widgetRun.dimensionBehavior = dimensionBehaviour3;
                widgetRun.matchConstraintsType = constraintWidget.mMatchConstraintDefaultWidth;
                widgetRun = constraintWidget.verticalRun;
                widgetRun.dimensionBehavior = dimensionBehaviour4;
                widgetRun.matchConstraintsType = constraintWidget.mMatchConstraintDefaultHeight;
                if (dimensionBehaviour3 == DimensionBehaviour.MATCH_PARENT || dimensionBehaviour3 == DimensionBehaviour.FIXED || dimensionBehaviour3 == DimensionBehaviour.WRAP_CONTENT) {
                    if (!(dimensionBehaviour4 == DimensionBehaviour.MATCH_PARENT || dimensionBehaviour4 == DimensionBehaviour.FIXED)) {
                        if (dimensionBehaviour4 == DimensionBehaviour.WRAP_CONTENT) {
                        }
                    }
                    int width2 = constraintWidget.getWidth();
                    if (dimensionBehaviour3 == DimensionBehaviour.MATCH_PARENT) {
                        width = (constraintWidgetContainer.getWidth() - constraintWidget.mLeft.mMargin) - constraintWidget.mRight.mMargin;
                        dimensionBehaviour3 = DimensionBehaviour.FIXED;
                    } else {
                        width = width2;
                    }
                    width2 = constraintWidget.getHeight();
                    if (dimensionBehaviour4 == DimensionBehaviour.MATCH_PARENT) {
                        height = (constraintWidgetContainer.getHeight() - constraintWidget.mTop.mMargin) - constraintWidget.mBottom.mMargin;
                        dimensionBehaviour4 = DimensionBehaviour.FIXED;
                    } else {
                        height = width2;
                    }
                    measure(constraintWidget, dimensionBehaviour3, width, dimensionBehaviour4, height);
                    constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                    constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                    constraintWidget.measured = true;
                }
                if (dimensionBehaviour3 == DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour4 == DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour4 == DimensionBehaviour.FIXED)) {
                    i = constraintWidget.mMatchConstraintDefaultWidth;
                    if (i == 3) {
                        DimensionBehaviour dimensionBehaviour5 = DimensionBehaviour.WRAP_CONTENT;
                        if (dimensionBehaviour4 == dimensionBehaviour5) {
                            measure(constraintWidget, dimensionBehaviour5, 0, dimensionBehaviour5, 0);
                        }
                        height = constraintWidget.getHeight();
                        width = (int) ((((float) height) * constraintWidget.mDimensionRatio) + 0.5f);
                        dimensionBehaviour4 = DimensionBehaviour.FIXED;
                        measure(constraintWidget, dimensionBehaviour4, width, dimensionBehaviour4, height);
                        constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                        constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                        constraintWidget.measured = true;
                    } else if (i == 1) {
                        measure(constraintWidget, DimensionBehaviour.WRAP_CONTENT, 0, dimensionBehaviour4, 0);
                        constraintWidget.horizontalRun.dimension.wrapValue = constraintWidget.getWidth();
                    } else if (i == 2) {
                        dimensionBehaviourArr = constraintWidgetContainer.mListDimensionBehaviors;
                        if (dimensionBehaviourArr[0] == DimensionBehaviour.FIXED || dimensionBehaviourArr[0] == DimensionBehaviour.MATCH_PARENT) {
                            constraintWidget2 = constraintWidget;
                            measure(constraintWidget2, DimensionBehaviour.FIXED, (int) ((constraintWidget.mMatchConstraintPercentWidth * ((float) constraintWidgetContainer.getWidth())) + 0.5f), dimensionBehaviour4, constraintWidget.getHeight());
                            constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                            constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                            constraintWidget.measured = true;
                        }
                    } else {
                        constraintAnchorArr = constraintWidget.mListAnchors;
                        if (constraintAnchorArr[0].mTarget == null || constraintAnchorArr[1].mTarget == null) {
                            measure(constraintWidget, DimensionBehaviour.WRAP_CONTENT, 0, dimensionBehaviour4, 0);
                            constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                            constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                            constraintWidget.measured = true;
                        }
                    }
                }
                if (dimensionBehaviour4 == DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour3 == DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour3 == DimensionBehaviour.FIXED)) {
                    i = constraintWidget.mMatchConstraintDefaultHeight;
                    if (i == 3) {
                        dimensionBehaviour4 = DimensionBehaviour.WRAP_CONTENT;
                        if (dimensionBehaviour3 == dimensionBehaviour4) {
                            measure(constraintWidget, dimensionBehaviour4, 0, dimensionBehaviour4, 0);
                        }
                        width = constraintWidget.getWidth();
                        f = constraintWidget.mDimensionRatio;
                        if (constraintWidget.getDimensionRatioSide() == -1) {
                            f = 1.0f / f;
                        }
                        height = (int) ((((float) width) * f) + 0.5f);
                        dimensionBehaviour4 = DimensionBehaviour.FIXED;
                        measure(constraintWidget, dimensionBehaviour4, width, dimensionBehaviour4, height);
                        constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                        constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                        constraintWidget.measured = true;
                    } else if (i == 1) {
                        measure(constraintWidget, dimensionBehaviour3, 0, DimensionBehaviour.WRAP_CONTENT, 0);
                        constraintWidget.verticalRun.dimension.wrapValue = constraintWidget.getHeight();
                    } else if (i == 2) {
                        dimensionBehaviourArr = constraintWidgetContainer.mListDimensionBehaviors;
                        if (dimensionBehaviourArr[1] == DimensionBehaviour.FIXED || dimensionBehaviourArr[1] == DimensionBehaviour.MATCH_PARENT) {
                            f = constraintWidget.mMatchConstraintPercentHeight;
                            constraintWidget2 = constraintWidget;
                            measure(constraintWidget2, dimensionBehaviour3, constraintWidget.getWidth(), DimensionBehaviour.FIXED, (int) ((f * ((float) constraintWidgetContainer.getHeight())) + 0.5f));
                            constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                            constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                            constraintWidget.measured = true;
                        }
                    } else {
                        constraintAnchorArr = constraintWidget.mListAnchors;
                        if (constraintAnchorArr[2].mTarget == null || constraintAnchorArr[3].mTarget == null) {
                            measure(constraintWidget, DimensionBehaviour.WRAP_CONTENT, 0, dimensionBehaviour4, 0);
                            constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                            constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                            constraintWidget.measured = true;
                        }
                    }
                }
                dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour3 == dimensionBehaviour2 && dimensionBehaviour4 == dimensionBehaviour2) {
                    i = constraintWidget.mMatchConstraintDefaultWidth;
                    if (i != 1) {
                        int i2 = constraintWidget.mMatchConstraintDefaultHeight;
                        if (i2 != 1) {
                            if (i2 == 2 && i == 2) {
                                dimensionBehaviourArr = constraintWidgetContainer.mListDimensionBehaviors;
                                dimensionBehaviour = dimensionBehaviourArr[0];
                                dimensionBehaviour3 = DimensionBehaviour.FIXED;
                                if (dimensionBehaviour == dimensionBehaviour3 || dimensionBehaviourArr[0] == dimensionBehaviour3) {
                                    DimensionBehaviour[] dimensionBehaviourArr2 = constraintWidgetContainer.mListDimensionBehaviors;
                                    dimensionBehaviour2 = dimensionBehaviourArr2[1];
                                    dimensionBehaviour = DimensionBehaviour.FIXED;
                                    if (dimensionBehaviour2 == dimensionBehaviour || dimensionBehaviourArr2[1] == dimensionBehaviour) {
                                        f = constraintWidget.mMatchConstraintPercentWidth;
                                        width = (int) ((f * ((float) constraintWidgetContainer.getWidth())) + 0.5f);
                                        height = (int) ((constraintWidget.mMatchConstraintPercentHeight * ((float) constraintWidgetContainer.getHeight())) + 0.5f);
                                        dimensionBehaviour4 = DimensionBehaviour.FIXED;
                                        measure(constraintWidget, dimensionBehaviour4, width, dimensionBehaviour4, height);
                                        constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                                        constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                                        constraintWidget.measured = true;
                                    }
                                }
                            }
                        }
                    }
                    dimensionBehaviour4 = DimensionBehaviour.WRAP_CONTENT;
                    measure(constraintWidget, dimensionBehaviour4, 0, dimensionBehaviour4, 0);
                    constraintWidget.horizontalRun.dimension.wrapValue = constraintWidget.getWidth();
                    constraintWidget.verticalRun.dimension.wrapValue = constraintWidget.getHeight();
                }
            }
        }
        return false;
    }

    public void measureWidgets() {
        Iterator it = this.container.mChildren.iterator();
        while (it.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
            if (!constraintWidget.measured) {
                Object obj;
                DependencyNode dependencyNode;
                boolean z;
                DependencyNode dependencyNode2;
                boolean z2;
                DimensionDependency dimensionDependency;
                DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.mListDimensionBehaviors;
                int i = 0;
                DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                int i2 = constraintWidget.mMatchConstraintDefaultWidth;
                int i3 = constraintWidget.mMatchConstraintDefaultHeight;
                if (dimensionBehaviour != DimensionBehaviour.WRAP_CONTENT) {
                    if (dimensionBehaviour != DimensionBehaviour.MATCH_CONSTRAINT || i2 != 1) {
                        obj = null;
                        if (dimensionBehaviour2 == DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour2 == DimensionBehaviour.MATCH_CONSTRAINT && i3 == 1)) {
                            i = 1;
                        }
                        dependencyNode = constraintWidget.horizontalRun.dimension;
                        z = dependencyNode.resolved;
                        dependencyNode2 = constraintWidget.verticalRun.dimension;
                        z2 = dependencyNode2.resolved;
                        if (!z && z2) {
                            DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.FIXED;
                            measure(constraintWidget, dimensionBehaviour3, dependencyNode.value, dimensionBehaviour3, dependencyNode2.value);
                            constraintWidget.measured = true;
                        } else if (!z && r3 != 0) {
                            measure(constraintWidget, DimensionBehaviour.FIXED, constraintWidget.horizontalRun.dimension.value, DimensionBehaviour.WRAP_CONTENT, constraintWidget.verticalRun.dimension.value);
                            if (dimensionBehaviour2 == DimensionBehaviour.MATCH_CONSTRAINT) {
                                constraintWidget.verticalRun.dimension.wrapValue = constraintWidget.getHeight();
                            } else {
                                constraintWidget.verticalRun.dimension.resolve(constraintWidget.getHeight());
                                constraintWidget.measured = true;
                            }
                        } else if (z2 && r2 != null) {
                            measure(constraintWidget, DimensionBehaviour.WRAP_CONTENT, constraintWidget.horizontalRun.dimension.value, DimensionBehaviour.FIXED, constraintWidget.verticalRun.dimension.value);
                            if (dimensionBehaviour != DimensionBehaviour.MATCH_CONSTRAINT) {
                                constraintWidget.horizontalRun.dimension.wrapValue = constraintWidget.getWidth();
                            } else {
                                constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                                constraintWidget.measured = true;
                            }
                        }
                        if (constraintWidget.measured) {
                            dimensionDependency = constraintWidget.verticalRun.baselineDimension;
                            if (dimensionDependency != null) {
                                dimensionDependency.resolve(constraintWidget.getBaselineDistance());
                            }
                        }
                    }
                }
                obj = 1;
                i = 1;
                dependencyNode = constraintWidget.horizontalRun.dimension;
                z = dependencyNode.resolved;
                dependencyNode2 = constraintWidget.verticalRun.dimension;
                z2 = dependencyNode2.resolved;
                if (!z) {
                }
                if (!z) {
                }
                measure(constraintWidget, DimensionBehaviour.WRAP_CONTENT, constraintWidget.horizontalRun.dimension.value, DimensionBehaviour.FIXED, constraintWidget.verticalRun.dimension.value);
                if (dimensionBehaviour != DimensionBehaviour.MATCH_CONSTRAINT) {
                    constraintWidget.horizontalRun.dimension.resolve(constraintWidget.getWidth());
                    constraintWidget.measured = true;
                } else {
                    constraintWidget.horizontalRun.dimension.wrapValue = constraintWidget.getWidth();
                }
                if (constraintWidget.measured) {
                    dimensionDependency = constraintWidget.verticalRun.baselineDimension;
                    if (dimensionDependency != null) {
                        dimensionDependency.resolve(constraintWidget.getBaselineDistance());
                    }
                }
            }
        }
    }

    public void invalidateGraph() {
        this.mNeedBuildGraph = true;
    }

    public void invalidateMeasures() {
        this.mNeedRedoMeasures = true;
    }

    public void buildGraph() {
        buildGraph(this.mRuns);
        this.mGroups.clear();
        RunGroup.index = 0;
        findGroup(this.container.horizontalRun, 0, this.mGroups);
        findGroup(this.container.verticalRun, 1, this.mGroups);
        this.mNeedBuildGraph = false;
    }

    public void buildGraph(ArrayList<WidgetRun> arrayList) {
        arrayList.clear();
        this.mContainer.horizontalRun.clear();
        this.mContainer.verticalRun.clear();
        arrayList.add(this.mContainer.horizontalRun);
        arrayList.add(this.mContainer.verticalRun);
        Iterator it = this.mContainer.mChildren.iterator();
        Collection collection = null;
        while (it.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
            if (constraintWidget instanceof Guideline) {
                arrayList.add(new GuidelineReference(constraintWidget));
            } else {
                if (constraintWidget.isInHorizontalChain()) {
                    if (constraintWidget.horizontalChainRun == null) {
                        constraintWidget.horizontalChainRun = new ChainRun(constraintWidget, 0);
                    }
                    if (collection == null) {
                        collection = new HashSet();
                    }
                    collection.add(constraintWidget.horizontalChainRun);
                } else {
                    arrayList.add(constraintWidget.horizontalRun);
                }
                if (constraintWidget.isInVerticalChain()) {
                    if (constraintWidget.verticalChainRun == null) {
                        constraintWidget.verticalChainRun = new ChainRun(constraintWidget, 1);
                    }
                    if (collection == null) {
                        collection = new HashSet();
                    }
                    collection.add(constraintWidget.verticalChainRun);
                } else {
                    arrayList.add(constraintWidget.verticalRun);
                }
                if (constraintWidget instanceof HelperWidget) {
                    arrayList.add(new HelperReferences(constraintWidget));
                }
            }
        }
        if (collection != null) {
            arrayList.addAll(collection);
        }
        it = arrayList.iterator();
        while (it.hasNext()) {
            ((WidgetRun) it.next()).clear();
        }
        arrayList = arrayList.iterator();
        while (arrayList.hasNext()) {
            WidgetRun widgetRun = (WidgetRun) arrayList.next();
            if (widgetRun.widget != this.mContainer) {
                widgetRun.apply();
            }
        }
    }

    private void displayGraph() {
        Iterator it = this.mRuns.iterator();
        String str = "digraph {\n";
        while (it.hasNext()) {
            str = generateDisplayGraph((WidgetRun) it.next(), str);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("\n}\n");
        String stringBuilder2 = stringBuilder.toString();
        PrintStream printStream = System.out;
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("content:<<\n");
        stringBuilder3.append(stringBuilder2);
        stringBuilder3.append("\n>>");
        printStream.println(stringBuilder3.toString());
    }

    private void applyGroup(DependencyNode dependencyNode, int i, int i2, DependencyNode dependencyNode2, ArrayList<RunGroup> arrayList, RunGroup runGroup) {
        dependencyNode = dependencyNode.run;
        if (dependencyNode.runGroup == null) {
            ConstraintWidget constraintWidget = this.container;
            if (dependencyNode == constraintWidget.horizontalRun) {
                return;
            }
            if (dependencyNode != constraintWidget.verticalRun) {
                if (runGroup == null) {
                    runGroup = new RunGroup(dependencyNode, i2);
                    arrayList.add(runGroup);
                }
                dependencyNode.runGroup = runGroup;
                runGroup.add(dependencyNode);
                for (Dependency dependency : dependencyNode.start.dependencies) {
                    if (dependency instanceof DependencyNode) {
                        applyGroup((DependencyNode) dependency, i, 0, dependencyNode2, arrayList, runGroup);
                    }
                }
                for (Dependency dependency2 : dependencyNode.end.dependencies) {
                    if (dependency2 instanceof DependencyNode) {
                        applyGroup((DependencyNode) dependency2, i, 1, dependencyNode2, arrayList, runGroup);
                    }
                }
                if (i == 1 && (dependencyNode instanceof VerticalWidgetRun)) {
                    for (Dependency dependency22 : ((VerticalWidgetRun) dependencyNode).baseline.dependencies) {
                        if (dependency22 instanceof DependencyNode) {
                            applyGroup((DependencyNode) dependency22, i, 2, dependencyNode2, arrayList, runGroup);
                        }
                    }
                }
                for (DependencyNode dependencyNode3 : dependencyNode.start.targets) {
                    if (dependencyNode3 == dependencyNode2) {
                        runGroup.dual = true;
                    }
                    applyGroup(dependencyNode3, i, 0, dependencyNode2, arrayList, runGroup);
                }
                for (DependencyNode dependencyNode32 : dependencyNode.end.targets) {
                    if (dependencyNode32 == dependencyNode2) {
                        runGroup.dual = true;
                    }
                    applyGroup(dependencyNode32, i, 1, dependencyNode2, arrayList, runGroup);
                }
                if (i == 1 && (dependencyNode instanceof VerticalWidgetRun) != 0) {
                    for (DependencyNode dependencyNode322 : ((VerticalWidgetRun) dependencyNode).baseline.targets) {
                        applyGroup(dependencyNode322, i, 2, dependencyNode2, arrayList, runGroup);
                    }
                }
            }
        }
    }

    private void findGroup(WidgetRun widgetRun, int i, ArrayList<RunGroup> arrayList) {
        for (Dependency dependency : widgetRun.start.dependencies) {
            if (dependency instanceof DependencyNode) {
                applyGroup((DependencyNode) dependency, i, 0, widgetRun.end, arrayList, null);
            } else if (dependency instanceof WidgetRun) {
                applyGroup(((WidgetRun) dependency).start, i, 0, widgetRun.end, arrayList, null);
            }
        }
        for (Dependency dependency2 : widgetRun.end.dependencies) {
            if (dependency2 instanceof DependencyNode) {
                applyGroup((DependencyNode) dependency2, i, 1, widgetRun.start, arrayList, null);
            } else if (dependency2 instanceof WidgetRun) {
                applyGroup(((WidgetRun) dependency2).end, i, 1, widgetRun.start, arrayList, null);
            }
        }
        if (i == 1) {
            for (Dependency dependency3 : ((VerticalWidgetRun) widgetRun).baseline.dependencies) {
                if (dependency3 instanceof DependencyNode) {
                    applyGroup((DependencyNode) dependency3, i, 2, null, arrayList, null);
                }
            }
        }
    }

    private String generateDisplayNode(DependencyNode dependencyNode, boolean z, String str) {
        for (DependencyNode dependencyNode2 : dependencyNode.targets) {
            StringBuilder stringBuilder = new StringBuilder();
            String str2 = IOUtils.LINE_SEPARATOR_UNIX;
            stringBuilder.append(str2);
            stringBuilder.append(dependencyNode.name());
            String stringBuilder2 = stringBuilder.toString();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(" -> ");
            stringBuilder3.append(dependencyNode2.name());
            String stringBuilder4 = stringBuilder3.toString();
            if (dependencyNode.margin > 0 || z || (dependencyNode.run instanceof HelperReferences)) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(stringBuilder4);
                stringBuilder.append("[");
                stringBuilder4 = stringBuilder.toString();
                if (dependencyNode.margin > 0) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(stringBuilder4);
                    stringBuilder.append("label=\"");
                    stringBuilder.append(dependencyNode.margin);
                    stringBuilder.append("\"");
                    stringBuilder4 = stringBuilder.toString();
                    if (z) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(stringBuilder4);
                        stringBuilder.append(",");
                        stringBuilder4 = stringBuilder.toString();
                    }
                }
                if (z) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(stringBuilder4);
                    stringBuilder.append(" style=dashed ");
                    stringBuilder4 = stringBuilder.toString();
                }
                if (dependencyNode.run instanceof HelperReferences) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(stringBuilder4);
                    stringBuilder.append(" style=bold,color=gray ");
                    stringBuilder4 = stringBuilder.toString();
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append(stringBuilder4);
                stringBuilder.append("]");
                stringBuilder4 = stringBuilder.toString();
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(stringBuilder4);
            stringBuilder.append(str2);
            stringBuilder4 = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(stringBuilder4);
            str = stringBuilder.toString();
        }
        return str;
    }

    private String nodeDefinition(WidgetRun widgetRun) {
        DimensionBehaviour verticalDimensionBehaviour;
        String stringBuilder;
        StringBuilder stringBuilder2;
        String stringBuilder3;
        StringBuilder stringBuilder4;
        boolean z = widgetRun instanceof VerticalWidgetRun;
        String debugName = widgetRun.widget.getDebugName();
        ConstraintWidget constraintWidget = widgetRun.widget;
        if (z) {
            verticalDimensionBehaviour = constraintWidget.getVerticalDimensionBehaviour();
        } else {
            verticalDimensionBehaviour = constraintWidget.getHorizontalDimensionBehaviour();
        }
        RunGroup runGroup = widgetRun.runGroup;
        StringBuilder stringBuilder5;
        if (z) {
            stringBuilder5 = new StringBuilder();
            stringBuilder5.append(debugName);
            stringBuilder5.append("_VERTICAL");
            stringBuilder = stringBuilder5.toString();
        } else {
            stringBuilder5 = new StringBuilder();
            stringBuilder5.append(debugName);
            stringBuilder5.append("_HORIZONTAL");
            stringBuilder = stringBuilder5.toString();
        }
        StringBuilder stringBuilder6 = new StringBuilder();
        stringBuilder6.append(stringBuilder);
        stringBuilder6.append(" [shape=none, label=<");
        stringBuilder = stringBuilder6.toString();
        stringBuilder6 = new StringBuilder();
        stringBuilder6.append(stringBuilder);
        stringBuilder6.append("<TABLE BORDER=\"0\" CELLSPACING=\"0\" CELLPADDING=\"2\">");
        stringBuilder = stringBuilder6.toString();
        stringBuilder6 = new StringBuilder();
        stringBuilder6.append(stringBuilder);
        stringBuilder6.append("  <TR>");
        stringBuilder = stringBuilder6.toString();
        String str = " BGCOLOR=\"green\"";
        String str2 = "    <TD ";
        if (z) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(stringBuilder);
            stringBuilder2.append(str2);
            stringBuilder = stringBuilder2.toString();
            if (widgetRun.start.resolved) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(stringBuilder);
                stringBuilder2.append(str);
                stringBuilder = stringBuilder2.toString();
            }
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(stringBuilder);
            stringBuilder2.append(" PORT=\"TOP\" BORDER=\"1\">T</TD>");
            stringBuilder = stringBuilder2.toString();
        } else {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(stringBuilder);
            stringBuilder2.append(str2);
            stringBuilder = stringBuilder2.toString();
            if (widgetRun.start.resolved) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(stringBuilder);
                stringBuilder2.append(str);
                stringBuilder = stringBuilder2.toString();
            }
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(stringBuilder);
            stringBuilder2.append(" PORT=\"LEFT\" BORDER=\"1\">L</TD>");
            stringBuilder = stringBuilder2.toString();
        }
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(stringBuilder);
        stringBuilder2.append("    <TD BORDER=\"1\" ");
        stringBuilder = stringBuilder2.toString();
        if (widgetRun.dimension.resolved && !widgetRun.widget.measured) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(stringBuilder);
            stringBuilder2.append(" BGCOLOR=\"green\" ");
            stringBuilder = stringBuilder2.toString();
        } else if (widgetRun.dimension.resolved && widgetRun.widget.measured) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(stringBuilder);
            stringBuilder2.append(" BGCOLOR=\"lightgray\" ");
            stringBuilder = stringBuilder2.toString();
        } else if (!widgetRun.dimension.resolved && widgetRun.widget.measured) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(stringBuilder);
            stringBuilder2.append(" BGCOLOR=\"yellow\" ");
            stringBuilder = stringBuilder2.toString();
        }
        if (verticalDimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT) {
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append(stringBuilder);
            stringBuilder7.append("style=\"dashed\"");
            stringBuilder = stringBuilder7.toString();
        }
        if (runGroup != null) {
            stringBuilder7 = new StringBuilder();
            stringBuilder7.append(" [");
            stringBuilder7.append(runGroup.groupIndex + 1);
            stringBuilder7.append("/");
            stringBuilder7.append(RunGroup.index);
            stringBuilder7.append("]");
            stringBuilder3 = stringBuilder7.toString();
        } else {
            stringBuilder3 = "";
        }
        StringBuilder stringBuilder8 = new StringBuilder();
        stringBuilder8.append(stringBuilder);
        stringBuilder8.append(">");
        stringBuilder8.append(debugName);
        stringBuilder8.append(stringBuilder3);
        stringBuilder8.append(" </TD>");
        debugName = stringBuilder8.toString();
        String stringBuilder9;
        if (z) {
            stringBuilder7 = new StringBuilder();
            stringBuilder7.append(debugName);
            stringBuilder7.append(str2);
            debugName = stringBuilder7.toString();
            if (z && ((VerticalWidgetRun) widgetRun).baseline.resolved) {
                stringBuilder4 = new StringBuilder();
                stringBuilder4.append(debugName);
                stringBuilder4.append(str);
                debugName = stringBuilder4.toString();
            }
            stringBuilder4 = new StringBuilder();
            stringBuilder4.append(debugName);
            stringBuilder4.append(" PORT=\"BASELINE\" BORDER=\"1\">b</TD>");
            stringBuilder9 = stringBuilder4.toString();
            StringBuilder stringBuilder10 = new StringBuilder();
            stringBuilder10.append(stringBuilder9);
            stringBuilder10.append(str2);
            stringBuilder9 = stringBuilder10.toString();
            if (widgetRun.end.resolved != null) {
                widgetRun = new StringBuilder();
                widgetRun.append(stringBuilder9);
                widgetRun.append(str);
                stringBuilder9 = widgetRun.toString();
            }
            widgetRun = new StringBuilder();
            widgetRun.append(stringBuilder9);
            widgetRun.append(" PORT=\"BOTTOM\" BORDER=\"1\">B</TD>");
            widgetRun = widgetRun.toString();
        } else {
            stringBuilder4 = new StringBuilder();
            stringBuilder4.append(debugName);
            stringBuilder4.append(str2);
            stringBuilder9 = stringBuilder4.toString();
            if (widgetRun.end.resolved != null) {
                widgetRun = new StringBuilder();
                widgetRun.append(stringBuilder9);
                widgetRun.append(str);
                stringBuilder9 = widgetRun.toString();
            }
            widgetRun = new StringBuilder();
            widgetRun.append(stringBuilder9);
            widgetRun.append(" PORT=\"RIGHT\" BORDER=\"1\">R</TD>");
            widgetRun = widgetRun.toString();
        }
        stringBuilder4 = new StringBuilder();
        stringBuilder4.append(widgetRun);
        stringBuilder4.append("  </TR></TABLE>");
        widgetRun = stringBuilder4.toString();
        stringBuilder4 = new StringBuilder();
        stringBuilder4.append(widgetRun);
        stringBuilder4.append(">];\n");
        return stringBuilder4.toString();
    }

    private String generateChainDisplayGraph(ChainRun chainRun, String str) {
        StringBuilder stringBuilder;
        int i = chainRun.orientation;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("cluster_");
        stringBuilder2.append(chainRun.widget.getDebugName());
        String stringBuilder3 = stringBuilder2.toString();
        if (i == 0) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(stringBuilder3);
            stringBuilder.append("_h");
            stringBuilder3 = stringBuilder.toString();
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(stringBuilder3);
            stringBuilder.append("_v");
            stringBuilder3 = stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("subgraph ");
        stringBuilder.append(stringBuilder3);
        stringBuilder.append(" {\n");
        stringBuilder3 = stringBuilder.toString();
        chainRun = chainRun.widgets.iterator();
        String str2 = "";
        while (chainRun.hasNext()) {
            StringBuilder stringBuilder4;
            WidgetRun widgetRun = (WidgetRun) chainRun.next();
            String debugName = widgetRun.widget.getDebugName();
            if (i == 0) {
                stringBuilder4 = new StringBuilder();
                stringBuilder4.append(debugName);
                stringBuilder4.append("_HORIZONTAL");
                debugName = stringBuilder4.toString();
            } else {
                stringBuilder4 = new StringBuilder();
                stringBuilder4.append(debugName);
                stringBuilder4.append("_VERTICAL");
                debugName = stringBuilder4.toString();
            }
            stringBuilder4 = new StringBuilder();
            stringBuilder4.append(stringBuilder3);
            stringBuilder4.append(debugName);
            stringBuilder4.append(";\n");
            stringBuilder3 = stringBuilder4.toString();
            str2 = generateDisplayGraph(widgetRun, str2);
        }
        chainRun = new StringBuilder();
        chainRun.append(stringBuilder3);
        chainRun.append("}\n");
        chainRun = chainRun.toString();
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append(str);
        stringBuilder5.append(str2);
        stringBuilder5.append(chainRun);
        return stringBuilder5.toString();
    }

    private boolean isCenteredConnection(DependencyNode dependencyNode, DependencyNode dependencyNode2) {
        int i = 0;
        for (DependencyNode dependencyNode3 : dependencyNode.targets) {
            if (dependencyNode3 != dependencyNode2) {
                i++;
            }
        }
        int i2 = 0;
        for (DependencyNode dependencyNode32 : dependencyNode2.targets) {
            if (dependencyNode32 != dependencyNode) {
                i2++;
            }
        }
        if (i <= 0 || i2 <= 0) {
            return false;
        }
        return true;
    }

    private String generateDisplayGraph(WidgetRun widgetRun, String str) {
        DependencyNode dependencyNode = widgetRun.start;
        DependencyNode dependencyNode2 = widgetRun.end;
        if (!(widgetRun instanceof HelperReferences) && dependencyNode.dependencies.isEmpty() && (dependencyNode2.dependencies.isEmpty() & dependencyNode.targets.isEmpty()) != 0 && dependencyNode2.targets.isEmpty()) {
            return str;
        }
        DimensionBehaviour verticalDimensionBehaviour;
        String debugName;
        StringBuilder stringBuilder;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str);
        stringBuilder2.append(nodeDefinition(widgetRun));
        str = stringBuilder2.toString();
        boolean isCenteredConnection = isCenteredConnection(dependencyNode, dependencyNode2);
        str = generateDisplayNode(dependencyNode2, isCenteredConnection, generateDisplayNode(dependencyNode, isCenteredConnection, str));
        boolean z = widgetRun instanceof VerticalWidgetRun;
        if (z) {
            str = generateDisplayNode(((VerticalWidgetRun) widgetRun).baseline, isCenteredConnection, str);
        }
        isCenteredConnection = widgetRun instanceof HorizontalWidgetRun;
        String str2 = " -> ";
        String str3 = IOUtils.LINE_SEPARATOR_UNIX;
        if (!isCenteredConnection) {
            isCenteredConnection = widgetRun instanceof ChainRun;
            if (!isCenteredConnection || ((ChainRun) widgetRun).orientation != 0) {
                if (z || (isCenteredConnection && ((ChainRun) widgetRun).orientation == 1)) {
                    verticalDimensionBehaviour = widgetRun.widget.getVerticalDimensionBehaviour();
                    if (verticalDimensionBehaviour != DimensionBehaviour.FIXED) {
                        if (verticalDimensionBehaviour != DimensionBehaviour.WRAP_CONTENT) {
                            if (verticalDimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT && widgetRun.widget.getDimensionRatio() > 0.0f) {
                                debugName = widgetRun.widget.getDebugName();
                                stringBuilder = new StringBuilder();
                                stringBuilder.append(str3);
                                stringBuilder.append(debugName);
                                stringBuilder.append("_VERTICAL -> ");
                                stringBuilder.append(debugName);
                                stringBuilder.append("_HORIZONTAL;\n");
                                stringBuilder.toString();
                            }
                        }
                    }
                    if (!dependencyNode.targets.isEmpty() && dependencyNode2.targets.isEmpty()) {
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str3);
                        stringBuilder2.append(dependencyNode2.name());
                        stringBuilder2.append(str2);
                        stringBuilder2.append(dependencyNode.name());
                        stringBuilder2.append(str3);
                        debugName = stringBuilder2.toString();
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(debugName);
                        str = stringBuilder.toString();
                    } else if (dependencyNode.targets.isEmpty() && !dependencyNode2.targets.isEmpty()) {
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str3);
                        stringBuilder2.append(dependencyNode.name());
                        stringBuilder2.append(str2);
                        stringBuilder2.append(dependencyNode2.name());
                        stringBuilder2.append(str3);
                        debugName = stringBuilder2.toString();
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(debugName);
                        str = stringBuilder.toString();
                    }
                }
                return widgetRun instanceof ChainRun ? generateChainDisplayGraph((ChainRun) widgetRun, str) : str;
            }
        }
        verticalDimensionBehaviour = widgetRun.widget.getHorizontalDimensionBehaviour();
        if (verticalDimensionBehaviour != DimensionBehaviour.FIXED) {
            if (verticalDimensionBehaviour != DimensionBehaviour.WRAP_CONTENT) {
                if (verticalDimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT && widgetRun.widget.getDimensionRatio() > 0.0f) {
                    debugName = widgetRun.widget.getDebugName();
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str3);
                    stringBuilder.append(debugName);
                    stringBuilder.append("_HORIZONTAL -> ");
                    stringBuilder.append(debugName);
                    stringBuilder.append("_VERTICAL;\n");
                    stringBuilder.toString();
                }
                if (widgetRun instanceof ChainRun) {
                }
            }
        }
        if (dependencyNode.targets.isEmpty() || !dependencyNode2.targets.isEmpty()) {
            if (dependencyNode.targets.isEmpty() && !dependencyNode2.targets.isEmpty()) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str3);
                stringBuilder2.append(dependencyNode.name());
                stringBuilder2.append(str2);
                stringBuilder2.append(dependencyNode2.name());
                stringBuilder2.append(str3);
                debugName = stringBuilder2.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(debugName);
                str = stringBuilder.toString();
            }
            if (widgetRun instanceof ChainRun) {
            }
        }
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str3);
        stringBuilder2.append(dependencyNode2.name());
        stringBuilder2.append(str2);
        stringBuilder2.append(dependencyNode.name());
        stringBuilder2.append(str3);
        debugName = stringBuilder2.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(debugName);
        str = stringBuilder.toString();
        if (widgetRun instanceof ChainRun) {
        }
    }
}
